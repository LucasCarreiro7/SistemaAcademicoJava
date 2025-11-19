package com.example.MiniProjeto.view.concretas;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.example.MiniProjeto.controller.entidadesConcretas.AlunoController;
import com.example.MiniProjeto.controller.entidadesConcretas.BibliotecaController;
import com.example.MiniProjeto.controller.entidadesConcretas.DisciplinaController;
import com.example.MiniProjeto.controller.interfaces.iEntidadesController;
import com.example.MiniProjeto.controller.interfaces.iGerarMatriculaController;
import com.example.MiniProjeto.controller.interfaces.iMatriculaDisciplinaController;
import com.example.MiniProjeto.controller.interfaces.iReservaLivroController;
import com.example.MiniProjeto.controller.sistemaConcretas.GerarMatriculaController;
import com.example.MiniProjeto.controller.sistemaConcretas.MatriculaDisciplinaController;
import com.example.MiniProjeto.controller.sistemaConcretas.ReservaLivroController;
import com.example.MiniProjeto.model.entidade.Aluno;
import com.example.MiniProjeto.model.entidade.Biblioteca;
import com.example.MiniProjeto.model.entidade.Disciplina;
import com.example.MiniProjeto.view.interfaces.iClientView;

public class ClientView implements iClientView {
    Scanner scanner = new Scanner(System.in);
    iEntidadesController<Aluno> alunoController = new AlunoController();
    iEntidadesController<Disciplina> disciplinaController = new DisciplinaController();
    iEntidadesController<Biblioteca> bibliotecaController = new BibliotecaController();
    iMatriculaDisciplinaController matriculaController = new MatriculaDisciplinaController();
    iReservaLivroController reservaController = new ReservaLivroController();
    iGerarMatriculaController gerarMatriculaController = new GerarMatriculaController();

    public int iniciarMenu() {
        System.out.println("================= SISTEMA DE GERENCIAMENTO ACADÊMICO =================");
        System.out.println("=========================== SEJA BEM-VINDO ==========================="); 
        System.out.println("[1] - EXIBIR LISTA DE ALUNOS");
        System.out.println("[2] - CONTINUAR");
        System.out.println("[0] - SAIR");
        System.out.print("INSERIR OPÇÃO: ");
        return scanner.nextInt();
    }

    public int iniciarAluno() {
        do {
            try {
                System.out.print("\nINSIRA A MATRÍCULA DO ALUNO PARA PROSSEGUIR: ");
                return scanner.nextInt(); 
            } catch (InputMismatchException e) {
                System.out.println("ERRO AO BUSCAR O ID. INSIRA UMA ENTRADA VÁLIDA.");
                scanner.nextLine();
            }

        } while (true);
    }

    public int listarOpcoes() {
        System.out.println("\n[1] - EXIBIR DADOS DO ALUNO");
        System.out.println("[2] - LISTAR DISCIPLINAS OFERECIDAS");
        System.out.println("[3] - LISTAR LIVROS DA BIBLIOTECA");
        System.out.println("[4] - REALIZAR MATRÍCULA EM DISCIPLINA");
        System.out.println("[5] - REALIZAR CANCELAMENTO DE DISCIPLINA");
        System.out.println("[6] - REALIZAR RESERVA DE LIVRO");
        System.out.println("[7] - REALIZAR CANCELAMENTO DE RESERVA");
        System.out.println("[8] - GERAR MATRÍCULA PARA O ALUNO");
        System.out.println("[0] - SAIR");
        System.out.print("ESCOLHA UMA OPÇÃO: ");
        return scanner.nextInt();
    }

    public Aluno capturarAluno(int id) {
        if (alunoController.buscarPorId(id) == null) {
            return null;
        } else {
            return alunoController.buscarPorId(id);
        }
    }

    public void exibirDadosDoAluno(Aluno aluno) {
        alunoController.buscarPorId(aluno.getId());
        System.out.println("\n============================= DADOS DO ALUNO ============================= ");
        System.out.println(aluno.toString());        
    }

    public void exibirAlunos() {
        System.out.println("\n============================= LISTA DE ALUNOS CADASTRADOS =============================");
        List<Aluno> listaAlunos = alunoController.listar();
        for (Aluno aluno : listaAlunos) {
            System.out.println(aluno.toString());
        }
    }

