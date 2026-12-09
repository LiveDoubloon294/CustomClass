public class BrawlStarsCharacterTester{
   public static void main(String[] args){
      BrawlStarsCharacter.brawlerConstructorGuidelines();
      BrawlStarsCharacter shelly = new BrawlStarsCharacter();
      BrawlStarsCharacter mortis = new BrawlStarsCharacter("Mortis", "Mythic", 6500, 1.5, true, "Assassin", 1, false, 3, new BrawlStarsSkin("Mecha Mortis", "Legendary", "Mecha"));
      BrawlStarsCharacter dynamike = new BrawlStarsCharacter("Dynamike", 8, new BrawlStarsSkin("Moldy Mike", "Mythic", "Cheese Factory"));
      mortis.displayStats();
      
      mortis.buyHypercharge();
      for (int i = 0; i < 10; i++){
         mortis.levelUp();
      }
      mortis.buyHypercharge();
      
      mortis.displayStats();
      System.out.println("");
      dynamike.displayStats();
      System.out.println("\n");
      System.out.println(mortis);
      System.out.println(BrawlStarsCharacter.getBrawlerNum());
   }
}