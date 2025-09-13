package classe;

public class Data {
    int dia =1;
    int mes = 1;
    int ano= 1970;
    int hora=15;

    Data (){

    }

    Data (int diaInicial, int mesInicial, int anoInicial){
        dia = diaInicial;
        mes = mesInicial;
        ano = anoInicial;

    }

    String dataFormatada(){
        //return String.format("%d/%d/%d e são %d", dia, mes, ano, hora);
        String data = dia + "/" + mes + "/" + ano + " e são " + hora;
        return data;
    }
}
