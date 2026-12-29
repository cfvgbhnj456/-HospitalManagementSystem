package hospital;
public class AppointmentDetails{
    private String date="Not assigned";
    private String time="Not assigned";
    private String room="Not assigned";
    public AppointmentDetails(String date, String time, String room){
        if(Person.isText(date)){
            this.date=date;
        }
        if(Person.isText(time)){
            this.time=time;
        }
        if(Person.isText(room)){
            this.room=room;
        }
    }
    @Override
    public String toString(){
        return "Date: "+date+", Time: "+time+", Room: "+room;
    }
}
