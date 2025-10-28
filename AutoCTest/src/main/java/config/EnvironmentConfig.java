package config;

public class EnvironmentConfig {

    private String baseURL;
    private String userName;
    private String password;

    public String getBaseURL() {
        return baseURL;
    }

    public void setBaseURL(String baseURL) {
        this.baseURL = baseURL;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

//this class is for this 
//{
//    "QA": 
//    {
//      "baseURL": "https://www.amezon.com",
//      "userName": "test@gmail.com",
//      "password": "23589478"
//    },
//    "Stage":
//     {
//      "baseURL": "https://www.amezon.com",
//      "userName": "test@gmail.com",
//      "password": "23589478"
//    },
//    "Prod": 
//    {
//      "baseURL": "https://www.amezon.com",
//      "userName": "test@gmail.com",
//      "password": "23589478"
//    }