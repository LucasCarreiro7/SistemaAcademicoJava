package com.example.MiniProjeto;
import com.example.MiniProjeto.view.concretas.ClientView;
import com.example.MiniProjeto.view.interfaces.iClientView;

public class App {
    public static void main(String[] args) throws Exception {
        iClientView view = new ClientView();
        
        view.iniciarSistema();
    }
}
