package com.learn.eample_18.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.learn.eample_18.model.Holiday;
import java.util.List;
import java.util.stream.Collectors;
@Controller
public class HolidaysController {



@GetMapping("/holidays")
public String displayHolidays(Model model) {
    List<Holiday> holidays = List.of(
        new Holiday("01-01-2024", "New Year's Day", Holiday.Type.PUBLIC_HOLIDAY),
        new Holiday("02-14-2024", "Valentine's Day", Holiday.Type.OBSERVANCE),
        new Holiday("03-17-2024", "St. Patrick's Day", Holiday.Type.OBSERVANCE),
        new Holiday("07-04-2024", "Independence Day", Holiday.Type.PUBLIC_HOLIDAY),
        new Holiday("10-31-2024", "Halloween", Holiday.Type.OBSERVANCE),
        new Holiday("11-28-2024", "Thanksgiving", Holiday.Type.PUBLIC_HOLIDAY),
        new Holiday("12-25-2024", "Christmas Day", Holiday.Type.PUBLIC_HOLIDAY),
        new Holiday("11-01-2024", "All Saints' Day", Holiday.Type.OPTIONAL_HOLIDAY)
    );


    Holiday.Type[] holidayTypes = Holiday.Type.values();
    for (Holiday.Type type : holidayTypes) {
      
        model.addAttribute(type.toString(), (holidays.stream().filter(x -> x.getType().equals(type))
        .collect(Collectors.toList())));
    }

    return "holidays.html"; // Returns the name of the view to be rendered

}
}
