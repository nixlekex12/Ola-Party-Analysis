package com.yy.gslbsdk.control;

import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public static final int[] d = null;
    private int a;
    private int b;
    private final List<Boolean> c;

    private static final class a {
        private static final d a = null;

        static {
            a = new d();
        }

        static /* synthetic */ d a() {
            return a;
        }
    }

    static {
        d = new int[]{1, 6, 10, 16, 32, 64, 80, 92, LocationRequest.PRIORITY_LOW_POWER, 114, 120};
    }

    public d() {
        this.c = new ArrayList();
    }

    private void c() {
        List<Boolean> r0 = this.c;
        monitor-enter(r0);
        List r1 = (List) ((ArrayList) this.c).clone();     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        Iterator r2 = r1.iterator();
        int r3 = 0;
    L8:
        if (r2.hasNext() == false) goto L15;
        Boolean r4 = (Boolean) r2.next();
        if (r4 == null) goto L8;
        if (r4.booleanValue() == true) goto L8;
        r3 = r3 + 1;
        goto L8
    L15:
        this.b = Math.min(r3, 15);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    private int e() {
        return this.b;
    }

    public static synchronized d f() {
        monitor-enter(d.class);
        d r1 = a.a();     // Catch: Throwable -> L7
        monitor-exit(d.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private int g() {
        return this.a;
    }

    private int h() {
        int r0 = e();
        if (r0 > 5) goto L7;
        return 0;
    L7:
        return r0 - 5;
    }

    private int i() {
        return d[h()];
    }

    private void k() {
        this.a = 0;
    }

    public boolean a(boolean r4) {
        List<Boolean> r0 = this.c;
        monitor-enter(r0);
        this.c.add(Boolean.valueOf(r4));     // Catch: Throwable -> L14
        if (this.c.size() >= 15) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return false;
    L9:
        if (this.c.size() <= 15) goto L11;
        this.c.remove(0);     // Catch: Throwable -> L14
        goto L9
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L14
        c();
        return true;
    L14:
        th = move-exception;
        throw th;
    }

    public boolean b() {
        int r0 = this.a + 1;
        this.a = r0;
        if (r0 >= i()) goto L6;
        return false;
    L6:
        k();
        return true;
    }

    public boolean d() {
        if (e() <= 7) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean j() {
        if (e() <= 5) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        List<Boolean> r0 = this.c;
        monitor-enter(r0);
        List r1 = (List) ((ArrayList) this.c).clone();     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        StringBuffer r2 = new StringBuffer();
        r2.append("( ");
        int r3 = 0;
    L8:
        if (r3 >= r1.size()) goto L14;
        r2.append(r3);
        r2.append("-");
        if (((Boolean) r1.get(r3)).booleanValue() == false) goto L12;
        String r4 = "t";
    L13:
        r2.append(r4);
        r2.append(" ");
        r3 = r3 + 1;
        goto L8
    L12:
        r4 = "f";
        goto L13
    L14:
        r2.append(")");
        return String.format(Locale.US, "[TtlController failed: %d, level: %d, value: %d, count: %d, isActive: %b, enableExpired: %b, queue: %s]", new Object[]{Integer.valueOf(e()), Integer.valueOf(h()), Integer.valueOf(i()), Integer.valueOf(g()), Boolean.valueOf(j()), Boolean.valueOf(d()), r2.toString()});
    L16:
        th = move-exception;
        throw th;
    }
}
