
string = input("Enter any number between 1 to 12: ")


def maggi_edition_lyrics(string):
    string_to_number = 0

    for index in range(len(string)):
        if len(string) == 1:
            string_to_number += int(string[0])

        elif len(string) > 1:
            string_to_number = string_to_number * 10 + int(string[index])

    def reminder_of_verse(reminder):
        match reminder:
            case 1:
                print("Fufu with egusi")

            case 2:
                print("Two gizdodo")s
                print("Fufu with egusi")

            case 3:
                print("Three party jollof")
                print("Two gizdodo")
                print("And Fufu with egusi")

            case 4:
                print("Four peppered turkey")
                print("Three party jollof")
                print("Two gizdodo")
                print("And Fufu with egusi")

            case 5:
                print("Five meat pies")
                print("Four peppered turkey")
                print("Three party jollof")
                print("Two gizdodo")
                print("And Fufu with egusi")

            case 6:
                print("Six plates of fried rice")
                print("Five meat pies")
                print("Four peppered turkey")
                print("Three party jollof")
                print("Two gizdodo")
                print("And Fufu with egusi")

            case 7:
                print("Seven portions of moi moi")
                print("Six plates of fried rice")
                print("Five meat pies")
                print("Four peppered turkey")
                print("Three party jollof")
                print("Two gizdodo")
                print("And Fufu with egusi")

            case 8:
                print("Eight pieces of suya")
                print("Seven portions of moi moi")
                print("Six plates of fried rice")
                print("Five meat pies")
                print("Four peppered turkey")
                print("Three party jollof")
                print("Two gizdodo")
                print("And Fufu with egusi")

            case 9:
                print("Nine pieces of akara")
                print("Eight pieces of suya")
                print("Seven portions of moi moi")
                print("Six plates of fried rice")
                print("Five meat pies")
                print("Four peppered turkey")
                print("Three party jollof")
                print("Two gizdodo")
                print("And Fufu with egusi")

            case 10:
                print("Ten puff-puffs")
                print("Nine pieces of akara")
                print("Eight pieces of suya")
                print("Seven portions of moi moi")
                print("Six plates of fried rice")
                print("Five meat pies")
                print("Four peppered turkey")
                print("Three party jollof")
                print("Two gizdodo")
                print("And Fufu with egusi")

            case 11:
                print("Eleven portions of Ofada rice")
                print("Ten puff-puffs")
                print("Nine pieces of akara")
                print("Eight pieces of suya")
                print("Seven portions of moi moi")
                print("Six plates of fried rice")
                print("Five meat pies")
                print("Four peppered turkey")
                print("Three party jollof")
                print("Two gizdodo")
                print("And Fufu with egusi")

            case 12:
                print("Twelve pieces of grilled chicken")
                print("Eleven portions of Ofada rice")
                print("Ten puff-puffs")
                print("Nine pieces of akara")
                print("Eight pieces of suya")
                print("Seven portions of moi moi")
                print("Six plates of fried rice")
                print("Five meat pies")
                print("Four peppered turkey")
                print("Three party jollof")
                print("Two gizdodo")
                print("And Fufu with egusi")

            case _:
                print("Invalid!!")

    for number in range(string_to_number, 0, -1):

        match number:
            case 1:
                print("On the first day of Christmas, my MAGGI gave to me")
                reminder_of_verse(number)

            case 2:
                print("On the second day of Christmas, my MAGGI gave to me")
                reminder_of_verse(number)

            case 3:
                print("On the third day of Christmas, my MAGGI gave to me")
                reminder_of_verse(number)

            case 4:
                print("On the fourth day of Christmas, my MAGGI gave to me")
                reminder_of_verse(number)

            case 5:
                print("On the fifth day of Christmas, my MAGGI gave to me")
                reminder_of_verse(number)

            case 6:
                print("On the sixth day of Christmas, my MAGGI gave to me")
                reminder_of_verse(number)

            case 7:
                print("On the seventh day of Christmas, my MAGGI gave to me")
                reminder_of_verse(number)

            case 8:
                print("On the eighth day of Christmas, my MAGGI gave to me")
                reminder_of_verse(number)

            case 9:
                print("On the ninth day of Christmas, my MAGGI gave to me")
                reminder_of_verse(number)

            case 10:
                print("On the tenth day of Christmas, my MAGGI gave to me")
                reminder_of_verse(number)

            case 11:
                print("On the eleventh day of Christmas, my MAGGI gave to me")
                reminder_of_verse(number)

            case 12:
                print("On the twelfth day of Christmas, my MAGGI gave to me")
                reminder_of_verse(number)

            case _:
                print("Invalid!!")

        if number > 12 or number < 1:
            break

        print()


maggi_edition_lyrics(string)
