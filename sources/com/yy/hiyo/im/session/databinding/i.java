package com.yy.hiyo.im.session.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;

/* JADX INFO: loaded from: classes8.dex */
public class i extends h {

    @Nullable
    private static final ViewDataBinding.i K = null;

    @Nullable
    private static final SparseIntArray L = null;

    @NonNull
    private final YYFrameLayout G;
    private b H;
    private a I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f975J;

    public static class a implements View.OnClickListener {
        private ChatSessionViewModel a;

        public a() {
        }

        public a a(ChatSessionViewModel r1) {
            this.a = r1;
            if (r1 != null) goto L6;
            return null;
        L6:
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.Nf(r2);
        }
    }

    public static class b implements View.OnClickListener {
        private ChatSessionViewModel a;

        public b() {
        }

        public b a(ChatSessionViewModel r1) {
            this.a = r1;
            if (r1 != null) goto L6;
            return null;
        L6:
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.Yf(r2);
        }
    }

    static {
        SparseIntArray r0 = new SparseIntArray();
        L = r0;
        r0.put(R.id.iv_icon, 3);
        r0.put(R.id.tv_title, 4);
        r0.put(R.id.tv_desc, 5);
    }

    public i(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 6, K, L));
    }

    private i(androidx.databinding.f r11, View r12, Object[] r13) {
        super(r11, r12, 1, (YYImageView) r13[2], (YYImageView) r13[3], (YYTextView) r13[1], (YYTextView) r13[5], (YYTextView) r13[4]);
        this.f975J = -1;
        this.A.setTag(null);
        YYFrameLayout r14 = (YYFrameLayout) r13[0];
        this.G = r14;
        r14.setTag(null);
        this.C.setTag(null);
        H(r12);
        v();
    }

    private boolean N(ObservableField<Boolean> r3, int r4) {
        if (r4 != 0) goto L11;
        monitor-enter(this);
        this.f975J |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L11:
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean I(int r2, @Nullable Object r3) {
        if (65 != r2) goto L5;
        M((ChatSessionViewModel) r3);
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.im.session.databinding.h
    public void M(@Nullable ChatSessionViewModel r5) {
        this.F = r5;
        monitor-enter(this);
        this.f975J |= 2;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(65);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void m() {
        monitor-enter(this);
        long r0 = this.f975J;     // Catch: Throwable -> L40
        this.f975J = 0;     // Catch: Throwable -> L40
        monitor-exit(this);     // Catch: Throwable -> L40
        ChatSessionViewModel r4 = this.F;
        long r7 = r0 & 7;
        int r11 = 0;
        b r12 = null;
        if (r7 == 0) goto L32;
        if (r4 == null) goto L9;
        ObservableField<Boolean> r8 = r4.s;
    L10:
        K(0, r8);
        if (r8 == null) goto L13;
        Boolean r9 = r8.get();
    L14:
        boolean r10 = ViewDataBinding.F(r9);
        if (r7 == 0) goto L20;
        if (r10 == false) goto L18;
        long r13 = 16;
    L19:
        r0 = r0 | r13;
        goto L20
    L18:
        r13 = 8;
    L20:
        if (r10 == false) goto L23;
        r11 = 8;
    L23:
        if ((r0 & 6) == 0) goto L32;
        if (r4 == null) goto L32;
        b r14 = this.H;
        if (r14 != null) goto L28;
        r14 = new b();
        this.H = r14;
    L28:
        r12 = r14.a(r4);
        a r15 = this.I;
        if (r15 != null) goto L31;
        r15 = new a();
        this.I = r15;
    L31:
        a r5 = r15.a(r4);
    L34:
        if ((r0 & 6) == 0) goto L37;
        this.A.setOnClickListener(r12);
        this.C.setOnClickListener(r5);
    L37:
        if ((r0 & 7) == 0) goto L45;
        this.G.setVisibility(r11);
        return;
    L45:
        return;
    L13:
        r9 = null;
        goto L14
    L9:
        r8 = null;
    L32:
        r5 = null;
    L40:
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
        if (this.f975J != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.f975J = 4;     // Catch: Throwable -> L8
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
        return N((ObservableField) r2, r3);
    }
}
