package com.yy.hiyo.bbs.bussiness.post.postdetail.base;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface a {
    @Nullable
    RecyclerView getRecyclerView();

    @NotNull
    View getView();

    void onPageHide();

    void onPageShow();
}
