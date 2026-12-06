package ua.edu.ucu.apps.orders.mail;

/** A birthday letter: "Hi Taras! ..." for teenagers, "Dear Ms. Olena, ..." for adults. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client) + "\n\n"
                + "Happy birthday from all of us at the Flower Store! "
                + "Come by this week and get 10% off any bouquet.\n\n"
                + "The Flower Store team";
        return new Mail(client.getEmail(), "Happy birthday, " + client.getName() + "!", body);
    }
}
