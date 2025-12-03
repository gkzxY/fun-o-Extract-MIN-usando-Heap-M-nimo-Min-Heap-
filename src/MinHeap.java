public class MinHeap {

    private int[] heap;
    private int tamanho;
    private int capacidade;

    public MinHeap(int capacidade) {
        this.capacidade = capacidade;
        this.heap = new int[capacidade];
        this.tamanho = 0;
    }

    private int pai(int i) { return (i - 1) / 2; }
    private int esquerdo(int i) { return 2 * i + 1; }
    private int direito(int i) { return 2 * i + 2; }

    private void trocar(int i, int j) {
        int temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public void inserir(int valor) {
        if (tamanho == capacidade) {
            throw new RuntimeException("Heap cheio");
        }

        heap[tamanho] = valor;
        int atual = tamanho;
        tamanho++;

        while (atual != 0 && heap[atual] < heap[pai(atual)]) {
            trocar(atual, pai(atual));
            atual = pai(atual);
        }
    }

    public int extractMin() {
        if (tamanho == 0) {
            throw new RuntimeException("Heap vazio");
        }

        int minimo = heap[0];
        heap[0] = heap[tamanho - 1];
        tamanho--;

        descerHeap(0);

        return minimo;
    }

    private void descerHeap(int i) {
        int menor = i;
        int esq = esquerdo(i);
        int dir = direito(i);

        if (esq < tamanho && heap[esq] < heap[menor]) {
            menor = esq;
        }

        if (dir < tamanho && heap[dir] < heap[menor]) {
            menor = dir;
        }

        if (menor != i) {
            trocar(i, menor);
            descerHeap(menor);
        }
    }
}
