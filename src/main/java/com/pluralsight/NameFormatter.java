package com.pluralsight;

public class NameFormatter {

    private  String Prefix;
    private  String FirstName;
    private  String MiddleName;
    private  String LastName;
    private  String Suffix;

    public static String format(String FirstName, String LastName){

        return LastName + " " + FirstName;

    }

    public static String format(String prefix,
                                String FirstName,
                                String MiddleName,
                                String LastName,
                                String suffix){
        return LastName + ", " + prefix + " " + FirstName + " " + MiddleName + ", " + suffix;
    }

    public static String format(String fullName){

        String[] split = fullName.split(" ");

        //length of spli

        //Dr. Mel B Johnson, PhD
        //what we want
        //LastName, Prefix FirstName MiddleName, Suffix

        StringBuilder sb = new StringBuilder();

        if(split.length == 5){
            String LN = split[3];
            String PF = split[0];
            String FN = split[1];
            String MN = split[2];
            String SF = split[4];
            sb.append(PF).append(" ").append(FN).append(" ").append(MN).append(" ").append(LN).append(" ").append(SF);
        }
        else if(split.length == 4){
            String LN = split[2];
            String FN = split[0];
            String MN = split[1];
            String SF = split[3];
            sb.append(FN).append(" ").append(MN).append(" ").append(LN).append(" ").append(SF);

        }
        else if(split.length == 2){
            String FN = split[0];
            //without the comma
            String LN = split[1];
            sb.append(FN).append(" ").append(LN);



        }

        return String.valueOf(sb);
    }

}
