class PilhaDinamica {
    private No topo;

    public PilhaDinamica() {
        topo = null;
    }

    public void empilhar(String url) {
        No novo = new No(url);
        novo.prox = topo;
        topo = novo;
    }

    public String desempilhar() {
        if (topo == null) {
            return null;
        }

        String removida = topo.url;
        topo = topo.prox;
        return removida;
    }

    public String topo() {
        if (topo == null) return null;
        return topo.url;
    }

    public void exibirHistorico() {
        if (topo == null) {
            System.out.println("Histórico vazio!");
            return;
        }

        System.out.println("\n=== HISTÓRICO DE NAVEGAÇÃO ===");
        No atual = topo;
        while (atual != null) {
            System.out.println(atual.url);
            atual = atual.prox;
        }
    }

    public void limpar() {
        topo = null;
        System.out.println("Histórico apagado!");
    }

    public boolean estaVazia() {
        return topo == null;
    }
}
