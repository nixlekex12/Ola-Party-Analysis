package com.yy.hiyo.pk.video.data.entity;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.show.api.pk.PkInviteNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    private final PkUserData a;

    @NotNull
    private final PkInviteNotify b;

    public c(@NotNull PkUserData r2, @NotNull PkInviteNotify r3) {
        Intrinsics.checkNotNullParameter(r2, "formUserInfo");
        Intrinsics.checkNotNullParameter(r3, "inviteInfo");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final PkUserData a() {
        return this.a;
    }

    @NotNull
    public final PkInviteNotify b() {
        return this.b;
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
        return "PkInviteNotifyData(formUserInfo=" + this.a + ", inviteInfo=" + this.b + ')';
    }
}
