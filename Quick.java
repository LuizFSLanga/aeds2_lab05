import java.util.*;

public class Quick {
	int[] array;
	int contComp;
	int contMovi;

	public Quick(int tam) {
		this.array = new int[tam];
		this.contComp = 0;
		this.contMovi = 0;

		Random rand = new Random();
		for (int i = 0; i < tam; i++) {
			this.array[i] = rand.nextInt(tam * 2);
		}
	}

	public void QuickSortFirstPivot(int left, int right) {
		int i = left, j = right, pivo = this.array[left];
		while (i < j) {
			contComp++;
			while (this.array[i] < pivo) {
				contComp++;
				i++;
			}
			while (this.array[j] > pivo) {
				contComp++;
				j--;
 			}
			if (i <= j) {
				contComp++;
				swap(i, j);
				i++;
				j--;
				contMovi += 3;
			}
		}
		if (left < j) {
			contComp++;
			QuickSortFirstPivot(left, j);
		}
		if (i < right) {
			contComp++;
			QuickSortFirstPivot(i, right);
		}
	}

	public void QuickSortLastPivot(int left, int right) {
		int i = left, j = right, pivo = this.array[right];
		while (i < j) {
			contComp++;
			while (this.array[i] < pivo) {
				contComp++;
				i++;
			}
			while (this.array[j] > pivo) {
				contComp++;
				j--;
 			}
			if (i <= j) {
				contComp++;
				swap(i, j);
				i++;
				j--;
				contMovi += 3;
			}
		}
		if (left < j) {
			contComp++;
			QuickSortLastPivot(left, j);
		}
		if (i < right) {
			contComp++;
			QuickSortLastPivot(i, right);
		}
	}

	public void QuickSortRandomPivot(int left, int right) {
		Random rand = new Random();
		int pivoIndex = rand.nextInt(right - left + 1) + left;
		int i = left, j = right, pivo = this.array[pivoIndex];
		while (i < j) {
			contComp++;
			while (this.array[i] < pivo) {
				contComp++;
				i++;
			}
			while (this.array[j] > pivo) {
				contComp++;
				j--;
 			}
			if (i <= j) {
				contComp++;
				swap(i, j);
				i++;
				j--;
				contMovi += 3;
			}
		}
		if (left < j) {
			contComp++;
			QuickSortRandomPivot(left, j);
		}
		if (i < right) {
			contComp++;
			QuickSortRandomPivot(i, right);
		}
	}

	public void QuickSortMedianOfThree(int left, int right) {
		int pivoIndex = getMedianOfThree(left, right);
		int i = left, j = right, pivo = this.array[pivoIndex];
		while (i < j) {
			contComp++;
			while (this.array[i] < pivo) {
				contComp++;
				i++;
			}
			while (this.array[j] > pivo) {
				contComp++;
				j--;
 			}
			if (i <= j) {
				contComp++;
				swap(i, j);
				i++;
				j--;
				contMovi += 3;
			}
		}
		if (left < j) {
			contComp++;
			QuickSortMedianOfThree(left, j);
		}
		if (i < right) {
			contComp++;
			QuickSortMedianOfThree(i, right);
		}
	}

	private int getMedianOfThree(int min, int max) {
		int indexMedia = (min + max) / 2;
		int median = indexMedia;
		if((this.array[min] > this.array[indexMedia] && this.array[min] < this.array[max]) || (this.array[min] < this.array[indexMedia] && this.array[min] > this.array[max])) {
			swap(min, median);
		}
		if((this.array[max] > this.array[indexMedia] && this.array[max] < this.array[min]) || (this.array[max] < this.array[indexMedia] && this.array[max] > this.array[min])) {
			swap(max, median);
		}
		return median;
	}

	private void swap(int i, int j) {
		int temp = this.array[i];
		this.array[i] = this.array[j];
        	this.array[j] = temp;
	}

	public void desordenarDezPorcento() {
		int n = this.array.length;
		int numTrocas = (int) Math.floor(n * 0.10); 
		Random rand = new Random();
		for (int k = 0; k < numTrocas; k++) {
			int i = rand.nextInt(n);
			int j = rand.nextInt(n);
			while (i == j) {
				j = rand.nextInt(n);
			}
			swap(i, j); 
		}
	}

	public static void imprimirArrayBase(Quick arrayObj) {
		System.out.println("Array desordenado:");
		System.out.println(Arrays.toString(arrayObj.array));
	}

	public static void imprimirResultado(Quick arrayObj, double inicio, double fim) {
		double tempoTotalMili = (fim - inicio) / 1_000_000.0;
		//System.out.println("Array ordenado:");
		//System.out.println(Arrays.toString(arrayObj.array));
		System.out.println("Tempo: " + tempoTotalMili + " ms");
		System.out.println("Numero Comparacoes: " + arrayObj.contComp + "; Numero Movimentacoes: " + arrayObj.contMovi);
	}

