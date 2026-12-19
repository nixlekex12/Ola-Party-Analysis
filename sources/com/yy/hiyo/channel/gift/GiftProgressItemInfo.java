package com.yy.hiyo.channel.gift;

import android.os.SystemClock;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class GiftProgressItemInfo extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_gift_count_down")
    private int countDown;
    private long elapsedRealtime;

    @NotNull
    private final GiftItemInfo giftItemInfo;

    @KvoFieldAnnotation(name = "kvo_gift_progress")
    private int progress;
    private int progressTotal;
    private boolean sendFromQuickGift;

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

    public GiftProgressItemInfo(@NotNull GiftItemInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "giftItemInfo");
        this.giftItemInfo = r2;
    }

    public static /* synthetic */ void updateProgressData$default(GiftProgressItemInfo r0, int r1, int r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        r0.updateProgressData(r1, r2, r3);
    }

    public final int getCountDown() {
        return this.countDown;
    }

    public final long getElapsedRealtime() {
        return this.elapsedRealtime;
    }

    @NotNull
    public final GiftItemInfo getGiftItemInfo() {
        return this.giftItemInfo;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final boolean getSendFromQuickGift() {
        return this.sendFromQuickGift;
    }

    public final void resetProgress() {
        this.sendFromQuickGift = false;
        setProgress(0);
    }

    public final void setCountDown(int r3) {
        this.elapsedRealtime = SystemClock.elapsedRealtime();
        setValue("kvo_gift_count_down", Integer.valueOf(r3));
    }

    public final void setElapsedRealtime(long r1) {
        this.elapsedRealtime = r1;
    }

    public final void setProgress(int r2) {
        setValue("kvo_gift_progress", Integer.valueOf(r2));
    }

    public final void setSendFromQuickGift(boolean r1) {
        this.sendFromQuickGift = r1;
    }

    @NotNull
    public String toString() {
        return "progress: " + this.progress + ", progressTotal: " + this.progressTotal + ", countDown: " + this.countDown;
    }

    public final void updateProgressData(int r5, int r6, boolean r7) {
        this.sendFromQuickGift = r7;
        this.progressTotal = r5;
        long r0 = this.giftItemInfo.getAmbienceInfo().a();
        if (r0 <= 0) goto L5;
        int r8 = (int) (((long) this.progressTotal) % r0);
    L6:
        setProgress(r8);
        if (this.progress > 0) goto L10;
        r6 = 0;
    L10:
        setCountDown(r6);
        return;
    L5:
        r8 = 0;
        goto L6
    }
}