    public void exibirDisciplinas() {
        System.out.println("\n============================= LISTA DE DISCIPLINAS OFERECIDAS ============================= ");
        List<Disciplina> listaDisciplinas = disciplinaController.listar();
        for (Disciplina disciplina : listaDisciplinas) {
            System.out.println(disciplina.toString());
        }
    }

    public void exibirLivros() {
        System.out.println("\n============================= ACERVO DE LIVROS DA BIBLIOTECA =============================");
        List<Biblioteca> listaLivros = bibliotecaController.listar();
        for (Biblioteca livro : listaLivros) {
            System.out.println(livro.toString());
        }
    }

    public Disciplina capturarIdDisciplina() {
        do {
            try {
                System.out.print("ID DA DISCIPLINA: ");
                return disciplinaController.buscarPorId(scanner.nextInt());
    
            } catch (InputMismatchException e) { 
                System.out.println("ERRO AO BUSCAR O ID. INSIRA UMA ENTRADA VÁLIDA.");
                scanner.nextLine();
            }

        } while (true);

    }

    public Biblioteca capturarIdLivro() {
        do {
            try {
                System.out.print("ID DO LIVRO: ");
                return bibliotecaController.buscarPorId(scanner.nextInt());
    
            } catch (InputMismatchException e) { 
                System.out.println("ERRO AO BUSCAR O ID. INSIRA UMA ENTRADA VÁLIDA.");
                scanner.nextLine();
            }

        } while (true);
    }

    public void matricularNaDisciplina(Aluno aluno, Disciplina disciplina) {
        while (disciplina == null) {
            System.out.println("DISCIPLINA NÃO ENCONTRADA. TENTE NOVAMENTE COM OUTRO ID.");
            disciplina = capturarIdDisciplina();
        }

        if (matriculaController.matricularNaDisciplina(aluno, disciplina)) {
            System.out.println("MATRÍCULA DE " + aluno.getNome().toUpperCase() + " NA DISCIPLINA DE " + disciplina.getNome().toUpperCase() + " REALIZADA COM SUCESSO.");
        } else {
            System.out.println("ERRO AO REALIZAR A MATRICULA NA DISCIPLINA DE " + disciplina.getNome().toUpperCase() + ".");
            
        }
    }

    public void cancelarMatriculaNaDisciplina(Aluno aluno, Disciplina disciplina) {
        while (disciplina == null) {
            System.out.println("DISCIPLINA NÃO ENCONTRADA. TENTE NOVAMENTE COM OUTRO ID.");
            disciplina = capturarIdDisciplina();
        }        

        if (matriculaController.cancelar(aluno, disciplina)) {
            System.out.println("MATRÍCULA DE " + aluno.getNome().toUpperCase() + " NA DISCIPLINA DE " + disciplina.getNome().toUpperCase() + " CANCELADA COM SUCESSO.");            
        } else {
            System.out.println("ERRO AO REALIZAR O CANCELAMENTO DA MATRICULA NA DISCIPLINA DE " + disciplina.getNome().toUpperCase() + ". É PROVÁVEL QUE O(A) ALUNO(A) NÃO TENHA SIDO MATRICULADO NA DISCIPLINA INCIALMENTE.");
        }
    }

    public void reservarLivro(Aluno aluno, Biblioteca livro) {    
        while (livro == null) {
            System.out.println("LIVRO NÃO ENCONTRADO. TENTE NOVAMENTE COM OUTRO ID.");
            livro = capturarIdLivro();
        }
        
        if (reservaController.reservarLivro(aluno, livro)) {
            System.out.println("RESERVA DO LIVRO " + livro.getTitulo().toUpperCase() + " PARA O(A) ALUNO(A) " + aluno.getNome().toUpperCase() + " REALIZADA COM SUCESSO.");
        } else {
            System.out.println("ERRO AO REALIZAR A RESERVA DO LIVRO.");
        }
    }

