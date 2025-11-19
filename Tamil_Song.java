class Tamil_Song {
    public static void main(String[] args) throws Exception {

        String red = "\u001B[31m";
        String yellow = "\u001B[33m";
        String reset = "\u001B[0m";

        String[] Song = {

            red + "Male:",
            red + "Nee paartha vizhigal nee paartha nodigal",
            red + "Kaettalum varumaa kaetkaadha varamaa",
            "",

            yellow + "Female:",
            yellow + "Idhu poadhuma idhil avasaram-aa",
            yellow + "Innum vaenduma adhil nirainthiduma",
            yellow + "Naam paarthaal nam vasam varumaa",
            yellow + "Uyir thaangumaa en vizhigalil mudhal vali",
            "",

            red + "Male:",
            red + "Nijamadi penne tholaivinil unnai",
            red + "Nilavinil kanden nadamaada",
            red + "Valiyadi penne varaimurai illai",
            red + "Vathaikkirai ennai methuvaaga",
            "",
            red + "Nee paartha vizhigal nee paartha nodigal",
            red + "Kaettalum varumaa kaetkaadha varamaa",
            "",

            red + "Male:",
            red + "Nizhal tharum ival paarvai",
            red + "Vazhi engum ini thevai",
            red + "Uyire uyire uyir neethaan endraal",
            red + "Udane varuvaai udal saagum munnaal",
            "",

            yellow + "Female:",
            yellow + "Analinri kulir veesum",
            yellow + "Idhu endhan sirai vaasam",
            "",

            red + "Male:",
            red + "Idhil nee mattum vaendum penne",
            "",
            red + "Nijamadi penne tholaivinil unnai",
            red + "Nilavinil kanden nadamaada",
            red + "Valiyadi penne varaimurai illai",
            red + "Vathaikkirai ennai methuvaaga",
            "",

            yellow + "Female:",
            yellow + "Nee paartha vizhigal nee paartha nodigal",
            yellow + "Kaettalum varumaa kaetkaadha varamaa",
            "",

            red + "Male:",
            red + "Idhu poadhuma idhil avasaram-aa",
            red + "Innum vaenduma adhil nirainthiduma",
            red + "Naam paarthaal nam vasam varumaa",
            red + "Uyir thaangumaa oohoo…" + reset
        };

        for(String line : Song){
            for(char g : line.toCharArray()){
                System.out.print(g);
                System.out.flush();
                Thread.sleep(250);
            }
            System.out.println();
        }
    }
}