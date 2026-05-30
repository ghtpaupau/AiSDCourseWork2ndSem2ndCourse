package com.Project.Tasks.Task2;

import java.util.Objects;

public class EdgeKey {
    private int start;
    private int finish;

    public EdgeKey(int start, int finish) {
        this.start = start;
        this.finish = finish;
    }

    public int getStart() {
        return start;
    }

    public int getFinish() {
        return finish;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof EdgeKey)) {
            return false;
        }

        EdgeKey other = (EdgeKey) obj;

        return start == other.start && finish == other.finish;
    }
    // и то и то для того, чтобы новый объект EdgeKey с одинаковыми параметрами считывался как существующий
    @Override
    public int hashCode() {
        return Objects.hash(start, finish);
    }

    @Override
    public String toString() {
        return "(" + start + " to " + finish + ")";
    }



}