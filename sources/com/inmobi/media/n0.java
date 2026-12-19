package com.inmobi.media;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.UiThread;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.tradplus.ads.inmobix.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class n0 {

    @NotNull
    public final a a;

    @NotNull
    public final nd b;

    @NotNull
    public final x c;
    public final String d;
    public long e;

    @Nullable
    public l5 f;

    @NotNull
    public final c g;

    @NotNull
    public final d1 h;

    public interface a {
        @UiThread
        void a(@NotNull x r1, boolean r2, short r3);

        void d();
    }

    public static final class b implements d1 {
        public final /* synthetic */ n0 a;

        public b(n0 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.d1
        public void a(@NotNull g r12) {
            Intrinsics.checkNotNullParameter(r12, "assetBatch");
            n0 r0 = this.a;
            l5 r1 = r0.f;
            if (r1 == null) goto L6;
            String r2 = r0.d;
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");
            r1.c(r2, Intrinsics.o("onAssetsFetchSuccess of batch ", r12));
        L6:
            Set<pb> r3 = r12.h;
            Iterator<f> r13 = r12.g.iterator();
        L8:
            if (r13.hasNext() == false) goto L37;
            f r4 = r13.next();
            if (r4.i == true) goto L8;
            this.a.getClass();
            Iterator<pb> r5 = r3.iterator();
        L12:
            String r7 = "";
            if (r5.hasNext() == false) goto L23;
            pb r6 = r5.next();
            if (Intrinsics.c(r6.b, r4.b) == false) goto L12;
            byte r8 = r6.a;
            if (r8 != 2) goto L19;
            r7 = "image";
            goto L23
        L19:
            if (r8 != 1) goto L21;
            r7 = "gif";
            goto L23
        L21:
            if (r8 != 0) goto L23;
            r7 = "video";
        L23:
            Pair[] r9 = new Pair[4];
            r9[0] = kotlin.o.a("latency", Long.valueOf(r4.k));
            long r10 = 0;
            String r11 = Uri.parse(r4.c).getPath();     // Catch: Exception -> L31
            if (r11 == null) goto L32;
            File r14 = new File(r11);     // Catch: Exception -> L31
            if (r14.exists() == false) goto L32;
            r10 = r14.length();     // Catch: Exception -> L31
        L32:
            r9[1] = kotlin.o.a("size", Float.valueOf((r10 * 1.0f) / Segment.SHARE_MINIMUM));
            r9[2] = kotlin.o.a("assetType", r7);
            r9[3] = kotlin.o.a("networkType", u3.q());
            Map<String, Object> r15 = kotlin.collections.j0.m(r9);
            String r16 = this.a.c.b();
            if (r16 == null) goto L36;
            r15.put("adType", r16);
        L36:
            this.a.b.a("AssetDownloaded", r15);
        L31:
            Intrinsics.checkNotNullExpressionValue("r4", "TAG");
            goto L32
        L37:
            n0 r17 = this.a;
            l5 r18 = r17.f;
            if (r18 == null) goto L52;
            String r19 = r17.d;
            Intrinsics.checkNotNullExpressionValue(r19, "TAG");
            r18.c(r19, "Notifying ad unit with placement ID (" + this.a.c + ')');
            return;
        }

        @Override // com.inmobi.media.d1
        public void a(@NotNull g r3, byte r4) {
            Intrinsics.checkNotNullParameter(r3, "assetBatch");
            n0 r5 = this.a;
            l5 r0 = r5.f;
            if (r0 == null) goto L7;
            String r6 = r5.d;
            Intrinsics.checkNotNullExpressionValue(r6, "TAG");
            r0.b(r6, Intrinsics.o("onAssetsFetchFailure of batch ", r3));
            return;
        }
    }

    public static final class c implements d1 {
        public final /* synthetic */ n0 a;

        public c(n0 r1) {
            this.a = r1;
        }

        public static final void a(n0 r3) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            r3.a.a(r3.c, true, 0);
        }

        public static final void a(n0 r3, byte r4) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            a r0 = r3.a;
            x r5 = r3.c;
            short r1 = 5;
            if (r4 != 1) goto L6;
            r1 = 78;
        L26:
            r0.a(r5, false, r1);
            return;
        L6:
            if (r4 != 2) goto L9;
            r1 = 79;
            goto L26
        L9:
            if (r4 != 3) goto L12;
            r1 = 80;
            goto L26
        L12:
            if (r4 != 4) goto L14;
            r1 = 81;
            goto L26
        L14:
            if (r4 == 5) goto L26;
            if (r4 != 6) goto L20;
            r1 = 77;
            goto L26
        L20:
            if (r4 != 7) goto L23;
            r1 = 31;
            goto L26
        L23:
            if (r4 != 8) goto L25;
            r1 = 27;
            goto L26
        L25:
            r1 = 82;
            goto L26
        }

        @Override // com.inmobi.media.d1
        public void a(@NotNull g r4) {
            Intrinsics.checkNotNullParameter(r4, "assetBatch");
            this.a.h.a(r4);
            n0 r5 = this.a;
            l5 r0 = r5.f;
            if (r0 == null) goto L6;
            String r6 = r5.d;
            Intrinsics.checkNotNullExpressionValue(r6, "TAG");
            r0.c(r6, "Notifying ad unit with placement ID (" + this.a.c + ')');
        L6:
            Handler r7 = new Handler(Looper.getMainLooper());
            final n0 r1 = this.a;
            r7.post(new ci(r1));
        }

        @Override // com.inmobi.media.d1
        public void a(@NotNull g r4, final byte r5) {
            Intrinsics.checkNotNullParameter(r4, "assetBatch");
            this.a.h.a(r4, r5);
            n0 r6 = this.a;
            l5 r0 = r6.f;
            if (r0 == null) goto L6;
            String r7 = r6.d;
            Intrinsics.checkNotNullExpressionValue(r7, "TAG");
            r0.b(r7, "Notifying failure  to ad unit with placement ID (" + this.a.c + ')');
        L6:
            Handler r8 = new Handler(Looper.getMainLooper());
            final n0 r1 = this.a;
            r8.post(new di(r1, r5));
        }
    }

    public n0(@NotNull a r2, @NotNull nd r3, @NotNull x r4) {
        Intrinsics.checkNotNullParameter(r2, "mAdStoreListener");
        Intrinsics.checkNotNullParameter(r3, "mTelemetryListener");
        Intrinsics.checkNotNullParameter(r4, "mAdPlacement");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = n0.class.getSimpleName();
        this.g = new c(this);
        this.h = new b(this);
    }

    @Nullable
    public final m0 a(@NotNull v r8, @Nullable Integer r9) throws o {
        Intrinsics.checkNotNullParameter(r8, "networkRequest");
        if (r9 != null) goto L5;
    L12:
        if (r8 == null) goto L17;
        Map<String, String> r10 = r8.D;
        if (r10 != null) goto L16;
        r10 = new HashMap();
    L16:
        r8.D = r10;
    L17:
        this.e = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNullParameter(r8, "mAdNetworkRequest");
        String r11 = u.class.getSimpleName();
        Intrinsics.checkNotNullParameter(r8, "mRequest");     // Catch: Exception -> L29
        fa r4 = r8.b();     // Catch: Exception -> L29
        w r5 = new w(r8, r4);     // Catch: Exception -> L29
    L27:
        e = e;
    L31:
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        Intrinsics.o("Ad fetch encountered an unexpected error: ", e.getMessage());
    L32:
        if (r5 != null) goto L34;
        ca r12 = null;
    L36:
        if (r5 == null) goto L53;
        if (r12 != null) goto L48;
        Intrinsics.checkNotNullParameter(r5, "adNetworkResponse");
        this.a.d();
        return a(new JSONObject(r5.a.b()));
    L41:
        e = move-exception;
        a(kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", (short) 2113)}));
        l5 r13 = this.f;
        if (r13 == null) goto L47;
        String r1 = this.d;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r13.a(r1, "Error while parsing ad response.", e);
    L47:
        throw new o(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 0);
    L48:
        a(kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", r12.a.toString())}));
        InMobiAdRequestStatus r14 = r5.b;
        if (r14 != null) goto L52;
        return null;
    L52:
        throw new o(r14, 0);
    L53:
        a(kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", (short) 2108)}));
        throw new o(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 0);
    L34:
        r12 = r5.a.c;
        goto L36
    L20:
        if (r4.d() == false) goto L32;
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");     // Catch: Exception -> L27
        ca r6 = r4.c;     // Catch: Exception -> L27
        if (r6 != null) goto L24;
        String r7 = null;
    L25:
        Intrinsics.o("Ad fetch failed: ", r7);     // Catch: Exception -> L27
        goto L32
    L24:
        r7 = r6.b;     // Catch: Exception -> L27
    L29:
        e = e;
        r5 = null;
        goto L31
    L5:
        if ((SystemClock.elapsedRealtime() - this.e) >= (r9.intValue() * 1000)) goto L7;
        boolean r15 = true;
    L8:
        if (r15 == false) goto L12;
        throw new o(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST), 2009);
    L7:
        r15 = false;
        goto L8
    }

    public final m0 a(JSONObject r30) throws o {
        String r6 = "errorCode";
        String r7 = "requestId";
        l5 r0 = this.f;     // Catch: JSONException -> L143
        if (r0 == null) goto L7;
        String r11 = this.d;     // Catch: JSONException -> L143
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");     // Catch: JSONException -> L143
        r0.a(r11, Intrinsics.o("response - ", r30));     // Catch: JSONException -> L143
    L7:
        JSONObject r1 = r30.getJSONArray("adSets").getJSONObject(0);     // Catch: JSONException -> L143
        l5 r12 = this.f;     // Catch: JSONException -> L143
        if (r12 == null) goto L11;
        String r13 = r30.optString("requestId");     // Catch: JSONException -> L143
        Intrinsics.checkNotNullExpressionValue(r13, "jsonResponse.optString(REQUEST_ID)");     // Catch: JSONException -> L143
        r12.d("requestID", r13);     // Catch: JSONException -> L143
    L11:
        l5 r14 = this.f;     // Catch: JSONException -> L143
        if (r14 == null) goto L15;
        String r15 = r30.optString("placementId");     // Catch: JSONException -> L143
        Intrinsics.checkNotNullExpressionValue(r15, "jsonResponse.optString(PLACEMENT_ID)");     // Catch: JSONException -> L143
        r14.d("placementID", r15);     // Catch: JSONException -> L143
    L15:
        l5 r16 = this.f;     // Catch: JSONException -> L143
        if (r16 == null) goto L19;
        r16.d("adType", String.valueOf(this.c.b()));     // Catch: JSONException -> L143
    L19:
        l5 r17 = this.f;     // Catch: JSONException -> L143
        if (r17 == null) goto L23;
        r17.d("placementType", String.valueOf(this.c.m()));     // Catch: JSONException -> L143
    L23:
        l5 r18 = this.f;     // Catch: JSONException -> L143
        if (r18 == null) goto L27;
        r18.d("bundleID", String.valueOf(w0.b));     // Catch: JSONException -> L143
    L27:
        l5 r19 = this.f;     // Catch: JSONException -> L143
        if (r19 == null) goto L31;
        r19.d("deviceOSVersion", u3.a.c().getSecond());     // Catch: JSONException -> L143
    L31:
        l5 r110 = this.f;     // Catch: JSONException -> L143
        if (r110 == null) goto L35;
        r110.d("networkType", u3.q());     // Catch: JSONException -> L143
    L35:
        l5 r111 = this.f;     // Catch: JSONException -> L143
        if (r111 == null) goto L39;
        String r112 = Build.MODEL;     // Catch: JSONException -> L143
        Intrinsics.checkNotNullExpressionValue(r112, "MODEL");     // Catch: JSONException -> L143
        r111.d("deviceModel", r112);     // Catch: JSONException -> L143
    L39:
        l5 r113 = this.f;     // Catch: JSONException -> L143
        if (r113 == null) goto L43;
        r113.d("publisherID", String.valueOf(vc.b()));     // Catch: JSONException -> L143
    L43:
        l5 r114 = this.f;     // Catch: JSONException -> L143
        if (r114 == null) goto L48;
        r114.d("sdkAdPod", String.valueOf(r1.optBoolean("isPod")));     // Catch: JSONException -> L143
    L48:
        l5 r115 = this.f;     // Catch: JSONException -> L143
        if (r115 == null) goto L52;
        r115.d("sdkVersion", BuildConfig.NETWORK_VERSION);     // Catch: JSONException -> L143
    L52:
        l5 r116 = this.f;     // Catch: JSONException -> L143
        if (r116 == null) goto L56;
        r116.d("tpName", String.valueOf(wc.d()));     // Catch: JSONException -> L143
    L56:
        l5 r117 = this.f;     // Catch: JSONException -> L143
        if (r117 == null) goto L60;
        r117.d("tpVersion", String.valueOf(wc.f()));     // Catch: JSONException -> L143
    L60:
        l5 r118 = this.f;     // Catch: JSONException -> L143
        if (r118 == null) goto L64;
        r118.d("source", "sdk_android");     // Catch: JSONException -> L143
    L64:
        l5 r119 = this.f;     // Catch: JSONException -> L143
        if (r119 == null) goto L68;
        r119.d("mkVersion", wc.a());     // Catch: JSONException -> L143
    L68:
        l5 r120 = this.f;     // Catch: JSONException -> L143
        if (r120 == null) goto L72;
        r120.d("isServerSideLogging", String.valueOf(r1.optBoolean("logEnabled", false)));     // Catch: JSONException -> L143
    L72:
        l5 r121 = this.f;     // Catch: JSONException -> L143
        if (r121 == null) goto L76;
        String r122 = r1.optString("transactionId", "Not Set");     // Catch: JSONException -> L143
        Intrinsics.checkNotNullExpressionValue(r122, "adSets.optString(TRANSACTION_ID, \"Not Set\")");     // Catch: JSONException -> L143
        r121.d("transactionID", r122);     // Catch: JSONException -> L143
    L76:
        l5 r123 = this.f;     // Catch: JSONException -> L143
        if (r123 == null) goto L80;
        r123.d("webViewUserAgent", vc.k());     // Catch: JSONException -> L143
    L80:
        String r124 = a();     // Catch: JSONException -> L143
        if (r124 == null) goto L87;
        l5 r125 = this.f;     // Catch: JSONException -> L143
        if (r125 == null) goto L87;
        r125.d("configData", r124);     // Catch: JSONException -> L143
    L87:
        String r126 = "adType";
        if (r1.optBoolean("isPod") == true) goto L242;
        Object r26 = "networkType";
        String r27 = "errorCode";
        String r28 = "requestId";
        if (r1.has("ads") == true) goto L126;
    L136:
        l5 r2 = this.f;     // Catch: JSONException -> L141
        if (r2 == null) goto L244;
        String r3 = this.d;     // Catch: JSONException -> L141
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");     // Catch: JSONException -> L141
    L118:
        r2.b(r3, "no ads. cannot update vitals");     // Catch: JSONException -> L141
    L244:
        boolean r4 = r30.getJSONArray("adSets").getJSONObject(0).optBoolean("logEnabled", false);     // Catch: JSONException -> L159
        l5 r5 = this.f;     // Catch: JSONException -> L159
        if (r5 == null) goto L154;
        String r8 = this.d;     // Catch: JSONException -> L159
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");     // Catch: JSONException -> L159
        r5.c(r8, Intrinsics.o("server side logger lever - ", Boolean.valueOf(r4)));     // Catch: JSONException -> L159
    L154:
        l5 r9 = this.f;     // Catch: JSONException -> L159
        if (r9 == null) goto L168;
        r9.a(r4);     // Catch: JSONException -> L159
    L168:
        m0 r10 = null;
        l5 r20 = this.f;     // Catch: JSONException -> L209
        if (r20 == null) goto L173;
        String r21 = this.d;     // Catch: JSONException -> L209
        Intrinsics.checkNotNullExpressionValue(r21, "TAG");     // Catch: JSONException -> L209
        r20.a(r21, "parseAdResponse called");     // Catch: JSONException -> L209
    L173:
        JSONArray r22 = r30.getJSONArray("adSets");     // Catch: JSONException -> L209
        String r23 = r28;
        String r24 = r30.getString(r23);     // Catch: JSONException -> L209
        if (r22.length() == 0) goto L193;
        l5 r25 = this.f;     // Catch: JSONException -> L209
        if (r25 == null) goto L180;
        String r29 = this.d;     // Catch: JSONException -> L209
        Intrinsics.checkNotNullExpressionValue(r29, "TAG");     // Catch: JSONException -> L209
        r25.c(r29, "parseAdResponse responses available");     // Catch: JSONException -> L209
    L180:
        if (this.c.b() == null) goto L182;
        m0.a r127 = m0.Companion;     // Catch: JSONException -> L209
        JSONObject r31 = r22.getJSONObject(0);     // Catch: JSONException -> L209
        Intrinsics.checkNotNullExpressionValue(r31, "adResponses.getJSONObject(0)");     // Catch: JSONException -> L209
        long r128 = this.c.l();     // Catch: JSONException -> L209
        String r210 = this.c.b();     // Catch: JSONException -> L209
        Intrinsics.checkNotNullExpressionValue(r24, r23);     // Catch: JSONException -> L209
        m0 r32 = r127.a(r31, r128, r210, r24, this.f);     // Catch: JSONException -> L209
    L183:
        if (r32 == null) goto L185;
        r10 = r32;
        r24 = r27;
    L215:
        if (r10 != null) goto L223;
        l5 r33 = this.f;
        if (r33 == null) goto L220;
        String r34 = this.d;
        Intrinsics.checkNotNullExpressionValue(r34, "TAG");
        r33.b(r34, Intrinsics.o("Could not parse ad response:", r30));
    L220:
        a(kotlin.collections.j0.m(new Pair[]{kotlin.o.a(r24, (short) 2115)}));
        throw new o(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 0);
    L223:
        if (r10.m() == true) goto L225;
        a(r10.o());
    L241:
        return r10;
    L225:
        if (r10.p() != null) goto L232;
        Map<String, Object> r35 = kotlin.collections.j0.m(new Pair[]{kotlin.o.a(r24, (short) 2116)});
        Boolean r36 = r10.o();
        if (r36 == null) goto L230;
        r35.put("isRewarded", Boolean.valueOf(r36.booleanValue()));
    L230:
        a(r35);
        throw new o(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 0);
    L232:
        a(r10.o());
        l5 r37 = this.f;
        if (r37 == null) goto L236;
        String r38 = this.d;
        Intrinsics.checkNotNullExpressionValue(r38, "TAG");
        r37.c(r38, "==== CHECKPOINT REACHED - PARSING COMPLETE ====");
    L236:
        l5 r39 = this.f;
        if (r39 == null) goto L241;
        r39.b();
        goto L241
    L185:
        l5 r40 = this.f;     // Catch: JSONException -> L209
        if (r40 == null) goto L189;
        String r41 = this.d;     // Catch: JSONException -> L209
        Intrinsics.checkNotNullExpressionValue(r41, "TAG");     // Catch: JSONException -> L209
        r40.b(r41, "adSet is null");     // Catch: JSONException -> L209
    L189:
        Pair[] r42 = new Pair[1];     // Catch: JSONException -> L209
        r42[0] = kotlin.o.a(r27, (short) 2114);     // Catch: JSONException -> L207
        a(kotlin.collections.j0.m(r42));     // Catch: JSONException -> L207
        throw new o(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), 0);     // Catch: JSONException -> L207
    L182:
        r32 = null;
        goto L183
    L193:
        l5 r43 = this.f;     // Catch: JSONException -> L207
        if (r43 == null) goto L197;
        String r44 = this.d;     // Catch: JSONException -> L207
        Intrinsics.checkNotNullExpressionValue(r44, "TAG");     // Catch: JSONException -> L207
        r43.b(r44, Intrinsics.o("Ad response received but no ad available:", r30));     // Catch: JSONException -> L207
    L197:
        Map<String, Object> r45 = kotlin.collections.j0.m(new Pair[]{kotlin.o.a("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.e)), kotlin.o.a(r26, u3.q()), kotlin.o.a("plId", Long.valueOf(this.c.l()))});     // Catch: JSONException -> L207
        String r46 = this.c.m();     // Catch: JSONException -> L207
        if (r46 == null) goto L201;
        r45.put("plType", r46);     // Catch: JSONException -> L207
    L201:
        String r47 = this.c.b();     // Catch: JSONException -> L207
        if (r47 == null) goto L205;
        r45.put(r126, r47);     // Catch: JSONException -> L207
    L205:
        this.b.a("ServerNoFill", r45);     // Catch: JSONException -> L207
        throw new o(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NO_FILL), 0);     // Catch: JSONException -> L207
    L207:
        e = e;
    L211:
        l5 r48 = this.f;
        if (r48 == null) goto L215;
        String r49 = this.d;
        Intrinsics.checkNotNullExpressionValue(r49, "TAG");
        r48.a(r49, "Error while parsing ad response.", e);
    L209:
        e = e;
        r24 = r27;
    L159:
        e = move-exception;
        l5 r50 = this.f;
        if (r50 == null) goto L164;
        String r51 = this.d;
        Intrinsics.checkNotNullExpressionValue(r51, "TAG");
        r50.a(r51, "error while setting server-side lever", e);
    L164:
        l5 r52 = this.f;
        if (r52 == null) goto L168;
        r52.a(false);
        goto L168
    L126:
        if (r2.b(r1.getJSONArray("ads")) == true) goto L136;
        l5 r53 = this.f;     // Catch: JSONException -> L141
        if (r53 == null) goto L132;
        String r54 = r1.getJSONArray("ads").getJSONObject(0).optString("creativeId");     // Catch: JSONException -> L141
        Intrinsics.checkNotNullExpressionValue(r54, "adSets.getJSONArray(ADS)…T).optString(CREATIVE_ID)");     // Catch: JSONException -> L141
        r53.d("creativeID", r54);     // Catch: JSONException -> L141
    L132:
        l5 r55 = this.f;     // Catch: JSONException -> L141
        if (r55 == null) goto L244;
        String r56 = r1.getJSONArray("ads").getJSONObject(0).optString("impressionId");     // Catch: JSONException -> L141
        Intrinsics.checkNotNullExpressionValue(r56, "adSets.getJSONArray(ADS)….optString(IMPRESSION_ID)");     // Catch: JSONException -> L141
        r55.d("impressionID", r56);     // Catch: JSONException -> L141
        goto L244
    L242:
        ArrayList r129 = new ArrayList();     // Catch: JSONException -> L121
        r26 = "networkType";
        ArrayList r57 = new ArrayList();     // Catch: JSONException -> L119
        if (r1.has("ads") == true) goto L95;
    L114:
        r27 = "errorCode";
        r28 = "requestId";
        r2 = this.f;     // Catch: JSONException -> L141
        if (r2 == null) goto L244;
        r3 = this.d;     // Catch: JSONException -> L141
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");     // Catch: JSONException -> L141
        goto L118
    L95:
        if (r2.b(r1.getJSONArray("ads")) == true) goto L114;
        JSONArray r58 = r1.getJSONArray("ads");     // Catch: JSONException -> L119
        int r59 = r58.length();     // Catch: JSONException -> L119
        if (r59 <= 0) goto L105;
        int r130 = 0;
    L100:
        r27 = r6;
        int r60 = r130 + 1;
        r28 = r7;
        r129.add(r130, r58.getJSONObject(r130).optString("creativeId"));     // Catch: JSONException -> L141
        r57.add(r130, r58.getJSONObject(r130).optString("impressionId"));     // Catch: JSONException -> L141
        if (r60 >= r59) goto L106;
        r130 = r60;
        r6 = r27;
        r7 = r28;
    L106:
        l5 r61 = this.f;     // Catch: JSONException -> L141
        if (r61 == null) goto L110;
        r61.d("creativeID", kotlin.collections.r.r0(r129, " , ", null, null, 0, null, null, 62, null));     // Catch: JSONException -> L141
    L110:
        l5 r62 = this.f;     // Catch: JSONException -> L141
        if (r62 == null) goto L244;
        r62.d("impressionID", kotlin.collections.r.r0(r57, " , ", null, null, 0, null, null, 62, null));     // Catch: JSONException -> L141
        goto L244
    L105:
        r27 = "errorCode";
        r28 = "requestId";
    L119:
        e = e;
    L145:
        r27 = "errorCode";
        r28 = "requestId";
    L146:
        l5 r63 = this.f;
        if (r63 == null) goto L244;
        String r64 = this.d;
        Intrinsics.checkNotNullExpressionValue(r64, "TAG");
        r63.a(r64, "error while update vitals", e);
    L121:
        e = e;
        r26 = "networkType";
    L141:
        e = e;
    L143:
        e = e;
        r26 = "networkType";
        r126 = "adType";
        goto L145
    }

    public final String a() {
        String r0 = vc.b();
        if (r0 != null) goto L5;
        return null;
    L5:
        JSONObject r2 = new JSONObject();
        u2.b r3 = u2.a;
        r2.put("root", r3.a("root", r0, null).getLastUpdateTimeStamp());
        r2.put("ads", r3.a("ads", r0, null).getLastUpdateTimeStamp());
        r2.put("telemetry", r3.a("telemetry", r0, null).getLastUpdateTimeStamp());
        r2.put("crashReporting", r3.a("crashReporting", r0, null).getLastUpdateTimeStamp());
        r2.put("signals", r3.a("signals", r0, null).getLastUpdateTimeStamp());
        return r2.toString();
    }

    public final void a(Boolean r6) {
        Map<String, Object> r0 = kotlin.collections.j0.m(new Pair[]{kotlin.o.a("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.e)), kotlin.o.a("networkType", u3.q()), kotlin.o.a("plId", Long.valueOf(this.c.l()))});
        String r1 = this.c.m();
        if (r1 == null) goto L6;
        r0.put("plType", r1);
    L6:
        if (r6 == null) goto L9;
        r0.put("isRewarded", Boolean.valueOf(r6.booleanValue()));
    L9:
        String r7 = this.c.b();
        if (r7 == null) goto L13;
        r0.put("adType", r7);
    L13:
        this.b.a("ServerFill", r0);
    }

    public final void a(@NotNull Map<String, Object> r5) {
        Intrinsics.checkNotNullParameter(r5, "payload");
        r5.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - this.e));
        String r0 = this.c.b();
        if (r0 == null) goto L6;
        r5.put("adType", r0);
    L6:
        r5.put("networkType", u3.q());
        r5.put("plId", Long.valueOf(this.c.l()));
        String r1 = this.c.m();
        if (r1 == null) goto L10;
        r5.put("plType", r1);
    L10:
        this.b.a("ServerError", r5);
    }
}
