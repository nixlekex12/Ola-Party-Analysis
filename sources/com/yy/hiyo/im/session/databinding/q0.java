package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.im.session.viewmodel.SearchFriendViewModel;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q0 extends ViewDataBinding {

    @NonNull
    public final YYView A;

    @NonNull
    public final YYTextView B;

    @Bindable
    protected com.yy.hiyo.im.session.model.y C;

    @Bindable
    protected SearchFriendViewModel D;

    protected q0(Object r1, View r2, int r3, YYView r4, YYTextView r5) {
        super(r1, r2, r3);
        this.A = r4;
        this.B = r5;
    }
}
