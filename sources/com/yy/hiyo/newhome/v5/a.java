package com.yy.hiyo.newhome.v5;

import android.graphics.Point;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends com.hgrouter.service.b {

    /* JADX INFO: renamed from: com.yy.hiyo.newhome.v5.a$a, reason: collision with other inner class name */
    public interface InterfaceC2203a {
        @Nullable
        Point getTopViewLocation();
    }

    @Nullable
    InterfaceC2203a MB();

    @NotNull
    GameListTopUserInfoData aE();

    void sd(@Nullable InterfaceC2203a r1);
}
