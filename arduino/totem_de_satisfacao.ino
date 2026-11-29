#include <Key.h>
#include <Keypad.h>

 const byte buzzer = 14; // Buzzer
 const byte ledGL = 15; // Led verde esquerdo
 const byte ledGR = 16; // Led verde direito
const byte ledRL = 17; // Led vermelho esquerdo
const byte ledRR = 18; // Led vermelho direito
 const byte LINHAS = 4; // Quatro linhas
 const byte COLUNAS = 3; // Reduzido para três colunas
 char mapaTeclas[LINHAS][COLUNAS] = {
 {'1','2','3'},
 {'4','5','6'},
 {'7','8','9'},
 {'*','0','#'}
 }; // Mapear as teclas físicas que vai usar (3 colunas)
 // Defina os pinos conectados (mude os números conforme o seu circuito)
 byte pinosLinhas[LINHAS] = {8, 7, 6, 5}; 
 byte pinosColunas[COLUNAS] = {4, 3, 2}; // Apenas 3 pinos de colunas
 Keypad teclado = Keypad(makeKeymap(mapaTeclas), pinosLinhas, pinosColunas, LINHAS, COLUNAS);

void setup()
 {
   pinMode(buzzer, OUTPUT);
   pinMode(ledGL, OUTPUT);
   pinMode(ledGR, OUTPUT);
   pinMode(ledRL, OUTPUT);
   pinMode(ledRR, OUTPUT);
   Serial.begin(9600);

}

void loop(){
  char teclaPressionada = teclado.getKey();
  if (teclaPressionada) {
    switch(teclaPressionada) {
      case '1':
        Serial.println("1");
      break;
      
      case '2':
        Serial.println("2");
      break;
      
      case '3':
        Serial.println("3");
      break;
      
      case '4':
        Serial.println("4");
      break;
      
      case '5':
        Serial.println("5");
      break;
      
      case '6':
        Serial.println("6");
      break;
      
      case '7':
        Serial.println("7");
      break;
      
      case '8':
        Serial.println("8");
      break;
      
      case '9':
        Serial.println("9");
      break;
      
      case '*':
        Serial.println("*");
      break;
      
      case '0':
        Serial.println("0");
      break;
      
      case '#':
        Serial.println("#");
      break;
    }
  }
  
  if(Serial.available() > 0){
    String comando = Serial.readStringUntil('\n');
    comando.trim();
    
    if(comando == "CONFIRMAR"){
      confirmar();
    }
    else if(comando == "FINALIZAR"){
    finalizar();
    }
    else if(comando == "ANTERIOR"){
      anterior();
    }
    else if(comando == "PROXIMO"){
      proximo();
    }
    else if(comando == "SELECIONAR"){
      selecionar();
    }
    else if(comando == "ERRO"){
      erro();
    }
  }
}


void confirmar(){
   tone(buzzer, 660);
   digitalWrite(ledGL, HIGH);
   digitalWrite(ledGR, HIGH);
   delay(75);
   noTone(buzzer);
   digitalWrite(ledGL, LOW);
   digitalWrite(ledGR, LOW);
   delay(75);
   tone(buzzer, 660);
   digitalWrite(ledGL, HIGH);
   digitalWrite(ledGR, HIGH);
   delay(100);
   noTone(buzzer);
   digitalWrite(ledGL, LOW);
   digitalWrite(ledGR, LOW);
}

void finalizar(){
   tone(buzzer, 493);
   digitalWrite(ledGL, HIGH);
   digitalWrite(ledGR, HIGH);
   delay(1000);
   noTone(buzzer);
   digitalWrite(ledGL, LOW);
   digitalWrite(ledGR, LOW);
}

void anterior(){
   tone(buzzer, 880);
   digitalWrite(ledGL, HIGH);
   digitalWrite(ledRL, HIGH);
   delay(75);
   noTone(buzzer);
   digitalWrite(ledGL, LOW);
  digitalWrite(ledRL, LOW);
}

void proximo(){
   tone(buzzer, 880);
   digitalWrite(ledGR, HIGH);
  digitalWrite(ledRR, HIGH);
   delay(75);
   noTone(buzzer);
   digitalWrite(ledGR, LOW);
  digitalWrite(ledRR, LOW);
}

void selecionar(){
   digitalWrite(buzzer, HIGH);
   digitalWrite(ledGL, HIGH);
   digitalWrite(ledGR, HIGH);
  digitalWrite(ledRL, HIGH);
   digitalWrite(ledRR, HIGH);
   delay(75);
   digitalWrite(buzzer, LOW);
   digitalWrite(ledGL, LOW);
   digitalWrite(ledGR, LOW);
  digitalWrite(ledRL, LOW);
   digitalWrite(ledRR, LOW);
}

void erro(){
  tone(buzzer, 293);
   digitalWrite(ledRL, HIGH);
   digitalWrite(ledRR, HIGH);
   delay(75);
   noTone(buzzer);
   digitalWrite(ledRL, LOW);
   digitalWrite(ledRR, LOW);
   delay(75);
   tone(buzzer, 146);
   digitalWrite(ledRL, HIGH);
   digitalWrite(ledRR, HIGH);
   delay(500);
   noTone(buzzer);
   digitalWrite(ledRL, LOW);
   digitalWrite(ledRR, LOW);
}
