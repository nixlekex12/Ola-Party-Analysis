package com.yy.hiyo.im.session.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.im.session.viewmodel.SearchFriendViewModel;

/* JADX INFO: loaded from: classes8.dex */
public abstract class o0 extends ViewDataBinding {

    @NonNull
    public final YYEditText A;

    @NonNull
    public final YYImageView B;

    @NonNull
    public final YYImageView C;

    @NonNull
    public final YYImageView D;

    @NonNull
    public final PullToRefreshListView E;

    @NonNull
    public final YYRelativeLayout F;

    @NonNull
    public final YYRelativeLayout G;

    @NonNull
    public final CommonStatusLayout H;

    @NonNull
    public final YYTextView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NonNull
    public final YYTextView f979J;

    @NonNull
    public final YYTextView K;

    @NonNull
    public final YYTextView L;

    @NonNull
    public final YYTextView M;

    @NonNull
    public final YYTextView N;

    @Bindable
    protected SearchFriendViewModel O;

    @Bindable
    protected View.OnClickListener P;

    @Bindable
    protected com.yy.hiyo.im.session.ui.adapter.f Q;

    protected o0(Object r3, View r4, int r5, YYEditText r6, YYImageView r7, YYImageView r8, YYImageView r9, PullToRefreshListView r10, YYRelativeLayout r11, YYRelativeLayout r12, CommonStatusLayout r13, YYTextView r14, YYTextView r15, YYTextView r16, YYTextView r17, YYTextView r18, YYTextView r19) {
        super(r3, r4, r5);
        this.A = r6;
        this.B = r7;
        this.C = r8;
        this.D = r9;
        this.E = r10;
        this.F = r11;
        this.G = r12;
        this.H = r13;
        this.I = r14;
        this.f979J = r15;
        this.K = r16;
        this.L = r17;
        this.M = r18;
        this.N = r19;
    }

    public abstract void M(@Nullable com.yy.hiyo.im.session.ui.adapter.f r1);

    public abstract void N(@Nullable View.OnClickListener r1);

    public abstract void O(@Nullable SearchFriendViewModel r1);
}
