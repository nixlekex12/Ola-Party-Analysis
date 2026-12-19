package com.yy.game.gamemodule.pkgame.gameresult.ui.rec;

import com.yy.base.logger.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class RecUserModel {
    public RecUserModel() {
    }

    public final void a(@NotNull GameInfo r2, @NotNull Function1<? super List<a>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        Intrinsics.checkNotNullParameter(r3, "callback");
        m.l("RecUserModel", "ab为关", new Object[0]);
    }
}
