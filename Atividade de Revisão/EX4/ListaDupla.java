class ListaDupla {
    private No inicio;
    private No fim;

    public ListaDupla() {
        inicio = null;
        fim = null;
    }

    public void inserirInicio(String linha) {
        No novo = new No(linha);

        if (inicio == null) {
            inicio = fim = novo;
        } else {
            novo.proximo = inicio;
            inicio.anterior = novo;
            inicio = novo;
        }
    }

    public void inserirFim(String linha) {
        No novo = new No(linha);

        if (fim == null) {
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            novo.anterior = fim;
            fim = novo;
        }
    }

    public void inserirPosicao(String linha, int pos) {
        if (pos <= 1) {
            inserirInicio(linha);
            return;
        }

        No atual = inicio;
        int contador = 1;

        while (atual != null && contador < pos - 1) {
            atual = atual.proximo;
            contador++;
        }

        if (atual == null || atual == fim) {
            inserirFim(linha);
        } else {
            No novo = new No(linha);

            novo.proximo = atual.proximo;
            novo.anterior = atual;

            atual.proximo.anterior = novo;
            atual.proximo = novo;
        }
    }

    public void remover(int pos) {
        if (inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }

        if (pos == 1) {
            inicio = inicio.proximo;
            if (inicio != null) inicio.anterior = null;
            else fim = null;
            return;
        }

        No atual = inicio;
        int contador = 1;

        while (atual != null && contador < pos) {
            atual = atual.proximo;
            contador++;
        }

        if (atual == null) {
            System.out.println("Posição inválida!");
            return;
        }

        if (atual == fim) {
            fim = fim.anterior;
            fim.proximo = null;
            return;
        }

        atual.anterior.proximo = atual.proximo;
        atual.proximo.anterior = atual.anterior;
    }

    public void exibirFrente() {
        No atual = inicio;
        System.out.println("\n=== Documento (normal) ===");
        while (atual != null) {
            System.out.println(atual.linha);
            atual = atual.proximo;
        }
    }

    public void exibirTras() {
        No atual = fim;
        System.out.println("\n=== Documento (reverso) ===");
        while (atual != null) {
            System.out.println(atual.linha);
            atual = atual.anterior;
        }
    }
}
