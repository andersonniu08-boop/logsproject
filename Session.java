package project2;

import java.util.Date;
/**represents a single login session
 * Has a login record and logout record if needed
 * if logout is null session is active
 * @author Anderson Niu
 */
public class Session {

    private Record login;
    private Record logout;
/**
 * constructs a session 
 * @param login cant be null and must represent login
 * @param logout must match
 * @throws IllegalArgumentException if params arent met
 */
    public Session(Record login, Record logout) {

        if (login == null) {
            throw new IllegalArgumentException("Login record cannot be null.");
        }

        if (!login.isLogin()) {
            throw new IllegalArgumentException("First record must be a login record.");
        }

        if (logout != null) {

            if (!logout.isLogout()) {
                throw new IllegalArgumentException("Second record must be a logout record.");
            }

            if (!login.getUsername().equals(logout.getUsername())) {
                throw new IllegalArgumentException("Usernames dont match.");
            }

            if (login.getTerminal() != logout.getTerminal()) {
                throw new IllegalArgumentException("Terminal numbers dont match.");
            }

            if (login.getTime().after(logout.getTime())) {
                throw new IllegalArgumentException("Login time cant be after logout time.");
            }
        }

        this.login = login;
        this.logout = logout;
    }
//return terminal number
    public int getTerminal() {
        return login.getTerminal();
    }
//return time
    public Date getLoginTime() {
        return login.getTime();
    }
//return logout time or null session
    public Date getLogoutTime() {
        return (logout == null) ? null : logout.getTime();
    }
//return username
    public String getUsername() {
        return login.getUsername();
    }
//returns session time or -1 if active
    public long getDuration() {
        if (logout == null) {
            return -1;
        }
        return logout.getTime().getTime() - login.getTime().getTime();
    }
/**
 * returns string representation of the session
 */
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append(getUsername())
          .append(", terminal ")
          .append(getTerminal())
          .append(", duration ");

        if (logout == null) {
            sb.append("active session\n");
            sb.append("  logged in: ").append(getLoginTime()).append("\n");
            sb.append("  logged out: still logged in");
            return sb.toString();
        }

        long durationMillis = getDuration();
        long totalSeconds = durationMillis / 1000;

        long days = totalSeconds / (24 * 60 * 60);
        totalSeconds %= (24 * 60 * 60);

        long hours = totalSeconds / (60 * 60);
        totalSeconds %= (60 * 60);

        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;

        sb.append(String.format("%4d days, %2d hours, %2d minutes, %2d seconds\n",
                days, hours, minutes, seconds));

        sb.append("  logged in: ").append(getLoginTime()).append("\n");
        sb.append("  logged out: ").append(getLogoutTime());

        return sb.toString();
    }
}