package com.yy.hiyo.channel.plugins.radio.paidlive;

import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.paidshow.Notify;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends com.yy.hiyo.mvp.base.b<Notify> {

    @NotNull
    private final String h;

    public b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.h = r2;
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.channel.srv.paidshow";
    }

    @Override // com.yy.hiyo.mvp.base.b
    public /* bridge */ /* synthetic */ boolean i(Notify r1) {
        return j(r1);
    }

    protected boolean j(@NotNull Notify r2) {
        Intrinsics.checkNotNullParameter(r2, "notify");
        return Intrinsics.c(r2.header.roomid, this.h);
    }

    public final void k() {
        f();
        r.o().S(this);
    }

    public final void l() {
        r.o().B(this);
    }
}
