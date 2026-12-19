package com.yy.hiyo.game.framework.engine;

import android.view.MotionEvent;
import android.view.SurfaceView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.service.bean.GameContextDef$CommonGameKey$CocosErrorCode;
import com.yy.hiyo.game.service.bean.j;

/* JADX INFO: loaded from: classes8.dex */
public interface g {
    void D2();

    @Nullable
    SurfaceView F0();

    void H1(@GameContextDef$CommonGameKey$CocosErrorCode int r1, String r2);

    void J2(@GameContextDef$CommonGameKey$CocosErrorCode int r1, String r2);

    void M0();

    void R0(int r1, String r2, String r3, String r4, String r5);

    void Z1(CocoViewBean r1);

    @Nullable
    com.yy.hiyo.game.framework.core.base.b a();

    void g1(com.yy.appbase.common.c r1);

    @MainThread
    void o();

    void onExitGameFailure(int r1, String r2);

    void onExitGameSuccess();

    @MainThread
    void onGameReady();

    boolean onPreHandleTouchEvent(MotionEvent r1);

    void onStartGameSuccess();

    void onTryDownloadFile(String r1, int r2);

    @NonNull
    j r();

    void t0();
}
