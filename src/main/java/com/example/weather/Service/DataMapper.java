package com.example.weather.Service;

import com.example.weather.Model.WetherModel;
import com.example.weather.Repository.WeatherRepository;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class DataMapper {

    @Autowired
    private WeatherRepository weatherRepository;

    public void saveData() {
        System.out.println("i am entered the function..");
        String fileLocation = " "; //hear is the absolute file path must go ..
        try(FileInputStream file = new FileInputStream(new File(fileLocation))) {
            Workbook workbook = new XSSFWorkbook(file);
            Sheet sheet = workbook.getSheetAt(0);
            int rowCount = sheet.getLastRowNum() + 1;
            for(int i = 1 ; i < rowCount ; i++) {
                WetherModel weather = new WetherModel();
                Row row = sheet.getRow(i);
                System.out.println("i am working hear //");

                if ( row.getCell(0) == null || row.getCell(1) == null || row.getCell(8) == null || row.getCell(6) == null || row.getCell(11) == null) {
                    continue;
                }

                String datatime = row.getCell(0).getStringCellValue();
                String condition = row.getCell(1).getStringCellValue();
                Double pressure = getNumberData(row,8);
                Double humidity = getNumberData(row,6);
                Double temperature = getNumberData(row,11);

                //fomating the date.
                LocalDate date = LocalDate.parse(datatime.substring(0,8), DateTimeFormatter.BASIC_ISO_DATE);

                weather.setDatetimeutc(date);
                weather.setWeathercondition(condition);
                weather.setPressure(pressure);
                weather.setHumidity(humidity);
                weather.setTemperature(temperature);

                weatherRepository.save(weather);

                System.out.print(datatime + " " + condition +" "+humidity+" "+pressure+" "+temperature);
            }
        } catch(FileNotFoundException e) {
            System.out.println("Error : File Not Found");
        } catch(IOException e) {
            System.out.print("Error reading Excel file");
        }
    }


    public Double getNumberData(Row row , int index) {
        if (row.getCell(index) == null) return null;

        switch (row.getCell(index).getCellType()) {
            case NUMERIC:
                return row.getCell(index).getNumericCellValue();
            case STRING:
                try {
                    return Double.parseDouble(row.getCell(index).getStringCellValue());
                } catch (NumberFormatException e) {
                    System.out.print("Number formate problem");
                    return null;
                }
            default:
                return null;
            }
    }

}


