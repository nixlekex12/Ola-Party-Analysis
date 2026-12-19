package com.yy.hiyo.im.session.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.im.session.viewmodel.SearchFriendViewModel;

/* JADX INFO: loaded from: classes8.dex */
public class r0 extends q0 {

    @Nullable
    private static final ViewDataBinding.i G = null;

    @Nullable
    private static final SparseIntArray H = null;

    @NonNull
    private final YYLinearLayout E;
    private long F;

    static {
    }

    public r0(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 3, G, H));
    }

    private r0(androidx.databinding.f r8, View r9, Object[] r10) {
        super(r8, r9, 1, (YYView) r10[1], (YYTextView) r10[2]);
        this.F = -1;
        this.A.setTag(null);
        YYLinearLayout r11 = (YYLinearLayout) r10[0];
        this.E = r11;
        r11.setTag(null);
        this.B.setTag(null);
        H(r9);
        v();
    }

    private boolean M(com.yy.hiyo.im.session.model.y r5, int r6) {
        if (r6 != 0) goto L12;
        monitor-enter(this);
        this.F |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L12:
        if (r6 != 43) goto L21;
        monitor-enter(this);
        this.F |= 4;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return true;
    L17:
        th = move-exception;
        throw th;
    L21:
        if (r6 != com.yy.hiyo.im.session.a.b) goto L29;
        monitor-enter(this);
        this.F |= 8;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return true;
    L26:
        th = move-exception;
        throw th;
    L29:
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean I(int r2, @Nullable Object r3) {
        if (65 != r2) goto L6;
        O((SearchFriendViewModel) r3);
    L8:
        return true;
    L6:
        if (com.yy.hiyo.im.session.a.a != r2) goto L9;
        N((com.yy.hiyo.im.session.model.y) r3);
        goto L8
    L9:
        return false;
    }

    public void N(@Nullable com.yy.hiyo.im.session.model.y r5) {
        K(0, r5);
        this.C = r5;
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

    public void O(@Nullable SearchFriendViewModel r1) {
        this.D = r1;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void m() {
        monitor-enter(this);
        long r0 = this.F;     // Catch: Throwable -> L31
        this.F = 0;     // Catch: Throwable -> L31
        monitor-exit(this);     // Catch: Throwable -> L31
        String r4 = null;
        com.yy.hiyo.im.session.model.y r5 = this.C;
        int r12 = 0;
        if ((29 & r0) == 0) goto L25;
        if ((r0 & 25) == 0) goto L11;
        if (r5 == null) goto L11;
        r4 = r5.getTitle();
    L11:
        long r6 = r0 & 21;
        if (r6 == 0) goto L25;
        if (r5 == null) goto L15;
        boolean r7 = r5.h();
    L16:
        if (r6 == 0) goto L21;
        if (r7 == false) goto L19;
        long r8 = 64;
    L20:
        r0 = r0 | r8;
        goto L21
    L19:
        r8 = 32;
    L21:
        if (r7 == true) goto L25;
        r12 = 8;
        goto L25
    L15:
        r7 = false;
    L25:
        if ((r0 & 21) == 0) goto L28;
        this.A.setVisibility(r12);
    L28:
        if ((r0 & 25) == 0) goto L36;
        androidx.databinding.adapters.d.d(this.B, r4);
        return;
    L36:
        return;
    L31:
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
        this.F = 16;     // Catch: Throwable -> L8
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
        return M((com.yy.hiyo.im.session.model.y) r2, r3);
    }
}
