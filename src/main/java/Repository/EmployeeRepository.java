package Repository;

import Model.Employee;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class EmployeeRepository {

    private final ObjectMapper mapper = new ObjectMapper();
    private final File file = new File("src/main/java/Data/Employee.json");

    public ArrayList<Employee> loadEmployees() {

        try {

            if (!file.exists()) {

                file.getParentFile().mkdirs();
                file.createNewFile();

                mapper.writerWithDefaultPrettyPrinter()
                        .writeValue(file, new ArrayList<Employee>());

                return new ArrayList<>();
            }

            if (file.length() == 0) {

                return new ArrayList<>();
            }

            return mapper.readValue(
                    file,
                    new TypeReference<ArrayList<Employee>>() {
                    });

        } catch (IOException ioexception) {

            ioexception.printStackTrace();

            return new ArrayList<>();
        }

    }

    public void saveEmployees(ArrayList<Employee> employees) {

        try {

            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(file, employees);

        } catch (IOException ioexception) {

            ioexception.printStackTrace();
        }

    }

}