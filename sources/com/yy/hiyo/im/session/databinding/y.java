package com.yy.hiyo.im.session.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes8.dex */
public class y extends x {

    @Nullable
    private static final ViewDataBinding.i F = null;

    @Nullable
    private static final SparseIntArray G = null;

    @NonNull
    private final YYRelativeLayout D;
    private long E;

    static {
        SparseIntArray r0 = new SparseIntArray();
        G = r0;
        r0.put(R.id.space, 2);
    }

    public y(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 3, F, G));
    }

    private y(androidx.databinding.f r8, View r9, Object[] r10) {
        super(r8, r9, 1, (YYView) r10[2], (YYTextView) r10[1]);
        this.E = -1;
        YYRelativeLayout r11 = (YYRelativeLayout) r10[0];
        this.D = r11;
        r11.setTag(null);
        this.B.setTag(null);
        H(r9);
        v();
    }

    private boolean M(com.yy.hiyo.im.session.model.i0 r5, int r6) {
        if (r6 != 0) goto L12;
        monitor-enter(this);
        this.E |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L12:
        if (r6 != 55) goto L20;
        monitor-enter(this);
        this.E |= 2;     // Catch: Throwable -> L17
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
        N((com.yy.hiyo.im.session.model.i0) r3);
        return true;
    L5:
        return false;
    }

    public void N(@Nullable com.yy.hiyo.im.session.model.i0 r5) {
        K(0, r5);
        this.C = r5;
        monitor-enter(this);
        this.E |= 1;     // Catch: Throwable -> L8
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
        long r0 = this.E;     // Catch: Throwable -> L12
        this.E = 0;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        com.yy.hiyo.im.session.model.i0 r4 = this.C;
        String r5 = null;
        long r1 = r0 & 7;
        if (r1 == 0) goto L9;
        if (r4 == null) goto L9;
        r5 = r4.h();
    L9:
        if (r1 == 0) goto L17;
        androidx.databinding.adapters.d.d(this.B, r5);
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
        if (this.E != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.E = 4;     // Catch: Throwable -> L8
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
        return M((com.yy.hiyo.im.session.model.i0) r2, r3);
    }
}
