package exceptions;

/**
 * Data tapılmadıqda (məsələn, tələbə, dərs)
 */
public class DataNotFoundException extends UniversityException {

    public DataNotFoundException(String entityName) {
        super(entityName + " not found!");
    }
}
