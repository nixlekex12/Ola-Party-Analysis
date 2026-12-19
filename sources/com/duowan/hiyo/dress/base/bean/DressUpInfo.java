package com.duowan.hiyo.dress.base.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class DressUpInfo {

    @Nullable
    private String commodityName;

    @NotNull
    private final DressUpItem dressItem;

    @NotNull
    private final String resourceUrl;

    @NotNull
    private final String ugcResourceUrl;

    @NotNull
    private final String unityResourceUrl;

    public DressUpInfo(@NotNull DressUpItem r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "dressItem");
        Intrinsics.checkNotNullParameter(r3, "resourceUrl");
        Intrinsics.checkNotNullParameter(r4, "unityResourceUrl");
        Intrinsics.checkNotNullParameter(r5, "ugcResourceUrl");
        this.dressItem = r2;
        this.resourceUrl = r3;
        this.unityResourceUrl = r4;
        this.ugcResourceUrl = r5;
    }

    public static /* synthetic */ DressUpInfo copy$default(DressUpInfo r0, DressUpItem r1, String r2, String r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.dressItem;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.resourceUrl;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.unityResourceUrl;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.ugcResourceUrl;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @NotNull
    public final DressUpItem component1() {
        return this.dressItem;
    }

    @NotNull
    public final String component2() {
        return this.resourceUrl;
    }

    @NotNull
    public final String component3() {
        return this.unityResourceUrl;
    }

    @NotNull
    public final String component4() {
        return this.ugcResourceUrl;
    }

    @NotNull
    public final DressUpInfo copy(@NotNull DressUpItem r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "dressItem");
        Intrinsics.checkNotNullParameter(r3, "resourceUrl");
        Intrinsics.checkNotNullParameter(r4, "unityResourceUrl");
        Intrinsics.checkNotNullParameter(r5, "ugcResourceUrl");
        return new DressUpInfo(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(DressUpInfo.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.duowan.hiyo.dress.base.bean.DressUpInfo");
        DressUpInfo r6 = (DressUpInfo) r5;
        if (Intrinsics.c(this.dressItem, r6.dressItem) == true) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.resourceUrl, r6.resourceUrl) == true) goto L18;
        return false;
    L18:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    @Nullable
    public final String getCommodityName() {
        return this.commodityName;
    }

    @NotNull
    public final DressUpItem getDressItem() {
        return this.dressItem;
    }

    @NotNull
    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    @NotNull
    public final String getUgcResourceUrl() {
        return this.ugcResourceUrl;
    }

    @NotNull
    public final String getUnityResourceUrl() {
        return this.unityResourceUrl;
    }

    public int hashCode() {
        return (this.dressItem.hashCode() * 31) + this.resourceUrl.hashCode();
    }

    public final void setCommodityName(@Nullable String r1) {
        this.commodityName = r1;
    }

    @NotNull
    public String toString() {
        return "DressUpInfo(dressItem=" + this.dressItem + ", resourceUrl=" + this.resourceUrl + ", unityResourceUrl=" + this.unityResourceUrl + ", ugcResourceUrl=" + this.ugcResourceUrl + ')';
    }
}
