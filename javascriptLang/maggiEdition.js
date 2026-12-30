
const prompt = require('prompt-sync')();
let string = prompt("Enter any number between 1 to 12: ");

const maggiEditionLyrics = (string) => {
let stringToNumber = 0;
 for (let index = 0; index < string.length; index++) {
    if (string.length == 1) {
        stringToNumber += string.charAt(0) - '0';
    } else if (string.length > 1) {
        stringToNumber = stringToNumber * 10 + string.charAt(index) - '0';  
    }
  }
  
  const reminderOfVerse = (reminder) => {
      switch (reminder) {
        case 1:
          console.log("Fufu with egusi");
          break;
        case 2:
          console.log("Two gizdodo");
          console.log("Fufu with egusi");
          break;
        case 3:
          console.log("Three party jollof");
          console.log("Two gizdodo");
          console.log("And FuFu with egusi");
          break;
        case 4:
          console.log("Four peppered turkey");
          console.log("Three party jollof");
          console.log("Two gizdodo");
          console.log("And Fufu with egusi"); 
          break;
        case 5:
          console.log("Five meat pies");
          console.log("Four peppered turkey");
          console.log("Three party jollof");
          console.log("Two gizdodo");
          console.log("And Fufu with egusi");
          break;
        case 6:
          console.log("Six plates of fried rice"); 
          console.log("Five meat pies");
          console.log("Four peppered turkey");
          console.log("Three party jollof");
          console.log("Two gizdodo");
          console.log("And Fufu with egusi");
          break;
        case 7:
          console.log("Seven portions of moi moi");
          console.log("Six plates of fried rice"); 
          console.log("Five meat pies");
          console.log("Four peppered turkey");
          console.log("Three party jollof");
          console.log("Two gizdodo");
          console.log("And Fufu with egusi");
          break;
        case 8:
          console.log("Eight pieces of suya");
          console.log("Seven portions of moi moi");
          console.log("Six plates of fried rice"); 
          console.log("Five meat pies");
          console.log("Four peppered turkey");
          console.log("Three party jollof");
          console.log("Two gizdodo");
          console.log("And Fufu with egusi");
          break;
        case 9:
          console.log("Nine pieces of akara");
          console.log("Eight pieces of suya");
          console.log("Seven portions of moi moi");
          console.log("Six plates of fried rice"); 
          console.log("Five meat pies");
          console.log("Four peppered turkey");
          console.log("Three party jollof");
          console.log("Two gizdodo");
          console.log("And Fufu with egusi");
          break;
        case 10:
          console.log("Ten puff-puffs");
          console.log("Nine pieces of akara");
          console.log("Eight pieces of suya");
          console.log("Seven portions of moi moi");
          console.log("Six plates of fried rice"); 
          console.log("Five meat pies");
          console.log("Four peppered turkey");
          console.log("Three party jollof");
          console.log("Two gizdodo");
          console.log("And Fufu with egusi");
          break;
        case 11:
          console.log("Eleven portions of Ofada rice");
          console.log("Ten puff-puffs");
          console.log("Nine pieces of akara");
          console.log("Eight pieces of suya");
          console.log("Seven portions of moi moi");
          console.log("Six plates of fried rice"); 
          console.log("Five meat pies");
          console.log("Four peppered turkey");
          console.log("Three party jollof");
          console.log("Two gizdodo");
          console.log("And Fufu with egusi");
          break;
        case 12:
          console.log("Twelve pieces of grilled chicken");
          console.log("Eleven portions of Ofada rice");
          console.log("Ten puff-puffs");
          console.log("Nine pieces of akara");
          console.log("Eight pieces of suya");
          console.log("Seven portions of moi moi");
          console.log("Six plates of fried rice"); 
          console.log("Five meat pies");
          console.log("Four peppered turkey");
          console.log("Three party jollof");
          console.log("Two gizdodo");
          console.log("And Fufu with egusi");
          break;
        default:
          console.log("Invalid!!");
        }
    }

  for (let number = stringToNumber; number >= 1; number--) { 
      switch (number) {
        case 1:
          console.log("On the first day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 2:
          console.log("On the second day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 3:
          console.log("On the third day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 4:
          console.log("On the fourth day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 5:
          console.log("On the fifth day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 6:
          console.log("On the sixth day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 7:
          console.log("On the seventh day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 8:
          console.log("On the eighth day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 9:
          console.log("On the ninth of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 10:
          console.log("On the tenth day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 11:
          console.log("On the eleventh of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        case 12:
          console.log("On the twelfth day of Christmas, my MAGGI gave to me");
          reminderOfVerse(number);
          break;
        default:
          console.log("Invalid!!");
          break;
        }
      if (number > 12 || number < 1) {s
        break;
      }
      console.log();
        }
    }

maggiEditionLyrics(string);

