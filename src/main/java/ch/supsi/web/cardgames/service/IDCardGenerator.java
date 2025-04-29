package ch.supsi.web.cardgames.service;


public class IDCardGenerator {

    private static int idCardGenerator;

    public static int generateId() {
        setIdGenerator(idCardGenerator);
        incrementIdGenerator();
        return getIdCardGenerator();
    }

    private static int getIdCardGenerator() {
        return idCardGenerator;
    }

    private static void setIdGenerator(int idGenerator) {
        IDCardGenerator.idCardGenerator = idGenerator;
    }

    private static void incrementIdGenerator() {
        idCardGenerator++;
    }
}
