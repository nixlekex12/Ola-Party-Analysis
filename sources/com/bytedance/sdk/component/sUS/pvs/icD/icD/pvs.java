package com.bytedance.sdk.component.sUS.pvs.icD.icD;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.sUS.pvs.pvs.pvs.sUS;
import com.bytedance.sdk.component.sUS.pvs.pvs.pvs.yiw;
import com.bytedance.sdk.component.sUS.pvs.so;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private static String Jd() {
        return yiw.icD + "/ad_log_event/";
    }

    public static void icD() {
        if (so.yiw().sUS() != null) goto L10;
        return;
    L10:
        ContentResolver r0 = vG();     // Catch: Throwable -> L9
        if (r0 == null) goto L12;
        r0.getType(Uri.parse(Jd() + "adLogStop"));     // Catch: Throwable -> L9
        return;
    L12:
        return;
    }

    public static void pvs() {
        if (so.yiw().sUS() != null) goto L10;
        return;
    L10:
        ContentResolver r0 = vG();     // Catch: Throwable -> L9
        if (r0 == null) goto L12;
        r0.getType(Uri.parse(Jd() + "adLogStart"));     // Catch: Throwable -> L9
        return;
    L12:
        return;
    }

    public static void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3) {
        if (r3 != null) goto L11;
        return;
    L11:
        ContentResolver r0 = vG();     // Catch: Throwable -> L8
        if (r0 == null) goto L13;
        r0.getType(Uri.parse(Jd() + "adLogDispatch?event=" + sUS.pvs(r3.sUS())));     // Catch: Throwable -> L8
        return;
    L13:
        return;
    L8:
        th = move-exception;
        th.toString();
    }

    public static void pvs(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return;
    L10:
        ContentResolver r0 = vG();     // Catch: Throwable -> L9
        if (r0 == null) goto L12;
        r0.getType(Uri.parse(Jd() + "trackAdFailed?did=" + String.valueOf(r3)));     // Catch: Throwable -> L9
        return;
    L12:
        return;
    }

    public static void pvs(String r2, List<String> r3, boolean r4) {
        if (TextUtils.isEmpty(r2) == true) goto L20;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.isEmpty() == true) goto L23;
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L16
        Iterator<String> r5 = r3.iterator();     // Catch: Throwable -> L16
    L10:
        if (r5.hasNext() == false) goto L12;
        r0.append(sUS.pvs(r5.next()));     // Catch: Throwable -> L16
        r0.append(",");     // Catch: Throwable -> L16
        goto L10
    L12:
        String r6 = "?did=" + String.valueOf(r2) + "&track=" + String.valueOf(sUS.pvs(r0.toString())) + "&replace=" + String.valueOf(r4);     // Catch: Throwable -> L16
        ContentResolver r7 = vG();     // Catch: Throwable -> L16
        if (r7 == null) goto L22;
        r7.getType(Uri.parse(Jd() + "trackAdUrl" + r6));     // Catch: Throwable -> L16
        return;
    L22:
        return;
    L24:
        return;
    L23:
        return;
    }

    private static ContentResolver vG() {
        if (so.yiw().sUS() == null) goto L6;
        return so.yiw().sUS().getContentResolver();
    L6:
        return null;
    L11:
        return null;
    }
}
