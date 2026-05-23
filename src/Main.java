//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
  Database db = new Database();

  Customer c1 = new Customer("Kate", "kate2000@gmeil.com",
          LocalDate.of(2000,01,20),"1234556");
  Customer c2 = new Customer("Tom", "tom1990@gmeil.com",
          LocalDate.of(1990,11,30),"7000044");
  db.createCustomer(c1);
  db.createCustomer(c2);

    System.out.println("~~~~~~~~All Customers:~~~~~~~~");
    Customer[] all = db.getAllCustomer();
    for (Customer c: all) {
        System.out.println(c);
    }
    System.out.println("\nFind by ID: 2");
    Customer found = db.findById(2);
    System.out.println(found);

    System.out.println("\n~~~~~~~~UPDATE:~~~~~~~~~");
    Customer update = new Customer("Jennifer", "jennifer@gmail.com",LocalDate.of(1998,03,22),
            "50000033");
    db.upDate(1);
    System.out.println("\nAfter update: ");
    Customer[] al = db.getAllCustomer();
    for (Customer c: al) {
        System.out.println(c);
    }






}
