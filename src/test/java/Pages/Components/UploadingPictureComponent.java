package Pages.Components;

import Pages.RegistrationPage;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class UploadingPictureComponent {

    public void imageUpload(String value){

        $("#uploadPicture").uploadFromClasspath(value);
    }
}
