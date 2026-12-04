public class BrawlStarsSkin{
   private String name;
   private String rarity;
   private String collection;
   
   // no argument constructor
   BrawlStarsSkin(){
      name = "default";
      rarity = "common";
      collection = "basic";
   }
   
   // argument constructor
   BrawlStarsSkin(String name, String rarity, String collection){
      this.name = name;
      this.rarity = rarity;
      this.collection = collection;
   }
   
   public String toString(){
      String stringToReturn;
      stringToReturn = "Skin: " + name + "\n";
      stringToReturn += "Rarity: " + rarity + "\n";
      stringToReturn += "Collection: " + collection;
      return stringToReturn;
   }
}