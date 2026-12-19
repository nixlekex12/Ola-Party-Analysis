package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@WorkerThread
public final class v extends ea {

    @Nullable
    public static String E;

    @NotNull
    public String A;

    @Nullable
    public String B;

    @Nullable
    public String C;

    @Nullable
    public Map<String, String> D;

    @NotNull
    public final x y;

    @Nullable
    public final ja z;

    public v(@Nullable String r12, @Nullable ce r13, @Nullable String r14, @NotNull x r15, @Nullable ja r16, @Nullable l5 r17, boolean r18) {
        Intrinsics.checkNotNullParameter(r15, "adPlacement");
        String r0 = E;
        if (r0 != null) goto L5;
        String r2 = r12;
    L6:
        super("POST", r2, r13, false, r17, "application/x-www-form-urlencoded", r18);
        this.y = r15;
        this.z = r16;
        this.A = "json";
        this.m = vc.b();
        Map<String, String> r1 = this.k;
        if (r1 == null) goto L18;
        r1.putAll(w3.a.c());
        String r3 = w0.a.a();
        if (r3 == null) goto L13;
        String r4 = r1.put("u-appIS", r3);
    L13:
        r1.put("client-request-id", g().d());
        if (r14 == null) goto L16;
        r1.put("u-appcache", r14);
    L16:
        r1.put("sdk-flavor", "row");
        return;
    L18:
        return;
    L5:
        E = r0;
        Unit r5 = Unit.a;
        r2 = r0;
        goto L6
    }

