package project2;
import java.util.NoSuchElementException;

public class RecordList extends LinkedList<Record> {
    public RecordList(){
        super();//constructs empty RecordList
    }
    /**
     * return the first login session for a specified user
     * @param user username 
     * @return first Session for such user
     * @throws IllegalArgumentException if null or empty
     * @throws NoSuchElementexception if not found
     */
    public Session getFirstSession(String user){
        if (user== null||user.trim().isEmpty()){
            throw new IllegalArgumentException("Invalid username.");//check empty
        }
        user=user.trim();
        for (int i=0; i<size(); i++){
            Record record=get(i);
            if(record.getUsername().equals(user)&& record.isLogin()){
                Record login=record;
                Record logout=null;
                //search for matching logout forwards
                for(int j=i+1; j<size();j++){
                    Record candidate = get(j);
                    if(candidate.getUsername().equals(user)
                        && candidate.isLogout()
                        && candidate.getTerminal() == login.getTerminal()){
                        logout=candidate;
                        break;
                    }
                }
                return new Session(login, logout);
            }
        }
        throw new NoSuchElementException("No user matching " + user + " found.");
    }
        /**
     * Returns the last login session for the specified user.
     *
     * @param user username to search for
     * @return last Session for that user
     * @throws IllegalArgumentException if user is null or empty
     * @throws NoSuchElementException if no matching login record is found
     */
    public Session getLastSession(String user){
        if (user==null|| user.trim().isEmpty()){
            throw new IllegalArgumentException("invalid username");
        }
        user=user.trim();
        for(int i=size()-1; i>=0; i--){
            Record record = get(i);

            if (record.getUsername().equals(user) && record.isLogin()) {

                Record login = record;
                Record logout = null;

                // search forward for matching logout
                for (int j = i + 1; j < size(); j++) {

                    Record candidate = get(j);

                    if (candidate.getUsername().equals(user)
                            && candidate.isLogout()
                            && candidate.getTerminal() == login.getTerminal()) {

                        logout = candidate;
                        break;
                    }
                }

                return new Session(login, logout);
            }
        }

        throw new NoSuchElementException("No user matching " + user + " found.");
    }
}