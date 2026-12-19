package com.bytedance.sdk.component.adexpress.pvs.icD;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.utils.Ju;
import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    static Object pvs;

    static {
        pvs = new Object();
    }

    public static com.bytedance.sdk.component.adexpress.pvs.vG.pvs Jd() {
        return NB.icD().sUS();
    }

    public static String Jd(String r3) {
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r0 = Jd();
        if (r0 != null) goto L6;
        return null;
    L6:
        if (TextUtils.isEmpty(r3) == true) goto L19;
        Map<String, com.bytedance.sdk.component.adexpress.pvs.vG.pvs> r1 = r0.pvs();
        if (r1 != null) goto L10;
    L17:
        return null;
    L10:
        if (r1.size() <= 0) goto L17;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r4 = r1.get(r3);
        if (r4 != null) goto L16;
        return null;
    L16:
        return r4.Jd();
    L19:
        return sUS();
    }

    public static boolean NB() {
        return NB.icD().NB();
    }

    private static boolean NB(String r2) {
        if (NB() == false) goto L17;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r0 = Jd();
        if (r0 == null) goto L25;
        List<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r1 = r0.sUS();
        if (r1 == null) goto L26;
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r3 = r1.iterator();
    L10:
        if (r3.hasNext() == false) goto L27;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs r4 = r3.next();
        if (r4 == null) goto L10;
        if (TextUtils.equals(r2, r4.pvs()) == false) goto L10;
        return true;
    L27:
        return false;
    L26:
        return false;
    L25:
        return false;
    L17:
        return false;
    }

    private static File icD(String r3, String r4) {
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r0 = Jd();
        if (r0 != null) goto L5;
        return null;
    L5:
        if (NB() == false) goto L35;
        Map<String, com.bytedance.sdk.component.adexpress.pvs.vG.pvs> r1 = r0.pvs();
        if (r1.size() != 0) goto L10;
        return null;
    L10:
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r5 = r1.get(r3);
        if (r5 == null) goto L33;
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r6 = r5.sUS().iterator();
    L14:
        if (r6.hasNext() == false) goto L37;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs r2 = r6.next();
        if (r2.pvs() == null) goto L14;
        if (r2.pvs().equals(r4) == false) goto L14;
        String r7 = com.bytedance.sdk.component.utils.NB.pvs(r2.pvs());
        File r8 = new File(NB.so(), r7);
        String r9 = com.bytedance.sdk.component.utils.NB.pvs(r8);
        if (r2.icD() != null) goto L22;
        return null;
    L22:
        if (r2.icD().equals(r9) == true) goto L25;
        return null;
    L25:
        return r8;
    L37:
        return null;
    L33:
        return null;
    L35:
        return null;
    }

    public static Set<String> icD(String r1) {
        return yiw.pvs().icD(r1);
    }

    public static void icD() {
        so.Jd();     // Catch: Throwable -> L12
        File r0 = NB.so();     // Catch: Throwable -> L12
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.exists() == true) goto L7;
        return;
    L7:
        if (r0.getParentFile() == null) goto L10;
        com.bytedance.sdk.component.utils.sUS.vG(r0.getParentFile());     // Catch: Throwable -> L12
        return;
    L10:
        com.bytedance.sdk.component.utils.sUS.vG(r0);     // Catch: Throwable -> L12
        return;
    }

    public static boolean icD(JSONObject r4) {
        if (r4 != null) goto L27;
        return false;
    L27:
        JSONArray r5 = r4.optJSONArray("creatives");     // Catch: Throwable -> L26
        if (r5 == null) goto L25;
        if (r5.length() <= 0) goto L25;
        int r1 = 0;
    L12:
        if (r1 >= r5.length()) goto L23;
        JSONObject r2 = r5.optJSONObject(r1);     // Catch: Throwable -> L26
        if (r2 == null) goto L15;
        Object r3 = r2.opt("template_Plugin");     // Catch: Throwable -> L26
        if (r3 == null) goto L22;
        if (TextUtils.isEmpty(r3.toString()) == true) goto L22;
        r1 = r1 + 1;
    L22:
        return false;
    L15:
        return false;
    L23:
        return true;
    L25:
        return false;
    }

    public static pvs pvs(String r2, com.bytedance.sdk.component.adexpress.Jd.so.pvs r3, String r4, String r5) {
        pvs r6 = new pvs();
        if (TextUtils.isEmpty(r5) == true) goto L7;
        File r0 = icD(r5, r2);
        if (r0 == null) goto L8;
        r6.pvs(1);
    L8:
        if (r0 != null) goto L12;
        r0 = yiw(r2);
        if (r0 == null) goto L12;
        r6.pvs(3);
    L12:
        if (r0 != null) goto L17;
        r0 = sUS(r2);
        if (r0 == null) goto L17;
        r6.pvs(2);
    L17:
        if (TextUtils.isEmpty(r5) == true) goto L22;
        if (pvs(r2, r5) == true) goto L25;
        int r7 = 4;
    L24:
        r6.pvs(r7);
    L25:
        r6.icD();
        if (r0 != null) goto L32;
    L31:
        return r6;
    L32:
        r6.pvs(new WebResourceResponse(r3.pvs(), "utf-8", new FileInputStream(r0)));     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        Ju.pvs("TTDynamic", "get html WebResourceResponse error", th);
        goto L31
    L22:
        if (NB(r2) == true) goto L25;
        r7 = 6;
        goto L24
    L7:
        r0 = null;
        goto L8
    }

    public static com.bytedance.sdk.component.adexpress.pvs.vG.icD pvs(String r1) {
        return yiw.pvs().pvs(r1);
    }

    public static void pvs() {
        NB.icD();
    }

    public static void pvs(com.bytedance.sdk.component.adexpress.pvs.vG.Jd r2) {
        yiw.pvs().pvs(r2, r2.sUS);
    }

    private static void pvs(final com.bytedance.sdk.component.adexpress.pvs.vG.icD r2) {
        final String r1 = "updateTmplTime";
        com.bytedance.sdk.component.adexpress.Jd.vG.pvs(new AnonymousClass1(r1, r2), 10);
    }

    private static boolean pvs(String r2, String r3) {
        if (NB() == false) goto L19;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r0 = Jd();
        if (r0 == null) goto L27;
        Map<String, com.bytedance.sdk.component.adexpress.pvs.vG.pvs> r1 = r0.pvs();
        if (r1.size() == 0) goto L28;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r4 = r1.get(r3);
        if (r4 == null) goto L29;
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r5 = r4.sUS().iterator();
    L12:
        if (r5.hasNext() == false) goto L30;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs r6 = r5.next();
        if (r6 == null) goto L12;
        if (TextUtils.equals(r2, r6.pvs()) == false) goto L12;
        return true;
    L30:
        return false;
    L29:
        return false;
    L28:
        return false;
    L27:
        return false;
    L19:
        return false;
    }

    public static boolean pvs(JSONObject r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        Object r3 = r2.opt("template_Plugin");
        if (r3 != null) goto L8;
    L11:
        return false;
    L8:
        if (TextUtils.isEmpty(r3.toString()) == true) goto L11;
        return true;
    }

    private static File sUS(String r4) {
        if (NB() == false) goto L24;
        Iterator<com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs> r0 = Jd().sUS().iterator();
    L6:
        if (r0.hasNext() == false) goto L27;
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs.C0207pvs r2 = r0.next();
        if (r2.pvs() == null) goto L6;
        if (r2.pvs().equals(r4) == false) goto L6;
        String r5 = com.bytedance.sdk.component.utils.NB.pvs(r2.pvs());
        File r1 = new File(NB.so(), r5);
        String r6 = com.bytedance.sdk.component.utils.NB.pvs(r1);
        if (r2.icD() != null) goto L14;
        return null;
    L14:
        if (r2.icD().equals(r6) == true) goto L17;
        return null;
    L17:
        return r1;
    L27:
        return null;
    L24:
        return null;
    }

    @Deprecated
    private static String sUS() {
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs r0 = Jd();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.Jd();
    }

    public static com.bytedance.sdk.component.adexpress.pvs.vG.icD vG(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return null;
    L6:
        com.bytedance.sdk.component.adexpress.pvs.vG.icD r3 = yiw.pvs().pvs(r2);
        if (r3 == null) goto L9;
        r3.pvs(Long.valueOf(System.currentTimeMillis()));
        pvs(r3);
    L9:
        return r3;
    }

    public static String vG() {
        return sUS.vG();
    }

    private static File yiw(String r4) {
        com.bytedance.sdk.component.adexpress.pvs.vG.pvs.icD r0 = Jd().NB();
        if (r0 != null) goto L5;
        return null;
    L5:
        List<Pair<String, String>> r1 = r0.icD();
        if (r1 != null) goto L8;
        return null;
    L8:
        if (r1.size() <= 0) goto L26;
        Iterator<Pair<String, String>> r2 = r1.iterator();
    L12:
        if (r2.hasNext() == false) goto L27;
        Pair<String, String> r3 = r2.next();
        Object r5 = r3.second;
        if (r5 == null) goto L12;
        if (((String) r5).equals(r4) == false) goto L12;
        return new File(NB.so(), (String) r3.first);
    L27:
        return null;
    L26:
        return null;
    }
}
