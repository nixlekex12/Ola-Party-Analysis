package com.yy.hiyo.channel.component.play.game.selector;

import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.f;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements f {
    public a() {
    }

    @Override // com.yy.hiyo.channel.cbase.module.f
    public boolean a(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.module.f
    public void b(@NotNull BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> r2, @NotNull GameInfo r3, @NotNull Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (r3.isFixing() == false) goto L5;
    L7:
        boolean r5 = false;
    L8:
        r4.invoke(Boolean.valueOf(r5));
        return;
    L5:
        if (r3.isFull() == true) goto L7;
        r5 = true;
        goto L8
    }
}
