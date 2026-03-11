public class BlackjackDraw
{
   public static void playerDrawUse()
    {
      int playerCard1, playerCard2, playerCardTotal;
      playerCard1 = draw();
      playerCard2 = draw();
      playerCardTotal = playerCard1 + playerCard2;
      System.out.println("Your starting number total is " + playerCardTotal);
    }
   public static void dealerDrawUse()
    {
      int dealerCard1, dealerCard2, dealerCardTotal;
      dealerCard1 = draw();
      dealerCard2 = draw();
      dealerCardTotal = dealerCard1 + dealerCard2;
    }
}