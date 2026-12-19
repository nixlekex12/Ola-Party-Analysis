package com.yy.hiyo.im.session.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public class c0 extends b0 {

    @Nullable
    private static final ViewDataBinding.i G = null;

    @Nullable
    private static final SparseIntArray H = null;
    private long F;

    static {
        SparseIntArray r0 = new SparseIntArray();
        H = r0;
        r0.put(R.id.iv_icon, 1);
        r0.put(R.id.tv_add_new_friends, 2);
        r0.put(R.id.iv_enter, 3);
    }

    public c0(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 4, G, H));
    }

    private c0(androidx.databinding.f r10, View r11, Object[] r12) {
        super(r10, r11, 0, (YYImageView) r12[3], (YYImageView) r12[1], (YYRelativeLayout) r12[0], (YYTextView) r12[2]);
        this.F = -1;
        this.C.setTag(null);
        H(r11);
        v();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean I(int r2, @Nullable Object r3) {
        if (com.yy.hiyo.im.session.a.a != r2) goto L5;
        M((com.yy.hiyo.im.session.ui.adapter.d) r3);
        return true;
    L5:
        return false;
    }

    public void M(@Nullable com.yy.hiyo.im.session.ui.adapter.d r5) {
        this.E = r5;
        monitor-enter(this);
        this.F |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(com.yy.hiyo.im.session.a.a);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void m() {
        monitor-enter(this);
        long r0 = this.F;     // Catch: Throwable -> L9
        this.F = 0;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        com.yy.hiyo.im.session.ui.adapter.d r4 = this.E;
        if ((r0 & 3) == 0) goto L14;
        com.yy.hiyo.im.session.viewmodel.n.k(this.C, r4);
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
        if (this.F != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.F = 2;     // Catch: Throwable -> L8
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
