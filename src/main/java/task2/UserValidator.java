package task2;

public class UserValidator {
    private boolean validationEnabled = true;

    public void setValidationEnabled(boolean status) {
        validationEnabled = status;
    }

    public boolean getValidationEnabled() {
        return validationEnabled;
    }

    private void checkValidationEnabled() {
        if (!validationEnabled) {
            throw new InvalidUserException("Валидация выключена. Проверка невозможна");
        }
    }

    //Имя должно быть не пустым и начинаться с заглавной буквы.
    public boolean validateUserName(User user) {
        checkValidationEnabled();

        //Anna -> anna; anna -> anna
        if(user.getName() == null || user.getName().isEmpty()){
            throw new InvalidUserException("Имя не может быть null или пустым");
        }

        if (user.getName().toLowerCase().charAt(0) == user.getName().charAt(0)) {
            throw new InvalidUserException("Имя должно начинаться с заглавной буквы");
        }

        return true;
    }

    //Возраст должен быть в пределах от 18 до 100 лет
    public boolean validateUserAge(User user) {
        checkValidationEnabled();

        if(user.getAge() < 18 || user.getAge() > 100) {
            throw new InvalidUserException("Возраст меньше 18 или больше 100 лет");
        }

        return true;
    }

    public boolean validateUserEmail(User user) {
        checkValidationEnabled();
        //Email должен соответствовать стандартному формату электронной почты
        //ann@ann.ru
        if(user.getEmail() == null || user.getEmail().isEmpty()){
            throw new InvalidUserException("Имя не может быть null или пустым");
        }

        if(!user.getEmail().matches("^[A-Za-z0-9+-.-]+@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*\\.[A-Za-z]{2,}$")) {
            throw new InvalidUserException("Неверный формат адреса электронной почты");
        }

        return true;
    }

    public boolean userValidate(User user) {
        checkValidationEnabled();
        return validateUserName(user) && validateUserAge(user) && validateUserEmail(user);
    }

}
