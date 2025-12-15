package lab13.Task5;

public class Task5 {
    public static void main(String[] args){
        String[] phoneNumbers = {
                "+79175655655",
                "+104289652211",
                "89175655655",
                "89991234567",
                "+442012345678"
        };

        for (String number : phoneNumbers) {
            PhoneNumber phone = new PhoneNumber(number);
            System.out.println(phone);
        }
    }
}
