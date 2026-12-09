public class BrawlStarsCharacter{
   // instance variables
   private String name;
   private String rarity;
   private int health;
   private double speed;
   private boolean isMeta;
   private String brawlerClass;
   private int level;
   private boolean hasHypercharge;
   private int ammo;
   private BrawlStarsSkin skin;
   
   private static int brawlerNum = 0;
   
   // constructors
   public BrawlStarsCharacter(){
      name = "Shelly";
      rarity = "common";
      health = 7500;
      speed = 1.0;
      isMeta = false;
      brawlerClass = "Damage Dealer";
      level = 1;
      hasHypercharge = false;
      ammo = 3;
      skin = new BrawlStarsSkin();
      brawlerNum++;
   }
   
   // simple
   public BrawlStarsCharacter(
                              String name,
                              int level,
                              BrawlStarsSkin skin){
      this.name = name;
      this.level = level;    
      this.skin = skin;         
      brawlerNum++;                
   }
   
   public BrawlStarsCharacter(
                              String name,
                              String rarity,
                              int health,
                              double speed,
                              boolean isMeta,
                              String brawlerClass,
                              int level,
                              boolean hasHypercharge,
                              int ammo,
                              BrawlStarsSkin skin){
      this.name = name;
      this.rarity = rarity;
      this.health = health;
      this.speed = speed;
      this.isMeta = isMeta;
      this.brawlerClass = brawlerClass;
      this.level = level;
      this.hasHypercharge = hasHypercharge;
      this.ammo = ammo;
      this.skin = skin;
      brawlerNum++;
   }
   
   // methods

   public void levelUp(){
      // levels up brawler, increasing health
      level++;
      health += 200;
      System.out.println(printLevelUp());
      
   }
   
   public String printLevelUp(){
      return "LEVELED UP!\nYour brawler is now level " + level;
   }
   
   
   public void takeDamage(int damage){
      // decrease health by damage
      health -= damage;
      System.out.println("You took " + damage + " damage. You now have " + health + " health.");
   }
   
   public int useAttack(){
      // subtracts ammo by 1 if has ammo
      if (ammo > 0){
         ammo--;
      }
      return ammo;
   }
   
   public void displayStats(){
      // prints the character's stats (instance variables)
      System.out.println("Brawler: " + name);
      System.out.println(skin);
      System.out.println("Rarity: " + rarity);
      System.out.println("Health: " + health);
      System.out.println("Speed: " + speed);
      System.out.println("Brawler is Meta: " + isMeta);
      System.out.println("Class: " + brawlerClass);
      System.out.println("Level: " + level);
      System.out.println("Has Hypercharge: " + hasHypercharge);
   }
   
   public void gameUpdate(){
      // randomly picks to make brawler meta or not
      if ((int) (Math.random() * 2) == 1){
         isMeta = true;
      } else {
         isMeta = false;
      }
   
   }
   
   public void buyHypercharge(){
      // if brawler level is 11 or greater then makes hasHypercharge = true
      if (level >= 11){
         hasHypercharge = true;
      } else{
         System.out.println(name + " is not level 11! You cannot buy a Hypercharge.");
      }
   }
   
   public static int getBrawlerNum(){
      return brawlerNum;
   }
   
   public static void brawlerConstructorGuidelines(){
      System.out.println("BrawlStarsCharacter constructors: ");
      System.out.println("Option 1: default no argument");
      System.out.println("Option 2: String name, int level, BrawlStarsSkin skin");
      System.out.println("Option 3: String name, String rarity, int health, double speed, boolean isMeta, String brawlerClass, int level, boolean hasHypercharge, int ammo, BrawlStarsSkin skin");
      System.out.println("BrawlStarsSkin: String name, String rarity, String collection");
   }
   // getter
   public boolean getIsMeta(){
      return isMeta;
   }
   
   // setter
   public void setIsMeta(boolean isMeta){
      this.isMeta = isMeta;
   }
   
   // to string
   
   public String toString() {
      String stringToReturn;
      stringToReturn = "Name: " + name;
      stringToReturn += "\nClass: " + brawlerClass;
      return stringToReturn;
   }
}