public record UserForm(String email, String password, int age) {
    public  UserForm{
        if(email.isEmpty() || email.isBlank()){
            throw new IllegalArgumentException("Email nie moze byc pusty");
        }
        if(password.isEmpty() || password.isBlank()){
            throw new IllegalArgumentException("Haslo nie moze byc puste");
        }
    }

}
