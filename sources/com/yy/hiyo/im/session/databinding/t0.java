package com.yy.hiyo.im.session.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;

/* JADX INFO: loaded from: classes8.dex */
public class t0 extends s0 {

    @Nullable
    private static final ViewDataBinding.i D = null;

    @Nullable
    private static final SparseIntArray E = null;

    @NonNull
    private final YYRelativeLayout B;
    private long C;

    static {
    }

    public t0(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 1, D, E));
    }

    private t0(androidx.databinding.f r3, View r4, Object[] r5) {
        super(r3, r4, 1);
        this.C = -1;
        YYRelativeLayout r6 = (YYRelativeLayout) r5[0];
        this.B = r6;
        r6.setTag(null);
        H(r4);
        v();
    }

    private boolean M(com.yy.hiyo.im.session.model.b r5, int r6) {
        if (r6 != 0) goto L12;
        monitor-enter(this);
        this.C |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L12:
        if (r6 != 15) goto L20;
        monitor-enter(this);
        this.C |= 2;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return true;
    L17:
        th = move-exception;
        throw th;
    L20:
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean I(int r2, @Nullable Object r3) {
        if (com.yy.hiyo.im.session.a.a != r2) goto L5;
        N((com.yy.hiyo.im.session.model.b) r3);
        return true;
    L5:
        return false;
    }

    public void N(@Nullable com.yy.hiyo.im.session.model.b r5) {
        K(0, r5);
        this.A = r5;
        monitor-enter(this);
        this.C |= 1;     // Catch: Throwable -> L8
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
        long r0 = this.C;     // Catch: Throwable -> L12
        this.C = 0;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        String r4 = null;
        com.yy.hiyo.im.session.model.b r5 = this.A;
        long r1 = r0 & 7;
        if (r1 == 0) goto L9;
        if (r5 == null) goto L9;
        r4 = r5.E0();
    L9:
        if (r1 == 0) goto L17;
        com.yy.hiyo.im.session.viewmodel.n.I(this.B, r4, r5);
        return;
    L17:
        return;
    L12:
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
        if (this.C != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.C = 4;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean z(int r1, Object r2, int r3) {
        if (r1 == 0) goto L6;
        return false;
    L6:
        return M((com.yy.hiyo.im.session.model.b) r2, r3);
    }
}
