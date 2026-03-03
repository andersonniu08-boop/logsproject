package project2;

import java.util.Date;

//login logout record
public class Record {

    private int terminal;
    private boolean login;
    private String username;
    private Date time;

    public Record(int terminal, boolean login, String username, Date time) {

        if (terminal <=0){
            throw new IllegalArgumentException("must be positive");
        }
        if (username==null||username.trim().isEmpty()){
            throw new IllegalArgumentException("Cant be a null or empty username");
        }
        this.terminal=terminal;
        this.login=login;
        this.username=username;
        this.time=time;
    }

    public int getTerminal() {
        return terminal;
    }

    public boolean isLogin() {
        return login;
    }

    public boolean isLogout() {
        return !login;
    }

    public String getUsername() {
        return username;
    }

    public Date getTime() {
        return time;
    }
}