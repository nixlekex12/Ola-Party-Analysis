package com.yy.hiyo.bbs.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class SingeMediaInfo {

    @SerializedName("delete")
    private final boolean delete;

    @SerializedName("path")
    @Nullable
    private final String path;

    public SingeMediaInfo(@Nullable String r1, boolean r2) {
        this.path = r1;
        this.delete = r2;
    }

    public /* synthetic */ SingeMediaInfo(String r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ SingeMediaInfo copy$default(SingeMediaInfo r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.path;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.delete;
    L9:
        return r0.copy(r1, r2);
    }

    @Nullable
    public final String component1() {
        return this.path;
    }

    public final boolean component2() {
        return this.delete;
    }

    @NotNull
    public final SingeMediaInfo copy(@Nullable String r2, boolean r3) {
        return new SingeMediaInfo(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SingeMediaInfo) == true) goto L8;
        return false;
    L8:
        SingeMediaInfo r6 = (SingeMediaInfo) r5;
        if (Intrinsics.c(this.path, r6.path) == true) goto L12;
        return false;
    L12:
        if (this.delete == r6.delete) goto L14;
        return false;
    L14:
        return true;
    }

    public final boolean getDelete() {
        return this.delete;
    }

    @Nullable
    public final String getPath() {
        return this.path;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        String r0 = this.path;
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        int r2 = r1 * 31;
        boolean r3 = this.delete;
        ?? r4 = r3;
        if (r3 == false) goto L10;
        r4 = 1;
    L10:
        return r2 + r4;
    L5:
        r1 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "SingeMediaInfo(path=" + this.path + ", delete=" + this.delete + ')';
    }
}
