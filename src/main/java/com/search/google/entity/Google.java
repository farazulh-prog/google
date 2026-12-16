package com.search.google.entity;

public class Google {

    public String search;

    public Google() {
    }

    public Google(String search) {
        this.search = search;
    }

    public String getSearch() {
        return search;
    }

    public void setSearch(String search) {
        this.search = search;
    }

    @Override
    public String toString() {
        return "Google{" +
                "search='" + search + '\'' +
                '}';
    }
}
