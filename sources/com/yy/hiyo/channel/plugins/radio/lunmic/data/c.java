package com.yy.hiyo.channel.plugins.radio.lunmic.data;

import biz.UserInfo;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final UserInfo a;

    @Nullable
    private List<Integer> b;
    private boolean c;
    private boolean d;

    public c(@NotNull UserInfo r2, @Nullable List<Integer> r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "userInfo");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ c(UserInfo r1, List r2, boolean r3, boolean r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = true;
    L9:
        if ((r5 & 8) == 0) goto L11;
        r4 = false;
    L11:
        this(r1, r2, r3, r4);
    }

    @Nullable
    public final List<Integer> a() {
        return this.b;
    }

    @NotNull
    public final UserInfo b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean d() {
        return this.d;
    }

    public final void e(boolean r1) {
        this.d = r1;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof c) == true) goto L8;
        return false;
    L8:
        c r6 = (c) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L20;
        return false;
    L20:
        return true;
    }

    public final void f(@Nullable List<Integer> r1) {
        this.b = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        List<Integer> r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = (r0 + r2) * 31;
        boolean r4 = this.c;
        ?? r5 = 1;
        ?? r6 = r4;
        if (r4 == false) goto L9;
        r6 = 1;
    L9:
        int r7 = (r3 + r6) * 31;
        boolean r8 = this.d;
        if (r8 == true) goto L14;
        r5 = r8;
    L14:
        return r7 + r5;
    L5:
        r2 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "LoopMicUser(userInfo=" + this.a + ", medalIds=" + this.b + ", visible=" + this.c + ", isEdit=" + this.d + ')';
    }
}
