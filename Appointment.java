import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment implements Serializable {
    private String Appointment_type;
    private LocalDate date;
    private LocalTime time;
    private String notes;

    public Appointment(String Appointment_type, LocalDate date, LocalTime time, String notes){
        this.Appointment_type = Appointment_type;
        this.date = date;
        this.time = time;
        this.notes = notes;

    }

    public Appointment(String Appointment_type, LocalDate date, LocalTime time){
        this.Appointment_type = Appointment_type;
        this.date = date;
        this.time = time;
    }

    public String getAppointment_type(){
        return Appointment_type;
    }

    public LocalDate getDate(){
        return date;
    }

    public LocalTime getTime(){
        return time;
    }

    public String getNotes(){
        return notes;
    }

    public void setAppointment(String Appointment_type){
        this.Appointment_type = Appointment_type;
    }

    public void setDate(LocalDate date){
        this.date = date;
    }

    public void setTime(LocalTime time){
        this.time = time;
    }

    public void setNotes(String notes){
        this.notes = notes;
    }

    @Override
    public String toString(){
        String result =  "Date : " + this.date + " Time : " + this.time + " Appointment_Type: " + this.Appointment_type;

        if(!(notes.isEmpty() || notes == null)){
            result += " Notes: " + this.notes;
        }

        return result;

    }

}
