package com.huawei.hms.base.log;

import android.os.Process;
import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public final StringBuilder a;
    public String b;
    public String c;
    public int d;
    public long e;
    public long f;
    public String g;
    public int h;
    public int i;
    public int j;

    public c(int r3, String r4, int r5, String r6) {
        this.a = new StringBuilder();
        this.c = "HMS";
        this.e = 0;
        this.f = 0;
        this.j = r3;
        this.b = r4;
        this.d = r5;
        if (r6 == null) goto L5;
        this.c = r6;
    L5:
        b();
    }

    public static String a(int r1) {
        if (r1 != 3) goto L5;
        return "D";
    L5:
        if (r1 != 4) goto L7;
        return "I";
    L7:
        if (r1 != 5) goto L9;
        return "W";
    L9:
        if (r1 != 6) goto L11;
        return "E";
    L11:
        return String.valueOf(r1);
    }

    public <T> c a(T r2) {
        this.a.append(r2);
        return this;
    }

    public c a(Throwable r2) {
        a('\n').a(Log.getStackTraceString(r2));
        return this;
    }

    public String a() {
        StringBuilder r0 = new StringBuilder();
        a(r0);
        return r0.toString();
    }

    public final StringBuilder a(StringBuilder r2) {
        r2.append(' ');
        r2.append(this.a.toString());
        return r2;
    }

    public final c b() {
        this.e = System.currentTimeMillis();
        Thread r0 = Thread.currentThread();
        this.f = r0.getId();
        this.h = Process.myPid();
        StackTraceElement[] r1 = r0.getStackTrace();
        int r2 = r1.length;
        int r3 = this.j;
        if (r2 <= r3) goto L5;
        StackTraceElement r4 = r1[r3];
        this.g = r4.getFileName();
        this.i = r4.getLineNumber();
    L5:
        return this;
    }

    public final StringBuilder b(StringBuilder r5) {
        SimpleDateFormat r0 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        r5.append('[');
        r5.append(r0.format(Long.valueOf(this.e)));
        String r1 = a(this.d);
        r5.append(' ');
        r5.append(r1);
        r5.append('/');
        r5.append(this.c);
        r5.append('/');
        r5.append(this.b);
        r5.append(' ');
        r5.append(this.h);
        r5.append(':');
        r5.append(this.f);
        r5.append(' ');
        r5.append(this.g);
        r5.append(':');
        r5.append(this.i);
        r5.append(']');
        return r5;
    }

    public String c() {
        StringBuilder r0 = new StringBuilder();
        b(r0);
        return r0.toString();
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        b(r0);
        a(r0);
        return r0.toString();
    }
}
