package com.yy.hiyo.bbs.base.bean;

import android.os.Bundle;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 {

    @NotNull
    private final String a;
    private final int b;
    private final boolean c;

    @Nullable
    private BasePostInfo d;

    @NotNull
    private Bundle e;

    public w0(@NotNull String r2, int r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.e = new Bundle();
    }

    public /* synthetic */ w0(String r1, int r2, boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        this(r1, r2, r3);
    }

    public final boolean a() {
        return this.c;
    }

    @NotNull
    public final Bundle b() {
        return this.e;
    }

    public final int c() {
        return this.b;
    }

    @Nullable
    public final BasePostInfo d() {
        return this.d;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof w0) == true) goto L8;
        return false;
    L8:
        w0 r6 = (w0) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L17;
        return false;
    L17:
        return true;
    }

    public final void f(@Nullable BasePostInfo r1) {
        this.d = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        int r0 = ((this.a.hashCode() * 31) + this.b) * 31;
        boolean r1 = this.c;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "TagDetailOpenParam(tagId=" + this.a + ", from=" + this.b + ", backToBbsList=" + this.c + ')';
    }
}
