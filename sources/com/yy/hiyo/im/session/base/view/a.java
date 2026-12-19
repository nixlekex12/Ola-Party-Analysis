package com.yy.hiyo.im.session.base.view;

import android.view.View;
import android.view.ViewStub;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    @NotNull
    View a(@NotNull ViewStub r1);

    @Nullable
    View b();

    void onHide();

    void onShow();
}
