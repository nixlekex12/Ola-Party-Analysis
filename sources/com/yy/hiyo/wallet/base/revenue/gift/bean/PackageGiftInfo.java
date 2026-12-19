package com.yy.hiyo.wallet.base.revenue.gift.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class PackageGiftInfo extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_package_gift_count")
    private int count;
    private int expireCount;
    private long expireDate;

    @KvoFieldAnnotation(name = "kvo_package_gift_info")
    @Nullable
    private GiftItemInfo giftItemInfo;
    private final int propId;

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

    public PackageGiftInfo(int r1) {
        this.propId = r1;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getExpireCount() {
        return this.expireCount;
    }

    public final long getExpireDate() {
        return this.expireDate;
    }

    @Nullable
    public final GiftItemInfo getGiftItemInfo() {
        return this.giftItemInfo;
    }

    public final int getPropId() {
        return this.propId;
    }

    public final void setCount(int r2) {
        setValue("kvo_package_gift_count", Integer.valueOf(r2));
    }

    public final void setExpireCount(int r1) {
        this.expireCount = r1;
    }

    public final void setExpireDate(long r1) {
        this.expireDate = r1;
    }

    public final void setGiftItemInfo(@Nullable GiftItemInfo r2) {
        setValue("kvo_package_gift_info", r2);
    }
}
