package bean;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import businessLogic.BLFacade;
import domain.Ride;

@Named("queryRidesBean")
@SessionScoped
public class QueryRidesBean implements Serializable {

    private static final long serialVersionUID = 1L;

    // Dropdown options
    private List<String> fromOptions;
    private List<String> toOptions;

    // Selected values
    private String selectedFrom;
    private String selectedTo;
    private Date selectedDate;

    // Search results
    private List<Ride> searchResults;
    
    //Business Logic
    private BLFacade facadeBL=FacadeBean.getBusinessLogic();


    @PostConstruct
    public void init() {
        // Dropdown options
        fromOptions = facadeBL.getDepartCities();
        selectedFrom = fromOptions.get(0);
        toOptions = facadeBL.getDestinationCities(selectedFrom);
        selectedTo = toOptions.get(0);
        searchResults = new ArrayList<Ride>();
    }
    
    public void updateToOptions() {
        if (selectedFrom != null) {
            toOptions = facadeBL.getDestinationCities(selectedFrom);
        } else {
            toOptions = new ArrayList<>();
        }
        selectedTo = null; // reset selection
    }

        
    

    // Action for Search button
    public void searchRides() {
    	searchResults.clear();

        // Example: Filtering logic (replace with DB query)
        if (selectedFrom != null && selectedTo != null) {
        	searchResults = facadeBL.getRides(selectedFrom, selectedTo, selectedDate);
        }
    }

    // Getters & Setters
    public List<String> getFromOptions() { return fromOptions; }
    public List<String> getToOptions() { return toOptions; }

    public String getSelectedFrom() { return selectedFrom; }
    public void setSelectedFrom(String selectedFrom) { this.selectedFrom = selectedFrom; }

    public String getSelectedTo() { return selectedTo; }
    public void setSelectedTo(String selectedTo) { this.selectedTo = selectedTo; }

    public Date getSelectedDate() { return selectedDate; }
    public void setSelectedDate(Date selectedDate) { this.selectedDate = selectedDate; }

    public List<Ride> getSearchResults() { return searchResults; }
}
