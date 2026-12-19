package com.yy.appbase.service.web;

import android.app.Activity;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface b {
    void a();

    int from();

    Activity getActivity();

    void hideStatusView();

    boolean nativeGetGameIsInstall(String r1);

    void onRefreshComplete(@Nullable String r1, @Nullable String r2);

    void showLoading();

    void showNetError(String r1, int r2, String r3, String r4);
}
