package com.tp.adx.open;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.appsflyer.internal.v;
import com.tp.adx.common.i;
import com.tp.adx.common.j;
import com.tp.adx.common.k;
import com.tp.adx.common.l;
import com.tp.adx.common.m;
import com.tp.adx.common.r;
import com.tp.adx.common.s;
import com.tp.adx.sdk.common.GlobalInner;
import com.tp.adx.sdk.event.InnerEventPushListener;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.yy.base.taskexecutor.hook.f;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class InnerSdk {
    public static boolean a = true;

    public interface OnInnerSdkInitListener {
        void onFailed(String r1);

        void onSuccess();
    }

    public InnerSdk() {
    }

    public static void initSdk(Context r20, String r21, String r22, OnInnerSdkInitListener r23) {
        GlobalInner.getInstance().refreshContext(r20);
        if (r21 != null) goto L5;
    L102:
        if (r23 == null) goto L113;
        r23.onFailed("Native Network or Custom Event adapter was configured incorrectly.");
        return;
    L113:
        return;
    L5:
        if (r21.length() <= 0) goto L102;
        if (r22 == null) goto L102;
        if (r22.length() <= 0) goto L102;
        m r0 = m.c();
        HashMap<String, Boolean> r2 = r0.l;
        String r7 = "";
        if (r2 == null) goto L16;
        if (r2.containsKey("gaid") == false) goto L16;
    L33:
        HashMap<String, Boolean> r3 = r0.l;
        if (r3 == null) goto L39;
        if (r3.containsKey("device_oaid") == false) goto L39;
    L99:
        if (r23 == null) goto L112;
        r23.onSuccess();
        return;
    L112:
        return;
    L39:
        if (TextUtils.isEmpty(r0.f) == false) goto L99;
        if (r0.g == false) goto L99;
        Context r4 = GlobalInner.getInstance().getContext();
        k r8 = new k(r0);
        HashMap<String, Boolean> r9 = r0.l;
        if (r9 != null) goto L45;
    L47:
        l r5 = new l(r0, r8);
        String r10 = new s(r4).a;     // Catch: Throwable -> L50
    L105:
    L93:
        th = move-exception;
        th.printStackTrace();
    L95:
        r7 = r10;
    L97:
        if (TextUtils.isEmpty(r7) == true) goto L99;
        r5.a(r7, false);
        goto L99
    L52:
        if (TextUtils.isEmpty(r10) == true) goto L54;
        r5.a(r10, false);     // Catch: Throwable -> L93
        goto L99
    L54:
        String r1 = Build.MANUFACTURER;     // Catch: Throwable -> L93
        if (TextUtils.isEmpty(r1) == true) goto L95;
        String r6 = r1.toUpperCase();     // Catch: Throwable -> L93
        if (Arrays.asList(new String[]{"ASUS", "HUAWEI", "OPPO", "ONEPLUS", "ZTE", "FERRMEOS", "SSUI", "SAMSUNG", "MEIZU", "MOTOLORA", "LENOVO"}).contains(r6) == false) goto L60;
        f.h(new f(new r(r5, r6, r4), "\u200bcom.tp.adx.open.InnerSdk", "com.tp.adx.open.InnerSdk#initSdk"), "\u200bcom.tp.adx.open.InnerSdk").start();     // Catch: Throwable -> L93
        goto L95
    L60:
        String r11 = null;
        if ("VIVO".equals(r6) == false) goto L74;
        Uri r12 = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID");     // Catch: Throwable -> L69 Exception -> L71
        Cursor r13 = r4.getContentResolver().query(r12, null, null, null, null);     // Catch: Throwable -> L69 Exception -> L71
        if (r13 == null) goto L70;
        if (r13.moveToNext() == false) goto L67;
        r11 = r13.getString(r13.getColumnIndex("value"));     // Catch: Throwable -> L69 Exception -> L71
    L67:
        r13.close();     // Catch: Throwable -> L69 Exception -> L71
    L71:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L93
    L70:
        r7 = r11;
        goto L97
    L74:
        if ("NUBIA".equals(r6) == false) goto L95;
        Uri r14 = Uri.parse("content://cn.nubia.identity/identity");     // Catch: Throwable -> L89 Exception -> L90
        if (PrivacyDataInfo.getInstance().getOSVersion() <= 17) goto L82;
        ContentProviderClient r15 = r4.getContentResolver().acquireContentProviderClient(r14);     // Catch: Throwable -> L89 Exception -> L90
        Bundle r16 = r15.call("getOAID", null, null);     // Catch: Throwable -> L89 Exception -> L90
        if (PrivacyDataInfo.getInstance().getOSVersion() < 24) goto L81;
        v.a(r15);     // Catch: Throwable -> L89 Exception -> L90
    L83:
        int r17 = -1;
        if (r16 == null) goto L86;
        r17 = r16.getInt("code", -1);     // Catch: Throwable -> L89 Exception -> L90
    L86:
        if (r17 != 0) goto L97;
        r7 = r16.getString("id");     // Catch: Throwable -> L89 Exception -> L90
        goto L97
    L81:
        r15.release();     // Catch: Throwable -> L89 Exception -> L90
        goto L83
    L82:
        r16 = r4.getContentResolver().call(r14, "getOAID", null, null);     // Catch: Throwable -> L89 Exception -> L90
    L90:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L93
    L50:
        r10 = "";
        goto L105
    L45:
        if (r9.containsKey("device_oaid") == false) goto L47;
    L16:
        if (TextUtils.isEmpty(r0.e) == false) goto L33;
        Context r18 = GlobalInner.getInstance().getContext();
        i r19 = new i(r0);
        HashMap<String, Boolean> r24 = r0.l;
        if (r24 == null) goto L23;
        if (r24.containsKey("gaid") == true) goto L33;
    L23:
        if (r0.i == true) goto L25;
    L32:
        r19.a("", false);
        goto L33
    L25:
        if (r0.j == true) goto L32;
        HashMap<String, Boolean> r25 = r0.l;
        if (r25 != null) goto L29;
    L31:
        f.h(new f(new j(r0, r18, r19), "\u200bcom.tp.adx.open.InnerSdk", "com.tp.adx.open.InnerSdk#initSdk"), "\u200bcom.tp.adx.open.InnerSdk").start();
        goto L33
    L29:
        if (r25.containsKey("gaid") == false) goto L31;
        goto L31
    }

    public static boolean isJumpWebViewOutSide() {
        return a;
    }

    public static void setGDPRChild(Context r1, boolean r2) {
        GlobalInner.getInstance().refreshContext(r1);
        m.c().j = r2;
    }

    public static void setGDPRDataCollection(Context r1, boolean r2) {
        GlobalInner.getInstance().refreshContext(r1);
        m.c().i = r2;
    }

    public static void setInnerEventPushListener(InnerEventPushListener r0) {
        InnerSendEventMessage.setInnerEventPushListener(r0);
    }

    public static void setJumpWebViewOutSide(boolean r0) {
        a = r0;
    }

    public static void setOpenPersonalizedAd(Context r1, boolean r2) {
        GlobalInner.getInstance().refreshContext(r1);
        m.c().g = r2;
    }

    public static void setOtherSDKUUId(Context r1, String r2) {
        GlobalInner.getInstance().refreshContext(r1);
        m.c().k = r2;
    }

    public static void setOtherSDKVersion(Context r1, String r2) {
        GlobalInner.getInstance().refreshContext(r1);
        m.c().d = r2;
    }
}
