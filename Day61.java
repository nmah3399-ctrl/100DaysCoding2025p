import java.util.Scanner;

public class Day61 {

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.println("masukkan nilai N");
        int N = n.nextInt();
        
        int jumlah =0;
        for(int i = 1; i <= N; i++){
           jumlah+=i;
        }
        System.out.println("hasilnya = "+ jumlah);
    }
    
}
