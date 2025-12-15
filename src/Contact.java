
    public class Contact {
        private String firstName;
        private String lastName;
        private String phoneNumber;
        private String email;
        private String address;
        private String city;
        private String state;
        private String zipCode;

        public Contact(String firstName, String lastName, String phoneNumber, String email, String address, String city, String state, String zipCode) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.phoneNumber = phoneNumber;
            this.email = email;
            this.address = address;
            this.city = city;
            this.state = state;
            this.zipCode = zipCode;
        }


        @Override
        public String toString() {
            return "Contact{" +
                    "firstName='" + firstName + '\'' +
                    ", lastName='" + lastName + '\'' +
                    ", phoneNumber='" + phoneNumber + '\'' +
                    ", email='" + email + '\'' +
                    ", address='" + address + '\'' +
                    ", city='" + city + '\'' +
                    ", state='" + state + '\'' +
                    ", zipCode='" + zipCode + '\'' +
                    '}';
        }
}

