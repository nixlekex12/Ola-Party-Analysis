package com.vungle.ads.internal.signals;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.annotation.VisibleForTesting;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.l;
import com.vungle.ads.internal.session.UnclosedAdDetector;
import com.vungle.ads.internal.util.ActivityManager;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.k;
import kotlinx.serialization.c;
import kotlinx.serialization.h;
import kotlinx.serialization.json.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class SignalManager {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final Context context;

    @NotNull
    private com.vungle.ads.internal.signals.a currentSession;
    private long enterBackgroundTime;
    private long enterForegroundTime;

    @NotNull
    private final j filePreferences$delegate;

    @NotNull
    private final kotlinx.serialization.json.a json;

    @NotNull
    private ConcurrentHashMap<String, Long> mapOfLastLoadTimes;
    private int sessionCount;
    private long sessionDuration;
    private long sessionSeriesCreatedTime;

    @NotNull
    private UnclosedAdDetector unclosedAdDetector;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b extends ActivityManager.c {
        final /* synthetic */ SignalManager this$0;

        b(SignalManager r1) {
            this.this$0 = r1;
        }

        @Override // com.vungle.ads.internal.util.ActivityManager.c
        public void onPause() {
            super.onPause();
            this.this$0.setEnterBackgroundTime(System.currentTimeMillis());
            SignalManager r0 = this.this$0;
            r0.setSessionDuration(r0.getSessionDuration() + (this.this$0.getEnterBackgroundTime() - this.this$0.getEnterForegroundTime()));
        }

        @Override // com.vungle.ads.internal.util.ActivityManager.c
        public void onResume() {
            super.onResume();
            if (this.this$0.getEnterBackgroundTime() != 0) goto L6;
            o.Companion.d("SignalManager", "SignalManager#onResume skipped");
            return;
        L6:
            long r0 = System.currentTimeMillis();
            if ((r0 - this.this$0.getEnterBackgroundTime()) <= ConfigManager.INSTANCE.getSignalsSessionTimeout()) goto L9;
            this.this$0.createNewSessionData();
        L9:
            this.this$0.setEnterForegroundTime(r0);
            this.this$0.setEnterBackgroundTime(0);
        }
    }

    static {
        Companion = new a(null);
    }

    public SignalManager(@NotNull final Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        this.context = r6;
        this.json = m.b(null, SignalManager$json$1.INSTANCE, 1, null);
        this.enterForegroundTime = System.currentTimeMillis();
        this.sessionCount = -1;
        this.mapOfLastLoadTimes = new ConcurrentHashMap();
        ServiceLocator.Companion r0 = ServiceLocator.Companion;
        LazyThreadSafetyMode r1 = LazyThreadSafetyMode.SYNCHRONIZED;
        this.filePreferences$delegate = k.a(r1, new SignalManager$special$$inlined$inject$1(r6));
        registerNotifications();
        this.sessionSeriesCreatedTime = getFilePreferences().getLong("vungle_signal_session_creation_time", -1);
        updateSessionCount();
        this.currentSession = new com.vungle.ads.internal.signals.a(this.sessionCount);
        j r2 = k.a(r1, new SignalManager$special$$inlined$inject$2(r6));
        j r3 = k.a(r1, new SignalManager$special$$inlined$inject$3(r6));
        UnclosedAdDetector r4 = new UnclosedAdDetector(r6, this.currentSession.getSessionId(), m140_init_$lambda0(r2), m141_init_$lambda1(r3));
        this.unclosedAdDetector = r4;
        this.currentSession.setUnclosedAd(r4.retrieveUnclosedAd());
    }

    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    private static final com.vungle.ads.internal.executor.a m140_init_$lambda0(j<? extends com.vungle.ads.internal.executor.a> r0) {
        return r0.getValue();
    }

    /* JADX INFO: renamed from: _init_$lambda-1, reason: not valid java name */
    private static final p m141_init_$lambda1(j<p> r0) {
        return r0.getValue();
    }

    @VisibleForTesting
    public static /* synthetic */ void getCurrentSession$vungle_ads_release$annotations() {
    }

    private final void registerNotifications() {
        ActivityManager.Companion.addLifecycleListener(new b(this));
    }

    private final void updateSessionCount() {
        if (this.sessionCount != (-1)) goto L5;
        this.sessionCount = getFilePreferences().getInt("vungle_signal_session_count", 0);
    L5:
        long r2 = System.currentTimeMillis();
        long r4 = this.sessionSeriesCreatedTime;
        long r6 = r2 - r4;
        if (r4 >= 0) goto L8;
    L11:
        this.sessionCount = 1;
        getFilePreferences().put("vungle_signal_session_creation_time", r2);
        this.sessionSeriesCreatedTime = r2;
    L12:
        getFilePreferences().put("vungle_signal_session_count", this.sessionCount);
        getFilePreferences().apply();
        return;
    L8:
        if (r6 >= 86400000) goto L11;
        this.sessionCount++;
        goto L12
    }

    private final void updateSessionDuration() {
        this.currentSession.setSessionDuration((this.sessionDuration + System.currentTimeMillis()) - this.enterForegroundTime);
    }

    public final void createNewSessionData() {
        updateSessionCount();
        this.currentSession = new com.vungle.ads.internal.signals.a(this.sessionCount);
    }

    @Nullable
    public final String generateSignals() {
        updateSessionDuration();
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L5
        r1.append("1:");     // Catch: Throwable -> L5
        kotlinx.serialization.json.a r2 = this.json;     // Catch: Throwable -> L5
        com.vungle.ads.internal.signals.a r3 = this.currentSession;     // Catch: Throwable -> L5
        c<Object> r4 = h.b(r2.a(), z.m(com.vungle.ads.internal.signals.a.class));     // Catch: Throwable -> L5
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");     // Catch: Throwable -> L5
        r1.append(r2.c(r4, r3));     // Catch: Throwable -> L5
        return r1.toString();
    L8:
        return null;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final com.vungle.ads.internal.signals.a getCurrentSession$vungle_ads_release() {
        return this.currentSession;
    }

    public final long getEnterBackgroundTime() {
        return this.enterBackgroundTime;
    }

    public final long getEnterForegroundTime() {
        return this.enterForegroundTime;
    }

    @NotNull
    public final com.vungle.ads.internal.persistence.b getFilePreferences() {
        return (com.vungle.ads.internal.persistence.b) this.filePreferences$delegate.getValue();
    }

    @NotNull
    public final ConcurrentHashMap<String, Long> getMapOfLastLoadTimes() {
        return this.mapOfLastLoadTimes;
    }

    public final int getSessionCount() {
        return this.sessionCount;
    }

    public final long getSessionDuration() {
        return this.sessionDuration;
    }

    public final long getSessionSeriesCreatedTime() {
        return this.sessionSeriesCreatedTime;
    }

    @NotNull
    public final synchronized com.vungle.ads.internal.signals.b getSignaledAd(@NotNull String r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r6, "placementId");     // Catch: Throwable -> L10
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L10
        if (this.mapOfLastLoadTimes.containsKey(r6) == false) goto L6;
        Long r2 = this.mapOfLastLoadTimes.get(r6);     // Catch: Throwable -> L10
    L7:
        Long r3 = Long.valueOf(r0);     // Catch: Throwable -> L10
        this.mapOfLastLoadTimes.put(r6, r3);     // Catch: Throwable -> L10
        com.vungle.ads.internal.signals.b r7 = new com.vungle.ads.internal.signals.b(r2, r0);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r7;
    L6:
        r2 = null;
    L10:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final String getUuid() {
        return this.currentSession.getSessionId();
    }

    public final synchronized void increaseSessionDepthCounter() {
        monitor-enter(this);
        com.vungle.ads.internal.signals.a r0 = this.currentSession;     // Catch: Throwable -> L6
        r0.setSessionDepthCounter(r0.getSessionDepthCounter() + 1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void recordUnclosedAd(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "unclosedAd");
        if (ConfigManager.INSTANCE.signalsDisabled() == false) goto L5;
        return;
    L5:
        this.unclosedAdDetector.addUnclosedAd(r2);
    }

    public final void registerSignaledAd(@Nullable Context r2, @NotNull com.vungle.ads.internal.signals.b r3) {
        Intrinsics.checkNotNullParameter(r3, "signaledAd");
        this.currentSession.getSignaledAd().clear();
        this.currentSession.getSignaledAd().add(r3);
        this.currentSession.getSignaledAd().get(0).setScreenOrientation(screenOrientation(r2));
    }

    public final void removeUnclosedAd(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "unclosedAd");
        if (ConfigManager.INSTANCE.signalsDisabled() == false) goto L5;
        return;
    L5:
        this.unclosedAdDetector.removeUnclosedAd(r2);
    }

    public final int screenOrientation(@Nullable Context r4) {
        if (r4 != null) goto L4;
        r4 = this.context;
    L4:
        Resources r5 = r4.getResources();
        if (r5 == null) goto L9;
        Configuration r6 = r5.getConfiguration();
        if (r6 == null) goto L9;
        Integer r7 = Integer.valueOf(r6.orientation);
    L11:
        if (r7 != null) goto L14;
    L16:
        if (r7 != null) goto L19;
    L21:
        if (r7 != null) goto L24;
    L26:
        return -1;
    L24:
        if (r7.intValue() != 0) goto L26;
        return 0;
    L19:
        if (r7.intValue() != 1) goto L21;
        return 1;
    L14:
        if (r7.intValue() != 2) goto L16;
        return 2;
    L9:
        r7 = null;
        goto L11
    }

    public final void setCurrentSession$vungle_ads_release(@NotNull com.vungle.ads.internal.signals.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.currentSession = r2;
    }

    public final void setEnterBackgroundTime(long r1) {
        this.enterBackgroundTime = r1;
    }

    public final void setEnterForegroundTime(long r1) {
        this.enterForegroundTime = r1;
    }

    public final void setMapOfLastLoadTimes(@NotNull ConcurrentHashMap<String, Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mapOfLastLoadTimes = r2;
    }

    public final void setSessionCount(int r1) {
        this.sessionCount = r1;
    }

    public final void setSessionDuration(long r1) {
        this.sessionDuration = r1;
    }

    public final void setSessionSeriesCreatedTime(long r1) {
        this.sessionSeriesCreatedTime = r1;
    }

    public final void updateTemplateSignals(@Nullable String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return;
    L11:
        if ((true ^ this.currentSession.getSignaledAd().isEmpty()) == false) goto L15;
        this.currentSession.getSignaledAd().get(0).setTemplateSignals(r4);
        return;
    L15:
        return;
    L5:
        if (r4.length() == 0) goto L8;
        r2 = false;
        goto L9
    }
}
