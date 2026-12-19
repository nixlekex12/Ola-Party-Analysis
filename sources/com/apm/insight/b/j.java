package com.apm.insight.b;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    private static int a = 5;
    private static b b;
    private static a c;
    private static boolean d;
    private static Printer e;

    public interface a {
        void a(long r1);
    }

    static class b implements Printer {
        List<Printer> a;
        List<Printer> b;
        List<Printer> c;
        boolean d;
        boolean e;

        b() {
            this.a = new ArrayList();
            this.b = new ArrayList();
            this.c = new ArrayList();
            this.d = false;
            this.e = false;
        }

        @Override // android.util.Printer
        public void println(String r9) {
            if (TextUtils.isEmpty(r9) == false) goto L6;
            return;
        L6:
            if (j.b() == null) goto L8;
            long r3 = System.currentTimeMillis();
        L10:
            if (r9.charAt(0) != '>') goto L21;
            if (this.e == false) goto L21;
            Iterator<Printer> r5 = this.c.iterator();
        L15:
            if (r5.hasNext() == false) goto L19;
            Printer r6 = r5.next();
            if (this.a.contains(r6) == true) goto L15;
            this.a.add(r6);
            goto L15
        L19:
            this.c.clear();
            this.e = false;
        L21:
            if (this.a.size() <= j.c()) goto L23;
            Log.e("LooperPrinterUtils", "wrapper contains too many printer,please check if the useless printer have been removed");
        L23:
            Iterator<Printer> r7 = this.a.iterator();
        L25:
            if (r7.hasNext() == false) goto L30;
            Printer r8 = r7.next();
            if (r8 == null) goto L25;
            r8.println(r9);
            goto L25
        L30:
            if (r9.charAt(0) != '<') goto L39;
            if (this.d == false) goto L39;
            Iterator<Printer> r10 = this.b.iterator();
        L35:
            if (r10.hasNext() == false) goto L37;
            Printer r11 = r10.next();
            this.a.remove(r11);
            this.c.remove(r11);
            goto L35
        L37:
            this.b.clear();
            this.d = false;
        L39:
            if (j.b() != null) goto L41;
            return;
        L41:
            if (r3 <= 0) goto L56;
            j.b().a(System.currentTimeMillis() - r3);
            return;
        L56:
            return;
        L8:
            r3 = 0;
            goto L10
        }
    }

    static {
    }

    public static void a() {
        if (d == false) goto L5;
        return;
    L5:
        d = true;
        b = new b();
        Printer r0 = d();
        e = r0;
        if (r0 == null) goto L9;
        b.a.add(r0);
    L9:
        if (com.apm.insight.i.r() == false) goto L12;
        Looper.getMainLooper().setMessageLogging(b);
        return;
    }

    public static void a(Printer r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (b.c.contains(r1) == true) goto L8;
        b.c.add(r1);
        b.e = true;
        return;
    }

    static /* synthetic */ a b() {
        return c;
    }

    static /* synthetic */ int c() {
        return a;
    }

    private static Printer d() {
        Field r0 = Class.forName("android.os.Looper").getDeclaredField("mLogging");     // Catch: Exception -> L4
        r0.setAccessible(true);     // Catch: Exception -> L4
        return (Printer) r0.get(Looper.getMainLooper());
    L4:
        return null;
    }
}
