package com.vungle.ads.internal.network;

import androidx.annotation.VisibleForTesting;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.TpatRetryFailure;
import com.vungle.ads.internal.load.BaseAdLoader;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.reflect.KTypeProjection;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class g {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private final String creativeId;

    @Nullable
    private final String eventId;

    @Nullable
    private final String placementId;

    @Nullable
    private final SignalManager signalManager;

    @NotNull
    private final com.vungle.ads.internal.persistence.b tpatFilePreferences;

    @NotNull
    private final VungleApiClient vungleApiClient;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public g(@NotNull VungleApiClient r2, @Nullable String r3, @Nullable String r4, @Nullable String r5, @NotNull Executor r6, @NotNull p r7, @Nullable SignalManager r8) {
        Intrinsics.checkNotNullParameter(r2, "vungleApiClient");
        Intrinsics.checkNotNullParameter(r6, "ioExecutor");
        Intrinsics.checkNotNullParameter(r7, "pathProvider");
        this.vungleApiClient = r2;
        this.placementId = r3;
        this.creativeId = r4;
        this.eventId = r5;
        this.signalManager = r8;
        this.tpatFilePreferences = com.vungle.ads.internal.persistence.b.Companion.get(r6, r7, "failedTpats");
    }

    public /* synthetic */ g(VungleApiClient r10, String r11, String r12, String r13, Executor r14, p r15, SignalManager r16, int r17, DefaultConstructorMarker r18) {
        if ((r17 & 64) == 0) goto L5;
        SignalManager r8 = null;
    L6:
        this(r10, r11, r12, r13, r14, r15, r8);
        return;
    L5:
        r8 = r16;
        goto L6
    }

    public static /* synthetic */ void a(g r0, String r1, String r2) {
        m121sendTpat$lambda2(r0, r1, r2);
    }

    public static /* synthetic */ void b(g r0, String r1) {
        m122sendWinNotification$lambda0(r0, r1);
    }

    private final HashMap<String, Integer> getStoredTpats() {
        String r0 = this.tpatFilePreferences.getString("FAILED_TPATS");
        if (r0 == null) goto L5;
        kotlinx.serialization.json.a.C2802a r1 = kotlinx.serialization.json.a.d;     // Catch: Exception -> L7
        kotlinx.serialization.modules.d r2 = r1.a();     // Catch: Exception -> L7
        KTypeProjection.a r4 = KTypeProjection.c;     // Catch: Exception -> L7
        kotlinx.serialization.c<Object> r3 = kotlinx.serialization.h.b(r2, z.o(HashMap.class, r4.a(z.m(String.class)), r4.a(z.m(Integer.TYPE))));     // Catch: Exception -> L7
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");     // Catch: Exception -> L7
        HashMap<String, Integer> r5 = (HashMap) r1.d(r3, r0);     // Catch: Exception -> L7
    L9:
        return r5;
    L5:
        r5 = new HashMap();     // Catch: Exception -> L7
    L7:
        o.Companion.e("TpatSender", "Failed to decode stored tpats: " + r0);
        return new HashMap();
    }

    private final void saveStoredTpats(HashMap<String, Integer> r9) {
        com.vungle.ads.internal.persistence.b r0 = this.tpatFilePreferences;     // Catch: Exception -> L4
        kotlinx.serialization.json.a.C2802a r2 = kotlinx.serialization.json.a.d;     // Catch: Exception -> L4
        kotlinx.serialization.modules.d r3 = r2.a();     // Catch: Exception -> L4
        KTypeProjection.a r5 = KTypeProjection.c;     // Catch: Exception -> L4
        kotlinx.serialization.c<Object> r4 = kotlinx.serialization.h.b(r3, z.o(HashMap.class, r5.a(z.m(String.class)), r5.a(z.m(Integer.TYPE))));     // Catch: Exception -> L4
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");     // Catch: Exception -> L4
        r0.put("FAILED_TPATS", r2.c(r4, r9)).apply();     // Catch: Exception -> L4
        return;
    L4:
        o.Companion.e("TpatSender", "Failed to encode the about to storing tpats: " + r9);
    }

    /* JADX INFO: renamed from: sendTpat$lambda-2, reason: not valid java name */
    private static final void m121sendTpat$lambda2(g r17, String r18, String r19) {
        Intrinsics.checkNotNullParameter(r17, "this$0");
        Intrinsics.checkNotNullParameter(r18, "$url");
        Intrinsics.checkNotNullParameter(r19, "$urlWithSessionId");
        HashMap<String, Integer> r2 = r17.getStoredTpats();
        Integer r3 = r2.get(r18);
        if (r3 != null) goto L5;
        r3 = 0;
    L5:
        int r4 = r3.intValue();
        BaseAdLoader.b r5 = r17.vungleApiClient.pingTPAT(r19);
        if (r5 != null) goto L10;
        if (r4 == 0) goto L20;
        r2.remove(r19);
        r17.saveStoredTpats(r2);
        return;
    L20:
        return;
    L10:
        if (r5.getErrorIsTerminal() == false) goto L12;
    L15:
        o.Companion.e("TpatSender", "TPAT failed with " + r5.getDescription() + ", url:" + r19);
        if (r5.getReason() != 29) goto L18;
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, Sdk$SDKMetric.SDKMetricType.NOTIFICATION_REDIRECT, 0, r17.placementId, null, null, r19, 26, null);
        return;
    L18:
        AnalyticsClient.INSTANCE.logError$vungle_ads_release(Sdk$SDKError.Reason.TPAT_ERROR, "Fail to send " + r19 + ", error: " + r5.getDescription(), r17.placementId, r17.creativeId, r17.eventId);
        return;
    L12:
        if (r4 < 5) goto L14;
        r2.remove(r18);
        r17.saveStoredTpats(r2);
        new TpatRetryFailure(r19).logErrorNoReturnValue$vungle_ads_release();
        goto L15
    L14:
        r2.put(r18, Integer.valueOf(r4 + 1));
        r17.saveStoredTpats(r2);
        goto L15
    }

    /* JADX INFO: renamed from: sendWinNotification$lambda-0, reason: not valid java name */
    private static final void m122sendWinNotification$lambda0(g r7, String r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$url");
        BaseAdLoader.b r0 = r7.vungleApiClient.pingTPAT(r8);
        if (r0 == null) goto L6;
        AnalyticsClient.INSTANCE.logError$vungle_ads_release(Sdk$SDKError.Reason.AD_WIN_NOTIFICATION_ERROR, "Fail to send " + r8 + ", error: " + r0.getDescription(), r7.placementId, r7.creativeId, r7.eventId);
        return;
    }

    @Nullable
    public final String getCreativeId() {
        return this.creativeId;
    }

    @Nullable
    public final String getEventId() {
        return this.eventId;
    }

    @Nullable
    public final String getPlacementId() {
        return this.placementId;
    }

    @Nullable
    public final SignalManager getSignalManager() {
        return this.signalManager;
    }

    @NotNull
    public final VungleApiClient getVungleApiClient() {
        return this.vungleApiClient;
    }

    @VisibleForTesting
    @NotNull
    public final String injectSessionIdToUrl(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        SignalManager r0 = this.signalManager;
        if (r0 == null) goto L6;
        String r1 = r0.getUuid();
        if (r1 == null) goto L6;
    L8:
        if (r1.length() <= 0) goto L10;
        boolean r2 = true;
    L11:
        if (r2 == false) goto L14;
        String r3 = Pattern.quote("{{{session_id}}}");
        Intrinsics.checkNotNullExpressionValue(r3, "quote(Constants.SESSION_ID)");
        return new Regex(r3).replace(r4, r1);
    L14:
        return r4;
    L10:
        r2 = false;
    L6:
        r1 = "";
        goto L8
    }

    public final void resendStoredTpats$vungle_ads_release(@NotNull Executor r3) {
        Intrinsics.checkNotNullParameter(r3, "executor");
        Iterator<Map.Entry<String, Integer>> r0 = getStoredTpats().entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        sendTpat(r0.next().getKey(), r3);
        goto L4
    }

    public final void sendTpat(@NotNull final String r3, @NotNull Executor r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "executor");
        final String r0 = injectSessionIdToUrl(r3);
        r4.execute(new e(this, r3, r0));
    }

    public final void sendTpats(@NotNull Iterable<String> r2, @NotNull Executor r3) {
        Intrinsics.checkNotNullParameter(r2, "urls");
        Intrinsics.checkNotNullParameter(r3, "executor");
        Iterator<String> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        sendTpat(r4.next(), r3);
        goto L4
    }

    public final void sendWinNotification(@NotNull String r2, @NotNull Executor r3) {
        Intrinsics.checkNotNullParameter(r2, "urlString");
        Intrinsics.checkNotNullParameter(r3, "executor");
        final String r4 = injectSessionIdToUrl(r2);
        r3.execute(new f(this, r4));
    }
}
