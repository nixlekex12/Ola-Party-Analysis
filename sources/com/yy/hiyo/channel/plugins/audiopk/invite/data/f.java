package com.yy.hiyo.channel.plugins.audiopk.invite.data;

import com.yy.hiyo.proto.r;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final List<k> a;

    @NotNull
    private final r.d b;

    public f(@NotNull List<k> r2, @NotNull r.d r3) {
        Intrinsics.checkNotNullParameter(r2, "users");
        Intrinsics.checkNotNullParameter(r3, "page");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final r.d a() {
        return this.b;
    }

    @NotNull
    public final List<k> b() {
        return this.a;
    }

    public final boolean c() {
        if (this.a.size() >= ((int) this.b.d)) goto L5;
        return true;
    L5:
        return false;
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
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "InviteUserList(users=" + this.a + ", page=" + this.b + ')';
    }
}
