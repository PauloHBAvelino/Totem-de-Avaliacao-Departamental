-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Tempo de geração: 24/11/2026 às 20:25
-- Versão do servidor: 10.11.19-MariaDB
-- Versão do PHP: 8.3.37
 
SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";
 
--
-- Banco de dados: `totemsatisfacao_db`
--
 
-- --------------------------------------------------------
 
--
-- Estrutura para tabela `departamentos`
--
 
CREATE TABLE `departamentos` (
  `ID` int(10) UNSIGNED NOT NULL,
  `NOME` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
 
--
-- Despejando dados para a tabela `departamentos`
--
 
INSERT INTO `departamentos` (`ID`, `NOME`) VALUES
(1, 'Atendimento Geral / Recepção'),
(2, 'Secretaria Acadêmica'),
(3, 'Biblioteca'),
(4, 'Financeiro / Mensalidades'),
(5, 'Suporte de TI / Laboratórios'),
(6, 'Coordenação de Cursos'),
(7, 'Cantina / Refeitório');
 
-- --------------------------------------------------------
 
--
-- Estrutura para tabela `feedback_departamentos`
--
 
CREATE TABLE `feedback_departamentos` (
  `ID_Feedback` int(10) UNSIGNED NOT NULL,
  `ID_Dep` int(10) UNSIGNED NOT NULL,
  `ID_Pergunta` int(10) UNSIGNED NOT NULL,
  `Nota` int(1) UNSIGNED NOT NULL,
  `Data_Resposta` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
 
-- --------------------------------------------------------
 
--
-- Estrutura para tabela `perguntas`
--
 
CREATE TABLE `perguntas` (
  `ID` int(10) UNSIGNED NOT NULL,
  `TextoPergunta` text NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
 
--
-- Despejando dados para a tabela `perguntas`
--
 
INSERT INTO `perguntas` (`ID`, `TextoPergunta`) VALUES
(1, 'Como você avalia a clareza e a objetividade da comunicação do departamento com os demais setores?'),
(2, 'Qual o seu nível de satisfação com a agilidade no atendimento das solicitações feitas ao departamento?'),
(3, 'Como você avalia a qualidade técnica das entregas e dos serviços prestados por este departamento?'),
(4, 'O departamento demonstra proatividade na resolução de problemas antes que se tornem críticos?'),
(5, 'Como você avalia a cordialidade e o profissionalismo no relacionamento interpessoal da equipe?'),
(6, 'Qual o seu nível de confiança na precisão e confiabilidade das informações fornecidas pelo departamento?'),
(7, 'Como você avalia o cumprimento dos prazos acordados pelo departamento?'),
(8, 'O departamento está aberto a feedbacks e demonstra disposição para melhorar continuamente?'),
(9, 'Como você avalia a organização e o cumprimento dos processos internos do departamento?'),
(10, 'De forma geral, qual o seu nível de satisfação com a qualidade do serviço prestado por este departamento?');
 
--
-- Índices para tabelas despejadas
--
 
--
-- Índices de tabela `departamentos`
--
ALTER TABLE `departamentos`
  ADD PRIMARY KEY (`ID`);
 
--
-- Índices de tabela `feedback_departamentos`
--
ALTER TABLE `feedback_departamentos`
  ADD PRIMARY KEY (`ID_Feedback`),
  ADD KEY `fk_ID_Dep` (`ID_Dep`),
  ADD KEY `fk_ID_Pergunta` (`ID_Pergunta`);
 
--
-- Índices de tabela `perguntas`
--
ALTER TABLE `perguntas`
  ADD PRIMARY KEY (`ID`);
 
--
-- AUTO_INCREMENT para tabelas despejadas
--
 
--
-- AUTO_INCREMENT de tabela `feedback_departamentos`
--
ALTER TABLE `feedback_departamentos`
  MODIFY `ID_Feedback` int(10) UNSIGNED NOT NULL AUTO_INCREMENT;
 
--
-- AUTO_INCREMENT de tabela `perguntas`
--
ALTER TABLE `perguntas`
  MODIFY `ID` int(10) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;
 
--
-- Restrições para tabelas despejadas
--
 
--
-- Restrições para tabelas `feedback_departamentos`
--
ALTER TABLE `feedback_departamentos`
  ADD CONSTRAINT `fk_ID_Dep` FOREIGN KEY (`ID_Dep`) REFERENCES `departamentos` (`ID`),
  ADD CONSTRAINT `fk_ID_Pergunta` FOREIGN KEY (`ID_Pergunta`) REFERENCES `perguntas` (`ID`);
COMMIT;
