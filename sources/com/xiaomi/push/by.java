package com.xiaomi.push;

import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Vector;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class by {
    private static int a = 5000;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Vector<String> f242a = null;
    private static int b = 330000;
    private static int c = 600000;
    private static int d = 330000;

    static {
        f242a = new Vector();
        ClassLoader[] r0 = m401a();     // Catch: Exception -> L37
        int r1 = r0.length;     // Catch: Exception -> L37
        int r2 = 0;
    L4:
        if (r2 >= r1) goto L55;
        Enumeration<URL> r3 = r0[r2].getResources("META-INF/smack-config.xml");     // Catch: Exception -> L37
    L7:
        if (r3.hasMoreElements() == false) goto L36;
        InputStream r5 = null;
        r5 = r3.nextElement().openStream();     // Catch: Throwable -> L29 Exception -> L31
        XmlPullParser r4 = XmlPullParserFactory.newInstance().newPullParser();     // Catch: Throwable -> L29 Exception -> L31
        r4.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);     // Catch: Throwable -> L29 Exception -> L31
        r4.setInput(r5, "UTF-8");     // Catch: Throwable -> L29 Exception -> L31
        int r6 = r4.getEventType();     // Catch: Throwable -> L29 Exception -> L31
    L12:
        if (r6 == 2) goto L14;
    L25:
        r6 = r4.next();     // Catch: Throwable -> L29 Exception -> L31
        if (r6 != 1) goto L12;
    L46:
        r5.close();     // Catch: Exception -> L40
        goto L7
    L14:
        if (r4.getName().equals("className") == false) goto L17;
        a(r4);     // Catch: Throwable -> L29 Exception -> L31
        goto L25
    L17:
        if (r4.getName().equals("packetReplyTimeout") == false) goto L20;
        a = a(r4, a);     // Catch: Throwable -> L29 Exception -> L31
        goto L25
    L20:
        if (r4.getName().equals("keepAliveInterval") == false) goto L23;
        b = a(r4, b);     // Catch: Throwable -> L29 Exception -> L31
        goto L25
    L23:
        if (r4.getName().equals("mechName") == false) goto L25;
        f242a.add(r4.nextText());     // Catch: Throwable -> L29 Exception -> L31
    L31:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        r5.close();     // Catch: Exception -> L41
    L35:
        throw th;     // Catch: Exception -> L37
    L36:
        r2 = r2 + 1;
        goto L4
    L55:
        return;
    L37:
        e = move-exception;
        e.printStackTrace();
    }

    private by() {
    }

    public static int a() {
        return b;
    }

    private static int a(XmlPullParser r0, int r1) {
        return Integer.parseInt(r0.nextText());
    L4:
        e = move-exception;
        e.printStackTrace();
        return r1;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m400a() {
        return "3.1.0";
    }

    private static void a(XmlPullParser r3) {
        String r4 = r3.nextText();
        Class.forName(r4);     // Catch: ClassNotFoundException -> L5
        return;
    L5:
        System.err.println("Error! A startup class specified in smack-config.xml could not be loaded: " + r4);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static ClassLoader[] m401a() {
        int r3 = 0;
        ClassLoader[] r1 = {by.class.getClassLoader(), Thread.currentThread().getContextClassLoader()};
        ArrayList r2 = new ArrayList();
    L3:
        if (r3 >= 2) goto L9;
        ClassLoader r4 = r1[r3];
        if (r4 == null) goto L7;
        r2.add(r4);
    L7:
        r3 = r3 + 1;
        goto L3
    L9:
        return (ClassLoader[]) r2.toArray(new ClassLoader[r2.size()]);
    }

    public static int b() {
        return c;
    }
}
