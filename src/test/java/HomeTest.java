import Base.BaseTest;
import Pages.HomePage;
import Pages.LoginPage;
import Utils.ConfigReader;
import com.microsoft.playwright.Locator;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HomeTest extends BaseTest {

    private HomePage homePage;
    private final String eventName = ConfigReader.data("eventName");

    @BeforeMethod
    public void loginFirst() {
        page.navigate(ConfigReader.get("baseUrl"));
        homePage = new LoginPage(page).login(ConfigReader.get("email"), ConfigReader.getPassword("password"));
        assertThat(homePage.getExploreAllEventsLink()).isVisible();
        homePage.goToEvents();
    }

    @Test(description = "For loops: print all event cards")
    public void eventCardsVisible() {
        Locator cards = homePage.getAllEventCards();
        assertThat(cards.first()).isVisible();
        int count = cards.count();

        for (int i = 0; i < count; i++)
        {
            System.out.println("Card " + (i + 1) + ": " + cards.nth(i).innerText());
        }
    }


    @Test(description = "Array and retrieving array values")
    public void arrayOfEvents() {
        try {
            String[] eventsToCheck = {eventName, "Book Now"};
            System.out.println("Array length: " + eventsToCheck.length);
            System.out.println("First value: " + eventsToCheck[0]);

            String allText = homePage.getAllEventCards().first().innerText();
            for (int i = 0; i < eventsToCheck.length; i++) {
                System.out.println("Checking: " + eventsToCheck[i]);
            }
            String name = eventsToCheck[0];
            System.out.println("Length: " + name.length());
            System.out.println("Upper: " + name.toUpperCase());
            System.out.println("First word: " + name.substring(0, name.indexOf(" ")));

            List<String> events = homePage.getAllEventTexts();
            String[] eventArray = events.toArray(new String[0]);
            System.out.println("Array length: " + eventArray.length + " | ArrayList size: " + events.size());
            Assert.assertEquals(eventArray.length, events.size());
        }
        catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }

    @Test(description = "Filter cards and find the Diwali event")
    public void filterEventCard()
    {
        try {
            assertThat(homePage.getEventCard(eventName)).isVisible();
        }
        catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }

    @Test(description = "Read seats text and convert to int")
    public void seatsAreNumber() {
        try {
            int seats = homePage.getSeatsLeft(eventName);
            System.out.println("Seats left: " + seats);
            Assert.assertTrue(seats > 0, "Seats should be more than 0");
        } catch (Exception e) {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }


    @Test(description = "Book an event, verify it in My Bookings and seats reduced")
    public void bookingFlow()
    {
        try {
            int seatsBefore = homePage.getSeatsLeft(eventName);

            homePage.clickBookNow(eventName);
            assertThat(homePage.getFullNameField()).isVisible();
            homePage.fillBookingForm(
                    ConfigReader.data("fullName"),
                    ConfigReader.data("email"),
                    ConfigReader.data("phone"));
            homePage.confirmBooking();
            assertThat(homePage.getBookingSuccessMessage()).isVisible();

            String bookingRef = homePage.getBookingRef();
            homePage.goToMyBookings();
            assertThat(homePage.getBookingCard(bookingRef)).isVisible();

            homePage.goToEvents();
            assertThat(homePage.getEventCard(eventName)).isVisible();
            int seatsAfter = homePage.getSeatsLeft(eventName);

            System.out.println("Seats before: " + seatsBefore + " | after: " + seatsAfter);
            Assert.assertTrue(seatsBefore > seatsAfter, "Seats should reduce after booking");
        }
        catch (Exception e)
        {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }

    @Test(description = "Create an event using CSS (#id) locators")
    public void createEvent() {
        try {
            homePage.goToAdminEvents(ConfigReader.get("adminEventsUrl"));
            homePage.createEvent(
                    ConfigReader.data("newEventTitle"),
                    ConfigReader.data("newEventDescription"),
                    ConfigReader.data("newEventCategory"),
                    ConfigReader.data("newEventCity"),
                    ConfigReader.data("newEventVenue"),
                    ConfigReader.data("newEventDate"),
                    ConfigReader.data("newEventPrice"),
                    ConfigReader.data("newEventSeats"));
            assertThat(homePage.getEventCreatedMessage()).isVisible();
        }
        catch (Exception e)
        {
            System.out.println("Exception Error: " + e.getMessage());
        }
    }
}