public class Database {

    private Customer[] customers = new Customer[100];
    private int count = 0;
    private long countID = 1;
    public Customer[] getCustomers() {
        return customers;
    }

    public void setCustomers(Customer[] customers) {
        this.customers = customers;
    }

    public void createCustomer (Customer customer){
        customer.setId(countID++);
        customers[count]=customer;
        count++;
        System.out.println("Created customers: "+customer);
    }

    public Customer[] getAllCustomer () {
        Customer[] allList =new Customer[count];
        for (int i=0; i<count; i++) {
            allList[i] = customers[i];
        }
        return allList;
    }
    public  Customer findById (long id) {
        for (int i =0; i<count;i++) {
            if (customers[i].getId() == id) {
                return customers[i];
            }
        } return null;
    }

    public Customer upDate (long id) {
        Customer now = findById(id);
        if (now != null) {
            now.setFirstName(now.getFirstName());
            now.setEmail(now.getEmail());
            now.setDateOfBirth(now.getDateOfBirth());
            now.setPhoneNumber(now.getPhoneNumber());
            System.out.println("UPDATED: "+now);
        } return now;
    }





}


