package com.yy.hiyo.channel.module.recommend.v2.main;

import com.yy.hiyo.channel.base.bean.j1;
import com.yy.hiyo.channel.module.recommend.base.bean.x0;
import com.yy.hiyo.channel.module.recommend.v2.data.DataFetcher;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class z {

    @NotNull
    public static final z a = null;

    static {
        a = new z();
    }

    private z() {
    }

    @NotNull
    public final j1 a(@NotNull com.yy.hiyo.channel.module.recommend.v2.common.a0 r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        j1 r0 = new j1();
        b0 r1 = b0.a;
        r0.S(r1.f(r4.a().getLabel()));
        com.yy.hiyo.channel.module.recommend.base.bean.n r2 = r4.b();
        if (r2 == null) goto L5;
        r0.L(r1.d(r2));
    L5:
        com.yy.hiyo.channel.module.recommend.base.bean.a0 r3 = r4.c();
        if (r3 == null) goto L8;
        r0.Q(String.valueOf(r3.b() + 1));
        r0.T(String.valueOf(r3.c() + 1));
        r0.D(String.valueOf(r3.a() + 1));
    L8:
        r0.O("2");
        if ((r4.b() instanceof x0) == false) goto L12;
        r0.R("1");
    L16:
        return r0;
    L12:
        if ((r4.a() instanceof com.yy.appbase.recommend.bean.g) == false) goto L16;
        if (Intrinsics.c("radio", ((com.yy.appbase.recommend.bean.g) r4.a()).getGid()) == false) goto L16;
        r0.R("2");
        goto L16
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.channelhiido.a b(@NotNull com.yy.hiyo.channel.module.recommend.v2.common.b0 r7) {
        Intrinsics.checkNotNullParameter(r7, "event");
        com.yy.hiyo.channel.module.recommend.base.channelhiido.a r0 = new com.yy.hiyo.channel.module.recommend.base.channelhiido.a();
        r0.e0(r7.a().getId());
        b0 r1 = b0.a;
        r0.f0(r1.f(r7.a().getLabel()));
        r0.W(r1.e(r7.b()));
        com.yy.hiyo.channel.module.recommend.base.bean.n r2 = r7.b();
        if (r2 == null) goto L5;
        r0.U(r1.d(r2));
    L5:
        com.yy.hiyo.channel.module.recommend.base.bean.a0 r3 = r7.c();
        if (r3 == null) goto L8;
        r0.b0(String.valueOf(r3.b() + 1));
        r0.g0(String.valueOf(r3.c() + 1));
        r0.G(String.valueOf(r3.a() + 1));
    L8:
        String r4 = "2";
        r0.Z("2");
        if ((r7.b() instanceof x0) == false) goto L12;
        r0.c0("1");
    L16:
        r0.L(r1.a(r7.a()));
        if (r7.a().isCityChannel() == false) goto L19;
        String r5 = "1";
    L20:
        r0.O(r5);
        if (r7.a().isOfficialChannel() == false) goto L23;
        String r8 = "1";
    L24:
        r0.P(r8);
        if (DataFetcher.a.r() == false) goto L27;
        r4 = "1";
    L27:
        r0.M(r4);
        return r0;
    L23:
        r8 = "2";
        goto L24
    L19:
        r5 = "2";
        goto L20
    L12:
        if ((r7.a() instanceof com.yy.appbase.recommend.bean.g) == false) goto L16;
        if (Intrinsics.c("radio", ((com.yy.appbase.recommend.bean.g) r7.a()).getGid()) == false) goto L16;
        r0.c0("2");
        goto L16
    }
}
