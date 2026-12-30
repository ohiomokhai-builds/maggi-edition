
public class MaggiEditionLyrics {

	public void maggiEditionLyrics (String day) {
  int stringToNumber = 0;
  for (int index = 0; indexs < day.length(); index++) {
    if (day.length() == 1) {
        stringToNumber += day.charAt(0) - '0';
    } else if (day.length() > 1) {
        stringToNumber = stringToNumber * 10 + day.charAt(index) - '0';  
    }
  }
  for (int number = stringToNumber; number >= 1; number--) {
      switch (number) {
        case 1:
          System.out.println("On the first day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 2:
          System.out.println("On the second day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 3:
          System.out.println("On the third day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 4:
          System.out.println("On the fourth day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 5:
          System.out.println("On the fifth day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 6:
          System.out.println("On the sixth day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 7:
          System.out.println("On the seventh day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 8:
          System.out.println("On the eighth day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 9:
          System.out.println("On the ninth of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 10:
          System.out.println("On the tenth day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 11:
          System.out.println("On the eleventh of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 12:
          System.out.println("On the twelfth day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        default:
          System.out.println("Invalid!!");
          System.exit(0);
        }
      System.out.println();
      }
    }

  public static void reminderOfVerse (int reminder) {
      switch (reminder) {
        case 1:
          System.out.println("Fufu with egusi");
          break;
        case 2:
          System.out.println("Two gizdodo");
          System.out.println("Fufu with egusi");
          break;
        case 3:
          System.out.println("Three party jollof");
          System.out.println("Two gizdodo");
          System.out.println("And FuFu with egusi");
          break;
        case 4:
          System.out.println("Four peppered turkey");
          System.out.println("Three party jollof");
          System.out.println("Two gizdodo");
          System.out.println("And Fufu with egusi"); 
          break;
        case 5:
          System.out.println("Five meat pies");
          System.out.println("Four peppered turkey");
          System.out.println("Three party jollof");
          System.out.println("Two gizdodo");
          System.out.println("And Fufu with egusi");
          break;
        case 6:
          System.out.println("Six plates of fried rice"); 
          System.out.println("Five meat pies");
          System.out.println("Four peppered turkey");
          System.out.println("Three party jollof");
          System.out.println("Two gizdodo");
          System.out.println("And Fufu with egusi");
          break;
        case 7:
          System.out.println("Seven portions of moi moi");
          System.out.println("Six plates of fried rice"); 
          System.out.println("Five meat pies");
          System.out.println("Four peppered turkey");
          System.out.println("Three party jollof");
          System.out.println("Two gizdodo");
          System.out.println("And Fufu with egusi");
          break;
        case 8:
          System.out.println("Eight pieces of suya");
          System.out.println("Seven portions of moi moi");
          System.out.println("Six plates of fried rice"); 
          System.out.println("Five meat pies");
          System.out.println("Four peppered turkey");
          System.out.println("Three party jollof");
          System.out.println("Two gizdodo");
          System.out.println("And Fufu with egusi");
          break;
        case 9:
          System.out.println("Nine pieces of akara");
          System.out.println("Eight pieces of suya");
          System.out.println("Seven portions of moi moi");
          System.out.println("Six plates of fried rice"); 
          System.out.println("Five meat pies");
          System.out.println("Four peppered turkey");
          System.out.println("Three party jollof");
          System.out.println("Two gizdodo");
          System.out.println("And Fufu with egusi");
          break;
        case 10:
          System.out.println("Ten puff-puffs");
          System.out.println("Nine pieces of akara");
          System.out.println("Eight pieces of suya");
          System.out.println("Seven portions of moi moi");
          System.out.println("Six plates of fried rice"); 
          System.out.println("Five meat pies");
          System.out.println("Four peppered turkey");
          System.out.println("Three party jollof");
          System.out.println("Two gizdodo");
          System.out.println("And Fufu with egusi");
          break;
        case 11:
          System.out.println("Eleven portions of Ofada rice");
          System.out.println("Ten puff-puffs");
          System.out.println("Nine pieces of akara");
          System.out.println("Eight pieces of suya");
          System.out.println("Seven portions of moi moi");
          System.out.println("Six plates of fried rice"); 
          System.out.println("Five meat pies");
          System.out.println("Four peppered turkey");
          System.out.println("Three party jollof");
          System.out.println("Two gizdodo");
          System.out.println("And Fufu with egusi");
          break;
        case 12:
          System.out.println("Twelve pieces of grilled chicken");
          System.out.println("Eleven portions of Ofada rice");
          System.out.println("Ten puff-puffs");
          System.out.println("Nine pieces of akara");
          System.out.println("Eight pieces of suya");
          System.out.println("Seven portions of moi moi");
          System.out.println("Six plates of fried rice"); 
          System.out.println("Five meat pies");
          System.out.println("Four peppered turkey");
          System.out.println("Three party jollof");
          System.out.println("Two gizdodo");
          System.out.println("And Fufu with egusi");
          break;
        default:
          System.out.println("Invalid!!");
      }
	  }
  }
