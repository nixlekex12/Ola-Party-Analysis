package com.inmobi.media;

import androidx.annotation.WorkerThread;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class fd implements bb, tb, u2.e {

    @NotNull
    public static final fd a = null;

    @NotNull
    public static final String b = null;

    @NotNull
    public static final List<String> c = null;

    @NotNull
    public static final AtomicBoolean d = null;

    @NotNull
    public static volatile TelemetryConfig e;

    @Nullable
    public static k4 f;
    public static volatile rd g;

    @NotNull
    public static Function1<? super e2, Unit> h;

    @Nullable
    public static md i;

    public static final class a extends Lambda implements Function1<e2, Unit> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(e2 r2) {
            e2 r3 = r2;
            Intrinsics.checkNotNullParameter(r3, "it");
            int r4 = r3.a;
            if (r4 != 1) goto L5;
        L7:
            fd.d();
        L9:
            return Unit.a;
        L5:
            if (r4 == 2) goto L7;
            fd r0 = fd.a;
            Intrinsics.o("unwanted event received - ", Integer.valueOf(r4));
            goto L9
        }
    }

    static {
        fd r0 = new fd();
        a = r0;
        String r1 = fd.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(r1, "TelemetryComponent::class.java.simpleName");
        b = r1;
        c = kotlin.collections.r.r(new String[]{"AdLoadCalled", "AdLoadDroppedAtSDK", "AdLoadSuccessful", "AdLoadFailed", "ServerFill", "ServerNoFill", "ServerError", "AssetDownloaded", "AdShowCalled", "AdShowSuccessful", "AdShowFailed", "AdGetSignalsCalled", "AdGetSignalsSucceeded", "AdGetSignalsFailed", "UnifiedIdNetworkCallRequested", "UnifiedIdNetworkResponseFailure", "FetchApiInvoked", "FetchCallbackFailure", "AdImpressionSuccessful", "RenderSuccess", "ParseSuccess", "PageStarted", "WebViewLoadFinished", "FireAdReady", "WebViewLoadCalled", "FireAdFailed", "ResourceCacheMiss", "ResourceCacheHit", "ResourceDiskCacheFileMissing", "ResourceDiskCacheFileEvicted", "LowAvailableSpaceForCache", "WebViewRenderProcessGoneEvent", "clickStartCalled", "landingsStartSuccess", "landingsStartFailed", "landingsCompleteSuccess", "landingsCompleteFailed", "userclickClose", "userclickReload", "ImmersiveNotSupported"});
        d = new AtomicBoolean(false);
        e = (TelemetryConfig) u2.a.a("telemetry", vc.b(), r0);
        r0.a(e);
        h = a.a;
    }

    public fd() {
    }

    @JvmStatic
    public static final void a(@NotNull final String r1, @NotNull final Map<String, Object> r2, @NotNull final id r3) {
        Intrinsics.checkNotNullParameter(r1, "eventType");
        Intrinsics.checkNotNullParameter(r2, "keyValueMap");
        Intrinsics.checkNotNullParameter(r3, "telemetryEventType");
        vc.a(new og(r1, r2, r3));
    }

    public static /* synthetic */ void a(String r0, Map r1, id r2, int r3) {
        if ((r3 & 4) == 0) goto L5;
        id r4 = id.a;
    L6:
        a(r0, r1, r4);
        return;
    L5:
        r4 = null;
        goto L6
    }

    public static final void b(String r11, Map r12, id r13) {
        Intrinsics.checkNotNullParameter(r11, "$eventType");
        Intrinsics.checkNotNullParameter(r12, "$keyValueMap");
        Intrinsics.checkNotNullParameter(r13, "$telemetryEventType");
        fd r0 = a;
        Objects.toString(r12);
        if (g != null) goto L6;
        return;
    L6:
        rd r1 = g;     // Catch: Exception -> L37
        if (r1 != null) goto L10;
        Intrinsics.x("mTelemetryValidator");     // Catch: Exception -> L37
        r1 = null;
    L10:
        boolean r4 = true;
        if ((!r1.a(r13, r12, r11)) == false) goto L13;
        return;
    L13:
        rd r2 = g;     // Catch: Exception -> L37
        if (r2 != null) goto L16;
        Intrinsics.x("mTelemetryValidator");     // Catch: Exception -> L37
        r2 = null;
    L16:
        int r3 = r2.a(r13, r11);     // Catch: Exception -> L37
        if (r3 == 0) goto L23;
        if (r3 == 1) goto L21;
        return;
    L21:
        int r5 = 100;     // Catch: Exception -> L37
    L22:
        r12.put("samplingRate", r5);     // Catch: Exception -> L37
        int r6 = r13.ordinal();     // Catch: Exception -> L37
        if (r6 == 0) goto L30;
        if (r6 != 1) goto L29;
        String r7 = "template";
    L31:
        ld r8 = new ld(r11, null, r7);     // Catch: Exception -> L37
        r12.put("eventType", r8.a);     // Catch: Exception -> L37
        String r9 = UUID.randomUUID().toString();     // Catch: Exception -> L37
        Intrinsics.checkNotNullExpressionValue(r9, "randomUUID().toString()");     // Catch: Exception -> L37
        r12.put("eventId", r9);     // Catch: Exception -> L37
        if (r13 == id.b) goto L35;
        r4 = false;
    L35:
        r12.put("isTemplateEvent", Boolean.valueOf(r4));     // Catch: Exception -> L37
        String r14 = new JSONObject(r12).toString();     // Catch: Exception -> L37
        Intrinsics.checkNotNullExpressionValue(r14, "JSONObject(keyValueMap as Map<*, *>).toString()");     // Catch: Exception -> L37
        Intrinsics.checkNotNullParameter(r14, "payload");     // Catch: Exception -> L37
        r8.d = r14;     // Catch: Exception -> L37
        nc r15 = nc.a;     // Catch: Exception -> L37
        Intrinsics.o("Before inserting ", Integer.valueOf(u1.b(r15.f(), null, null, null, null, null, null, 63, null)));     // Catch: Exception -> L37
        r0.a(r8);     // Catch: Exception -> L37
        Intrinsics.o("After inserting ", Integer.valueOf(u1.b(r15.f(), null, null, null, null, null, null, 63, null)));     // Catch: Exception -> L37
        r0.b();     // Catch: Exception -> L37
        return;
    L29:
        throw new NoWhenBranchMatchedException();     // Catch: Exception -> L37
    L30:
        r7 = "sdk";
        goto L31
    L23:
        r5 = Integer.valueOf(kotlin.math.a.a((((double) 1) - e.getSamplingFactor()) * ((double) 100)));     // Catch: Exception -> L37
        goto L22
    }

    @JvmStatic
    @WorkerThread
    public static final void c() {
        if (d.getAndSet(true) == true) goto L9;
        fd r0 = a;
        if (u1.b(nc.a.f(), null, null, null, null, null, null, 63, null) <= 0) goto L7;
        r0.b();
    L7:
        vc.f().a(new int[]{2, 1}, h);
        i = new md(e);
        return;
    }

    @JvmStatic
    @WorkerThread
    public static final void d() {
        d.set(false);
        k4 r0 = f;
        if (r0 == null) goto L6;
        r0.a();
    L6:
        f = null;
        i = null;
        vc.f().a(h);
    }

    @Override // com.inmobi.media.bb
    @Nullable
    public j4 a() {
        if (u3.a.p() != 1) goto L5;
        ga.a r0 = e.getWifiConfig();
    L6:
        int r1 = r0.a();
        List r2 = kotlin.collections.r.X0(nc.a.f().b(r1));
        Map<String, ? extends Object> r3 = kotlin.collections.j0.h();
        id r4 = id.a;
        rd r5 = g;
        if (r5 != null) goto L10;
        Intrinsics.x("mTelemetryValidator");
        r5 = null;
    L10:
        if ((!r5.a(r4, r3, "DatabaseMaxLimitReachedV2")) == true) goto L20;
        if (r2.size() >= r1) goto L14;
        boolean r6 = true;
    L15:
        if (r6 == false) goto L20;
        jd r7 = jd.a;
        if (r7.a() <= 0) goto L20;
        int r8 = r7.a();
        ld r9 = new ld("DatabaseMaxLimitReachedV2", null, "sdk");
        String r13 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r13, "randomUUID().toString()");
        String r10 = new JSONObject(kotlin.collections.j0.j(new Pair[]{kotlin.o.a("eventId", r13), kotlin.o.a("eventType", "DatabaseMaxLimitReachedV2"), kotlin.o.a("samplingRate", 100), kotlin.o.a("isTemplateEvent", Boolean.FALSE), kotlin.o.a("eventLostCount", Integer.valueOf(r8))})).toString();
        Intrinsics.checkNotNullExpressionValue(r10, "JSONObject(keyValueMap as Map<*, *>).toString()");
        Intrinsics.checkNotNullParameter(r10, "payload");
        r9.d = r10;
        jd.d = Integer.valueOf(r9.c);
        r2.add(r9);
        goto L20
    L14:
        r6 = false;
    L20:
        if ((!r2.isEmpty()) == false) goto L54;
        ArrayList r11 = new ArrayList();
        Iterator r12 = r2.iterator();
    L23:
        if (r12.hasNext() == false) goto L47;
        r11.add(Integer.valueOf(((ld) r12.next()).c));
        goto L23
    L47:
        Pair[] r14 = new Pair[5];     // Catch: JSONException -> L43
        String r15 = vc.b();     // Catch: JSONException -> L43
        if (r15 != null) goto L28;
        r15 = "";
    L28:
        r14[0] = kotlin.o.a("im-accid", r15);     // Catch: JSONException -> L43
        r14[1] = kotlin.o.a("version", "4.0.0");     // Catch: JSONException -> L43
        r14[2] = kotlin.o.a("mk-version", wc.a());     // Catch: JSONException -> L43
        r14[3] = kotlin.o.a("u-appbid", w0.b);     // Catch: JSONException -> L43
        r14[4] = kotlin.o.a("tp", wc.d());     // Catch: JSONException -> L43
        Map r16 = kotlin.collections.j0.m(r14);     // Catch: JSONException -> L43
        String r17 = wc.f();     // Catch: JSONException -> L43
        if (r17 == null) goto L32;
        r16.put("tp-v", r17);     // Catch: JSONException -> L43
    L32:
        JSONObject r18 = new JSONObject(r16);     // Catch: JSONException -> L43
        JSONArray r19 = new JSONArray();     // Catch: JSONException -> L43
        Iterator r20 = r2.iterator();     // Catch: JSONException -> L43
    L34:
        if (r20.hasNext() == false) goto L41;
        ld r21 = (ld) r20.next();     // Catch: JSONException -> L43
        if (kotlin.text.h.f1(r21.a()).toString().length() <= 0) goto L38;
        boolean r22 = true;
    L39:
        if (r22 == false) goto L34;
        r19.put(new JSONObject(r21.a()));     // Catch: JSONException -> L43
        goto L34
    L38:
        r22 = false;
        goto L39
    L41:
        r18.put("payload", r19);     // Catch: JSONException -> L43
        String r23 = r18.toString();     // Catch: JSONException -> L43
    L44:
        if (r23 != null) goto L46;
        return null;
    L46:
        return new j4(r11, r23, false);
    L43:
        r23 = null;
        goto L44
    L54:
        return null;
    L5:
        r0 = e.getMobileConfig();
        goto L6
    }

    @Override // com.inmobi.media.u2.e
    public void a(@NotNull Config r3) {
        Intrinsics.checkNotNullParameter(r3, "config");
        if ((r3 instanceof TelemetryConfig) == false) goto L9;
        TelemetryConfig r4 = (TelemetryConfig) r3;
        e = r4;
        a(r4);
        md r0 = i;
        if (r0 == null) goto L10;
        Intrinsics.checkNotNullParameter(r4, "telemetryConfig");
        r0.a = r4;
        return;
    L10:
        return;
    }

    public final void a(TelemetryConfig r11) {
        g = new rd(new gd(r11.getEnabled(), r11.getAssetConfig().isImageEnabled(), r11.getAssetConfig().isGifEnabled(), r11.getAssetConfig().isVideoEnabled(), r11.isGeneralEventsDisabled(), r11.getPriorityEventsList(), r11.getSamplingFactor()), kotlin.collections.r.U0(c));
    }

    public final void a(ld r12) {
        int r0 = e.getMaxEventsToPersist();
        nc r1 = nc.a;
        int r2 = (u1.b(r1.f(), null, null, null, null, null, null, 63, null) + 1) - r0;
        if (r2 <= 0) goto L10;
        r1.f().a(r2);
        Intrinsics.o("deletedEvents: ", Integer.valueOf(r2));
        int r3 = jd.a.a() + r2;
        if (r3 == (-1)) goto L10;
        jd.c = r3;
        t6 r4 = jd.b;
        if (r4 == null) goto L10;
        r4.b("count", r3);
    L10:
        r1.f().a(r12);
    }

    @Override // com.inmobi.media.tb
    public void a(@NotNull List<Integer> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "eventIds");
        Integer r0 = jd.d;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r3.contains(Integer.valueOf(r0.intValue())) == true) goto L8;
        return;
    L8:
        if (r4 == false) goto L13;
        jd.c = 0;
        t6 r1 = jd.b;
        if (r1 == null) goto L13;
        r1.b("count", 0);
    L13:
        jd.d = null;
    }

    public final void b() {
        if (d.get() == true) goto L5;
        return;
    L5:
        h4 r0 = e.getEventConfig();
        r0.k = e.getTelemetryUrl();
        k4 r1 = f;
        if (r1 != null) goto L8;
        f = new k4(nc.a.f(), this, r0, this);
    L9:
        k4 r2 = f;
        if (r2 == null) goto L14;
        r2.a(true);
        return;
    L14:
        return;
    L8:
        r1.a(r0);
        goto L9
    }
}
