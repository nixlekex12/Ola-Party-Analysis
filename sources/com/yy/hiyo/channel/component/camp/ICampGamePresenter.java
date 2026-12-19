package com.yy.hiyo.channel.component.camp;

import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class ICampGamePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.game.service.callback.a {
    public ICampGamePresenter() {
    }

    @Override // com.yy.hiyo.game.service.callback.a
    public void I3() {
        com.yy.hiyo.game.service.callback.a.C1870a.f(this);
    }

    @Override // com.yy.hiyo.game.service.callback.a
    public void P5() {
        com.yy.hiyo.game.service.callback.a.C1870a.e(this);
    }

    @Override // com.yy.hiyo.game.service.callback.a
    public void X7(boolean r1) {
        com.yy.hiyo.game.service.callback.a.C1870a.c(this, r1);
    }

    @Override // com.yy.hiyo.game.service.callback.a
    public void Xb() {
        com.yy.hiyo.game.service.callback.a.C1870a.b(this);
    }

    @Override // com.yy.hiyo.game.service.callback.a
    public void Yb(boolean r1, long r2, int r4, int r5) {
        com.yy.hiyo.game.service.callback.a.C1870a.d(this, r1, r2, r4, r5);
    }

    @Override // com.yy.hiyo.game.service.callback.a
    public void e6(@Nullable Function1<? super Boolean, Unit> r1) {
        com.yy.hiyo.game.service.callback.a.C1870a.i(this, r1);
    }

    @Override // com.yy.hiyo.game.service.callback.a
    @NotNull
    public String eb() {
        return com.yy.hiyo.game.service.callback.a.C1870a.h(this);
    }

    public void jf(@NotNull String r1) {
        com.yy.hiyo.game.service.callback.a.C1870a.a(this, r1);
    }

    public void kf(@NotNull Function1<? super String, Unit> r1) {
        com.yy.hiyo.game.service.callback.a.C1870a.g(this, r1);
    }
}
