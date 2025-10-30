public class SortShell {

    public SortShell(){
        System.out.println("-----Metodo Shell-----");
        System.out.println("Estudiante: Bryan Barros");
    }

    public void sort(int[] numeros,boolean ase){
        int n = numeros.length;
        int cambios = 1;
        for (int gap = n/2; gap>=1; gap/=2) {
            cambios++;
            for (int i = gap; i < n; i++) {
                cambios++;
                int temp = numeros[i];
                int j = i;
                while (j >= gap && numeros[j-gap] > temp) {
                    numeros[j]= numeros[j - gap];
                    j-=gap;
                }
                numeros[j] = temp;
                cambios++;
            }
        }
        System.out.println("\nCambios:" + cambios);
        
    }
}