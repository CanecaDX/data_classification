package sara.Aula06_10_rev;

public class Shake_sort{

    public static int[] ordenar(int v[], int n){

        boolean troca = true;
        int kmin = 0, kmax = n-1;
        int inicio = kmin;
        int fim = kmax;

        while(troca){

            troca=false;

            for(int i = inicio; i < fim; i++){

                if (v[i] > v[i+1]){

                    swap(v, i, i+1);
                    kmax = i;
                    troca=true;

                }

            }

            fim = kmax;

            for(int i = fim; i > inicio; i--){

                if(v[i] < v[i-1]){

                    swap(v, i, i-1);
                    kmin = i;
                    troca=true;

                }

            }

            inicio = kmin;

        }

        return v;

    }

    public static void swap(int v[], int i, int j){

        int temp = v[i];
        v[i] = v[j];
        v[j] = temp;        

    }

    public static void main(String[] args) {

        //vetor para teste:
        int v[] = {105, 95, 6, 0};
        int w[];
        int n = 4;

        System.out.print("\nElementos do vetor original:\n");

        for (int i = 0; i <= n-1; i++){
            System.out.printf("%d ", v[i]);
        }

        System.out.printf("\n");

        w = ordenar(v,n);

        System.out.print("\nElementos do vetor ordenados:\n");

        for (int i = 0; i <= n-1; i++){
            System.out.printf("%d ", w[i]);
        }
        
        System.out.printf("\n");

    }

}