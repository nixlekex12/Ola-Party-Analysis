package com.yy.hiyo.linkmic.data.entity;

import com.yy.appbase.kvo.UserInfoKS;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    @NotNull
    private final UserInfoKS a;
    private boolean b;

    @Nullable
    private List<Integer> c;

    @Nullable
    private e d;

    public f(@NotNull UserInfoKS r2, boolean r3, @Nullable List<Integer> r4, @Nullable e r5) {
        Intrinsics.checkNotNullParameter(r2, "userInfoKS");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ f(UserInfoKS r2, boolean r3, List r4, e r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = true;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = null;
    L9:
        if ((r6 & 8) == 0) goto L11;
        r5 = null;
    L11:
        this(r2, r3, r4, r5);
    }

    @Nullable
    public final e a() {
        return this.d;
    }

    @Nullable
    public final List<Integer> b() {
        return this.c;
    }

    @NotNull
    public final UserInfoKS c() {
        return this.a;
    }

    public final boolean d() {
        return this.b;
    }

    public final void e(@Nullable e r1) {
        this.d = r1;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f) == true) goto L8;
        return false;
    L8:
        f r6 = (f) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final void f(boolean r1) {
        this.b = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        boolean r1 = this.b;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (r0 + r2) * 31;
        List<Integer> r4 = this.c;
        int r5 = 0;
        if (r4 != null) goto L8;
        int r6 = 0;
    L9:
        int r7 = (r3 + r6) * 31;
        e r8 = this.d;
        if (r8 == null) goto L14;
        r5 = r8.hashCode();
    L14:
        return r7 + r5;
    L8:
        r6 = r4.hashCode();
        goto L9
    }

    @NotNull
    public String toString() {
        return "LinkMicUser(userInfoKS=" + this.a + ", visible=" + this.b + ", medalIds=" + this.c + ", linkMicStatus=" + this.d + ')';
    }
}
