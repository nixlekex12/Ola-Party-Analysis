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
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.ui.widget.MutipleAvatarView;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class d1 extends c1 {

    @Nullable
    private static final ViewDataBinding.i L = null;

    @Nullable
    private static final SparseIntArray M = null;

    @NonNull
    private final YYRelativeLayout G;

    @NonNull
    private final YYTextView H;
    private androidx.databinding.h I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private androidx.databinding.h f971J;
    private long K;

    class a implements androidx.databinding.h {
        final /* synthetic */ d1 a;

        a(d1 r1) {
            this.a = r1;
        }

        @Override // androidx.databinding.h
        public void a() {
            int r0 = MutipleAvatarView.U(this.a.B);
            ChatSession r1 = this.a.F;
            if (r1 == null) goto L5;
            boolean r2 = true;
        L6:
            if (r2 == false) goto L9;
            r1.Z(r0);
            return;
        L9:
            return;
        L5:
            r2 = false;
            goto L6
        }
    }

    class b implements androidx.databinding.h {
        final /* synthetic */ d1 a;

        b(d1 r1) {
            this.a = r1;
        }

        @Override // androidx.databinding.h
        public void a() {
            List<String> r0 = MutipleAvatarView.T(this.a.B);
            ChatSession r1 = this.a.F;
            if (r1 == null) goto L5;
            boolean r2 = true;
        L6:
            if (r2 == false) goto L9;
            r1.U(r0);
            return;
        L9:
            return;
        L5:
            r2 = false;
            goto L6
        }
    }

    static {
        SparseIntArray r0 = new SparseIntArray();
        M = r0;
        r0.put(R.id.div1, 6);
    }

    public d1(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 7, L, M));
    }

    private d1(androidx.databinding.f r11, View r12, Object[] r13) {
        super(r11, r12, 1, (YYView) r13[6], (MutipleAvatarView) r13[1], (YYTextView) r13[5], (YYTextView) r13[4], (YYTextView) r13[2]);
        this.I = new a(this);
        this.f971J = new b(this);
        this.K = -1;
        this.B.setTag(null);
        YYRelativeLayout r14 = (YYRelativeLayout) r13[0];
        this.G = r14;
        r14.setTag(null);
        YYTextView r15 = (YYTextView) r13[3];
        this.H = r15;
        r15.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        H(r12);
        v();
    }

    private boolean M(ChatSession r5, int r6) {
        if (r6 != 0) goto L12;
        monitor-enter(this);
        this.K |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L12:
        if (r6 != 16) goto L21;
        monitor-enter(this);
        this.K |= 2;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return true;
    L17:
        th = move-exception;
        throw th;
    L21:
        if (r6 != 6) goto L30;
        monitor-enter(this);
        this.K |= 4;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return true;
    L26:
        th = move-exception;
        throw th;
    L30:
        if (r6 != 4) goto L39;
        monitor-enter(this);
        this.K |= 8;     // Catch: Throwable -> L35
        monitor-exit(this);     // Catch: Throwable -> L35
        return true;
    L35:
        th = move-exception;
        throw th;
    L39:
        if (r6 != 57) goto L48;
        monitor-enter(this);
        this.K |= 16;     // Catch: Throwable -> L44
        monitor-exit(this);     // Catch: Throwable -> L44
        return true;
    L44:
        th = move-exception;
        throw th;
    L48:
        if (r6 != com.yy.hiyo.im.session.a.b) goto L57;
        monitor-enter(this);
        this.K |= 32;     // Catch: Throwable -> L53
        monitor-exit(this);     // Catch: Throwable -> L53
        return true;
    L53:
        th = move-exception;
        throw th;
    L57:
        if (r6 != 48) goto L65;
        monitor-enter(this);
        this.K |= 64;     // Catch: Throwable -> L62
        monitor-exit(this);     // Catch: Throwable -> L62
        return true;
    L62:
        th = move-exception;
        throw th;
    L65:
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean I(int r2, @Nullable Object r3) {
        if (com.yy.hiyo.im.session.a.a != r2) goto L5;
        N((ChatSession) r3);
        return true;
    L5:
        return false;
    }

    public void N(@Nullable ChatSession r5) {
        K(0, r5);
        this.F = r5;
        monitor-enter(this);
        this.K |= 1;     // Catch: Throwable -> L8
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
        long r2 = this.K;     // Catch: Throwable -> L131
        this.K = 0;     // Catch: Throwable -> L131
        monitor-exit(this);     // Catch: Throwable -> L131
        ChatSession r0 = this.F;
        boolean r24 = true;
        int r28 = 0;
        if ((255 & r2) != 0) goto L9;
        String r6 = null;
        CharSequence r7 = null;
        List<String> r38 = null;
        int r8 = 0;
        boolean r9 = false;
        boolean r10 = false;
        int r11 = 0;
        int r37 = 0;
    L57:
        if ((r2 & 163840) == 0) goto L70;
        if (r0 == null) goto L60;
        int r13 = r0.g();
    L62:
        if ((r2 & 32768) == 0) goto L65;
        if (r13 != 4) goto L65;
        boolean r18 = true;
    L67:
        if ((131072 & r2) == 0) goto L71;
        if (r13 == 4) goto L71;
    L73:
        if ((r2 & 1024) == 0) goto L75;
        String r12 = String.valueOf(r8);
    L76:
        long r14 = r2 & 145;
        if (r14 == 0) goto L105;
        if (r10 == false) goto L80;
        r12 = "99+";
    L80:
        String r27 = r12;
        if (r9 == true) goto L84;
        r18 = false;
    L84:
        if (r9 == true) goto L87;
        r24 = false;
    L87:
        if (r14 == 0) goto L93;
        if (r18 == false) goto L90;
        long r15 = 512;
    L91:
        r2 = r2 | r15;
        goto L93
    L90:
        r15 = 256;
    L93:
        if ((r2 & 145) == 0) goto L98;
        if (r24 == false) goto L96;
        long r16 = 8192;
    L97:
        r2 = r2 | r16;
        goto L98
    L96:
        r16 = 4096;
    L98:
        if (r18 == false) goto L100;
        int r17 = 0;
    L101:
        if (r24 == true) goto L104;
        r28 = 4;
    L104:
        int r19 = r17;
        String r20 = r27;
        int r110 = r28;
    L107:
        if ((129 & r2) == 0) goto L110;
        com.yy.hiyo.im.session.viewmodel.n.m(this.B, r0);
    L110:
        if ((131 & r2) == 0) goto L113;
        com.yy.hiyo.im.session.viewmodel.n.H(this.B, r11);
    L113:
        if ((128 & r2) == 0) goto L116;
        MutipleAvatarView.W(this.B, this.I);
        MutipleAvatarView.V(this.B, this.f971J);
    L116:
        if ((133 & r2) == 0) goto L119;
        com.yy.hiyo.im.session.viewmodel.n.v(this.B, r38);
    L119:
        if ((137 & r2) == 0) goto L122;
        com.yy.hiyo.im.session.viewmodel.n.u(this.B, r37);
    L122:
        if ((r2 & 145) == 0) goto L125;
        this.H.setVisibility(r19);
        androidx.databinding.adapters.d.d(this.E, r20);
        this.E.setVisibility(r110);
    L125:
        if ((r2 & 193) == 0) goto L128;
        androidx.databinding.adapters.d.d(this.C, r7);
    L128:
        if ((r2 & 161) == 0) goto L136;
        androidx.databinding.adapters.d.d(this.D, r6);
        return;
    L136:
        return;
    L100:
        r17 = 4;
        goto L101
    L105:
        r20 = null;
        r19 = 0;
        r110 = 0;
        goto L107
    L75:
        r12 = null;
    L71:
        r24 = false;
    L65:
        r18 = false;
        goto L67
    L60:
        r13 = 0;
        goto L62
    L70:
        r18 = false;
        goto L71
    L9:
        if ((r2 & 161) == 0) goto L12;
        if (r0 == null) goto L12;
        r6 = r0.getTitle();
    L13:
        long r29 = r2 & 145;
        if (r29 == 0) goto L34;
        if (r0 == null) goto L17;
        r8 = r0.E();
    L18:
        if (r8 <= 0) goto L20;
        r9 = true;
    L22:
        if (r8 <= 99) goto L24;
        r10 = true;
    L25:
        if (r29 == 0) goto L30;
        if (r9 == false) goto L28;
        r2 = (r2 | 32768) | 131072;
        goto L30
    L28:
        r2 = (r2 | 16384) | 65536;
    L30:
        if ((r2 & 145) == 0) goto L36;
        if (r10 == false) goto L33;
        r2 = r2 | 2048;
        goto L36
    L33:
        r2 = r2 | 1024;
    L36:
        if ((r2 & 193) == 0) goto L39;
        if (r0 == null) goto L39;
        r7 = r0.B();
    L41:
        if ((r2 & 131) == 0) goto L44;
        if (r0 == null) goto L44;
        r11 = r0.l();
    L46:
        if ((r2 & 137) == 0) goto L49;
        if (r0 == null) goto L49;
        int r33 = r0.h();
        long r210 = 133;
    L51:
        if ((r2 & r210) == 0) goto L54;
        if (r0 == null) goto L54;
        r37 = r33;
        r38 = r0.e();
    L54:
        r38 = null;
        r37 = r33;
    L49:
        r210 = 133;
        r33 = 0;
    L44:
        r11 = 0;
    L39:
        r7 = null;
        goto L41
    L24:
        r10 = false;
        goto L25
    L20:
        r9 = false;
        goto L22
    L17:
        r8 = 0;
        goto L18
    L34:
        r8 = 0;
        r9 = false;
        r10 = false;
    L12:
        r6 = null;
    L131:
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
        if (this.K != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.K = 128;     // Catch: Throwable -> L8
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
        return M((ChatSession) r2, r3);
    }
}
