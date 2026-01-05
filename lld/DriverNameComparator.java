package lld;

import java.util.Comparator;

public class DriverNameComparator implements Comparator<Ride> {

    @Override
    public int compare(Ride r1, Ride r2) {
        return r1.getDriverName().compareToIgnoreCase(r2.getDriverName());
    }
}

