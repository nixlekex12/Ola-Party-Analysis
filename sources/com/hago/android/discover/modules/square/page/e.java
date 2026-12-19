package com.hago.android.discover.modules.square.page;

import android.view.View;
import com.hago.android.discover.data.DiscoverRankListType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface e {
    @NotNull
    View getPage();

    @NotNull
    String getTitle();

    @NotNull
    DiscoverRankListType getType();

    void onHide();

    void onShow();
}
