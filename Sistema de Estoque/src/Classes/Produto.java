package Classes;

import java.util.ArrayList;
import java.util.List;

public class Produto implements Observable {
    private String nome;
    private int quantidade;
    private List<Observer> observers = new ArrayList<>();

    public Produto(String nome, int quantidade) {
        this.nome = nome;
        this.quantidade = quantidade;
    }

    @Override
    public void adicionarObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removerObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notificarObservers() {
        for (Observer o : observers) {
            o.update(nome, quantidade);
        }
    }

    public void atualizarQuantidade(int novaQuantidade) {
        System.out.println("\n--- Atualizando estoque de '" + nome + "': "
                + quantidade + " → " + novaQuantidade + " ---");
        this.quantidade = novaQuantidade;
        notificarObservers();
    }

    public String getNome()      { return nome; }
    public int getQuantidade()   { return quantidade; }
}