package com.applovin.impl;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public interface x6 {

    public static class a extends IOException {
        public final int a;

        public a(Throwable r1, int r2) {
            super(r1);
            this.a = r2;
        }
    }

    void a(y6.a r1);

    boolean a(String r1);

    int b();

    void b(y6.a r1);

    boolean c();

    Map d();

    UUID e();

    x4 f();

    a getError();
}
