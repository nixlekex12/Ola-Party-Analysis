package com.applovin.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public interface x7 {

    public static final class a {
        private final byte[] a;
        private final String b;
        private final int c;

        public a(byte[] r1, String r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public byte[] a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }
    }

    public interface b {
        void a(x7 r1, byte[] r2, int r3, int r4, byte[] r5);
    }

    public interface c {
        x7 a(UUID r1);
    }

    public static final class d {
        private final byte[] a;
        private final String b;

        public d(byte[] r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        public byte[] a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }
    }

    a a(byte[] r1, List r2, int r3, HashMap r4);

    void a();

    void a(b r1);

    void a(byte[] r1);

    void a(byte[] r1, byte[] r2);

    boolean a(byte[] r1, String r2);

    d b();

    Map b(byte[] r1);

    byte[] b(byte[] r1, byte[] r2);

    int c();

    void c(byte[] r1);

    x4 d(byte[] r1);

    byte[] d();
}
