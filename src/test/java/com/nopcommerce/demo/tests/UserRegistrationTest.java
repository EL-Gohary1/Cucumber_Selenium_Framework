package com.nopcommerce.demo.tests;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.nopcommerce.demo.base.BaseTest;
import com.nopcommerce.demo.constants.UserData;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Properties;

public class UserRegistrationTest extends BaseTest {

    @Test
    public void excelReader() {
        try {
            FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "\\src\\test\\java\\resources\\testData\\data.xlsx");
            XSSFWorkbook wb = new XSSFWorkbook(fis);
            XSSFSheet sheet = wb.getSheetAt(0);
            int TotalNumberOfRows = sheet.getLastRowNum();
            int TotalNumberOfCols = sheet.getRow(0).getLastCellNum();
            String[][] arrayExcelData = new String[TotalNumberOfRows][TotalNumberOfCols];
            for (int i = 0; i < TotalNumberOfRows; i++) {
                for (int j = 0; j < TotalNumberOfCols; j++) {
                    XSSFRow row = sheet.getRow(i);
                    arrayExcelData[i][j] = row.getCell(j).toString();
                    System.out.println(arrayExcelData[i][j]);
                }
            }
            wb.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void propReader() {
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(System.getProperty("user.dir") + "\\src\\test\\java\\resources\\testData\\data2.properties");
            Properties prope = new Properties();
            prope.load(fis);
            String name = prope.getProperty("name");
            System.out.println(name);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void csvReader() {
        try {
            FileReader fr = new FileReader(System.getProperty("user.dir") + "\\src\\test\\java\\resources\\testData\\data3.csv");
            CSVReader csvReader = new CSVReader(fr);
            String[] csvcell;
            while ((csvcell = csvReader.readNext()) != null) {
                String name = csvcell[0];
                String age = csvcell[1];
                String mail = csvcell[2];
                String address = csvcell[3];
                System.out.println(name + " " + age + " " + mail + " " + address);
            }
        } catch (IOException | CsvValidationException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void jsonReader() throws FileNotFoundException {
        FileReader fr = new FileReader(System.getProperty("user.dir") + "\\src\\test\\java\\resources\\testData\\data4.json");
        JsonArray usersArray = JsonParser.parseReader(fr).getAsJsonArray();
        for (JsonElement element : usersArray) {
            JsonObject userObj = element.getAsJsonObject();
            String name = userObj.get("name").getAsString();
            String email = userObj.get("email").getAsString();
            String address = userObj.get("address").getAsString();
            String age = userObj.get("age").getAsString();
            System.out.println(name + " " + email + " " + address + " " + age);
        }
    }

    @Test
    public void readJsonWithJackson() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        FileReader fr = new FileReader(System.getProperty("user.dir") + "\\src\\test\\java\\resources\\testData\\data4.json");
        JsonNode rootNode = mapper.readTree(fr);
        if (rootNode.isArray()) {
            for (JsonNode node : rootNode) {
                String name = node.get("name").asText();
                String email = node.get("email").asText();
                String address = node.get("address").asText();
                String age = node.get("age").asText();
                System.out.println(name + " " + email + " " + address + " " + age);
            }
        }
    }

    @Test
    public void readJsonWithGsonOnPojo() throws IOException {
        Gson gson = new Gson();
        FileReader fr = new FileReader(System.getProperty("user.dir") + "\\src\\test\\java\\resources\\testData\\data4.json");
        List<UserData> users = gson.fromJson(fr, new TypeToken<List<UserData>>(){}.getType());

        System.out.println(users.get(0).getName() + " " + users.get(0).getAge());
        System.out.println(users.get(1).getName() + " " + users.get(1).getAge());
    }

    @Test
    public void readJsonWithJacksonOnPojo() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        FileReader fr = new FileReader(System.getProperty("user.dir") + "\\src\\test\\java\\resources\\testData\\data4.json");
        List<UserData> users = mapper.readValue(fr,new TypeReference<List<UserData>>(){});

        System.out.println(users.get(0).getName()+" "+users.get(0).getAge());
        System.out.println(users.get(1).getName()+" "+users.get(1).getAge());
    }

}


