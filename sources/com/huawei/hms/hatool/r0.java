package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.keystore.aes.AesGcmKS;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class r0 {
    public static void a(String r4, String r5) {
        String r6 = "{url}/getPublicKey?keytype=2".replace("{url}", c.f(r4, r5));
        String r1 = b.f();
        HashMap r2 = new HashMap();
        r2.put("App-Id", r1);
        b0 r7 = a0.a(r6, new byte[0], r2);     // Catch: Exception -> L5
    L7:
        if (r7 != null) goto L9;
        String r8 = "get pubKey response is null";
    L15:
        y.e("GetPublicKey", r8);
        return;
    L9:
        if (r7.b() == 200) goto L11;
        r8 = "get pubKey fail HttpCode :" + r7.b();
        goto L15
    L11:
        if (TextUtils.isEmpty(r7.a()) == true) goto L19;
        c(r7.a(), r5);
        return;
    L19:
        return;
    L5:
        e = move-exception;
        y.e("GetPublicKey", "get pubKey response Exception :" + e.getMessage());
        r7 = null;
        goto L7
    }

    public static boolean a() {
        String r0 = b.a();
        if (TextUtils.isEmpty(r0) == false) goto L5;
        r0 = g0.a(b.i(), "Privacy_MY", "public_key_time_interval", "");
        b.f(r0);
    L5:
        String r1 = b.m();
        if (TextUtils.isEmpty(r1) == false) goto L9;
        r1 = g0.a(b.i(), "Privacy_MY", "public_key_time_last", "");
        b.c(r1);
    L9:
        if (TextUtils.isEmpty(r0) == false) goto L11;
        return true;
    L11:
        if (TextUtils.isEmpty(r1) == true) goto L23;
        if ((System.currentTimeMillis() - Long.parseLong(r1)) > Integer.parseInt(r0)) goto L25;
        return false;
    L25:
        return true;
    L17:
        e = move-exception;
        y.e("GetPublicKey", "checkCachePubKey NumberFormatException :" + e.getMessage());
        return true;
    L23:
        return true;
    }

    public static String b(String r6, String r7) {
        String r0 = b.c();
        if (TextUtils.isEmpty(r0) == false) goto L6;
        r0 = g0.a(b.i(), "Privacy_MY", "public_key_version", "");
        b.g(r0);
    L6:
        if ("maint".equals(r7) == false) goto L10;
        String r1 = b.n();
        if (TextUtils.isEmpty(r1) == false) goto L14;
        r1 = AesGcmKS.decrypt("HiAnalytics_Sdk_Public_Sp_Key", g0.a(b.i(), "Privacy_MY", "public_key_maint", ""));
        b.d(r1);
    L14:
        if (TextUtils.isEmpty(r1) == false) goto L16;
    L21:
        m0 r2 = new m0(r6, r7);
        o0.a().a(r2);
        return null;
    L16:
        if (TextUtils.isEmpty(r0) == true) goto L21;
        if (a() == true) goto L21;
        return r1;
    L10:
        r1 = b.o();
        if (TextUtils.isEmpty(r1) == false) goto L14;
        r1 = AesGcmKS.decrypt("HiAnalytics_Sdk_Public_Sp_Key", g0.a(b.i(), "Privacy_MY", "public_key_oper", ""));
        b.e(r1);
        goto L14
    }

    public static void c(String r8, String r9) {
        JSONObject r1 = new JSONObject(r8);     // Catch: JSONException -> L9
        String r10 = r1.optString("publicKey");     // Catch: JSONException -> L9
        String r2 = r1.optString("publicKeyOM");     // Catch: JSONException -> L9
        String r3 = r1.optString("pubkey_version");     // Catch: JSONException -> L9
        String r4 = System.currentTimeMillis() + "";     // Catch: JSONException -> L9
        String r5 = r1.optString("timeInterval");     // Catch: JSONException -> L9
        g0.b(b.i(), "Privacy_MY", "public_key_oper", AesGcmKS.encrypt("HiAnalytics_Sdk_Public_Sp_Key", r10));     // Catch: JSONException -> L9
        g0.b(b.i(), "Privacy_MY", "public_key_maint", AesGcmKS.encrypt("HiAnalytics_Sdk_Public_Sp_Key", r2));     // Catch: JSONException -> L9
        g0.b(b.i(), "Privacy_MY", "public_key_time_interval", r5);     // Catch: JSONException -> L9
        g0.b(b.i(), "Privacy_MY", "public_key_version", r3);     // Catch: JSONException -> L9
        g0.b(b.i(), "Privacy_MY", "public_key_time_last", r4);     // Catch: JSONException -> L9
        b.e(r10);     // Catch: JSONException -> L9
        b.d(r2);     // Catch: JSONException -> L9
        b.g(r3);     // Catch: JSONException -> L9
        b.c(r4);     // Catch: JSONException -> L9
        b.f(r5);     // Catch: JSONException -> L9
        return;
    L9:
        e = move-exception;
        y.e("GetPublicKey", "get pubKey parse json JSONException :" + e.getMessage());
    }
}
