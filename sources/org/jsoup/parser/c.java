package org.jsoup.parser;

/* JADX INFO: loaded from: classes12.dex */
public class c {
    private int a;
    private String b;

    c(int r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    c(int r1, String r2, Object... r3) {
        this.b = String.format(r2, r3);
        this.a = r1;
    }

    public String toString() {
        return this.a + ": " + this.b;
    }
}
