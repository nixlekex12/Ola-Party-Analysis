package com.vungle.ads.internal.util;

import android.os.CountDownTimer;
import androidx.annotation.VisibleForTesting;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class SuspendableTimer {
    private final double durationSecs;
    private boolean isCanceled;
    private boolean isPaused;
    private double nextDurationSecs;

    @NotNull
    private final Function0<Unit> onFinish;

    @NotNull
    private final Function0<Unit> onTick;
    private final boolean repeats;
    private long startTimeMillis;

    @Nullable
    private CountDownTimer timer;

    @Metadata
    public static final class a extends CountDownTimer {
        final /* synthetic */ SuspendableTimer this$0;

        a(long r1, SuspendableTimer r3) {
            this.this$0 = r3;
            super(r1, r1);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            SuspendableTimer r0 = this.this$0;
            SuspendableTimer.access$getOnFinish$p(r0).invoke();
            if (SuspendableTimer.access$getRepeats$p(r0) == true) goto L5;
        L7:
            r0.cancel();
            return;
        L5:
            if (SuspendableTimer.access$isCanceled$p(r0) == true) goto L7;
            r0.setNextDurationSecs$vungle_ads_release(SuspendableTimer.access$getDurationSecs$p(r0));
            r0.start();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r1) {
            SuspendableTimer.access$getOnTick$p(this.this$0).invoke();
        }
    }

    public SuspendableTimer(double r2, boolean r4, @NotNull Function0<Unit> r5, @NotNull Function0<Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "onTick");
        Intrinsics.checkNotNullParameter(r6, "onFinish");
        this.durationSecs = r2;
        this.repeats = r4;
        this.onTick = r5;
        this.onFinish = r6;
        this.nextDurationSecs = r2;
    }

    public /* synthetic */ SuspendableTimer(double r7, boolean r9, Function0 r10, Function0 r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 4) == 0) goto L5;
        r10 = AnonymousClass1.INSTANCE;
    L5:
        this(r7, r9, r10, r11);
    }

    public static final /* synthetic */ double access$getDurationSecs$p(SuspendableTimer r2) {
        return r2.durationSecs;
    }

    public static final /* synthetic */ Function0 access$getOnFinish$p(SuspendableTimer r0) {
        return r0.onFinish;
    }

    public static final /* synthetic */ Function0 access$getOnTick$p(SuspendableTimer r0) {
        return r0.onTick;
    }

    public static final /* synthetic */ boolean access$getRepeats$p(SuspendableTimer r0) {
        return r0.repeats;
    }

    public static final /* synthetic */ boolean access$isCanceled$p(SuspendableTimer r0) {
        return r0.isCanceled;
    }

    private final CountDownTimer createCountdown(long r2) {
        return new a(r2, this);
    }

    private final long getDurationMillis() {
        return (long) (this.durationSecs * ((double) 1000));
    }

    @VisibleForTesting
    public static /* synthetic */ void getElapsedMillis$vungle_ads_release$annotations() {
    }

    private final double getElapsedSecs() {
        return getElapsedMillis$vungle_ads_release() / ((long) 1000);
    }

    private final long getNextDurationMillis() {
        return (long) (this.nextDurationSecs * ((double) 1000));
    }

    @VisibleForTesting
    public static /* synthetic */ void getNextDurationSecs$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getStartTimeMillis$vungle_ads_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getTimer$vungle_ads_release$annotations() {
    }

    public final void cancel() {
        this.isPaused = false;
        this.isCanceled = true;
        CountDownTimer r0 = this.timer;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.timer = null;
    }

    public final long getElapsedMillis$vungle_ads_release() {
        if (this.isPaused == false) goto L7;
        long r0 = getDurationMillis();
        long r2 = getNextDurationMillis();
    L6:
        return r0 - r2;
    L7:
        r0 = System.currentTimeMillis();
        r2 = this.startTimeMillis;
        goto L6
    }

    public final double getNextDurationSecs$vungle_ads_release() {
        return this.nextDurationSecs;
    }

    public final long getStartTimeMillis$vungle_ads_release() {
        return this.startTimeMillis;
    }

    @Nullable
    public final CountDownTimer getTimer$vungle_ads_release() {
        return this.timer;
    }

    public final void pause() {
        if (this.timer != null) goto L5;
        return;
    L5:
        this.nextDurationSecs -= getElapsedSecs();
        this.isPaused = true;
        CountDownTimer r0 = this.timer;
        if (r0 == null) goto L8;
        r0.cancel();
    L8:
        this.timer = null;
    }

    public final void reset() {
        cancel();
        start();
    }

    public final void resume() {
        if (this.isPaused == true) goto L5;
        return;
    L5:
        this.isPaused = false;
        start();
    }

    public final void setNextDurationSecs$vungle_ads_release(double r1) {
        this.nextDurationSecs = r1;
    }

    public final void setStartTimeMillis$vungle_ads_release(long r1) {
        this.startTimeMillis = r1;
    }

    public final void setTimer$vungle_ads_release(@Nullable CountDownTimer r1) {
        this.timer = r1;
    }

    public final void start() {
        this.startTimeMillis = System.currentTimeMillis();
        CountDownTimer r0 = createCountdown(getNextDurationMillis());
        this.timer = r0;
        if (r0 == null) goto L6;
        r0.start();
        return;
    }
}
