package com.yy.hiyo.wallet.base.expiration.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ChangeFaceGiftItemInfo extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "key_expiration")
    private long expiration;

    @KvoFieldAnnotation(name = "key_expiration_second")
    private long expirationSecond;

    @NotNull
    private final GiftItemInfo giftInfo;

    @KvoFieldAnnotation(name = "key_recy_time")
    private long recyTs;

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

    public ChangeFaceGiftItemInfo(@NotNull GiftItemInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "giftInfo");
        this.giftInfo = r2;
    }

    public final long getExpiration() {
        return this.expiration;
    }

    public final long getExpirationSecond() {
        return this.expirationSecond;
    }

    @NotNull
    public final GiftItemInfo getGiftInfo() {
        return this.giftInfo;
    }

    public final long getRecyTs() {
        return this.recyTs;
    }

    public final void setExpiration(long r1) {
        setValue("key_expiration", Long.valueOf(r1));
    }

    public final void setExpirationSecond(long r1) {
        setValue("key_expiration_second", Long.valueOf(r1));
    }

    public final void setRecyTs(long r1) {
        setValue("key_recy_time", Long.valueOf(r1));
    }
}
