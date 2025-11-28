class FilaDinamica {
    private No inicio;
    private No fim;

    public FilaDinamica() {
        inicio = null;
        fim = null;
    }

    public void enfileirar(String nome, int paginas) {
        No novo = new No(nome, paginas);

        if (fim == null) { 
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
    }

    public No desenfileirar() {
        if (inicio == null) {
            return null;
        }

        No removido = inicio;
        inicio = inicio.proximo;

        if (inicio == null) {
            fim = null;
        }

        return removido;
    }

    public boolean cancelar(String nome) {
        if (inicio == null) return false;

        if (inicio.nomeDoc.equals(nome)) {
            desenfileirar();
            return true;
        }

        No atual = inicio;

        while (atual.proximo != null && !atual.proximo.nomeDoc.equals(nome)) {
            atual = atual.proximo;
        }

        if (atual.proximo == null) {
            return false;
        }

        if (atual.proximo == fim) {
            fim = atual;
        }

        atual.proximo = atual.proximo.proximo;
        return true;
    }

    public void mostrarFila() {
        if (inicio == null) {
            System.out.println("Fila vazia!");
            return;
        }

        No atual = inicio;
        System.out.println("\n=== Documentos na fila ===");
        while (atual != null) {
            System.out.println("Documento: " + atual.nomeDoc +
                               " | Páginas: " + atual.paginas);
            atual = atual.proximo;
        }
    }

    public int totalPaginas() {
        int total = 0;
        No atual = inicio;

        while (atual != null) {
            total += atual.paginas;
            atual = atual.proximo;
        }

        return total;
    }
}
