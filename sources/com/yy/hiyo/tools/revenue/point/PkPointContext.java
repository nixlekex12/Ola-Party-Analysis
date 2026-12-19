package com.yy.hiyo.tools.revenue.point;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class PkPointContext extends PageMvpContext {

    @NotNull
    private final a l;

    @NotNull
    private final YYPlaceHolderView m;

    @NotNull
    private final Function0<View> n;

    @NotNull
    private final d o;

    @NotNull
    private final com.yy.hiyo.channel.pk.point.b p;

    /* JADX WARN: Multi-variable type inference failed */
    public PkPointContext(@NotNull FragmentActivity r2, @NotNull a r3, @NotNull YYPlaceHolderView r4, @NotNull Function0<? extends View> r5, @NotNull d r6, @NotNull com.yy.hiyo.channel.pk.point.b r7) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, "pkPointHolder");
        Intrinsics.checkNotNullParameter(r5, "giftIcon");
        Intrinsics.checkNotNullParameter(r6, "model");
        Intrinsics.checkNotNullParameter(r7, "proxyViewModel");
        super(r2, "PkPoint");
        this.l = r3;
        this.m = r4;
        this.n = r5;
        this.o = r6;
        this.p = r7;
    }

    @NotNull
    public final Function0<View> g() {
        return this.n;
    }

    @NotNull
    public final a h() {
        return this.l;
    }

    @NotNull
    public final d i() {
        return this.o;
    }

    @NotNull
    public final YYPlaceHolderView k() {
        return this.m;
    }

    @NotNull
    public final com.yy.hiyo.channel.pk.point.b l() {
        return this.p;
    }
}
