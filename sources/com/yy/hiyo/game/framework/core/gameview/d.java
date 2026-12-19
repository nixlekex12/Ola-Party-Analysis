package com.yy.hiyo.game.framework.core.gameview;

import android.view.SurfaceView;
import androidx.annotation.MainThread;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.gamemode.IGameDownloadInterface;
import com.yy.hiyo.game.base.gamemode.IGameMessageInterface;
import com.yy.hiyo.game.service.bean.GameContextDef$CommonGameKey$CocosErrorCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface d {
    void D2();

    @Nullable
    SurfaceView F0();

    void H1(@GameContextDef$CommonGameKey$CocosErrorCode int r1, @Nullable String r2);

    void J2(@GameContextDef$CommonGameKey$CocosErrorCode int r1, @Nullable String r2);

    void M0();

    void R0(int r1, @Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable String r5);

    @NotNull
    com.yy.hiyo.game.framework.core.base.b Xs();

    void YH(@Nullable IGameDownloadInterface r1);

    void Z1(@Nullable CocoViewBean r1);

    void g1(@Nullable com.yy.appbase.common.c r1);

    void hn(@Nullable com.yy.appbase.common.c r1);

    void onExitGameFailure(int r1, @Nullable String r2);

    void onExitGameSuccess();

    @MainThread
    void onGameReady();

    void onStartGameSuccess();

    void onTryDownloadFile(@Nullable String r1, int r2);

    @MainThread
    void pn();

    void qr(@Nullable IGameMessageInterface r1);

    void t0();
}
