package com.yy.hiyo.im.session.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;

/* JADX INFO: loaded from: classes8.dex */
public class i0 extends h0 {

    @Nullable
    private static final ViewDataBinding.i E = null;

    @Nullable
    private static final SparseIntArray F = null;

    @NonNull
    private final YYRelativeLayout C;
    private long D;

    static {
    }

    public i0(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 2, E, F));
    }

    private i0(androidx.databinding.f r5, View r6, Object[] r7) {
        super(r5, r6, 0, (PullToRefreshListView) r7[1]);
        this.D = -1;
        this.A.setTag(null);
        YYRelativeLayout r8 = (YYRelativeLayout) r7[0];
        this.C = r8;
        r8.setTag(null);
        H(r6);
        v();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean I(int r2, @Nullable Object r3) {
        if (1 != r2) goto L5;
        M((com.yy.hiyo.im.session.ui.adapter.b) r3);
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.im.session.databinding.h0
    public void M(@Nullable com.yy.hiyo.im.session.ui.adapter.b r5) {
        this.B = r5;
        monitor-enter(this);
        this.D |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(1);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void m() {
        monitor-enter(this);
        long r0 = this.D;     // Catch: Throwable -> L9
        this.D = 0;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        com.yy.hiyo.im.session.ui.adapter.b r4 = this.B;
        if ((r0 & 3) == 0) goto L14;
        com.yy.hiyo.im.session.viewmodel.n.K(this.A, r4);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean u() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.D != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.D = 2;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean z(int r1, Object r2, int r3) {
        return false;
    }
}
