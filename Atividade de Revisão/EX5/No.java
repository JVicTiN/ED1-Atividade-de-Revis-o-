class No {
    String nomeDoc;
    int paginas;
    No proximo;

    public No(String nomeDoc, int paginas) {
        this.nomeDoc = nomeDoc;
        this.paginas = paginas;
        this.proximo = null;
    }
}
