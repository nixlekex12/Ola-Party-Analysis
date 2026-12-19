package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.im.session.model.SearchFriend;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f0 extends ViewDataBinding {

    @NonNull
    public final YYView A;

    @NonNull
    public final FollowView B;

    @NonNull
    public final CircleImageView C;

    @NonNull
    public final YYImageView D;

    @NonNull
    public final YYTextView E;

    @NonNull
    public final YYTextView F;

    @Bindable
    protected SearchFriend G;

    protected f0(Object r1, View r2, int r3, YYView r4, FollowView r5, CircleImageView r6, YYImageView r7, YYTextView r8, YYTextView r9) {
        super(r1, r2, r3);
        this.A = r4;
        this.B = r5;
        this.C = r6;
        this.D = r7;
        this.E = r8;
        this.F = r9;
    }
}
