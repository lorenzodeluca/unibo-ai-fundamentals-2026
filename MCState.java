package it.unibo.aima.missionari;

import java.util.Objects;

public class MCState {
    public final int m; // Missionari a sinistra
    public final int c; // Cannibali a sinistra
    public final int b; // Barca (1=sinistra, 0=destra)

    public MCState(int m, int c, int b) {
        this.m = m;
        this.c = c;
        this.b = b;
    }

    public boolean isValid() {
        if (m < 0 || m > 3 || c < 0 || c > 3) return false;
        if (m > 0 && m < c) return false; // Mangiano a sinistra
        if (3 - m > 0 && (3 - m) < (3 - c)) return false; // Mangiano a destra
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MCState)) return false;
        MCState state = (MCState) o;
        return m == state.m && c == state.c && b == state.b;
    }

    @Override
    public int hashCode() { return Objects.hash(m, c, b); }

    @Override
    public String toString() { return "(M:" + m + ", C:" + c + ", B:" + b + ")"; }
}