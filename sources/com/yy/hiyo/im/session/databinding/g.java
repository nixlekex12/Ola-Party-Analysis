package com.yy.hiyo.im.session.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;

/* JADX INFO: loaded from: classes8.dex */
public class g extends f {

    @Nullable
    private static final ViewDataBinding.i M = null;

    @Nullable
    private static final SparseIntArray N = null;

    @NonNull
    private final YYFrameLayout I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private b f973J;
    private a K;
    private long L;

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
            this.a.Mf(r2);
        }
    }

    static {
        SparseIntArray r0 = new SparseIntArray();
        N = r0;
        r0.put(R.id.iv_icon, 4);
    }

    public g(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 5, M, N));
    }

    private g(androidx.databinding.f r10, View r11, Object[] r12) {
        super(r10, r11, 0, (YYImageView) r12[4], (YYTextView) r12[3], (YYTextView) r12[2], (YYTextView) r12[1]);
        this.L = -1;
        YYFrameLayout r13 = (YYFrameLayout) r12[0];
        this.I = r13;
        r13.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        H(r11);
        v();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean I(int r2, @Nullable Object r3) {
        if (52 != r2) goto L6;
        O((String) r3);
    L14:
        return true;
    L6:
        if (65 != r2) goto L9;
        P((ChatSessionViewModel) r3);
        goto L14
    L9:
        if (23 != r2) goto L12;
        M((Integer) r3);
        goto L14
    L12:
        if (51 != r2) goto L15;
        N((String) r3);
        goto L14
    L15:
        return false;
    }

    @Override // com.yy.hiyo.im.session.databinding.f
    public void M(@Nullable Integer r5) {
        this.F = r5;
        monitor-enter(this);
        this.L |= 4;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(23);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.im.session.databinding.f
    public void N(@Nullable String r5) {
        this.G = r5;
        monitor-enter(this);
        this.L |= 8;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(51);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.im.session.databinding.f
    public void O(@Nullable String r5) {
        this.H = r5;
        monitor-enter(this);
        this.L |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(52);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.im.session.databinding.f
    public void P(@Nullable ChatSessionViewModel r5) {
        this.E = r5;
        monitor-enter(this);
        this.L |= 2;     // Catch: Throwable -> L8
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
        long r2 = this.L;     // Catch: Throwable -> L66
        this.L = 0;     // Catch: Throwable -> L66
        monitor-exit(this);     // Catch: Throwable -> L66
        String r0 = this.H;
        ChatSessionViewModel r6 = this.E;
        Integer r7 = this.F;
        String r8 = this.G;
        boolean r17 = false;
        View.OnClickListener r20 = null;
        if ((r2 & 22) != 0) goto L9;
    L29:
        String r9 = null;
    L30:
        long r11 = 24 & r2;
        if ((384 & r2) != 0) goto L33;
        a r10 = null;
        b r12 = null;
    L49:
        long r13 = 22 & r2;
        if (r13 == 0) goto L54;
        if (r17 == false) goto L53;
        r20 = r10;
        goto L54
    L53:
        r20 = r12;
    L54:
        View.OnClickListener r14 = r20;
        if (r13 == 0) goto L58;
        this.B.setOnClickListener(r14);
    L58:
        if ((r2 & 20) == 0) goto L61;
        androidx.databinding.adapters.d.d(this.B, r9);
    L61:
        if ((r2 & 17) == 0) goto L63;
        androidx.databinding.adapters.d.d(this.C, r0);
    L63:
        if (r11 == 0) goto L71;
        androidx.databinding.adapters.d.d(this.D, r8);
        return;
    L71:
        return;
    L33:
        if ((r2 & 128) == 0) goto L39;
        if (r6 == null) goto L39;
        b r15 = this.f973J;
        if (r15 != null) goto L38;
        r15 = new b();
        this.f973J = r15;
    L38:
        r12 = r15.a(r6);
    L41:
        if ((r2 & 256) == 0) goto L47;
        if (r6 == null) goto L47;
        a r16 = this.K;
        if (r16 != null) goto L46;
        r16 = new a();
        this.K = r16;
    L46:
        r10 = r16.a(r6);
    L47:
        r10 = null;
    L39:
        r12 = null;
        goto L41
    L9:
        if (ViewDataBinding.E(r7) != 0) goto L12;
        r17 = true;
    L12:
        if ((r2 & 20) == 0) goto L18;
        if (r17 == false) goto L15;
        long r18 = 64;
    L16:
        r2 = r2 | r18;
        goto L18
    L15:
        r18 = 32;
    L18:
        if ((r2 & 22) == 0) goto L23;
        if (r17 == false) goto L21;
        r2 = r2 | 256;
        goto L23
    L21:
        r2 = r2 | 128;
    L23:
        if ((r2 & 20) == 0) goto L29;
        Resources r19 = this.B.getResources();
        if (r17 == false) goto L27;
        int r110 = R.string.im_bind_contact;
    L28:
        r9 = r19.getString(r110);
        goto L30
    L27:
        r110 = R.string.add_friends;
    L66:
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
        if (this.L != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.L = 16;     // Catch: Throwable -> L8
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
