package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class bNS {
    private static volatile bNS vG;
    private Context Jd;
    private volatile boolean icD;
    private Map<String, String> pvs;

    private bNS(Context r2) {
        if (r2 != null) goto L5;
    L7:
        this.Jd = r2;
        return;
    L5:
        if (this.Jd != null) goto L7;
        this.Jd = r2.getApplicationContext();
        pvs();
        goto L7
    }

    private String Jd(String r3) {
        String r4 = NB(r3);
        if (r4.isEmpty() == false) goto L5;
        return null;
    L5:
        pvs();
        Map<String, String> r0 = this.pvs;
        if (r0 != null) goto L8;
    L17:
        return null;
    L8:
        if (r0.isEmpty() == true) goto L17;
    L10:
        String r1 = this.pvs.get(r4);
        if (r1 != null) goto L13;
        r4 = NB(r4);
    L13:
        if (r1 != null) goto L16;
        if (r4.isEmpty() == false) goto L10;
    L16:
        return r1;
    }

    private static String NB(String r2) {
        if (r2 != null) goto L4;
    L10:
        return "";
    L4:
        if (r2.isEmpty() == true) goto L10;
        int r0 = r2.indexOf(46);
        if (r0 < 0) goto L10;
        if (r0 >= (r2.length() - 1)) goto L10;
        return r2.substring(r0 + 1);
    }

    private static String icD(String r7) {
        int r1 = r7.indexOf(47);
        int r2 = r7.indexOf(59);
        if (r1 >= 0) goto L5;
        return null;
    L5:
        String r4 = r7.substring(0, r1).trim();
        Locale r5 = Locale.ENGLISH;
        String r6 = r4.toLowerCase(r5);
        if (vG(r6) == true) goto L8;
        return null;
    L8:
        int r3 = r1 + 1;
        if (r2 >= 0) goto L11;
        String r8 = r7.substring(r3);
    L12:
        String r9 = r8.trim().toLowerCase(r5);
        if (vG(r9) == true) goto L15;
        return null;
    L15:
        StringBuilder r10 = new StringBuilder((r6.length() + r9.length()) + 1);
        r10.append(r6);
        r10.append('/');
        r10.append(r9);
        return r10.toString();
    L11:
        r8 = r7.substring(r3, r2);
        goto L12
    }

    static /* synthetic */ Context pvs(bNS r0) {
        return r0.Jd;
    }

    static bNS pvs(Context r2) {
        if (vG != null) goto L15;
        monitor-enter(bNS.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (vG != null) goto L9;
        vG = new bNS(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(bNS.class);     // Catch: Throwable -> L11
    L15:
        return vG;
    }

    public static String pvs(Context r2, String r3) {
        if (r3 == null) goto L11;
        if (r3.startsWith("http") == false) goto L11;
        if (r3.contains("?") == false) goto L11;
        r3 = r3.split("\\?")[0];     // Catch: Throwable -> L12
        if (r3.endsWith("/") == false) goto L11;
        r3 = r3.substring(0, r3.length() - 1);     // Catch: Throwable -> L12
    L11:
        return pvs(r2).pvs(r3);
    }

    private void pvs() {
        if (this.Jd != null) goto L6;
        return;
    L6:
        if (this.icD == true) goto L26;
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L9:
        if (this.icD == true) goto L21;
        List r0 = (List) AccessController.doPrivileged(new AnonymousClass1(this));     // Catch: Throwable -> L23
        this.pvs = new HashMap(r0.size());     // Catch: Throwable -> L23
        String r1 = "";
        Iterator r2 = r0.iterator();     // Catch: Throwable -> L23
    L12:
        if (r2.hasNext() == false) goto L18;
        String r3 = r1 + ((String) r2.next());     // Catch: Throwable -> L23
        if (r3.endsWith("\\") == true) goto L15;
        sUS(r3);     // Catch: Throwable -> L23
        r1 = "";
        goto L12
    L15:
        r1 = r3.substring(0, r3.length() - 1);     // Catch: Throwable -> L23
        goto L12
    L18:
        if (r1.isEmpty() == true) goto L20;
        sUS(r1);     // Catch: Throwable -> L23
    L20:
        this.icD = true;     // Catch: Throwable -> L23
    L21:
        monitor-exit(this);     // Catch: Throwable -> L23
        return;
    }

    private void pvs(String r2, String r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L13;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.isEmpty() == false) goto L9;
        return;
    L9:
        if (this.pvs.containsKey(r2) == true) goto L16;
        this.pvs.put(r2, r3);
        return;
    L16:
        return;
    }

    private static boolean pvs(char r1) {
        if (r1 > ' ') goto L5;
        return false;
    L5:
        if (r1 < 127) goto L7;
        return false;
    L7:
        if ("()<>@,;:/[]?=\\\"".indexOf(r1) >= 0) goto L13;
        return true;
    L13:
        return false;
    }

    private void sUS(String r7) {
        String r8 = r7.trim();
        if (r8.isEmpty() == true) goto L27;
        int r0 = 0;
        if (r8.charAt(0) == '#') goto L32;
        String r9 = r8.replaceAll("\\s*#.*", "");
        int r2 = 1;
        if (r9.indexOf(61) <= 0) goto L23;
        Matcher r1 = Pattern.compile("\\btype=(\"\\p{Graph}+?/\\p{Graph}+?\"|\\p{Graph}+/\\p{Graph}+\\b)").matcher(r9);
        if (r1.find() == false) goto L22;
        String r3 = r1.group().substring(5);
        if (r3.charAt(0) != '\"') goto L14;
        r3 = r3.substring(1, r3.length() - 1);
    L14:
        Matcher r10 = Pattern.compile("\\bexts=(\"[\\p{Graph}|\\p{Blank}]+?\"|\\p{Graph}+\\b)").matcher(r9);
        if (r10.find() == false) goto L30;
        String r11 = r10.group().substring(5);
        if (r11.charAt(0) != '\"') goto L19;
        r11 = r11.substring(1, r11.length() - 1);
    L19:
        String[] r12 = r11.split("[\\p{Blank}|\\p{Punct}]+");
        int r4 = r12.length;
    L20:
        if (r0 >= r4) goto L31;
        pvs(r12[r0], r3);
        r0 = r0 + 1;
        goto L20
    L31:
        return;
    L30:
        return;
    L22:
        return;
    L23:
        String[] r13 = r9.split("\\s+");
    L25:
        if (r2 >= r13.length) goto L33;
        int r5 = r2 + 1;
        pvs(r13[r2], r13[0]);
        r2 = r5;
        goto L25
    L33:
        return;
    L32:
        return;
    }

    private static boolean vG(String r4) {
        int r0 = r4.length();
        if (r0 != 0) goto L5;
        return false;
    L5:
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L11;
        if (pvs(r4.charAt(r2)) == false) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    public final String pvs(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return null;
    L5:
        String r4 = Jd(r3);
        if (TextUtils.isEmpty(r4) == false) goto L9;
        return null;
    L9:
        return icD(r4);
    }
}
