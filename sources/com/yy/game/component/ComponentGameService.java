package com.yy.game.component;

import com.yy.framework.core.m;
import com.yy.hiyo.game.base.module.ISupportHandler;
import com.yy.hiyo.game.framework.g;
import com.yy.hiyo.game.service.c;
import com.yy.hiyo.game.service.d;
import com.yy.hiyo.game.service.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ComponentGameService implements d {
    public ComponentGameService(@NotNull final m r3) {
        Intrinsics.checkNotNullParameter(r3, "env");
        g.d.d(8, new AnonymousClass1(r3));
    }

    @Override // com.yy.hiyo.game.service.d
    @NotNull
    public ISupportHandler J8(@NotNull m r2, @NotNull c r3, @NotNull x r4) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "iCocosProxyService");
        Intrinsics.checkNotNullParameter(r4, "playerCallback");
        return new com.yy.game.component.componentgame.a(r2, r3, r4);
    }
}
