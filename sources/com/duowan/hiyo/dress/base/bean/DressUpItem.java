package com.duowan.hiyo.dress.base.bean;

import androidx.annotation.Keep;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class DressUpItem {
    private final int category;

    @NotNull
    private final String color;
    private final long id;

    public DressUpItem(long r2, int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.COLOR);
        this.id = r2;
        this.category = r4;
        this.color = r5;
    }

    public static /* synthetic */ DressUpItem copy$default(DressUpItem r0, long r1, int r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.id;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = r0.category;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r4 = r0.color;
    L12:
        return r0.copy(r1, r3, r4);
    }

    public final long component1() {
        return this.id;
    }

    public final int component2() {
        return this.category;
    }

    @NotNull
    public final String component3() {
        return this.color;
    }

    @NotNull
    public final DressUpItem copy(long r2, int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.COLOR);
        return new DressUpItem(r2, r4, r5);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L8;
        Class<?> r2 = r8.getClass();
    L10:
        if (Intrinsics.c(DressUpItem.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r8, "null cannot be cast to non-null type com.duowan.hiyo.dress.base.bean.DressUpItem");
        DressUpItem r9 = (DressUpItem) r8;
        if (this.id == r9.id) goto L16;
        return false;
    L16:
        if (this.category == r9.category) goto L19;
        return false;
    L19:
        if (Intrinsics.c(this.color, r9.color) == true) goto L21;
        return false;
    L21:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public final int getCategory() {
        return this.category;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final long getId() {
        return this.id;
    }

    public int hashCode() {
        return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.id) * 31) + this.category) * 31) + this.color.hashCode();
    }

    @NotNull
    public String toString() {
        return "(id=" + this.id + ", category:" + this.category + ')';
    }
}
