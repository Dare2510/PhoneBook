public class Contact {

    String name;
    String surname;
    String email;

    public String getName() { return name;}
    public String getSurname() {return surname;}
    public String getEmail() {return email;}

    @Override public String toString(){
        return ("Name: " + this.getName() + "\nSurname: " + this.getSurname() + "\nEmail :" + this.getEmail()+
                "\n------------------\n"); }

    public boolean splitContact(String input){
        boolean success;
        String[] dataSplit = input.split(" ");

        if(dataSplit.length!=3){
            System.out.println("Looks like you forgot some data - please try again");
            success = false;
        } else{
            this.name = dataSplit[0].toUpperCase().trim();
            this.surname = dataSplit[1].toUpperCase().trim();
            this.email = dataSplit[2].toUpperCase().trim();
            success = true;
        }
        return success;
    }
}