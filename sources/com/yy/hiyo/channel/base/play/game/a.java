package com.yy.hiyo.channel.base.play.game;

import com.yy.hiyo.game.base.bean.GameInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final boolean a(@Nullable GameInfo r2) {
        if (r2 != null) goto L4;
    L6:
        return false;
    L4:
        if (r2.getGameType() != (-1)) goto L6;
        return true;
    }

    public final boolean b(@Nullable GameInfo r2) {
        if (r2 != null) goto L4;
    L6:
        return false;
    L4:
        if (r2.getGameType() != (-2)) goto L6;
        return true;
    }
}
