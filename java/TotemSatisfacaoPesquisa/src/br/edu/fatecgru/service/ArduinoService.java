package br.edu.fatecgru.service;

import java.io.IOException;
import java.util.function.Consumer;

import com.fazecast.jSerialComm.SerialPort;
import com.fazecast.jSerialComm.SerialPortDataListener;
import com.fazecast.jSerialComm.SerialPortEvent;

public class ArduinoService {
	private SerialPort portaSerial;
	private Consumer<String> comando;
	StringBuilder buffer = new StringBuilder();
	
	public void setComando(Consumer<String> comando) {
		this.comando = comando;
	}
	
	public String encontrarPortaArduino() {
	    for (SerialPort p : SerialPort.getCommPorts()) {
	    	
	        String desc = p.getDescriptivePortName().toLowerCase();
	      
	        if (desc.contains("arduino") || desc.contains("ch340") || desc.contains("usb")) {
	            return p.getSystemPortName(); 
	        }
	    }
	    
	    return null; 
	}
	
	public void conectar() throws IOException {
		String nomePorta = encontrarPortaArduino();
		
		if (nomePorta == null)
			throw new IOException("Arduino não encontrado");
		
		portaSerial = SerialPort.getCommPort(nomePorta);
		portaSerial.setBaudRate(9600);
		
		if (!portaSerial.openPort())
			throw new IOException("Erro ao abrir porta serial");
		
		portaSerial.addDataListener(new SerialPortDataListener() {
			
			@Override
			public void serialEvent(SerialPortEvent evento) {
				
				if (evento.getEventType() != SerialPort.LISTENING_EVENT_DATA_AVAILABLE)
					return;
				
				int numeroDados = portaSerial.bytesAvailable();
				
				if (numeroDados <= 0)
					return;
				
				byte[] dados = new byte[numeroDados];
				portaSerial.readBytes(dados, numeroDados);
				
				String texto = new String(dados);
				buffer.append(texto);
				
				
				int indexQuebraLinha;
				
				while ((indexQuebraLinha = buffer.indexOf("\n")) != -1)
				{
					String linha = buffer.substring(0, indexQuebraLinha).trim();
					buffer.delete(0, indexQuebraLinha + 1);
					
					if (!linha.isEmpty() && comando != null) 
						comando.accept(linha);
				}
				
			}
			
			@Override
			public int getListeningEvents() {
				return SerialPort.LISTENING_EVENT_DATA_AVAILABLE;
			}
		});	
	}
	
	public void desconectar() {
        if (portaSerial != null && portaSerial.isOpen()) {
        	portaSerial.removeDataListener();
        	portaSerial.closePort();
        }
    }
	
	public void enviarComandoParaArduino(String str) {
		if (portaSerial != null && portaSerial.isOpen()) {
			String mensagem = str + "\n";
			byte[] comando = mensagem.getBytes();
			portaSerial.writeBytes(comando, comando.length);
		}
	}
}
