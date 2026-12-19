package com.yy.hiyo.game.framework.module.group.gamegroup;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.game.framework.module.group.gamegroup.handlers.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends a {
    public c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "groupId");
        super(r2);
    }

    public static /* synthetic */ void e(String r0, com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a r1, c r2, l r3) {
        f(r0, r1, r2, r3);
    }

    private static final void f(String r2, com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a r3, c r4, l r5) {
        Intrinsics.checkNotNullParameter(r2, "$groupId");
        Intrinsics.checkNotNullParameter(r3, "$notifier");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        j r6 = r5.tm(r2);
        com.yy.hiyo.game.framework.module.group.gamegroup.handlers.e r0 = new com.yy.hiyo.game.framework.module.group.gamegroup.handlers.e();
        r0.j(r2, r6, r3);
        r4.a().add(r0);
        g r1 = new g();
        r1.j(r2, r6, r3);
        r4.a().add(r1);
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.a
    public void b(@NotNull final String r4, @NotNull final com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a r5) {
        Intrinsics.checkNotNullParameter(r4, "groupId");
        Intrinsics.checkNotNullParameter(r5, "notifier");
        super.b(r4, r5);
        ServiceManagerProxy.c().d(l.class, new b(r4, r5, this));
    }
}
