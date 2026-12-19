package com.duowan.hiyo.dress.innner.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.dressup.PriceItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class PaletteInfo extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;
    private int category;

    @KvoFieldAnnotation(name = "expireTime")
    private long expireTime;

    @Nullable
    private MallItem mallItem;

    @KvoFieldAnnotation(name = "priceList")
    @NotNull
    private List<PriceItem> priceList;

    @KvoFieldAnnotation(name = "unlock")
    private boolean unlock;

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

    public PaletteInfo() {
        this.expireTime = -1;
        this.priceList = new ArrayList();
        this.category = -1;
    }

    public final int getCategory() {
        return this.category;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    @Nullable
    public final MallItem getMallItem() {
        return this.mallItem;
    }

    @NotNull
    public final List<PriceItem> getPriceList() {
        return this.priceList;
    }

    public final boolean getUnlock() {
        return this.unlock;
    }

    public final void setCategory(int r1) {
        this.category = r1;
    }

    public final void setExpireTime(long r1) {
        setValue("expireTime", Long.valueOf(r1));
    }

    public final void setMallItem(@Nullable MallItem r1) {
        this.mallItem = r1;
    }

    public final void setPriceList(@NotNull List<PriceItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("priceList", r2);
    }

    public final void setUnlock(boolean r2) {
        setValue("unlock", Boolean.valueOf(r2));
    }
}
