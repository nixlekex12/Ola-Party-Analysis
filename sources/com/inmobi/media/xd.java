package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.annotation.UiThread;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class xd extends ea {

    @Nullable
    public String y;

    @Nullable
    public Map<String, String> z;

    public xd(@NotNull ce r11, @Nullable l5 r12) {
        Intrinsics.checkNotNullParameter(r11, "uidMap");
        super("POST", null, r11, false, r12, "application/x-www-form-urlencoded", false, 64);
        this.m = vc.b();
        e(true);
        d(true);
        a(vc.o());
    }

    @Override // com.inmobi.media.ea
    @UiThread
    public void f() {
        super.f();
        Map<String, String> r0 = this.k;
        if (r0 == null) goto L103;
        ge r1 = fe.a.a();
        String r2 = r1.a;
        if (r2 == null) goto L9;
        String r3 = r0.put("ufid", r2);
    L9:
        r0.put("is-unifid-service-used", String.valueOf(r1.b));
        r0.putAll(f7.a.c());
        r0.putAll(d5.a.a());
        r0.put("d-media-volume", String.valueOf(u3.a.a(vc.d(), this.o)));
        d(r0);
        String r4 = this.y;
        if (r4 == null) goto L13;
        String r5 = r0.put("p-keywords", r4);
    L13:
        HashMap r6 = new HashMap();
        r6.putAll(t2.b);
        r0.putAll(r6);
        Map<String, String> r7 = this.z;
        if (r7 == null) goto L22;
        Iterator<Map.Entry<String, String>> r8 = r7.entrySet().iterator();
    L18:
        if (r8.hasNext() == false) goto L22;
        Map.Entry<String, String> r9 = r8.next();
        if (r0.containsKey(r9.getKey()) == true) goto L18;
        r0.put(r9.getKey(), r9.getValue());
    L22:
        u2.b r10 = u2.a;
        String r11 = null;
        Config r12 = r10.a("signals", this.m, null);
        if ((r12 instanceof SignalsConfig) == false) goto L25;
        SignalsConfig r13 = (SignalsConfig) r12;
    L26:
        if (r13 != null) goto L28;
        JSONObject r14 = null;
    L30:
        if (r2.a(r14) == false) goto L33;
        r0.put("im-ext", String.valueOf(r14));
    L33:
        if (Build.VERSION.SDK_INT < 29) goto L38;
        String r15 = w3.a.e();
        if (r15 == null) goto L38;
        String r16 = r0.put("d-device-gesture-margins", r15);
    L38:
        Config r17 = r10.a("ads", this.m, null);
        if ((r17 instanceof AdConfig) == false) goto L41;
        AdConfig r18 = (AdConfig) r17;
    L42:
        boolean r19 = false;
        if (r18 != null) goto L46;
    L48:
        boolean r20 = false;
    L49:
        if (r20 == true) goto L51;
    L53:
        boolean r21 = false;
    L54:
        r0.put("cct-enabled", String.valueOf(r21));
        r0.putAll(lb.a.a());
        if (vc.d() == null) goto L76;
        Context r22 = vc.d();
        if (r22 != null) goto L60;
        String r23 = null;
    L61:
        String r24 = Intrinsics.o(r23, "_preferences");
        if (r22 != null) goto L64;
        SharedPreferences r25 = null;
    L66:
        if (r25 != null) goto L69;
    L71:
        if (r19 == false) goto L76;
        if (r25 == null) goto L75;
        r11 = r25.getString("IABGPP_HDR_GppString", "");
    L75:
        String r26 = String.valueOf(r11);
    L78:
        if (r2.a(r26) == false) goto L80;
        r0.put("gpp", r26);
    L80:
        r0.putAll(w3.a.c());
        r0.putAll(i2.a.a());
        Context r27 = vc.d();
        if (r27 != null) goto L83;
        Map<? extends String, ? extends String> r28 = kotlin.collections.j0.h();
    L84:
        r0.putAll(r28);
        c0 r29 = c0.a;
        if ((!r29.a().isEmpty()) == false) goto L87;
        String r30 = new JSONArray(r29.a()).toString();
        Intrinsics.checkNotNullExpressionValue(r30, "JSONArray(creativeIdList).toString()");
        r0.put("u-r-crid", r30);
    L87:
        JSONObject r31 = k5.c.b();
        if (r31.length() <= 0) goto L90;
        String r32 = r31.toString();
        Intrinsics.checkNotNullExpressionValue(r32, "audioObject.toString()");
        r0.put("audioObject", r32);
    L90:
        u3 r33 = u3.a;
        p4.a(r0, r33.i());
        p4.a(r0, r33.k());
        p4.a(r0, r33.c());
        p4.a(r0, r33.f());
        p4.a(r0, r33.t());
        p4.a(r0, r33.d());
        p4.a(r0, r33.u());
        p4.a(r0, r33.g());
        p4.a(r0, r33.h());
        p4.a(r0, r33.b());
        p4.a(r0, r33.j());
        x0.a.a(r0);
        d3 r34 = d3.a;
        if (r34.g() == false) goto L93;
        r0.put("ik", d3.g);
        r0.put("c_data", r34.c());
        r0.put("aKV", Intrinsics.o("", Integer.valueOf(r34.b())));
    L93:
        JSONObject r35 = xc.a.a();
        if (r2.a(r35) == false) goto L102;
        String r36 = r35.toString();
        Intrinsics.checkNotNullExpressionValue(r36, "sData.toString()");
        r0.put("sData", r36);
        return;
    L102:
        return;
    L83:
        r28 = new ka(r27, this.e).a().a;
        goto L84
    L69:
        if (r25.contains("IABGPP_HDR_GppString") != true) goto L71;
        r19 = true;
        goto L71
    L64:
        r25 = r22.getSharedPreferences(r24, 0);
        goto L66
    L60:
        r23 = r22.getPackageName();
    L76:
        r26 = "";
        goto L78
    L51:
        if (l3.a(vc.d()) == null) goto L53;
        r21 = true;
        goto L54
    L46:
        if (r18.isCCTEnabled() != true) goto L48;
        r20 = true;
        goto L49
    L41:
        r18 = null;
        goto L42
    L28:
        r14 = r13.getExt();
        goto L30
    L25:
        r13 = null;
        goto L26
    }
}
