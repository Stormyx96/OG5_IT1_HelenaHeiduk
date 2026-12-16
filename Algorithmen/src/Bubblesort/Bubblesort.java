package Bubblesort;
public class Bubblesort {
	
  private long vertauschungen = 0;
  int vergleiche = 0;

  public void sortiere(int[] zahlenliste) {
    int temp = 0;

    for (int n = zahlenliste.length - 1; n >= 1; n--) {
      for (int i = 0; i < n; i++) {
        vergleiche++;
        if (zahlenliste[i] > zahlenliste[i + 1]) {
          temp = (int) zahlenliste[i];
          zahlenliste[i] = zahlenliste[i + 1];
          zahlenliste[i + 1] = temp;
          inkrementVertauschungen();
        }

      }
      System.out.println(array2str(zahlenliste));
      System.out.println("-------------------");
      System.out.println("Anzahl Vergleiche pro Zwischenschritt: " + vergleiche);
    }
    System.out.println("-------------------");
    System.out.println("Anzahl Vergleiche Insgesamt: " + vergleiche);

  }

  private void inkrementVertauschungen() {
    vertauschungen++;
  }

  public long getVertauschungen() {
    return this.vertauschungen;
  }

  public static String array2str(int [] array) {
    String result = "";

    for (int i = 0; i < array.length; i++) {

      result = result + array[i] + "  ";

    }
    return result;
  }
 
}