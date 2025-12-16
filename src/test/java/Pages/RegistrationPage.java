package Pages;

import Pages.Components.CalendarComponent;
import Pages.Components.UploadingPictureComponent;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.executeJavaScript;

public class RegistrationPage {

/// Selenide Elements
    CalendarComponent calendar = new CalendarComponent();
    UploadingPictureComponent picture = new UploadingPictureComponent();

    SelenideElement titleLabel = $(".practice-form-wrapper"),
                    firstNameInput = $("#firstName"),
                    lastNameInput = $("#lastName"),
                    userEmailInput = $("#userEmail"),
                    genderWrapper = $("#genterWrapper"),
                    numberInput = $("#userNumber"),
                    subjectInput = $("#subjectsInput"),
                    hobbiesInput = $("#hobbiesWrapper"),
                    addressInput = $("#currentAddress"),
                    stateClick = $("#state"),
                    stateCityWrapper = $("#stateCity-wrapper"),
                    cityClick = $("#city"),
                    submitClick = $("#submit");


/// Actions
    public RegistrationPage openPage(){
        open("/automation-practice-form");
        titleLabel.shouldHave(text("Student Registration Form"));
        executeJavaScript("$('#fixedban').remove();");
        executeJavaScript("$('footer').remove();");
    return this;
    }

    public RegistrationPage setFirstName(String value){
        firstNameInput.setValue(value);
        return this;
    }

    public RegistrationPage setLastName(String value){

        lastNameInput.setValue(value);
        return this;
    }

    public RegistrationPage setEmail(String value){

        userEmailInput.setValue(value);
        return this;
    }

    public RegistrationPage setGender(String value){

        genderWrapper.$(byText(value)).click();
        return this;
    }

    public RegistrationPage setNumber(String value){

        numberInput.setValue(value);
        return this;
    }

    public RegistrationPage setDateOfBirth(String month, String day, String year){

        $("#dateOfBirthInput").click();
        calendar.SetDate(month, day, year);
        return this;
    }
    public RegistrationPage checkResult(String key,String value){

        $(".table-responsive").$(byText(key)).parent().shouldHave(text(value));
        return this;
    }

    public RegistrationPage setSubject(String value){

        subjectInput.setValue(value).pressEnter();
        return this;
    }

    public RegistrationPage setHobbies(String value){

        hobbiesInput.$(byText(value)).click();
        return this;
    }

    public RegistrationPage uploadingPicture(String value){

        picture.imageUpload(value);
        return this;
    }

    public RegistrationPage setAddress(String value){

        addressInput.setValue(value);
        return this;
    }

    public RegistrationPage setState(String value){

        stateClick.click();
        stateCityWrapper.$(byText(value)).click();
        return this;
    }

    public RegistrationPage setCity(String value){

        cityClick.click();
        stateCityWrapper.$(byText(value)).click();
        return this;
    }

    public RegistrationPage submit(){

        submitClick.click();
        return this;
    }

    public void checkModalDialog(String value){

        $(".modal-dialog").should(appear);
        $("#example-modal-sizes-title-lg")
                .shouldHave(text(value));

    }
}