	public static void main(String[] args) {
		Scanner scanf = new Scanner(System.in);
		int tam = scanf.nextInt();
		Quick arrayObj;
		double inicio;
		double fim;

		System.out.println("QuickSortFirstPivot (Tamanho: " + tam + ")");

		System.out.println("Teste com arrays aleatorios:");
		arrayObj = new Quick(tam);
		//imprimirArrayBase(arrayObj);
		inicio = System.nanoTime(); 
		arrayObj.QuickSortFirstPivot( 0, tam-1);
		fim = System.nanoTime();
		imprimirResultado(arrayObj, inicio, fim);

		System.out.println("\nTeste com arrays ordenados:");
		arrayObj.contComp = 0;
		arrayObj.contMovi = 0;
		//imprimirArrayBase(arrayObj);
		inicio = System.nanoTime();
		arrayObj.QuickSortFirstPivot( 0, tam-1);
		fim = System.nanoTime();
		imprimirResultado(arrayObj, inicio, fim);

		System.out.println("\nTeste com arrays quase ordenados:");
		arrayObj.desordenarDezPorcento();
		arrayObj.contComp = 0;
		arrayObj.contMovi = 0;
		//imprimirArrayBase(arrayObj);
		inicio = System.nanoTime();
		arrayObj.QuickSortFirstPivot( 0, tam-1);
		fim = System.nanoTime();
		imprimirResultado(arrayObj, inicio, fim);

		System.out.println("\n=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=--=-=-=-=-=-=-=-=-=-=-=\n");

		System.out.println("QuickSortLastPivot (Tamanho: " + tam + ")");


		System.out.println("Teste com arrays aleatorios:");
		arrayObj = new Quick(tam);
		//imprimirArrayBase(arrayObj);
		inicio = System.nanoTime();
		arrayObj.QuickSortLastPivot( 0, tam-1);
		fim = System.nanoTime();
		imprimirResultado(arrayObj, inicio, fim);

		System.out.println("\nTeste com arrays ordenados:");
		arrayObj.contComp = 0;
		arrayObj.contMovi = 0;
		//imprimirArrayBase(arrayObj);
		inicio = System.nanoTime();
		arrayObj.QuickSortLastPivot( 0, tam-1);
		fim = System.nanoTime();
		imprimirResultado(arrayObj, inicio, fim);

		System.out.println("\nTeste com arrays quase ordenados:");
		arrayObj.desordenarDezPorcento();
		arrayObj.contComp = 0;
		arrayObj.contMovi = 0;
		//imprimirArrayBase(arrayObj);
		inicio = System.nanoTime();
		arrayObj.QuickSortLastPivot( 0, tam-1);
		fim = System.nanoTime();
		imprimirResultado(arrayObj, inicio, fim);

		System.out.println("\n=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=--=-=-=-=-=-=-=-=-=-=-=\n");

		System.out.println("QuickSortRandomPivot (Tamanho: " + tam + ")");

		System.out.println("Teste com arrays aleatorios:");
		arrayObj = new Quick(tam);
		//imprimirArrayBase(arrayObj);
		inicio = System.nanoTime();
		arrayObj.QuickSortRandomPivot( 0, tam-1);
		fim = System.nanoTime();
		imprimirResultado(arrayObj, inicio, fim);

		System.out.println("\nTeste com arrays ordenados:");
		arrayObj.contComp = 0;
		arrayObj.contMovi = 0;
		//imprimirArrayBase(arrayObj);
		inicio = System.nanoTime();
		arrayObj.QuickSortRandomPivot( 0, tam-1);
		fim = System.nanoTime();
		imprimirResultado(arrayObj, inicio, fim);

		System.out.println("\nTeste com arrays quase ordenados:");
		arrayObj.desordenarDezPorcento();
		arrayObj.contComp = 0;
		arrayObj.contMovi = 0;
		//imprimirArrayBase(arrayObj);
		inicio = System.nanoTime();
		arrayObj.QuickSortRandomPivot( 0, tam-1);
		fim = System.nanoTime();
		imprimirResultado(arrayObj, inicio, fim);

		System.out.println("\n=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=--=-=-=-=-=-=-=-=-=-=-=\n");

		System.out.println("QuickSortMedianOfThree (Tamanho: " + tam + ")");

		System.out.println("Teste com arrays aleatorios:");
		arrayObj = new Quick(tam);
		//imprimirArrayBase(arrayObj);
		inicio = System.nanoTime();
		arrayObj.QuickSortMedianOfThree( 0, tam-1);
		fim = System.nanoTime();
		imprimirResultado(arrayObj, inicio, fim);

		System.out.println("\nTeste com arrays ordenados:");
		arrayObj.contComp = 0;
		arrayObj.contMovi = 0;
		//imprimirArrayBase(arrayObj);
		inicio = System.nanoTime();
		arrayObj.QuickSortMedianOfThree( 0, tam-1);
		fim = System.nanoTime();
		imprimirResultado(arrayObj, inicio, fim);

		System.out.println("\nTeste com arrays quase ordenados:");
		arrayObj.desordenarDezPorcento();
		arrayObj.contComp = 0;
		arrayObj.contMovi = 0;
		//imprimirArrayBase(arrayObj);
		inicio = System.nanoTime();
		arrayObj.QuickSortMedianOfThree( 0, tam-1);
		fim = System.nanoTime();
		imprimirResultado(arrayObj, inicio, fim);
	}
}