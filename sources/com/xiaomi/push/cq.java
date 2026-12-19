package com.xiaomi.push;

import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes4.dex */
public class cq {
    private static cq a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<String, Object> f270a;
    private Map<String, Object> b;

    private cq() {
        this.f270a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
        m435a();
    }

    public static synchronized cq a() {
        monitor-enter(cq.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        a = new cq();     // Catch: Throwable -> L10
    L7:
        cq r1 = a;     // Catch: Throwable -> L10
        monitor-exit(cq.class);
        return r1;
    }

    private String a(String r4, String r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("<");
        r0.append(r4);
        r0.append("/>");
        if (r4 == null) goto L6;
        r0.append("<");
        r0.append(r5);
        r0.append("/>");
    L6:
        return r0.toString();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private ClassLoader[] m433a() {
        int r3 = 0;
        ClassLoader[] r1 = {cq.class.getClassLoader(), Thread.currentThread().getContextClassLoader()};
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

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public Object m434a(String r1, String r2) {
        String r3 = a(r1, r2);
        return this.f270a.get(r3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected void m435a() {
        ClassLoader[] r0 = m433a();     // Catch: Exception -> L48
        int r1 = r0.length;     // Catch: Exception -> L48
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L70;
        Enumeration<URL> r3 = r0[r2].getResources("META-INF/smack.providers");     // Catch: Exception -> L48
    L6:
        if (r3.hasMoreElements() == false) goto L47;
        InputStream r5 = null;
        r5 = r3.nextElement().openStream();     // Catch: Throwable -> L44
        XmlPullParser r4 = XmlPullParserFactory.newInstance().newPullParser();     // Catch: Throwable -> L44
        r4.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);     // Catch: Throwable -> L44
        r4.setInput(r5, "UTF-8");     // Catch: Throwable -> L44
        int r6 = r4.getEventType();     // Catch: Throwable -> L44
    L11:
        if (r6 == 2) goto L13;
    L40:
        r6 = r4.next();     // Catch: Throwable -> L44
        if (r6 != 1) goto L11;
        r5.close();     // Catch: Exception -> L51
        goto L6
    L13:
        if (r4.getName().equals("iqProvider") == false) goto L27;
        r4.next();     // Catch: Throwable -> L44
        r4.next();     // Catch: Throwable -> L44
        String r7 = r4.nextText();     // Catch: Throwable -> L44
        r4.next();     // Catch: Throwable -> L44
        r4.next();     // Catch: Throwable -> L44
        String r8 = r4.nextText();     // Catch: Throwable -> L44
        r4.next();     // Catch: Throwable -> L44
        r4.next();     // Catch: Throwable -> L44
        String r9 = r4.nextText();     // Catch: Throwable -> L44
        String r10 = a(r7, r8);     // Catch: Throwable -> L44
        if (this.b.containsKey(r10) == true) goto L40;
        Class<?> r11 = Class.forName(r9);     // Catch: ClassNotFoundException -> L24 Throwable -> L44
        if (co.class.isAssignableFrom(r11) == false) goto L21;
        Map<String, Object> r12 = this.b;     // Catch: ClassNotFoundException -> L24 Throwable -> L44
        Object r13 = r11.newInstance();     // Catch: ClassNotFoundException -> L24 Throwable -> L44
    L19:
        r12.put(r10, r13);     // Catch: ClassNotFoundException -> L24 Throwable -> L44
        goto L40
    L21:
        if (ch.class.isAssignableFrom(r11) == false) goto L40;
        r12 = this.b;     // Catch: ClassNotFoundException -> L24 Throwable -> L44
        r13 = r11;
    L24:
        e = e;
    L25:
        e.printStackTrace();     // Catch: Throwable -> L44
        goto L40
    L27:
        if (r4.getName().equals("extensionProvider") == false) goto L40;
        r4.next();     // Catch: Throwable -> L44
        r4.next();     // Catch: Throwable -> L44
        String r14 = r4.nextText();     // Catch: Throwable -> L44
        r4.next();     // Catch: Throwable -> L44
        r4.next();     // Catch: Throwable -> L44
        String r15 = r4.nextText();     // Catch: Throwable -> L44
        r4.next();     // Catch: Throwable -> L44
        r4.next();     // Catch: Throwable -> L44
        String r16 = r4.nextText();     // Catch: Throwable -> L44
        String r17 = a(r14, r15);     // Catch: Throwable -> L44
        if (this.f270a.containsKey(r17) == true) goto L40;
        Class<?> r18 = Class.forName(r16);     // Catch: ClassNotFoundException -> L38 Throwable -> L44
        if (cp.class.isAssignableFrom(r18) == false) goto L35;
        Map<String, Object> r19 = this.f270a;     // Catch: ClassNotFoundException -> L38 Throwable -> L44
        Object r20 = r18.newInstance();     // Catch: ClassNotFoundException -> L38 Throwable -> L44
    L33:
        r19.put(r17, r20);     // Catch: ClassNotFoundException -> L38 Throwable -> L44
        goto L40
    L35:
        if (ck.class.isAssignableFrom(r18) == false) goto L40;
        r19 = this.f270a;     // Catch: ClassNotFoundException -> L38 Throwable -> L44
        r20 = r18;
    L38:
        e = e;
    L44:
        th = move-exception;
        r5.close();     // Catch: Exception -> L52
    L46:
        throw th;     // Catch: Exception -> L48
    L47:
        r2 = r2 + 1;
        goto L3
    L70:
        return;
    L48:
        e = move-exception;
        e.printStackTrace();
    }

    public void a(String r2, String r3, Object r4) {
        if ((r4 instanceof cp) == false) goto L5;
    L9:
        String r5 = a(r2, r3);
        this.f270a.put(r5, r4);
        return;
    L5:
        if ((r4 instanceof Class) == true) goto L9;
        throw new IllegalArgumentException("Provider must be a PacketExtensionProvider or a Class instance.");
    }
}
