package edu.neumont.pro100.models.classes;

import edu.neumont.pro100.models.enums.*;

import java.util.Locale;

public class UserProfile {

    private String username;
    private String password;

    private GradeLevel highestGradeLevel = GradeLevel.ELEMENTARY;
    private GradeLevel currentGradeLevel;

    public UserProfile(String username, String password) {

        setUsername(username);
        setPassword(password);

    }

    public String getUsername() {

        return username;

    }

    private void setUsername(String username) {

        this.username = username;

    }

    public String getPassword() {

        return password;

    }

    private void setPassword(String password) {

        this.password = password;

    }

    public void setCurrentGradeLevel(String gradeLevel) {

        if (gradeLevel.isBlank()) {

            throw new IllegalArgumentException("Argument 'gradeLevel' cannot be blank, or contain only whitespace.");

        } else {

            switch (gradeLevel.toLowerCase(Locale.ROOT)) {
                case gradeLe
            }

        }
    }

}
