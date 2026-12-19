package com.huawei.hms.hatool;

import java.util.Calendar;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class f0 {
    public long a;
    public volatile boolean b;
    public a c;

    public class a {
        public String a;
        public boolean b;
        public long c;
        public final /* synthetic */ f0 d;

        public a(f0 r4, long r5) {
            this.d = r4;
            this.a = UUID.randomUUID().toString().replace("-", "");
            this.a += "_" + r5;
            this.c = r5;
            this.b = true;
            f0.a(r4, false);
        }

        public void a(long r5) {
            if (f0.a(this.d) == false) goto L7;
            f0.a(this.d, false);
            b(r5);
            return;
        L7:
            if (b(this.c, r5) == false) goto L9;
        L13:
            b(r5);
            return;
        L9:
            if (a(this.c, r5) == true) goto L13;
            this.c = r5;
            this.b = false;
        }

        public final boolean a(long r2, long r4) {
            Calendar r0 = Calendar.getInstance();
            r0.setTimeInMillis(r2);
            Calendar r3 = Calendar.getInstance();
            r3.setTimeInMillis(r4);
            if (r0.get(1) == r3.get(1)) goto L5;
            return true;
        L5:
            if (r0.get(6) != r3.get(6)) goto L10;
            return false;
        L10:
            return true;
        }

        public final void b(long r4) {
            y.c("hmsSdk", "getNewSession() session is flush!");
            String r0 = UUID.randomUUID().toString();
            this.a = r0;
            this.a = r0.replace("-", "");
            this.a += "_" + r4;
            this.c = r4;
            this.b = true;
        }

        public final boolean b(long r2, long r4) {
            if ((r4 - r2) < f0.b(this.d)) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public f0() {
        this.a = 1800000;
        this.b = false;
        this.c = null;
    }

    public static /* synthetic */ boolean a(f0 r0) {
        return r0.b;
    }

    public static /* synthetic */ boolean a(f0 r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    public static /* synthetic */ long b(f0 r2) {
        return r2.a;
    }

    public String a() {
        a r0 = this.c;
        if (r0 != null) goto L7;
        y.f("hmsSdk", "getSessionName(): session not prepared. onEvent() must be called first.");
        return "";
    L7:
        return r0.a;
    }

    public void a(long r3) {
        a r0 = this.c;
        if (r0 != null) goto L6;
        y.c("hmsSdk", "Session is first flush");
        this.c = new a(this, r3);
        return;
    L6:
        r0.a(r3);
    }

    public boolean b() {
        a r0 = this.c;
        if (r0 != null) goto L7;
        y.f("hmsSdk", "isFirstEvent(): session not prepared. onEvent() must be called first.");
        return false;
    L7:
        return r0.b;
    }
}
