package com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui;

import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final UserInfoKS a;
    private boolean b;
    private boolean c;

    public a(@NotNull UserInfoKS r2) {
        Intrinsics.checkNotNullParameter(r2, "userInfoKs");
        this.a = r2;
    }

    @NotNull
    public final UserInfoKS a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.b;
    }

    public final void d(boolean r1) {
        this.c = r1;
    }
}
