package com.yy.hiyo.channel.component.roompush.bean;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class d {
    private String a;
    private int b;
    private String c;
    private List<a> d;

    public static class a {
        private String a;
        private String b;
        private String c;

        public a(String r1, String r2, String r3) {
            this.a = r1;
            this.c = r2;
            this.b = r3;
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.c;
        }

        public String c() {
            return this.b;
        }
    }

    public d(String r1, String r2, int r3, List<a> r4) {
        this.c = r1;
        this.a = r2;
        this.b = r3;
        this.d = r4;
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.a;
    }

    public List<a> c() {
        return this.d;
    }

    public int d() {
        return this.b;
    }
}
