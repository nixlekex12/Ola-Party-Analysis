package com.duowan.hiyo.furniture.base.model.bean;

import com.duowan.hiyo.dress.base.bean.FurnitureInfo;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.theme3d.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private final int a;

    @SerializedName("infoList")
    @NotNull
    private final List<FurnitureInfo> b;

    @SerializedName("themeId")
    @NotNull
    private final String c;

    /* JADX WARN: Multi-variable type inference failed */
    public a(int r2, @NotNull List<? extends FurnitureInfo> r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "infoList");
        Intrinsics.checkNotNullParameter(r4, "themeId");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ a(int r1, List r2, String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r1 = Uri.URI_UPGRADE_START.getValue();
    L5:
        this(r1, r2, r3);
    }

    @NotNull
    public final List<FurnitureInfo> a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "FurnitureNotify(uri=" + this.a + ", infoList=" + this.b + ", themeId=" + this.c + ')';
    }
}