    public void devolucaoDeLivro(Aluno aluno, Biblioteca livro) {
        while (livro == null) {
            System.out.println("LIVRO NÃO ENCONTRADO. TENTE NOVAMENTE COM OUTRO ID.");
            livro = capturarIdLivro();
        }

        if (reservaController.cancelar(aluno, livro)) {
            System.out.println("DEVOLUÇÃO DO LIVRO " + livro.getTitulo().toUpperCase() + " PARA O(A) ALUNO(A) " + aluno.getNome().toUpperCase() + " REALIZADA COM SUCESSO.");
        } else {
            System.out.println("ERRO AO REALIZAR A DEVOLUÇÃO DO LIVRO " + livro.getTitulo().toUpperCase() + ". É PROVÁVEL QUE O LIVRO NÃO TENHA SIDO RESERVADO INICIALMENTE.");
        }
    }
    
    public void gerarMatricula(Aluno aluno) {
        if (gerarMatriculaController.gerarMatricula(aluno)) {
            System.out.println("MATRÍCULA GERADA COM SUCESSO PARA O ALUNO " + aluno.getNome() + ". MATRÍCULA GERADA: " + aluno.getMatricula());
        } else {
            System.out.println("ERRO AO GERAR MATRÍCULA PARA O ALUNO.");
        }
    }

    public void dadosRecebidosDaApi() {
        if (alunoController.dadosRecebidosDaApi() || 
            bibliotecaController.dadosRecebidosDaApi() || 
            disciplinaController.dadosRecebidosDaApi()) {
            
            System.out.println("FALHA AO CARREGAR. NENHUM DADO FOI RECEBIDO DA API.");
        }
    }

    public void listasVazias() {
        if (alunoController.estaVazia()) {
            System.out.println("A LISTA DE ALUNOS ESTÁ VAZIA. TENTE REINICIAR A APLICAÇÃO.");
        } else if (bibliotecaController.estaVazia()) {
            System.out.println("A LISTA DE LIVROS ESTÁ VAZIA. TENTE REINICIAR A APLICAÇÃO.");
        } else if (disciplinaController.estaVazia()) {
            System.out.println("A LISTA DE DISCIPLINAS ESTÁ VAZIA. TENTE REINICIAR A APLICAÇÃO.");
        }
    }
    

    public void iniciarSistema() {
        dadosRecebidosDaApi();
        listasVazias();
        do {
            try {
                while (true) {
                    switch (iniciarMenu()) {
                        case 1:
                            exibirAlunos();
                            break;
                        case 2:
                            navegacao();
                            break;
                        case 0:
                            return;
                        default:
                            System.out.println("\nINSIRA UMA OPÇÃO DE NAVEGAÇÃO VÁLIDA.");
                            break;
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("INSIRA UMA OPÇÃO DE NAVEGAÇÃO VÁLIDA.");
                scanner.nextLine();                
            }
        } while (true);

    }


    public void navegacao() {
        Aluno aluno = capturarAluno(iniciarAluno());
        while (aluno == null) {
            System.out.println("ALUNO NÃO ENCONTRADO. TENTE OUTRO ID.");
            aluno = capturarAluno(iniciarAluno());
        }       
        System.out.println("ALUNO(A): " + aluno.getNome());

        do {
        try {
            while (true) {
                switch (listarOpcoes()) {
                    case 1:
                        exibirDadosDoAluno(aluno);
                        break;
                    case 2:
                        exibirDisciplinas();
                        break;
                    case 3:
                        exibirLivros();
                        break;
                    case 4:
                        matricularNaDisciplina(aluno, capturarIdDisciplina());
                        break;
                    case 5:
                        cancelarMatriculaNaDisciplina(aluno, capturarIdDisciplina());
                        break;
                    case 6:
                        reservarLivro(aluno, capturarIdLivro());
                        break;
                    case 7:
                        devolucaoDeLivro(aluno, capturarIdLivro());
                        break;
                    case 8:
                        gerarMatricula(aluno);
                        break;
                    case 0:
                        return; 
                    default:
                        System.out.println("\nINSIRA UMA OPÇÃO DE NAVEGAÇÃO VÁLIDA.");
                        break;
                }
                
            }

        } catch (InputMismatchException e) {
            System.out.println("INSIRA UMA OPÇÃO DE NAVEGAÇÃO VÁLIDA.");
            scanner.nextLine();
        }
        } while (true);


    }
    
}
