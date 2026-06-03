/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package helper;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateFormatter {

    private static
    DateTimeFormatter format =

            DateTimeFormatter
            .ofPattern(
                    "dd-MM-yyyy"
            );



    public static String
    formatDate(
            LocalDate date){

        return date
                .format(
                        format
                );

    }



    public static LocalDate
    parseDate(
            String date){

        return LocalDate.parse(
                date,
                format
        );

    }

}
