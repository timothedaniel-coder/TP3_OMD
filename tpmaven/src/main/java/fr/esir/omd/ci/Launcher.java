package fr.esir.omd.ci;

/**
 * Point d'entrée permettant de lancer l'application JavaFX depuis un JAR exécutable.
 */
public class Launcher {
  /**
   * Délègue le lancement à {@link App}.
   *
   * @param args arguments de la ligne de commande
   */
  public static void main(String[] args) {
    App.main(args);
  }
}