package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cj {
    private static long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected static final String f258a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final DateFormat f259a = null;
    private static String b;
    private static String c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private cn f260a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<cg> f261a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Map<String, Object> f262a;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;

    static {
        f258a = Locale.getDefault().getLanguage().toLowerCase();
        b = null;
        SimpleDateFormat r0 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        f259a = r0;
        r0.setTimeZone(TimeZone.getTimeZone("UTC"));
        c = cu.a(5) + "-";
        a = 0;
    }

    public cj() {
        this.d = b;
        this.f261a = new CopyOnWriteArrayList();
        this.f262a = new HashMap();
        this.f260a = null;
    }

    public cj(Bundle r6) {
        this.d = b;
        this.f261a = new CopyOnWriteArrayList();
        this.f262a = new HashMap();
        this.f260a = null;
        this.f = r6.getString("ext_to");
        this.g = r6.getString("ext_from");
        this.h = r6.getString("ext_chid");
        this.e = r6.getString("ext_pkt_id");
        Parcelable[] r0 = r6.getParcelableArray("ext_exts");
        if (r0 == null) goto L10;
        this.f261a = new ArrayList(r0.length);
        int r1 = r0.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L10;
        cg r3 = cg.a((Bundle) r0[r2]);
        if (r3 == null) goto L9;
        this.f261a.add(r3);
    L9:
        r2 = r2 + 1;
    L10:
        Bundle r7 = r6.getBundle("ext_ERROR");
        if (r7 == null) goto L17;
        this.f260a = new cn(r7);
        return;
    }

    public static synchronized String i() {
        monitor-enter(cj.class);
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L7
        r1.append(c);     // Catch: Throwable -> L7
        long r2 = a;     // Catch: Throwable -> L7
        a = 1 + r2;     // Catch: Throwable -> L7
        r1.append(Long.toString(r2));     // Catch: Throwable -> L7
        String r3 = r1.toString();     // Catch: Throwable -> L7
        monitor-exit(cj.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public static String q() {
        return f258a;
    }

    public Bundle a() {
        Bundle r0 = new Bundle();
        if (TextUtils.isEmpty(this.d) == true) goto L6;
        r0.putString("ext_ns", this.d);
    L6:
        if (TextUtils.isEmpty(this.g) == true) goto L9;
        r0.putString("ext_from", this.g);
    L9:
        if (TextUtils.isEmpty(this.f) == true) goto L12;
        r0.putString("ext_to", this.f);
    L12:
        if (TextUtils.isEmpty(this.e) == true) goto L15;
        r0.putString("ext_pkt_id", this.e);
    L15:
        if (TextUtils.isEmpty(this.h) == true) goto L17;
        r0.putString("ext_chid", this.h);
    L17:
        cn r1 = this.f260a;
        if (r1 == null) goto L20;
        r0.putBundle("ext_ERROR", r1.a());
    L20:
        List<cg> r2 = this.f261a;
        if (r2 == null) goto L29;
        Bundle[] r3 = new Bundle[r2.size()];
        int r4 = 0;
        Iterator<cg> r5 = this.f261a.iterator();
    L24:
        if (r5.hasNext() == false) goto L28;
        Bundle r6 = r5.next().a();
        if (r6 == null) goto L24;
        r3[r4] = r6;
        r4 = r4 + 1;
        goto L24
    L28:
        r0.putParcelableArray("ext_exts", r3);
    L29:
        return r0;
    }

    public cg a(String r2) {
        return a(r2, null);
    }

    public cg a(String r4, String r5) {
        Iterator<cg> r0 = this.f261a.iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        cg r1 = r0.next();
        if (r5 == null) goto L10;
        if (r5.equals(r1.b()) == false) goto L4;
    L10:
        if (r4.equals(r1.m424a()) == false) goto L4;
        return r1;
    L12:
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public cn m428a() {
        return this.f260a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Object m429a(String r2) {
        monitor-enter(this);
        Map<String, Object> r0 = this.f262a;     // Catch: Throwable -> L11
        if (r0 == null) goto L6;
        Object r3 = r0.get(r2);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r3;
    L6:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo427a();

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Collection<cg> m430a() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.f261a != null) goto L8;
        List r0 = Collections.emptyList();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L8:
        List r1 = Collections.unmodifiableList(new ArrayList(this.f261a));     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    }

    public void a(cg r2) {
        this.f261a.add(r2);
    }

    public void a(cn r1) {
        this.f260a = r1;
    }

    public synchronized Collection<String> b() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.f262a != null) goto L8;
        Set r0 = Collections.emptySet();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L8:
        Set r1 = Collections.unmodifiableSet(new HashSet(this.f262a.keySet()));     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L70:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L70;
        cj r6 = (cj) r5;
        cn r2 = this.f260a;
        if (r2 == null) goto L16;
        if (r2.equals(r6.f260a) == false) goto L17;
    L18:
        String r3 = this.g;
        if (r3 == null) goto L24;
        if (r3.equals(r6.g) == true) goto L27;
    L25:
        return false;
    L27:
        if (this.f261a.equals(r6.f261a) == true) goto L29;
        return false;
    L29:
        String r4 = this.e;
        if (r4 == null) goto L35;
        if (r4.equals(r6.e) == false) goto L36;
    L37:
        String r7 = this.h;
        if (r7 == null) goto L43;
        if (r7.equals(r6.h) == false) goto L44;
    L45:
        Map<String, Object> r8 = this.f262a;
        if (r8 == null) goto L51;
        if (r8.equals(r6.f262a) == false) goto L52;
    L53:
        String r9 = this.f;
        if (r9 == null) goto L59;
        if (r9.equals(r6.f) == false) goto L60;
    L61:
        String r10 = this.d;
        String r11 = r6.d;
        if (r10 != null) goto L64;
        if (r11 == null) goto L72;
    L68:
        return false;
    L72:
        return true;
    L64:
        if (r10.equals(r11) == false) goto L68;
        return true;
    L60:
        return false;
    L59:
        if (r6.f == null) goto L61;
    L52:
        return false;
    L51:
        if (r6.f262a == null) goto L53;
    L44:
        return false;
    L43:
        if (r6.h == null) goto L45;
    L36:
        return false;
    L35:
        if (r6.e == null) goto L37;
    L24:
        if (r6.g == null) goto L27;
    L17:
        return false;
    L16:
        if (r6.f260a == null) goto L18;
        goto L17
    }

    public int hashCode() {
        String r0 = this.d;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        String r4 = this.e;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.f;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (r6 + r8) * 31;
        String r10 = this.g;
        if (r10 == null) goto L17;
        int r11 = r10.hashCode();
    L18:
        int r12 = (r9 + r11) * 31;
        String r13 = this.h;
        if (r13 == null) goto L21;
        int r14 = r13.hashCode();
    L22:
        int r15 = (((((r12 + r14) * 31) + this.f261a.hashCode()) * 31) + this.f262a.hashCode()) * 31;
        cn r16 = this.f260a;
        if (r16 == null) goto L26;
        r1 = r16.hashCode();
    L26:
        return r15 + r1;
    L21:
        r14 = 0;
        goto L22
    L17:
        r11 = 0;
        goto L18
    L13:
        r8 = 0;
        goto L14
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public String j() {
        if ("ID_NOT_AVAILABLE".equals(this.e) == false) goto L7;
        return null;
    L7:
        if (this.e != null) goto L10;
        this.e = i();
    L10:
        return this.e;
    }

    public String k() {
        return this.h;
    }

    public void k(String r1) {
        this.e = r1;
    }

    public String l() {
        return this.f;
    }

    public void l(String r1) {
        this.h = r1;
    }

    public String m() {
        return this.g;
    }

    public void m(String r1) {
        this.f = r1;
    }

    public String n() {
        return this.i;
    }

    public void n(String r1) {
        this.g = r1;
    }

    protected synchronized String o() {
        monitor-enter(this);
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L74
        Iterator<cg> r1 = m430a().iterator();     // Catch: Throwable -> L74
    L5:
        if (r1.hasNext() == false) goto L7;
        r0.append(r1.next().d());     // Catch: Throwable -> L74
        goto L5
    L7:
        Map<String, Object> r2 = this.f262a;     // Catch: Throwable -> L74
        if (r2 != null) goto L10;
    L71:
        String r3 = r0.toString();     // Catch: Throwable -> L74
        monitor-exit(this);
        return r3;
    L10:
        if (r2.isEmpty() == true) goto L71;
        r0.append(aa.a("PHByb3BlcnRpZXMgeG1sbnM9Imh0dHA6Ly93d3cuaml2ZXNvZnR3YXJlLmNvbS94bWxucy94bXBwL3Byb3BlcnRpZXMiPg=="));     // Catch: Throwable -> L74
        Iterator<String> r4 = b().iterator();     // Catch: Throwable -> L74
    L13:
        if (r4.hasNext() == false) goto L70;
        String r5 = r4.next();     // Catch: Throwable -> L74
        Object r6 = m429a(r5);     // Catch: Throwable -> L74
        r0.append("<property>");     // Catch: Throwable -> L74
        r0.append("<name>");     // Catch: Throwable -> L74
        r0.append(cu.a(r5));     // Catch: Throwable -> L74
        r0.append("</name>");     // Catch: Throwable -> L74
        r0.append("<value type=\"");     // Catch: Throwable -> L74
        if ((r6 instanceof Integer) == false) goto L19;
        r0.append("integer\">");     // Catch: Throwable -> L74
        r0.append(r6);     // Catch: Throwable -> L74
        String r7 = "</value>";
    L17:
        r0.append(r7);     // Catch: Throwable -> L74
    L59:
        r0.append("</property>");     // Catch: Throwable -> L74
        goto L13
    L19:
        if ((r6 instanceof Long) == false) goto L22;
        r0.append("long\">");     // Catch: Throwable -> L74
        r0.append(r6);     // Catch: Throwable -> L74
        r7 = "</value>";
        goto L17
    L22:
        if ((r6 instanceof Float) == false) goto L25;
        r0.append("float\">");     // Catch: Throwable -> L74
        r0.append(r6);     // Catch: Throwable -> L74
        r7 = "</value>";
        goto L17
    L25:
        if ((r6 instanceof Double) == false) goto L28;
        r0.append("double\">");     // Catch: Throwable -> L74
        r0.append(r6);     // Catch: Throwable -> L74
        r7 = "</value>";
        goto L17
    L28:
        if ((r6 instanceof Boolean) == false) goto L31;
        r0.append("boolean\">");     // Catch: Throwable -> L74
        r0.append(r6);     // Catch: Throwable -> L74
        r7 = "</value>";
        goto L17
    L31:
        if ((r6 instanceof String) == false) goto L34;
        r0.append("string\">");     // Catch: Throwable -> L74
        r0.append(cu.a((String) r6));     // Catch: Throwable -> L74
        r7 = "</value>";
        goto L17
    L34:
        ObjectOutputStream r8 = null;
        ByteArrayOutputStream r9 = new ByteArrayOutputStream();     // Catch: Throwable -> L47 Exception -> L49
    L95:
        ObjectOutputStream r10 = new ObjectOutputStream(r9);     // Catch: Throwable -> L43 Exception -> L45
        r10.writeObject(r6);     // Catch: Exception -> L41 Throwable -> L61
        r0.append("java-object\">");     // Catch: Exception -> L41 Throwable -> L61
        r0.append(cu.a(r9.toByteArray()));     // Catch: Exception -> L41 Throwable -> L61
        r0.append("</value>");     // Catch: Exception -> L41 Throwable -> L61
    L89:
        r10.close();     // Catch: Exception -> L78 Throwable -> L74
    L91:
        r9.close();     // Catch: Exception -> L77 Throwable -> L74
    L61:
        th = th;
        r8 = r10;
    L63:
        if (r8 != null) goto L80;
    L67:
        if (r9 == null) goto L102;
        r9.close();     // Catch: Exception -> L79 Throwable -> L74
        throw th;     // Catch: Throwable -> L74
    L103:
        throw th;     // Catch: Throwable -> L74
    L102:
        throw th;     // Catch: Throwable -> L74
    L80:
        r8.close();     // Catch: Exception -> L66 Throwable -> L74
    L41:
        Exception e = e;
    L52:
        e.printStackTrace();     // Catch: Throwable -> L61
        if (r10 != null) goto L83;
    L57:
        if (r9 == null) goto L59;
    L83:
        r10.close();     // Catch: Exception -> L56 Throwable -> L74
        goto L57
    L45:
        e = e;
        r10 = null;
    L51:
        e = e;
    L43:
        th = th;
    L49:
        e = e;
        r9 = null;
        r10 = null;
    L47:
        th = th;
        r9 = null;
        goto L63
    L70:
        r0.append("</properties>");     // Catch: Throwable -> L74
    L74:
        th = move-exception;
        throw th;
    }

    public void o(String r1) {
        this.i = r1;
    }

    public String p() {
        return this.d;
    }
}