    @VisibleForTesting
    @NotNull
    public final JSONObject a(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "adType");
        if (Intrinsics.c(r7, "banner") == false) goto L7;
        return k5.c.b();
    L7:
        if (Intrinsics.c("audio", r7) == false) goto L21;
        j5 r8 = j5.c;
        JSONObject r0 = new JSONObject();
        if (r8.a() == 0) goto L11;
        r0.put("a-lastAudioPlayedTs", String.valueOf(r8.a()));
    L11:
        int r9 = r8.b;
        if (r9 <= 0) goto L14;
        r0.put("a-audioFreq", String.valueOf(r9));
    L14:
        Context r10 = vc.d();
        if (r10 == null) goto L19;
        int r11 = t6.b.a(r10, "audio_pref_file").a("user_mute_count", -1);
        if (r11 <= 0) goto L19;
        r0.put("a-umc", String.valueOf(r11));
    L19:
        return r0;
    L21:
        return new JSONObject();
    }

    @Override // com.inmobi.media.ea
    @WorkerThread
    public void f() {
        super.f();
        Map<String, String> r2 = this.k;
        if (r2 == null) goto L283;
        ge r3 = fe.a.a();
        String r4 = r3.a;
        if (r4 == null) goto L9;
        String r5 = r2.put("ufid", r4);
    L9:
        r2.put("is-unifid-service-used", String.valueOf(r3.b));
        r2.put("format", this.A);
        String r6 = this.B;
        if (r6 == null) goto L13;
        String r7 = r2.put("adtype", r6);
    L13:
        f7 r8 = f7.a;
        r2.putAll(r8.c());
        HashMap r9 = new HashMap();
        String r10 = "DENIED";
        if (r8.d() == true) goto L16;
    L18:
        Locale r11 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(r11, "ENGLISH");
        String r12 = r10.toLowerCase(r11);
        Intrinsics.checkNotNullExpressionValue(r12, "(this as java.lang.String).toLowerCase(locale)");
        r9.put("loc-consent-status", r12);
        r2.putAll(r9);
        lf r13 = lf.a;
        yc r14 = yc.a;
        String r15 = vc.a.h();
        boolean r16 = false;
        if (r15 != null) goto L21;
    L24:
        boolean r17 = true;
    L26:
        if (r17 == true) goto L28;
    L58:
        kf r18 = null;
    L59:
        HashMap r0 = new HashMap();
        if (r18 == null) goto L62;
        r0.put("c-ap-bssid", String.valueOf(r18.a));
    L62:
        r2.putAll(r0);
        yc r1 = yc.a;
        if (r1.c() == false) goto L67;
        List<kf> r19 = mf.f;
        if ((r19 instanceof ArrayList) == false) goto L67;
        ArrayList r20 = (ArrayList) r19;
    L68:
        HashMap r21 = new HashMap();
        if (r20 != null) goto L71;
    L77:
        r2.putAll(r21);
        i2 r22 = i2.a;
        r2.putAll(r22.a());
        String r23 = vc.a.h();
        if (r23 != null) goto L80;
    L83:
        boolean r24 = true;
    L85:
        if (r24 == true) goto L87;
    L122:
        h2 r25 = null;
    L123:
        HashMap r26 = new HashMap();
        if (r25 == null) goto L126;
        String r27 = r25.a().toString();
        Intrinsics.checkNotNullExpressionValue(r27, "cellTowerInfo.toJson().toString()");
        r26.put("c-sc", r27);
    L126:
        r2.putAll(r26);
        i2 r28 = i2.a;
        if (vc.q() == true) goto L129;
    L158:
        ArrayList r29 = new ArrayList();
    L159:
        HashMap r30 = new HashMap();
        if ((!r29.isEmpty()) == false) goto L162;
        JSONArray r31 = new JSONArray();
        r31.put(((h2) r29.get(r29.size() - 1)).a());
        String r32 = r31.toString();
        Intrinsics.checkNotNullExpressionValue(r32, "jsonArray.toString()");
        r30.put("v-sc", r32);
    L162:
        r2.putAll(r30);
        ja r33 = this.z;
        if (r33 == null) goto L169;
        Map<String, String> r34 = r33.a;
        if (r34 == null) goto L169;
        r2.putAll(r34);
    L169:
        HashMap r35 = new HashMap();
        r35.putAll(t2.b);
        r2.putAll(r35);
        String r36 = this.C;
        if (r36 == null) goto L174;
        String r37 = r2.put("p-keywords", r36);
    L174:
        if (Intrinsics.c("others", this.y.j()) == false) goto L176;
        String r38 = "M10N_CONTEXT_OTHER";
    L177:
        r2.put("m10n_context", r38);
        Map<String, String> r39 = this.y.f();
        if (r39 == null) goto L186;
        Iterator<Map.Entry<String, String>> r40 = r39.entrySet().iterator();
    L182:
        if (r40.hasNext() == false) goto L186;
        Map.Entry<String, String> r41 = r40.next();
        String r42 = r41.getKey();
        String r43 = r41.getValue();
        if (r2.containsKey(r42) == true) goto L182;
        r2.put(r42, r43);
    L186:
        Map<String, String> r44 = this.D;
        if (r44 == null) goto L191;
        r2.putAll(r44);
    L191:
        if (this.y.g() == Long.MIN_VALUE) goto L193;
        r2.put("im-plid", String.valueOf(this.y.g()));
    L193:
        r2.put("int-origin", this.y.h());
        u2.b r45 = u2.a;
        Config r46 = r45.a("signals", this.m, null);
        if ((r46 instanceof SignalsConfig) == false) goto L196;
        SignalsConfig r47 = (SignalsConfig) r46;
    L197:
        if (r47 != null) goto L199;
        JSONObject r48 = null;
    L200:
        if (r48 == null) goto L205;
        if (r48.length() <= 0) goto L205;
        String r49 = r48.toString();
        Intrinsics.checkNotNullExpressionValue(r49, "imExt.toString()");
        r2.put("im-ext", r49);
    L205:
        if (Build.VERSION.SDK_INT < 29) goto L210;
        String r50 = w3.a.e();
        if (r50 == null) goto L210;
        r2.put("d-device-gesture-margins", r50);
    L210:
        if (l3.a(vc.d()) == null) goto L223;
        String r51 = null;
        Config r52 = r45.a("ads", this.m, null);
        if ((r52 instanceof AdConfig) == false) goto L214;
        AdConfig r53 = (AdConfig) r52;
    L215:
        if (r53 != null) goto L218;
    L220:
        boolean r54 = false;
    L221:
        if (r54 == false) goto L224;
        boolean r55 = true;
    L225:
        r2.put("cct-enabled", String.valueOf(r55));
        c0 r56 = c0.a;
        if ((!r56.a().isEmpty()) == false) goto L228;
        String r57 = new JSONArray(r56.a()).toString();
        Intrinsics.checkNotNullExpressionValue(r57, "JSONArray(creativeIdList).toString()");
        r2.put("u-r-crid", r57);
    L228:
        String r58 = this.B;
        if (r58 != null) goto L232;
    L234:
        r2.putAll(lb.a.a());
        if (vc.d() == null) goto L256;
        Context r59 = vc.d();
        if (r59 != null) goto L240;
        String r60 = r51;
    L241:
        String r61 = Intrinsics.o(r60, "_preferences");
        if (r59 != null) goto L244;
        SharedPreferences r62 = r51;
    L246:
        if (r62 != null) goto L249;
    L251:
        if (r16 == false) goto L256;
        if (r62 != null) goto L254;
        String r63 = r51;
    L255:
        String r64 = String.valueOf(r63);
    L258:
        if (r2.a(r64) == false) goto L260;
        r2.put("gpp", r64);
    L260:
        u3 r65 = u3.a;
        p4.a(r2, r65.i());
        p4.a(r2, r65.k());
        p4.a(r2, r65.c());
        p4.a(r2, r65.f());
        p4.a(r2, r65.t());
        p4.a(r2, r65.d());
        p4.a(r2, r65.u());
        p4.a(r2, r65.g());
        p4.a(r2, r65.h());
        p4.a(r2, r65.b());
        p4.a(r2, r65.j());
        x0.a.a(r2);
        d3 r66 = d3.a;
        if (r66.g() == false) goto L263;
        r2.put("ik", d3.g);
        r2.put("c_data", r66.c());
        r2.put("aKV", Intrinsics.o("", Integer.valueOf(r66.b())));
    L263:
        JSONObject r67 = xc.a.a();
        if (r2.a(r67) == false) goto L282;
        String r68 = r67.toString();
        Intrinsics.checkNotNullExpressionValue(r68, "sData.toString()");
        r2.put("sData", r68);
        return;
    L282:
        return;
    L254:
        r63 = r62.getString("IABGPP_HDR_GppString", "");
        goto L255
    L249:
        if (r62.contains("IABGPP_HDR_GppString") != true) goto L251;
        r16 = true;
        goto L251
    L244:
        r62 = r59.getSharedPreferences(r61, 0);
        goto L246
    L240:
        r60 = r59.getPackageName();
    L256:
        r64 = "";
        goto L258
    L232:
        if (a(r58).length() <= 0) goto L234;
        String r69 = a(r58).toString();
        Intrinsics.checkNotNullExpressionValue(r69, "getAudioRequestParams(it).toString()");
        r2.put("audioObject", r69);
    L224:
        r55 = false;
        goto L225
    L218:
        if (r53.isCCTEnabled() != true) goto L220;
        r54 = true;
        goto L221
    L214:
        r53 = null;
        goto L215
    L223:
        r51 = null;
        goto L224
    L199:
        r48 = r47.getExt();
        goto L200
    L196:
        r47 = null;
        goto L197
    L176:
        r38 = "M10N_CONTEXT_ACTIVITY";
        goto L177
    L129:
        if (r28.b() == false) goto L158;
        if (r28.c() == false) goto L158;
        yc r70 = yc.a;
        String r71 = vc.a.h();
        if (r71 != null) goto L135;
    L138:
        boolean r72 = true;
    L139:
        if (r72 == false) goto L158;
        Context r73 = vc.d();
        if (r73 != null) goto L144;
        r29 = new ArrayList();
        goto L159
    L144:
        Object r74 = r73.getSystemService("phone");
        if (r74 == null) goto L157;
        TelephonyManager r75 = (TelephonyManager) r74;
        ArrayList r76 = new ArrayList();
        int[] r77 = r28.a(r75.getNetworkOperator());
        String r78 = String.valueOf(r77[0]);
        String r79 = String.valueOf(r77[1]);
        List<CellInfo> r80 = r75.getAllCellInfo();
        if (r80 == null) goto L155;
        Iterator<T> r81 = r80.iterator();
    L151:
        if (r81.hasNext() == false) goto L155;
        CellInfo r82 = (CellInfo) r81.next();
        if (r82.isRegistered() == true) goto L151;
        r76.add(new h2(r82, r78, r79, i2.a.a(r75)));
    L155:
        r29 = r76;
        goto L159
    L157:
        throw new NullPointerException("null cannot be cast to non-null type android.telephony.TelephonyManager");
    L135:
        if (r70.a(r71).isVisibleCellTowerEnabled() == true) goto L138;
        r72 = false;
        goto L139
    L87:
        if (r22.b() == false) goto L122;
        if (r22.c() == false) goto L122;
        Context r83 = vc.d();
        if (r83 == null) goto L122;
        Object r84 = r83.getSystemService("phone");
        if (r84 == null) goto L121;
        TelephonyManager r85 = (TelephonyManager) r84;
        int[] r86 = r22.a(r85.getNetworkOperator());
        String r110 = String.valueOf(r86[0]);
        String r111 = String.valueOf(r86[1]);
        List<CellInfo> r112 = r85.getAllCellInfo();
        if (r112 == null) goto L110;
        int r113 = r112.size() - 1;
        if (r113 < 0) goto L107;
        int r114 = 0;
    L101:
        int r87 = r114 + 1;
        CellInfo r115 = r112.get(r114);
        if (r115.isRegistered() == true) goto L108;
        if (r87 > r113) goto L108;
        r114 = r87;
    L108:
        if (r115 == null) goto L110;
        r25 = new h2(r115, r110, r111, r22.a(r85));
        goto L123
    L107:
        r115 = null;
    L110:
        CellLocation r88 = r85.getCellLocation();
        if (r88 == null) goto L122;
        if (r86[0] == (-1)) goto L122;
        h2 r89 = new h2();
        if ((r88 instanceof CdmaCellLocation) == false) goto L118;
        r89.b = Integer.MAX_VALUE;
        r89.c = r22.a(r85);
        CdmaCellLocation r90 = (CdmaCellLocation) r88;
        String r91 = r89.a(r110, r90.getSystemId(), r90.getNetworkId(), r90.getBaseStationId());
    L119:
        r89.a = r91;
        r25 = r89;
        goto L123
    L118:
        GsmCellLocation r92 = (GsmCellLocation) r88;
        r89.b = Integer.MAX_VALUE;
        r89.c = r22.a(r85);
        r91 = r89.a(r110, r111, r92.getLac(), r92.getCid(), r92.getPsc(), Integer.MAX_VALUE);
        goto L119
    L121:
        throw new NullPointerException("null cannot be cast to non-null type android.telephony.TelephonyManager");
    L80:
        if (r1.a(r23).isConnectedCellTowerEnabled() == true) goto L83;
        r24 = false;
        goto L85
    L71:
        if (r20.size() <= 0) goto L77;
        kf r93 = (kf) r20.get(r20.size() - 1);
        if (r93 != null) goto L75;
        Long r94 = null;
    L76:
        r21.put("v-ap-bssid", String.valueOf(r94));
        goto L77
    L75:
        r94 = Long.valueOf(r93.a);
    L67:
        r20 = null;
        goto L68
    L28:
        if (r13.a() == false) goto L58;
        boolean r95 = r13.a(r14.a().getWifiFlag());
        Context r96 = vc.d();
        if (r96 == null) goto L58;
        Object r97 = r96.getSystemService("wifi");     // Catch: Exception -> L55
        if (r97 == null) goto L54;
        WifiInfo r98 = ((WifiManager) r97).getConnectionInfo();     // Catch: Exception -> L55
        if (r98 == null) goto L58;
        String r99 = r98.getBSSID();     // Catch: Exception -> L55
        String r116 = r98.getSSID();     // Catch: Exception -> L55
        if (r99 == null) goto L58;
        if (r13.a(r95, r116) == true) goto L58;
        r18 = new kf();     // Catch: Exception -> L55
        r18.a = r13.a(r99);     // Catch: Exception -> L51
        if (r116 != null) goto L45;
    L49:
        r98.getRssi();     // Catch: Exception -> L51
        r98.getIpAddress();     // Catch: Exception -> L51
        goto L59
    L45:
        if (kotlin.text.h.P(r116, "\"", false, 2, null) == false) goto L49;
        if (kotlin.text.h.y(r116, "\"", false, 2, null) == false) goto L49;
        Intrinsics.checkNotNullExpressionValue(r116.substring(1, r116.length() - 1), "(this as java.lang.Strin…ing(startIndex, endIndex)");     // Catch: Exception -> L51
    L51:
        e = e;
    L57:
        w5.a.a(new g2(e));
        goto L59
    L54:
        throw new NullPointerException("null cannot be cast to non-null type android.net.wifi.WifiManager");     // Catch: Exception -> L55
    L55:
        e = e;
        r18 = null;
        goto L57
    L21:
        if (r14.a(r15).isConnectedWifiEnabled() == true) goto L24;
        r17 = false;
        goto L26
    L16:
        if (r8.e() == false) goto L18;
        r10 = "AUTHORISED";
        goto L18
    }

    @NotNull
    public final x g() {
        return this.y;
    }
}
