package project_ATM;

import java.io.IOException;  // to allow handling input/output errors

public class ATM extends OptionMenu {

    public static void main(String[] args) throws IOException{
        OptionMenu optionMenu = new OptionMenu();

        optionMenu.getLogin();
    }

}
