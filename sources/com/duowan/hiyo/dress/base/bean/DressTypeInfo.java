package com.duowan.hiyo.dress.base.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class DressTypeInfo {

    @NotNull
    private final String defaultUrl;

    @NotNull
    private final String selectedUrl;
    private final int type;

    public DressTypeInfo(int r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "defaultUrl");
        Intrinsics.checkNotNullParameter(r4, "selectedUrl");
        this.type = r2;
        this.defaultUrl = r3;
        this.selectedUrl = r4;
    }

    public static /* synthetic */ DressTypeInfo copy$default(DressTypeInfo r0, int r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.type;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.defaultUrl;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.selectedUrl;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final int component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.defaultUrl;
    }

    @NotNull
    public final String component3() {
        return this.selectedUrl;
    }

    @NotNull
    public final DressTypeInfo copy(int r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "defaultUrl");
        Intrinsics.checkNotNullParameter(r4, "selectedUrl");
        return new DressTypeInfo(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof DressTypeInfo) == true) goto L8;
        return false;
    L8:
        DressTypeInfo r6 = (DressTypeInfo) r5;
        if (this.type == r6.type) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.defaultUrl, r6.defaultUrl) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.selectedUrl, r6.selectedUrl) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final String getDefaultUrl() {
        return this.defaultUrl;
    }

    @NotNull
    public final String getSelectedUrl() {
        return this.selectedUrl;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type * 31) + this.defaultUrl.hashCode()) * 31) + this.selectedUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "DressTypeInfo(type=" + this.type + ", defaultUrl=" + this.defaultUrl + ", selectedUrl=" + this.selectedUrl + ')';
    }
}
