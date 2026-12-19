package com.vungle.ads.internal.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.vungle.ads.AnalyticsClient;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class ActivityManager implements Application.ActivityLifecycleCallbacks {
    private static final long CONFIG_CHANGE_DELAY = 0;

    @NotNull
    public static final a Companion = null;
    private static final String TAG = null;
    private static final long TIMEOUT = 0;

    @NotNull
    private static final ActivityManager instance = null;

    @NotNull
    private final ConcurrentHashMap<b, c> adLeftCallbacks;

    @NotNull
    private final CopyOnWriteArraySet<c> callbacks;

    @NotNull
    private final Runnable configChangeRunnable;

    @Nullable
    private Handler handler;

    @NotNull
    private AtomicBoolean isInitialized;

    @Nullable
    private String lastStoppedActivityName;

    @NotNull
    private final CopyOnWriteArraySet<String> resumedActivities;

    @NotNull
    private final CopyOnWriteArraySet<String> startedActivities;

    @NotNull
    private State state;

    @Metadata
    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State PAUSED = null;
        public static final State RESUMED = null;
        public static final State STARTED = null;
        public static final State STOPPED = null;
        public static final State UNKNOWN = null;

        private static final /* synthetic */ State[] $values() {
            return new State[]{STARTED, RESUMED, PAUSED, STOPPED, UNKNOWN};
        }

        static {
            STARTED = new State("STARTED", 0);
            RESUMED = new State("RESUMED", 1);
            PAUSED = new State("PAUSED", 2);
            STOPPED = new State("STOPPED", 3);
            UNKNOWN = new State(GrsBaseInfo.CountryCodeSource.UNKNOWN, 4);
            $VALUES = $values();
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    @Metadata
    public static final class a {

        /* JADX INFO: renamed from: com.vungle.ads.internal.util.ActivityManager$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0700a extends c {
            final /* synthetic */ com.vungle.ads.internal.ui.a $adOpenCallback;
            final /* synthetic */ Intent $deepLinkOverrideIntent;
            final /* synthetic */ Intent $defaultIntent;
            final /* synthetic */ b $leftCallback;
            final /* synthetic */ WeakReference<Context> $weakContext;

            C0700a(WeakReference<Context> r1, Intent r2, Intent r3, com.vungle.ads.internal.ui.a r4, b r5) {
                this.$weakContext = r1;
                this.$deepLinkOverrideIntent = r2;
                this.$defaultIntent = r3;
                this.$adOpenCallback = r4;
                this.$leftCallback = r5;
            }

            @Override // com.vungle.ads.internal.util.ActivityManager.c
            public void onStart() {
                super.onStart();
                a r0 = ActivityManager.Companion;
                ActivityManager.access$removeListener(r0.getInstance$vungle_ads_release(), this);
                Context r1 = this.$weakContext.get();
                if (r1 != null) goto L5;
                return;
            L5:
                if (a.access$startActivityHandleException(r0, r1, this.$deepLinkOverrideIntent, this.$defaultIntent, this.$adOpenCallback) == false) goto L9;
                r0.getInstance$vungle_ads_release().addOnNextAppLeftCallback(this.$leftCallback);
                return;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ boolean access$startActivityHandleException(a r0, Context r1, Intent r2, Intent r3, com.vungle.ads.internal.ui.a r4) {
            return r0.startActivityHandleException(r1, r2, r3, r4);
        }

        @VisibleForTesting
        public static /* synthetic */ void getCONFIG_CHANGE_DELAY$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getInstance$vungle_ads_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getTIMEOUT$annotations() {
        }

        private final boolean startActivityHandleException(Context r17, Intent r18, Intent r19, com.vungle.ads.internal.ui.a r20) {
            if (r18 != null) goto L29;
            if (r19 != null) goto L29;
            return false;
        L29:
            if (r18 == null) goto L11;
            r17.startActivity(r18);     // Catch: Exception -> L13
            if (r20 == null) goto L28;
            r20.onDeeplinkClick(true);     // Catch: Exception -> L13
        L28:
            return true;
        L11:
            r17.startActivity(r19);     // Catch: Exception -> L13
        L13:
            e = move-exception;
            o.a r6 = o.Companion;
            String r7 = getTAG();
            Intrinsics.checkNotNullExpressionValue(r7, "TAG");
            r6.e(r7, "Cannot launch/find activity to handle the Implicit intent: " + e);
            if (r18 != null) goto L26;
        L19:
            if (r18 == null) goto L24;
            if (r19 == null) goto L24;
            r17.startActivity(r19);     // Catch: Exception -> L25
            return true;
        L24:
            return false;
        L26:
            AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 312, "Fail to open " + r18.getDataString(), "", null, null, 24, null);     // Catch: Exception -> L25
            if (r20 == null) goto L19;
            r20.onDeeplinkClick(false);     // Catch: Exception -> L25
            goto L19
        }

        public final void addLifecycleListener(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            getInstance$vungle_ads_release().addListener(r2);
        }

        public final long getCONFIG_CHANGE_DELAY() {
            return ActivityManager.access$getCONFIG_CHANGE_DELAY$cp();
        }

        @NotNull
        public final ActivityManager getInstance$vungle_ads_release() {
            return ActivityManager.access$getInstance$cp();
        }

        public final String getTAG() {
            return ActivityManager.access$getTAG$cp();
        }

        public final long getTIMEOUT() {
            return ActivityManager.access$getTIMEOUT$cp();
        }

        public final void init(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            getInstance$vungle_ads_release().init(r2);
        }

        public final void startWhenForeground(@NotNull Context r8, @Nullable Intent r9, @Nullable Intent r10, @Nullable b r11) {
            Intrinsics.checkNotNullParameter(r8, "context");
            startWhenForeground(r8, r9, r10, r11, null);
        }

        public final void startWhenForeground(@NotNull Context r8, @Nullable Intent r9, @Nullable Intent r10, @Nullable b r11, @Nullable com.vungle.ads.internal.ui.a r12) {
            Intrinsics.checkNotNullParameter(r8, "context");
            WeakReference r2 = new WeakReference(r8);
            if (ActivityManager.access$inForeground(getInstance$vungle_ads_release()) == true) goto L5;
            getInstance$vungle_ads_release().addListener(new C0700a(r2, r9, r10, r12, r11));
            return;
        L5:
            if (startActivityHandleException(r8, r9, r10, r12) == false) goto L9;
            getInstance$vungle_ads_release().addOnNextAppLeftCallback(r11);
            return;
        }
    }

    @Metadata
    public interface b {
        void onLeftApplication();
    }

    @Metadata
    public static class c {
        public c() {
        }

        public void onPause() {
        }

        public void onResume() {
        }

        public void onStart() {
        }

        public void onStop() {
        }
    }

    @Metadata
    public static final class d extends c {
        final /* synthetic */ Runnable $cancelRunnable;
        final /* synthetic */ WeakReference<b> $weakCallback;
        final /* synthetic */ ActivityManager this$0;

        d(ActivityManager r1, WeakReference<b> r2, Runnable r3) {
            this.this$0 = r1;
            this.$weakCallback = r2;
            this.$cancelRunnable = r3;
        }

        @Override // com.vungle.ads.internal.util.ActivityManager.c
        public void onStart() {
            a r0 = ActivityManager.Companion;
            ActivityManager.access$removeListener(r0.getInstance$vungle_ads_release(), this);
            c r1 = (c) ActivityManager.access$getAdLeftCallbacks$p(this.this$0).get(this.$weakCallback.get());
            if (r1 == null) goto L9;
            Handler r2 = ActivityManager.access$getHandler$p(this.this$0);
            if (r2 == null) goto L7;
            r2.postDelayed(this.$cancelRunnable, r0.getTIMEOUT());
        L7:
            this.this$0.addListener(r1);
            return;
        }
    }

    @Metadata
    public static final class e extends c {
        final /* synthetic */ Runnable $cancelRunnable;
        final /* synthetic */ WeakReference<b> $weakCallback;
        final /* synthetic */ ActivityManager this$0;
        private boolean wasPaused;

        e(WeakReference<b> r1, ActivityManager r2, Runnable r3) {
            this.$weakCallback = r1;
            this.this$0 = r2;
            this.$cancelRunnable = r3;
        }

        public final boolean getWasPaused() {
            return this.wasPaused;
        }

        @Override // com.vungle.ads.internal.util.ActivityManager.c
        public void onPause() {
            super.onPause();
            this.wasPaused = true;
            Handler r0 = ActivityManager.access$getHandler$p(this.this$0);
            if (r0 == null) goto L6;
            r0.removeCallbacks(this.$cancelRunnable);
            return;
        }

        @Override // com.vungle.ads.internal.util.ActivityManager.c
        public void onResume() {
            super.onResume();
            Handler r0 = ActivityManager.access$getHandler$p(this.this$0);
            if (r0 == null) goto L6;
            r0.postDelayed(this.$cancelRunnable, ActivityManager.Companion.getCONFIG_CHANGE_DELAY() * ((long) 2));
            return;
        }

        @Override // com.vungle.ads.internal.util.ActivityManager.c
        public void onStop() {
            super.onStop();
            b r0 = this.$weakCallback.get();
            if (this.wasPaused == false) goto L8;
            if (r0 == null) goto L8;
            if (ActivityManager.access$getAdLeftCallbacks$p(this.this$0).containsKey(r0) == false) goto L8;
            r0.onLeftApplication();
        L8:
            ActivityManager.access$removeOnNextAppLeftCallback(this.this$0, r0);
            Handler r1 = ActivityManager.access$getHandler$p(this.this$0);
            if (r1 == null) goto L12;
            r1.removeCallbacks(this.$cancelRunnable);
            return;
        }

        public final void setWasPaused(boolean r1) {
            this.wasPaused = r1;
        }
    }

    @Metadata
    public static final class f implements Runnable {
        final /* synthetic */ WeakReference<b> $weakCallback;
        final /* synthetic */ ActivityManager this$0;

        f(ActivityManager r1, WeakReference<b> r2) {
            this.this$0 = r1;
            this.$weakCallback = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler r0 = ActivityManager.access$getHandler$p(this.this$0);
            if (r0 == null) goto L5;
            r0.removeCallbacks(this);
        L5:
            ActivityManager.access$removeOnNextAppLeftCallback(this.this$0, this.$weakCallback.get());
        }
    }

    static {
        Companion = new a(null);
        TAG = ActivityManager.class.getSimpleName();
        instance = new ActivityManager();
        TIMEOUT = 3000;
        CONFIG_CHANGE_DELAY = 700;
    }

    private ActivityManager() {
        this.state = State.UNKNOWN;
        this.isInitialized = new AtomicBoolean(false);
        this.startedActivities = new CopyOnWriteArraySet();
        this.resumedActivities = new CopyOnWriteArraySet();
        this.callbacks = new CopyOnWriteArraySet();
        this.adLeftCallbacks = new ConcurrentHashMap();
        this.configChangeRunnable = new com.vungle.ads.internal.util.a(this);
    }

    public static /* synthetic */ void a(Context r0, ActivityManager r1) {
        m154init$lambda1(r0, r1);
    }

    public static final /* synthetic */ ConcurrentHashMap access$getAdLeftCallbacks$p(ActivityManager r0) {
        return r0.adLeftCallbacks;
    }

    public static final /* synthetic */ long access$getCONFIG_CHANGE_DELAY$cp() {
        return CONFIG_CHANGE_DELAY;
    }

    public static final /* synthetic */ Handler access$getHandler$p(ActivityManager r0) {
        return r0.handler;
    }

    public static final /* synthetic */ ActivityManager access$getInstance$cp() {
        return instance;
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return TAG;
    }

    public static final /* synthetic */ long access$getTIMEOUT$cp() {
        return TIMEOUT;
    }

    public static final /* synthetic */ boolean access$inForeground(ActivityManager r0) {
        return r0.inForeground();
    }

    public static final /* synthetic */ void access$removeListener(ActivityManager r0, c r1) {
        r0.removeListener(r1);
    }

    public static final /* synthetic */ void access$removeOnNextAppLeftCallback(ActivityManager r0, b r1) {
        r0.removeOnNextAppLeftCallback(r1);
    }

    public static /* synthetic */ void b(ActivityManager r0) {
        m153configChangeRunnable$lambda0(r0);
    }

    /* JADX INFO: renamed from: configChangeRunnable$lambda-0, reason: not valid java name */
    private static final void m153configChangeRunnable$lambda0(ActivityManager r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.getNoResumedActivities() == false) goto L11;
        State r0 = r2.state;
        State r1 = State.PAUSED;
        if (r0 == r1) goto L11;
        r2.state = r1;
        Iterator<c> r3 = r2.callbacks.iterator();
    L8:
        if (r3.hasNext() == false) goto L11;
        r3.next().onPause();
    L11:
        if (r2.getNoStartedActivities() == true) goto L13;
        return;
    L13:
        if (r2.state != State.PAUSED) goto L21;
        r2.state = State.STOPPED;
        Iterator<c> r4 = r2.callbacks.iterator();
    L16:
        if (r4.hasNext() == false) goto L22;
        r4.next().onStop();
        goto L16
    L22:
        return;
    }

    private final boolean getNoResumedActivities() {
        return this.resumedActivities.isEmpty();
    }

    private final boolean getNoStartedActivities() {
        return this.startedActivities.isEmpty();
    }

    private final int getResumedActivitiesCount() {
        return this.resumedActivities.size();
    }

    private final int getStartedActivitiesCount() {
        return this.startedActivities.size();
    }

    private final boolean inForeground() {
        if (this.isInitialized.get() == true) goto L5;
    L10:
        return true;
    L5:
        if (this.lastStoppedActivityName == null) goto L10;
        if (isAppForeground() == true) goto L10;
        return false;
    }

    /* JADX INFO: renamed from: init$lambda-1, reason: not valid java name */
    private static final void m154init$lambda1(Context r1, ActivityManager r2) {
        Intrinsics.checkNotNullParameter(r1, "$context");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Context r3 = r1.getApplicationContext();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Application");
        ((Application) r3).registerActivityLifecycleCallbacks(r2);
    }

    private final boolean isAppForeground() {
        return !this.resumedActivities.isEmpty();
    }

    private final void removeListener(c r2) {
        this.callbacks.remove(r2);
    }

    private final void removeOnNextAppLeftCallback(b r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        c r3 = this.adLeftCallbacks.remove(r2);
        if (r3 == null) goto L8;
        removeListener(r3);
        return;
    }

    public final void addListener(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.callbacks.add(r2);
    }

    public final void addOnNextAppLeftCallback(@Nullable b r6) {
        if (r6 != null) goto L5;
        return;
    L5:
        if (this.isInitialized.get() == true) goto L8;
        r6.onLeftApplication();
        return;
    L8:
        WeakReference r0 = new WeakReference(r6);
        f r1 = new f(this, r0);
        e r2 = new e(r0, this, r1);
        this.adLeftCallbacks.put(r6, r2);
        if (inForeground() == false) goto L14;
        Handler r7 = this.handler;
        if (r7 == null) goto L13;
        r7.postDelayed(r1, TIMEOUT);
    L13:
        addListener(r2);
        return;
    L14:
        instance.addListener(new d(this, r0, r1));
    }

    @VisibleForTesting
    public final void deInit(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Context r3 = r2.getApplicationContext();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Application");
        ((Application) r3).unregisterActivityLifecycleCallbacks(this);
        this.startedActivities.clear();
        this.resumedActivities.clear();
        this.isInitialized.set(false);
        this.callbacks.clear();
        this.adLeftCallbacks.clear();
    }

    public final void init(@NotNull final Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        if (this.isInitialized.getAndSet(true) == false) goto L10;
        return;
    L10:
        Handler r0 = new Handler(Looper.getMainLooper());     // Catch: Exception -> L7
        this.handler = r0;     // Catch: Exception -> L7
        r0.post(new com.vungle.ads.internal.util.b(r4, this));     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        o.a r1 = o.Companion;
        String r2 = TAG;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.e(r2, "Error initializing ActivityManager", e);
        this.isInitialized.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity r1, @Nullable Bundle r2) {
        Intrinsics.checkNotNullParameter(r1, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity r4) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        this.resumedActivities.remove(r4.toString());
        if (getNoResumedActivities() == false) goto L11;
        Handler r5 = this.handler;
        if (r5 == null) goto L7;
        r5.removeCallbacks(this.configChangeRunnable);
    L7:
        Handler r6 = this.handler;
        if (r6 == null) goto L12;
        r6.postDelayed(this.configChangeRunnable, CONFIG_CHANGE_DELAY);
        return;
    L12:
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity r3) {
        Intrinsics.checkNotNullParameter(r3, "activity");
        boolean r0 = getNoResumedActivities();
        this.resumedActivities.add(r3.toString());
        if (getResumedActivitiesCount() != 1) goto L16;
        if (r0 == false) goto L11;
        State r4 = State.RESUMED;
        if (kotlin.collections.r.e(r4).contains(this.state) == true) goto L11;
        this.state = r4;
        Iterator<c> r5 = this.callbacks.iterator();
    L9:
        if (r5.hasNext() == false) goto L18;
        r5.next().onResume();
        goto L9
    L18:
        return;
    L11:
        Handler r6 = this.handler;
        if (r6 == null) goto L17;
        r6.removeCallbacks(this.configChangeRunnable);
        return;
    L17:
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity r2, @NotNull Bundle r3) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity r4) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        this.startedActivities.add(r4.toString());
        if (getStartedActivitiesCount() != 1) goto L10;
        State r2 = State.STARTED;
        if (kotlin.collections.r.p(new State[]{r2, State.RESUMED}).contains(this.state) == true) goto L12;
        this.state = r2;
        Iterator<c> r5 = this.callbacks.iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        r5.next().onStart();
        goto L8
    L13:
        return;
    L12:
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity r4) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        this.lastStoppedActivityName = r4.toString();
        this.startedActivities.remove(r4.toString());
        if (getNoStartedActivities() == false) goto L8;
        Handler r5 = this.handler;
        if (r5 == null) goto L9;
        r5.removeCallbacks(this.configChangeRunnable);
        r5.postDelayed(this.configChangeRunnable, CONFIG_CHANGE_DELAY);
        return;
    L9:
        return;
    }
}
