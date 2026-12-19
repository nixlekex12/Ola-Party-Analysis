package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.handmark.pulltorefresh.library.PullToRefreshListView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class y0 extends ViewDataBinding {

    @NonNull
    public final PullToRefreshListView A;

    @Bindable
    protected com.yy.hiyo.im.session.ui.adapter.a B;

    protected y0(Object r1, View r2, int r3, PullToRefreshListView r4) {
        super(r1, r2, r3);
        this.A = r4;
    }

    public abstract void M(@Nullable com.yy.hiyo.im.session.ui.adapter.a r1);
}
