Sistema de Gestão Escolar

Este é um projeto de sistema de gestão escolar desenvolvido em Java, utilizando Swing para a interface gráfica e JPA/Hibernate para a persistência de dados. O sistema permite gerir estudantes, professores, cursos, matérias e as relações entre eles (matrículas).

📋 Funcionalidades

1. Gestão de Pessoas

Estudantes: Cadastro completo (Nome, Matrícula), associação a um Curso e gestão de matérias (cursando/concluídas).

Professores: Cadastro de professores que podem ser associados a matérias.

2. Gestão Académica

Cursos: Criação de cursos que agregam estudantes e matérias.

Matérias: Cadastro de disciplinas associadas a um curso e lecionadas por um professor.

3. Matrículas

Inscrição: Adicionar matérias à lista "Cursando" de um estudante.

Conclusão: Mover matérias de "Cursando" para "Concluídas".

Histórico: Visualizar o que o aluno está a estudar e o que já terminou.

🛠 Tecnologias Utilizadas

Linguagem: Java (JDK 11+)

Interface Gráfica: Java Swing (JFrame, JDialog)

Persistência: JPA (Java Persistence API) / Hibernate

Base de Dados: PostgreSQL (Recomendado)


⚙️ Configuração e Execução

Base de Dados:

Certifique-se de ter o PostgreSQL instalado.

Crie uma base de dados.

Configure o ficheiro persistence.xml com as suas credenciais.

