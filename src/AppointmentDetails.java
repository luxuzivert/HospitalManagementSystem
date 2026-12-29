public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        if (isValidText(date)) {
            this.date = date;
        } else {
            this.date = "Not assigned";
        }

        if (isValidText(time)) {
            this.time = time;
        } else {
            this.time = "Not assigned";
        }

        if (isValidText(room)) {
            this.room = room;
        } else {
            this.room = "Not assigned";
        }
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    public boolean setDate(String date) {
        if (!isValidText(date)) {
            return false;
        }
        this.date = date;
        return true;
    }

    public boolean setTime(String time) {
        if (!isValidText(time)) {
            return false;
        }
        this.time = time;
        return true;
    }

    public boolean setRoom(String room) {
        if (!isValidText(room)) {
            return false;
        }
        this.room = room;
        return true;
    }

    private boolean isValidText(String text) {
        if (text == null || text.isBlank()) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Date: " + date + ", Time: " + time + ", Room: " + room;
    }
}