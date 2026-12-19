package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class t8 {

    @SerializedName("room_level_range")
    @NotNull
    private final List<Integer[]> a;

    @SerializedName("send_media_info_interval")
    private final int b;

    @SerializedName("hide_furniture_gids")
    @NotNull
    private final List<String> c;

    @SerializedName("optimizeSwitch1")
    private final boolean d;

    @SerializedName("optimizeSwitch2")
    private final boolean e;

    @SerializedName("optimizeSwitch3")
    private final boolean f;

    public t8() {
        this(null, 0, null, false, false, false, 63, null);
    }

    public t8(@NotNull List<Integer[]> r2, int r3, @NotNull List<String> r4, boolean r5, boolean r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r2, "roomLevelRange");
        Intrinsics.checkNotNullParameter(r4, "hideFurnitureGids");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    public /* synthetic */ t8(List r5, int r6, List r7, boolean r8, boolean r9, boolean r10, int r11, DefaultConstructorMarker r12) {
        boolean r0 = false;
        if ((r11 & 1) == 0) goto L6;
        r5 = kotlin.collections.r.p(new Integer[][]{new Integer[]{0, 10}, new Integer[]{11, 20}, new Integer[]{21, 30}});
    L6:
        if ((r11 & 2) == 0) goto L8;
        int r13 = 1000;
    L10:
        if ((r11 & 4) == 0) goto L12;
        r7 = new ArrayList();
    L12:
        List r1 = r7;
        if ((r11 & 8) == 0) goto L15;
        boolean r2 = false;
    L17:
        if ((r11 & 16) == 0) goto L19;
        boolean r3 = false;
    L21:
        if ((r11 & 32) != 0) goto L24;
        r0 = r10;
    L24:
        this(r5, r13, r1, r2, r3, r0);
        return;
    L19:
        r3 = r9;
        goto L21
    L15:
        r2 = r8;
        goto L17
    L8:
        r13 = r6;
        goto L10
    }

    public final boolean a() {
        return this.d;
    }

    public final boolean b() {
        return this.e;
    }

    public final boolean c() {
        return this.f;
    }

    @NotNull
    public final List<Integer[]> d() {
        return this.a;
    }

    public final int e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof t8) == true) goto L8;
        return false;
    L8:
        t8 r6 = (t8) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L21;
        return false;
    L21:
        if (this.e == r6.e) goto L24;
        return false;
    L24:
        if (this.f == r6.f) goto L26;
        return false;
    L26:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31;
        boolean r1 = this.d;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.e;
        ?? r6 = r5;
        if (r5 == false) goto L8;
        r6 = 1;
    L8:
        int r7 = (r4 + r6) * 31;
        boolean r8 = this.f;
        if (r8 == true) goto L13;
        r2 = r8;
    L13:
        return r7 + r2;
    }

    @NotNull
    public String toString() {
        return "Party3dConfigData(roomLevelRange=" + this.a + ", sendMediaInfoInterval=" + this.b + ", hideFurnitureGids=" + this.c + ", optimizeSwitch1=" + this.d + ", optimizeSwitch2=" + this.e + ", optimizeSwitch3=" + this.f + ')';
    }
}
