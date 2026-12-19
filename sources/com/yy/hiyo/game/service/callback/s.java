package com.yy.hiyo.game.service.callback;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.game.base.module.ISupportHandler;

/* JADX INFO: loaded from: classes8.dex */
public interface s {
    @Nullable
    androidx.lifecycle.t<Boolean> a();

    com.yy.hiyo.game.loading.a b();

    com.yy.hiyo.game.service.m c();

    boolean d();

    @NonNull
    ViewGroup getGameViewContainer();

    @Nullable
    t getRoomGameBridge();

    @Nullable
    ISupportHandler getSupportHandler();
}
