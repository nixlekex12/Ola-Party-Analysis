package com.yy.hiyo.matchlistbase.matchsuccess;

import com.yy.base.event.kvo.e;
import com.yy.hiyo.matchlistbase.user.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class MatchSuccessItem extends e {

    @NotNull
    private a beMatchUser;

    @NotNull
    private a matchUser;
    private boolean usePay;

    public MatchSuccessItem() {
        this.matchUser = new a(0);
        this.beMatchUser = new a(0);
    }

    @NotNull
    public final a getBeMatchUser() {
        return this.beMatchUser;
    }

    @NotNull
    public final a getMatchUser() {
        return this.matchUser;
    }

    public final boolean getUsePay() {
        return this.usePay;
    }

    public final void setBeMatchUser(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.beMatchUser = r2;
    }

    public final void setMatchUser(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.matchUser = r2;
    }

    public final void setUsePay(boolean r1) {
        this.usePay = r1;
    }
}
