package com.yy.hiyo.channel.plugins.innerpk.services.data;

import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.pk.base.audio.d;
import com.yy.hiyo.pk.base.audio.e;
import com.yy.hiyo.proto.r;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class c implements d {

    @NotNull
    private final j a;

    @NotNull
    private final com.yy.hiyo.pk.base.audio.a b;

    @NotNull
    private final com.yy.hiyo.channel.plugins.innerpk.services.a c;

    @Nullable
    private e d;

    public c(@NotNull j r2, @NotNull com.yy.hiyo.pk.base.audio.a r3) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "audioPkData");
        this.a = r2;
        this.b = r3;
        this.c = new com.yy.hiyo.channel.plugins.innerpk.services.a(r3);
        a();
    }

    private final void a() {
        r.o().B(this.c);
    }

    private final void b() {
        r.o().S(this.c);
        this.c.a();
    }

    @Override // com.yy.hiyo.pk.base.audio.d
    public void K1(@NotNull String r3, @Nullable n<? super Integer, ? super String, ? super Long, Unit> r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        ((com.yy.hiyo.channel.plugins.innerpk.services.b) this.a.c3(com.yy.hiyo.channel.plugins.innerpk.services.b.class)).K1(r3, r4, r5);
    }

    @Override // com.yy.hiyo.pk.base.audio.d
    public void g1(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        b();
        this.d = null;
        ((com.yy.hiyo.channel.plugins.innerpk.services.b) this.a.c3(com.yy.hiyo.channel.plugins.innerpk.services.b.class)).g1(r3);
    }

    @Override // com.yy.hiyo.pk.base.audio.d
    public void he(@NotNull e r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.d = r3;
        this.c.e(r3);
        ((com.yy.hiyo.channel.plugins.innerpk.services.b) this.a.c3(com.yy.hiyo.channel.plugins.innerpk.services.b.class)).he(r3);
    }

    @Override // com.yy.hiyo.pk.base.audio.d
    public void n7(@NotNull String r3, @Nullable n<? super Integer, ? super String, ? super com.yy.hiyo.pk.base.audio.bean.n, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        ((com.yy.hiyo.channel.plugins.innerpk.services.b) this.a.c3(com.yy.hiyo.channel.plugins.innerpk.services.b.class)).n7(r3, r4);
    }
}
