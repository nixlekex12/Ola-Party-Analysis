package com.yy.hiyo.bbs.base;

import androidx.fragment.app.FragmentActivity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface h {

    public interface a extends com.yy.hiyo.mvp.base.e {
    }

    public interface b extends com.yy.hiyo.mvp.base.g<a> {
    }

    @NotNull
    b getView(@NotNull FragmentActivity r1);

    void onDestroy();

    void onHide();

    void onShow();
}
