package com.bytedance.sdk.component.sUS.pvs.icD.icD;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.sUS.pvs.Jd;
import com.bytedance.sdk.component.sUS.pvs.pvs.pvs.yiw;
import com.bytedance.sdk.component.sUS.pvs.sUS;
import com.bytedance.sdk.component.sUS.pvs.so;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    public static sUS pvs;

    public icD() {
    }

    private static String Jd() {
        return yiw.icD + "/ad_log_event/";
    }

    public static void icD() {
        if (so.yiw().sUS() != null) goto L10;
        return;
    L10:
        sUS r0 = pvs(so.yiw().sUS());     // Catch: Throwable -> L9
        if (r0 == null) goto L12;
        r0.pvs(Uri.parse(Jd() + "adLogStop"));     // Catch: Throwable -> L9
        return;
    L12:
        return;
    }

    public static sUS pvs(Context r0) {
        if (pvs != null) goto L6;
        pvs = so.yiw().mnm().qh();     // Catch: Exception -> L7
    L6:
        return pvs;
    }

    public static void pvs() {
        if (so.yiw().sUS() != null) goto L10;
        return;
    L10:
        sUS r0 = pvs(so.yiw().sUS());     // Catch: Throwable -> L9
        if (r0 == null) goto L12;
        r0.pvs(Uri.parse(Jd() + "adLogStart"));     // Catch: Throwable -> L9
        return;
    L12:
        return;
    }

    public static void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3) {
        if (r3 != null) goto L11;
        return;
    L11:
        sUS r0 = pvs(so.yiw().sUS());     // Catch: Throwable -> L8
        if (r0 == null) goto L13;
        r0.pvs(Uri.parse(Jd() + "adLogDispatch?event=" + com.bytedance.sdk.component.sUS.pvs.pvs.pvs.sUS.pvs(r3.sUS())));     // Catch: Throwable -> L8
        return;
    L13:
        return;
    L8:
        th = move-exception;
        th.toString();
    }

    public static void pvs(String r2, List<String> r3, boolean r4, int r5, String r6) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.isEmpty() == true) goto L20;
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L14
        Iterator<String> r7 = r3.iterator();     // Catch: Throwable -> L14
    L8:
        if (r7.hasNext() == false) goto L10;
        r0.append(com.bytedance.sdk.component.sUS.pvs.pvs.pvs.sUS.pvs(r7.next()));     // Catch: Throwable -> L14
        r0.append(",");     // Catch: Throwable -> L14
        goto L8
    L10:
        String r8 = "?did=" + String.valueOf(r2) + "&track=" + String.valueOf(com.bytedance.sdk.component.sUS.pvs.pvs.pvs.sUS.pvs(r0.toString())) + "&replace=" + String.valueOf(r4) + "&urlType=" + String.valueOf(r5) + "&adId=" + r6;     // Catch: Throwable -> L14
        sUS r9 = pvs(so.yiw().sUS());     // Catch: Throwable -> L14
        if (r9 == null) goto L19;
        r9.pvs(Uri.parse(Jd() + "trackAdUrl" + r8));     // Catch: Throwable -> L14
        return;
    L19:
        return;
    L21:
        return;
    }

    public static void pvs(String r3, boolean r4) {
        if (so.yiw().mnm().sUS() == 0) goto L5;
    L12:
        sUS r0 = pvs(so.yiw().sUS());     // Catch: Throwable -> L11
        if (r0 == null) goto L14;
        r0.pvs(Uri.parse(Jd() + "trackAdFailed?did=" + String.valueOf(r3) + "&triggerOnInit=" + r4));     // Catch: Throwable -> L11
        return;
    L14:
        return;
    L15:
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L12;
    }

    public int pvs(Uri r1, ContentValues r2, String r3, String[] r4) {
        return 0;
    }

    public int pvs(Uri r1, String r2, String[] r3) {
        return 0;
    }

    public Cursor pvs(Uri r1, String[] r2, String r3, String[] r4, String r5) {
        return null;
    }

    public Uri pvs(Uri r1, ContentValues r2) {
        return null;
    }

    public String pvs(Uri r12) {
        byte r1 = 2;
        String r0 = r12.getPath().split("/")[2];
        r0.hashCode();
        int r3 = 0;
        switch(r0.hashCode()) {
            case -482705237: goto L21;
            case -171493183: goto L17;
            case 964299715: goto L14;
            case 1025736635: goto L10;
            case 1131732929: goto L6;
            default: goto L4;
        };
    L4:
        r1 = -1;
    L25:
        switch(r1) {
            case 0: goto L49;
            case 1: goto L48;
            case 2: goto L47;
            case 3: goto L42;
            case 4: goto L55;
            default: goto L65;
        };
    L42:
        String r13 = r12.getQueryParameter("event");
        if (TextUtils.isEmpty(r13) == true) goto L60;
        com.bytedance.sdk.component.sUS.pvs.Jd.pvs r14 = com.bytedance.sdk.component.sUS.pvs.Jd.pvs.pvs.vG(com.bytedance.sdk.component.sUS.pvs.pvs.pvs.sUS.icD(r13));
        if (r14 == null) goto L61;
        Jd.pvs.pvs(r14);
        return null;
    L61:
        return null;
    L60:
        return null;
    L47:
        so.yiw().qh();
        return null;
    L48:
        so.yiw().Mxy();
        return null;
    L49:
        String r2 = r12.getQueryParameter("did");
        boolean r15 = r12.getBooleanQueryParameter("triggerOnInit", false);
        com.bytedance.sdk.component.sUS.pvs.sUS.pvs.pvs().pvs(r2, r15);
        return null;
    L55:
        String r5 = r12.getQueryParameter("did");     // Catch: Throwable -> L52
        boolean r7 = Boolean.valueOf(r12.getQueryParameter("replace")).booleanValue();     // Catch: Throwable -> L52
        String r4 = r12.getQueryParameter("track");     // Catch: Throwable -> L52
        String r6 = r12.getQueryParameter("urlType");     // Catch: Throwable -> L52
        String r10 = r12.getQueryParameter("adId");     // Catch: Throwable -> L52
        String[] r16 = com.bytedance.sdk.component.sUS.pvs.pvs.pvs.sUS.icD(r4).split(",");     // Catch: Throwable -> L52
        if (r16.length <= 0) goto L59;
        ArrayList r8 = new ArrayList();     // Catch: Throwable -> L52
        int r9 = r16.length;     // Catch: Throwable -> L52
        int r11 = 0;
    L30:
        if (r11 >= r9) goto L53;
        String r17 = com.bytedance.sdk.component.sUS.pvs.pvs.pvs.sUS.icD(r16[r11]);     // Catch: Throwable -> L52
        if (TextUtils.isEmpty(r17) == true) goto L34;
        r8.add(r17);     // Catch: Throwable -> L52
    L34:
        r11 = r11 + 1;
        goto L30
    L53:
    L39:
        int r18 = 0;
    L40:
        com.bytedance.sdk.component.sUS.pvs.sUS.pvs.pvs().pvs(r5, r8, r7, null, r18, r10);     // Catch: Throwable -> L52
        return null;
    L36:
        if (TextUtils.isEmpty(r6) == true) goto L38;
        r3 = Integer.parseInt(r6);     // Catch: Exception -> L39 Throwable -> L52
    L38:
        r18 = r3;
        goto L40
    L59:
        return null;
    L67:
        return null;
    L65:
        return null;
    L6:
        if (r0.equals("trackAdUrl") == false) goto L4;
        r1 = 4;
        goto L25
    L10:
        if (r0.equals("adLogDispatch") == false) goto L4;
        r1 = 3;
        goto L25
    L14:
        if (r0.equals("adLogStop") == true) goto L25;
    L17:
        if (r0.equals("adLogStart") == false) goto L4;
        r1 = 1;
        goto L25
    L21:
        if (r0.equals("trackAdFailed") == false) goto L4;
        r1 = 0;
        goto L25
    }

    public String vG() {
        return "ad_log_event";
    }
}
