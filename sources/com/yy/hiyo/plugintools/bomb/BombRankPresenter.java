package com.yy.hiyo.plugintools.bomb;

import android.view.ViewGroup;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.plugintools.bomb.ui.rank.BombRankPanel;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class BombRankPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public BombRankPresenter() {
        this.h = k.b(new BombRankPresenter$service$2(this));
        this.i = k.b(new BombRankPresenter$mRankPanel$2(this));
    }

    public static final /* synthetic */ d jf(BombRankPresenter r0) {
        return r0.lf();
    }

    private final BombRankPanel kf() {
        return (BombRankPanel) this.i.getValue();
    }

    private final d lf() {
        return (d) this.h.getValue();
    }

    public final void b() {
        kf().y3();
    }

    public final void mf(@NotNull ViewGroup r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        c.a.o();
        lf().bi(com.yy.appbase.account.b.n());
        kf().z3(r4);
    }
}
