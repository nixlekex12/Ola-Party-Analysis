package com.yy.hiyo.game.loading;

import android.view.View;
import com.yy.base.imageloader.view.RecycleImageView;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    boolean b3();

    @Nullable
    RecycleImageView getGameLoadingBackground();

    @Nullable
    View getView();

    void onHide();

    void onShow();
}
