package com.yy.hiyo.im.session.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes8.dex */
public class k0 extends j0 {

    @Nullable
    private static final ViewDataBinding.i I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f977J = null;

    @NonNull
    private final YYLinearLayout E;

    @Nullable
    private final b F;

    @NonNull
    private final YYView G;
    private long H;

    static {
        ViewDataBinding.i r0 = new ViewDataBinding.i(6);
        I = r0;
        r0.a(1, new String[]{"im_add_friends_entrance"}, new int[]{3}, new int[]{R.layout.im_add_friends_entrance});
        SparseIntArray r1 = new SparseIntArray();
        f977J = r1;
        r1.put(R.id.v_line, 4);
        r1.put(R.id.ll_container, 5);
    }

    public k0(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 6, I, f977J));
    }

    private k0(androidx.databinding.f r9, View r10, Object[] r11) {
        super(r9, r10, 0, (YYLinearLayout) r11[1], (YYFrameLayout) r11[5], (YYView) r11[4]);
        this.H = -1;
        this.A.setTag(null);
        YYLinearLayout r12 = (YYLinearLayout) r11[0];
        this.E = r12;
        r12.setTag(null);
        b r13 = (b) r11[3];
        this.F = r13;
        G(r13);
        YYView r14 = (YYView) r11[2];
        this.G = r14;
        r14.setTag(null);
        H(r10);
        v();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean I(int r2, @Nullable Object r3) {
        if (42 != r2) goto L5;
        M(((Boolean) r3).booleanValue());
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.im.session.databinding.j0
    public void M(boolean r5) {
        this.D = r5;
        monitor-enter(this);
        this.H |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(42);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void m() {
        monitor-enter(this);
        long r0 = this.H;     // Catch: Throwable -> L20
        this.H = 0;     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        boolean r4 = this.D;
        long r7 = r0 & 3;
        int r9 = 0;
        if (r7 == 0) goto L16;
        if (r7 == 0) goto L12;
        if (r4 == false) goto L10;
        long r8 = 8;
    L11:
        r0 = r0 | r8;
        goto L12
    L10:
        r8 = 4;
    L12:
        if (r4 == true) goto L16;
        r9 = 8;
    L16:
        if ((r0 & 3) == 0) goto L18;
        this.A.setVisibility(r9);
        this.G.setVisibility(r9);
    L18:
        ViewDataBinding.o(this.F);
        return;
    L20:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean u() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.H == 0) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L13
        return true;
    L7:
        monitor-exit(this);     // Catch: Throwable -> L13
        if (this.F.u() == false) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.H = 2;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        this.F.v();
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
