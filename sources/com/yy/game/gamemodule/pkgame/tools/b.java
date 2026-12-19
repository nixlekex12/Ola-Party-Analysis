package com.yy.game.gamemodule.pkgame.tools;

import com.yy.appbase.service.n0;
import com.yy.framework.core.m;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface b extends n0 {

    public static final class a {
        @NotNull
        public static m a(@NotNull b r0) {
            return n0.a.a(r0);
        }
    }

    void AH(@NotNull YYPlaceHolderView r1, @NotNull Function0<Unit> r2);

    void Gw(@Nullable AbsGameWindow r1);

    void cF(@NotNull AbsGameWindow r1);
}
