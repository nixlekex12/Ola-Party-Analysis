package com.yy.hiyo.wallet.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class GiftAdBean extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String giftAdHistory;

    @KvoFieldAnnotation(name = "kvo_gift_ad_watch_limit")
    private long giftAdWatchLimitNum;

    @KvoFieldAnnotation(name = "kvo_gift_ad_watch_num")
    private long giftAdWatchNum;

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

    public GiftAdBean() {
        this.giftAdHistory = "";
    }

    @NotNull
    public final String getGiftAdHistory() {
        return this.giftAdHistory;
    }

    public final long getGiftAdWatchLimitNum() {
        return this.giftAdWatchLimitNum;
    }

    public final long getGiftAdWatchNum() {
        return this.giftAdWatchNum;
    }

    public final void setGiftAdHistory(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.giftAdHistory = r2;
    }

    public final void setGiftAdWatchLimitNum(long r1) {
        setValue("kvo_gift_ad_watch_limit", Long.valueOf(r1));
    }

    public final void setGiftAdWatchNum(long r1) {
        setValue("kvo_gift_ad_watch_num", Long.valueOf(r1));
    }
}
