package com.yy.hiyo.channel.base.utils;

import com.yy.base.logger.o;
import com.yy.base.utils.p1;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    private static o.b a;
    private static String b;
    private static o.b c;

    class a implements o.b {
        final /* synthetic */ o.b a;

        a(o.b r1) {
            this.a = r1;
        }

        @Override // com.yy.base.logger.o.b
        public void a(String r2, Object... r3) {
            this.a.a(r2, r3);
        }

        @Override // com.yy.base.logger.o.b
        public void b(File r1, String r2, Object... r3) {
        }

        @Override // com.yy.base.logger.o.b
        public void c(String r2, Object... r3) {
            this.a.c(r2, r3);
        }
    }

    class b implements o.b {
        b() {
        }

        @Override // com.yy.base.logger.o.b
        public void a(String r1, Object... r2) {
        }

        @Override // com.yy.base.logger.o.b
        public void b(File r1, String r2, Object... r3) {
        }

        @Override // com.yy.base.logger.o.b
        public void c(String r1, Object... r2) {
        }
    }

    private static o.b a(String r1, String r2) {
        return new a(o.d(r1, r2, new Object[0]));
    }

    private static o.b b() {
        o.b r0 = c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        b r1 = new b();
        c = r1;
        return r1;
    }

    public static o.b c(String r2) {
        if (p1.E(r2) == false) goto L7;
        return b();
    L7:
        if (a == null) goto L13;
        if (p1.k(r2, b) == false) goto L13;
        return a;
    L13:
        if (a != null) goto L17;
        b = r2;
        o.b r3 = a("LogEnterChannel_" + r2, "onStart!");
        a = r3;
        return r3;
    L17:
        return b();
    }

    public static void d(String r3) {
        if (p1.E(r3) == false) goto L5;
        return;
    L5:
        b = r3;
        o.b r0 = a;
        if (r0 == null) goto L8;
        r0.c("End by has a new EnterChannel", new Object[0]);
    L8:
        a = a("LogEnterChannel_" + r3, "onStart!");
    }
}
