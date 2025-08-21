import java.util.Scanner;

public class DiasVividos {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        int[] tempoVivido = new int[3];
        tempoVivido = LerDatas();
        System.out.println("Tempo vivido: \nAnos: " + tempoVivido[0] + "\nMeses: " + tempoVivido[1] + "\nDias: " + tempoVivido[2]);
    }

    public static int[] LerDatas(){
        int[] anos = new int[2];
        int[] meses = new int[2];
        int[] dias = new int[2];
        int[] tempoVivido = new int[3];

        anos = Anos();
        meses = Meses();
        dias = Dias(meses[0], meses[1], anos[0], anos[1]);
        CalcularTempo(tempoVivido, anos, meses, dias);
        
        return tempoVivido;
    }

    public static int[] CalcularTempo(int[] TV, int[] anos, int[] meses, int[] dias){
        int diasMes;

        TV[0] = anos[1] - anos[0];
        TV[1] = meses[1] - meses[0];

        if(TV[1] < 0){
            TV[1] += 12;
            TV[0] -= 1;
        }

        TV[2] = dias[1] - dias[0];

        if(TV[2] < 0){
            diasMes = VerificaMes(meses[1], anos[1]);
            TV[2] += diasMes;
            TV[1] -= 1;
        }
    
        return TV;
    }

    public static int[] Anos(){
        int anoN = 0;
        int anoA = 0; 
        int[]anos = new int[2];
        int aux = 0;

        while(aux != 1) {
            System.out.println("Insira o ano de nascimento: ");
            anoN = sc.nextInt();
            System.out.println("Insira o ano atual: ");
            anoA = sc.nextInt();

            if(anoN > anoA){
                System.out.println("O ano de nascimento não pode ser maior que o atual!");
                aux = 0;
            }
            else{
                anos[0] = anoN;
                anos[1] = anoA;
                aux = 1;
            }
        }
        return anos;
    }

    public static int[] Meses(){
        int mesN = 0;
        int mesA = 0;
        int[] meses = new int[2];
        int aux = 0;

        while(aux != 1){
            System.out.println("Insira o mês de nascimento: ");
            mesN = sc.nextInt();
            System.out.println("Insira o mês atual: ");
            mesA = sc.nextInt();

            if(mesN < 1 || mesN > 12 || mesA < 1 || mesA > 12){
                System.out.println("Os meses devem estar entre 1 e 12!");
                aux = 0;
            }
            else{
                meses[0] = mesN;
                meses[1] = mesA;
                aux = 1;
            }
        }
        return meses;
    }

    public static int[] Dias(int mesN, int mesA, int anoN, int anoA){
        int diaN = 0;
        int diaA = 0;
        int diasMes = 0;
        int dia = 0;
        int mes = 0;
        int ano = 0;
        int[] dias = new int[2];
        int aux = 0;

        System.out.println("Insira o dia de nascimento: ");
        diaN = sc.nextInt();
        System.out.println("Insira o dia atual: ");
        diaA = sc.nextInt();

        while(aux != 1) {
            for(int i = 0; i < 2; i++){
                switch (i) {
                    case 0:
                        dia = diaN;
                        mes = mesN;
                        ano = anoN;
                        break;
                    case 1:
                        dia = diaA;
                        mes = mesA;
                        ano = anoA;
                        break;
                }
                diasMes = VerificaMes(mes, ano);
                if(dia > diasMes){
                    System.out.println("Os dias não podem ser maiores que a quantidade de dias no mês!");
                    aux = 0;
                    break;
                }
            }
            dias[0] = diaN;
            dias[1] = diaA;
            aux = 1;   
        }
        return dias;
    }

    public static int VerificaMes(int mes, int ano){
        int diasMes = 0;

        if(mes == 2){
            if(ano % 4 == 0 && ano % 100 != 0){
                diasMes = 29;
            }
            else{
                diasMes = 28;
            }
        }
        else if(mes == 1 || mes == 3 || mes == 5 || mes == 7 || mes == 8 || mes == 10 || mes == 12){
            diasMes = 31;
        }
        else{
            diasMes = 30;
        }
        return diasMes;
    }
}