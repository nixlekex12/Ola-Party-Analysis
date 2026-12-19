package com.inmobi.media;

import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.unifiedId.InMobiUserDataModel;
import com.inmobi.unifiedId.InMobiUserDataTypes;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class he extends ic {
    public he(@NotNull String r11, @NotNull String r12, @Nullable ce r13, @Nullable String r14, int r15, int r16, @Nullable Map<String, String> r17, int r18) {
        Intrinsics.checkNotNullParameter(r11, "requestType");
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.Notification.URL);
        super(r11, r12, r13, r14, r15, r16, null, "application/x-www-form-urlencoded");
        a(r18);
    }

    @Override // com.inmobi.media.ic, com.inmobi.media.ea
    @WorkerThread
    public void f() {
        super.f();
        x4 r3 = x4.a;
        Intrinsics.o("prepare ", r3);
        HashMap<String, String> r4 = lb.a.a();
        Map<String, String> r5 = this.k;
        if (r5 == null) goto L10;
        r5.put("mk-version", wc.a());
        String r6 = w0.b;
        if (r6 == null) goto L9;
        String r7 = r5.put("bundle-id", r6);
    L9:
        r5.put("ua", vc.k());
        r5.put("ts", String.valueOf(System.currentTimeMillis()));
    L10:
        String r8 = this.m;
        if (r8 == null) goto L17;
        Map<String, String> r9 = this.k;
        if (r9 == null) goto L17;
        String r10 = r9.put("account_id", r8);
    L17:
        Boolean r11 = be.a.c();
        Map<String, String> r12 = this.k;
        if (r12 == null) goto L26;
        if (r11 == null) goto L24;
        String r13 = r11.toString();
        if (r13 == null) goto L24;
    L25:
        String r14 = r12.put("lat", r13);
    L24:
        r13 = "true";
    L26:
        String r15 = r4.get("u-age");
        if (r15 == null) goto L33;
        Map<String, String> r16 = this.k;
        if (r16 == null) goto L33;
        String r17 = r16.put("age", r15);
    L33:
        InMobiUserDataModel r18 = x4.b;
        if (r18 != null) goto L36;
        InMobiUserDataTypes r19 = null;
    L37:
        if (r19 == null) goto L43;
        Map<String, String> r20 = this.k;
        if (r20 == null) goto L43;
        String r21 = r20.put("email", String.valueOf(new m6().a(r19)));
    L43:
        InMobiUserDataModel r22 = x4.b;
        if (r22 != null) goto L46;
        InMobiUserDataTypes r23 = null;
    L47:
        if (r23 == null) goto L53;
        Map<String, String> r24 = this.k;
        if (r24 == null) goto L53;
        String r25 = r24.put("phone", String.valueOf(new m6().a(r23)));
    L53:
        JSONArray r26 = new JSONArray();
        JSONObject r27 = u5.b();
        if (r27 != null) goto L98;
    L59:
        boolean r28 = false;
    L60:
        if (r28 == false) goto L83;
        JSONArray r29 = r27.getJSONArray("ufids");     // Catch: JSONException -> L82
        int r110 = r29.length();     // Catch: JSONException -> L82
        if (r110 <= 0) goto L83;
        int r111 = 0;
    L64:
        int r112 = r111 + 1;     // Catch: JSONException -> L82
        if (r29.getJSONObject(r111).has("src") == false) goto L67;
        String r113 = r29.getJSONObject(r111).getString("src");     // Catch: JSONException -> L82
    L69:
        if (r29.getJSONObject(r111).has("signature") == false) goto L71;
        String r114 = r29.getJSONObject(r111).getString("signature");     // Catch: JSONException -> L82
    L73:
        if (System.currentTimeMillis() <= r29.getJSONObject(r111).getLong("expiry")) goto L75;
        boolean r30 = true;
    L76:
        if (r113 == null) goto L79;
        if (r114 == null) goto L79;
        JSONObject r115 = new JSONObject();     // Catch: JSONException -> L82
        r115.put("src", r113);     // Catch: JSONException -> L82
        r115.put("signature", r114);     // Catch: JSONException -> L82
        r115.put("expired", r30);     // Catch: JSONException -> L82
        r26.put(r115);     // Catch: JSONException -> L82
    L79:
        if (r112 >= r110) goto L83;
        r111 = r112;
        goto L64
    L75:
        r30 = false;
        goto L76
    L71:
        r114 = null;
        goto L73
    L67:
        r113 = null;
    L82:
        Objects.toString(r27);
    L83:
        Map<String, String> r1 = this.k;
        if (r1 == null) goto L87;
        String r2 = r26.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "ufids.toString()");
        String r31 = r1.put("ufids", r2);
    L87:
        InMobiUserDataModel r32 = x4.b;
        if (r32 != null) goto L90;
        HashMap<String, String> r33 = null;
    L91:
        if (r33 == null) goto L101;
        Map<String, String> r34 = this.k;
        if (r34 == null) goto L102;
        r34.putAll(r33);
        return;
    L102:
        return;
    L101:
        return;
    L90:
        r33 = r32.getExtras();
        goto L91
    L98:
        if (r27.has("ufids") != true) goto L59;
        r28 = true;
        goto L60
    L46:
        r23 = r3.a(r22.getPhoneNumber());
        goto L47
    L36:
        r19 = r3.a(r18.getEmailId());
        goto L37
    }
}
