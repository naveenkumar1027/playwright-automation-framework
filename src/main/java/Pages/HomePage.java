package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import java.util.ArrayList;
import java.util.List;

public class HomePage {

    private final Page page;

    private final Locator exploreAllEventsLink;
    private final Locator eventsNav;
    private final Locator eventCards;

    public HomePage(Page page) {
        this.page = page;
        this.exploreAllEventsLink = page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Explore All Events"));
        this.eventsNav = page.locator("#nav-events");
        this.eventCards = page.getByTestId("event-card");
    }

    public Locator getExploreAllEventsLink() {
        return exploreAllEventsLink;
    }

    public void goToEvents() {
        eventsNav.click();
    }

    public Locator getAllEventCards() {
        return eventCards;
    }

    public List<String> getAllEventTexts() {
        List<String> eventList = new ArrayList<>();
        eventCards.first().waitFor();
        int count = eventCards.count();

        for (int i = 0; i < count; i++) {
            String cardText = eventCards.nth(i).innerText().trim();
            eventList.add(cardText);

            if (cardText.contains("Book Now"))
            {
                System.out.println("Card " + (i + 1) + " is have booking Button");
            }
        }
        return eventList;
    }

    public Locator getEventCard(String eventName) {
        return eventCards.filter(new Locator.FilterOptions().setHasText(eventName));
    }

    public int getSeatsLeft(String eventName) {
        String seatText = getEventCard(eventName).getByText("seats").innerText();
        return Integer.parseInt(seatText.trim().split(" ")[0]);
    }

    public void clickBookNow(String eventName) {
        getEventCard(eventName).getByText("Book Now").click();
    }

    public void fillBookingForm(String fullName, String email, String phone) {
        textbox("Full Name*").fill(fullName);
        textbox("Email*").fill(email);
        textbox("Phone Number*").fill(phone);
    }

    public void confirmBooking() {
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Confirm Booking")).click();
    }

    public Locator getBookingSuccessMessage() {
        return page.getByText("Your tickets are reserved.");
    }

    public String getBookingRef() {
        return page.locator(".booking-ref").innerText().trim();
    }

    public Locator getFullNameField() {
        return textbox("Full Name*");
    }

    public void goToMyBookings() {
        page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("View My Bookings")).click();
    }

    public Locator getBookingCard(String bookingRef) {
        return page.locator("#booking-card")
                .filter(new Locator.FilterOptions().setHasText(bookingRef));
    }

    public void goToAdminEvents(String adminEventsUrl) {
        page.navigate(adminEventsUrl);
    }

    public void createEvent(String title, String description, String category, String city,
                            String venue, String dateTime, String price, String seats) {
        page.locator("#event-title-input").fill(title);
        page.getByPlaceholder("Describe the event…").fill(description);
        page.locator("#category").selectOption(category);
        page.getByLabel("City").fill(city);
        page.getByLabel("Venue").fill(venue);
        page.getByLabel("Event Date & Time").fill(dateTime);
        page.waitForTimeout(3000);
        page.getByLabel("Price ($)").fill(price);
        page.getByLabel("Total Seats").fill(seats);
        page.locator("#add-event-btn").click();
    }

    public Locator getEventCreatedMessage() {
        return page.getByText("Event created!");
    }

    private Locator textbox(String name) {
        return page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName(name));
    }
}
