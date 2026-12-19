package com.yy.mobile.framework.revenuesdk.baseapi.utils;

import android.text.TextUtils;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class c {
    public static String a(String r8) {
        String r4 = "";
        if (TextUtils.isEmpty(r8) == false) goto L12;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("PurchaseUtils", String.format(Locale.ENGLISH, "data parser success ---PayCallbackProxy data =%s , chorderId =%s", new Object[]{r8, r4}));
        return r4;
    L12:
        String r0 = new JSONObject(r8).getString("chOrderId");     // Catch: JSONException -> L8
        if (r0 == null) goto L10;
        r4 = r0;
    L8:
        e = move-exception;
        e.printStackTrace();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("PurchaseUtils", String.format(Locale.ENGLISH, "data parser fail --getCHOrderId--PayCallbackProxy data =%s , Exception=%s", new Object[]{r8, e.getMessage()}), new Object[0]);
        goto L10
    }

    public static String b(String r8) {
        String r4 = "";
        if (TextUtils.isEmpty(r8) == false) goto L16;
    L14:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("PurchaseUtils", String.format(Locale.ENGLISH, "data parser success ---getChOrderidByPayload data =%s , getPayLoad =%s", new Object[]{r8, r4}));
        return r4;
    L16:
        String r0 = new JSONObject(r8).getString("chOrderId");     // Catch: JSONException -> L12
        if (r0 != null) goto L7;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("PurchaseUtils", "data parser fail --getChOrderidByPayload =null ", new Object[0]);     // Catch: JSONException -> L12
        goto L14
    L7:
        if (r0.equals("") == true) goto L10;
        r4 = r0;
    L12:
        e = move-exception;
        e.printStackTrace();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("PurchaseUtils", String.format(Locale.ENGLISH, "data parser fail --getPayLoad--getChOrderidByPayload data:%s , Exception:%s", new Object[]{r8, e.getMessage()}), new Object[0]);
        goto L14
    }

    public static String c(String r8) {
        String r4 = "";
        if (TextUtils.isEmpty(r8) == false) goto L14;
    L12:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("PurchaseUtils", String.format(Locale.ENGLISH, "data parser success ---getChallengeExtension data =%s , purchaseTime =%s", new Object[]{r8, r4}));
        return r4;
    L14:
        String r0 = new JSONObject(r8).getString("riskData");     // Catch: JSONException -> L10
        if (r0 == null) goto L12;
        if (r0.equals("") == true) goto L12;
        r4 = new JSONObject(r0).getString("challengeExtension");     // Catch: JSONException -> L10
    L10:
        e = move-exception;
        e.printStackTrace();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("PurchaseUtils", String.format(Locale.ENGLISH, "data parser fail --getChallengeExtension--PayCallbackProxy data =%s , Exception =%s", new Object[]{r8, e.getMessage()}), new Object[0]);
        goto L12
    }

    public static String d(String r8) {
        if (TextUtils.isEmpty(r8) == false) goto L16;
    L14:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("PurchaseUtils", String.format(Locale.ENGLISH, "data parser result ---PayCallbackProxy data =%s , getPayLoad =%s", new Object[]{r8, ""}));
        return "";
    L16:
        String r0 = new JSONObject(r8).getString("developerPayload");     // Catch: JSONException -> L12
        if (r0 != null) goto L7;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("PurchaseUtils", "data parser fail --getPayLoad =null", new Object[0]);     // Catch: JSONException -> L12
        return "";
    L7:
        if (r0.equals("") == true) goto L10;
        return r0;
    L12:
        e = move-exception;
        e.printStackTrace();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("PurchaseUtils", String.format(Locale.ENGLISH, "data parser fail --getPayLoad--PayCallbackProxy data=%s , Exception =%s", new Object[]{r8, e.getMessage()}), new Object[0]);
        goto L14
    }

    public static String e(String r8) {
        String r4 = "";
        if (TextUtils.isEmpty(r8) == false) goto L12;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("PurchaseUtils", String.format(Locale.ENGLISH, "getGPOrderId success ---PayCallbackProxy data =%s , orderId =%s", new Object[]{r8, r4}));
        return r4;
    L12:
        String r0 = new JSONObject(r8).getString("orderId");     // Catch: JSONException -> L8
        if (r0 == null) goto L10;
        r4 = r0;
    L8:
        e = move-exception;
        e.printStackTrace();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("PurchaseUtils", String.format(Locale.ENGLISH, "data parser fail --getPurchaseTime--PayCallbackProxy data =%s, Exception =%s", new Object[]{r8, e.getMessage()}), new Object[0]);
        goto L10
    }

    public static String f(String r8) {
        String r4 = "";
        if (TextUtils.isEmpty(r8) == false) goto L12;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("PurchaseUtils", String.format(Locale.ENGLISH, "getProductId success ---PayCallbackProxy data=%s , orderId =%s", new Object[]{r8, r4}));
        return r4;
    L12:
        String r0 = new JSONObject(r8).getString("productId");     // Catch: JSONException -> L8
        if (r0 == null) goto L10;
        r4 = r0;
    L8:
        e = move-exception;
        e.printStackTrace();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("PurchaseUtils", String.format(Locale.ENGLISH, "data parser fail --productId--PayCallbackProxy data=%s , Exception =%s", new Object[]{r8, e.getMessage()}), new Object[0]);
        goto L10
    }

    public static long g(String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L11;
    L8:
        long r5 = 0;
    L9:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("PurchaseUtils", String.format(Locale.ENGLISH, "data parser success ---PayCallbackProxy data =%s , purchaseTime =%s", new Object[]{r7, Long.valueOf(r5)}));
        return r5;
    L11:
        r5 = new JSONObject(r7).getLong("purchaseTime");     // Catch: JSONException -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("PurchaseUtils", String.format(Locale.ENGLISH, "data parser fail --getPurchaseTime--PayCallbackProxy data=%s, Exception=%s", new Object[]{r7, e.getMessage()}), new Object[0]);
        goto L8
    }
}
