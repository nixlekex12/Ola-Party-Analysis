package com.yy.hiyo.im.session.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import com.live.party.R;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.hiyo.relation.base.symbol.FriendSymbolView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public class a0 extends z {

    @Nullable
    private static final ViewDataBinding.i U = null;

    @Nullable
    private static final SparseIntArray V = null;

    @NonNull
    private final YYRelativeLayout R;

    @NonNull
    private final YYLinearLayout S;
    private long T;

    static {
        SparseIntArray r0 = new SparseIntArray();
        V = r0;
        r0.put(R.id.ll_nick, 17);
    }

    public a0(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 18, U, V));
    }

    private a0(androidx.databinding.f r22, View r23, Object[] r24) {
        super(r22, r23, 1, (YYTextView) r24[5], (YYTextView) r24[12], (YYView) r24[13], (YYTextView) r24[4], (FollowView) r24[15], (CircleImageView) r24[1], (YYImageView) r24[16], (YYImageView) r24[2], (YYConstraintLayout) r24[17], (YYTextView) r24[14], (YYSvgaImageView) r24[3], (YYImageView) r24[11], (FriendSymbolView) r24[9], (HagoOfficialLabel) r24[8], (YYTextView) r24[7], (YYTextView) r24[6]);
        this.T = -1;
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.f982J.setTag(null);
        YYRelativeLayout r0 = (YYRelativeLayout) r24[0];
        this.R = r0;
        r0.setTag(null);
        YYLinearLayout r1 = (YYLinearLayout) r24[10];
        this.S = r1;
        r1.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        this.O.setTag(null);
        this.P.setTag(null);
        H(r23);
        v();
    }

    private boolean M(com.yy.hiyo.im.session.model.j0 r5, int r6) {
        if (r6 != 0) goto L12;
        monitor-enter(this);
        this.T |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L12:
        if (r6 != 56) goto L21;
        monitor-enter(this);
        this.T |= 2;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return true;
    L17:
        th = move-exception;
        throw th;
    L21:
        if (r6 != 61) goto L30;
        monitor-enter(this);
        this.T |= 4;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return true;
    L26:
        th = move-exception;
        throw th;
    L30:
        if (r6 != 60) goto L39;
        monitor-enter(this);
        this.T |= 8;     // Catch: Throwable -> L35
        monitor-exit(this);     // Catch: Throwable -> L35
        return true;
    L35:
        th = move-exception;
        throw th;
    L39:
        if (r6 != 33) goto L48;
        monitor-enter(this);
        this.T |= 16;     // Catch: Throwable -> L44
        monitor-exit(this);     // Catch: Throwable -> L44
        return true;
    L44:
        th = move-exception;
        throw th;
    L48:
        if (r6 != 13) goto L56;
        monitor-enter(this);
        this.T |= 32;     // Catch: Throwable -> L53
        monitor-exit(this);     // Catch: Throwable -> L53
        return true;
    L53:
        th = move-exception;
        throw th;
    L56:
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean I(int r2, @Nullable Object r3) {
        if (com.yy.hiyo.im.session.a.a != r2) goto L5;
        N((com.yy.hiyo.im.session.model.j0) r3);
        return true;
    L5:
        return false;
    }

    public void N(@Nullable com.yy.hiyo.im.session.model.j0 r5) {
        K(0, r5);
        this.Q = r5;
        monitor-enter(this);
        this.T |= 1;     // Catch: Throwable -> L8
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
        long r2 = this.T;     // Catch: Throwable -> L150
        this.T = 0;     // Catch: Throwable -> L150
        monitor-exit(this);     // Catch: Throwable -> L150
        com.yy.hiyo.im.session.model.j0 r0 = this.Q;
        int r24 = 8;
        Drawable r25 = null;
        boolean r8 = true;
        if ((127 & r2) == 0) goto L88;
        long r6 = r2 & 65;
        if (r6 == 0) goto L34;
        if (r0 == null) goto L12;
        boolean r7 = r0.p();
        int r9 = r0.getSex();
    L13:
        if (r6 == 0) goto L18;
        if (r7 == false) goto L16;
        long r28 = 1048576;
    L17:
        r2 = r2 | r28;
        goto L18
    L16:
        r28 = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
    L18:
        if (r7 == false) goto L20;
        int r10 = 8;
    L21:
        if (r9 != 1) goto L23;
        boolean r11 = true;
    L25:
        if ((r2 & 65) == 0) goto L30;
        if (r11 == false) goto L28;
        long r29 = 1024;
    L29:
        r2 = r2 | r29;
        goto L30
    L28:
        r29 = 512;
    L30:
        if (r11 == false) goto L32;
        Context r12 = this.L.getContext();
        int r13 = R.drawable.icon_male_round;
    L33:
        Drawable r14 = androidx.appcompat.content.res.a.b(r12, r13);
    L35:
        long r210 = r2 & 67;
        if (r210 == 0) goto L48;
        if (r0 == null) goto L39;
        long r211 = r0.getUid();
    L41:
        if (r211 != 10) goto L43;
        boolean r31 = true;
    L44:
        if (r210 == 0) goto L50;
        if (r31 == false) goto L47;
        r2 = r2 | 4194304;
        goto L50
    L47:
        r2 = r2 | 2097152;
    L50:
        if ((r2 & 73) == 0) goto L53;
        if (r0 == null) goto L53;
        com.yy.hiyo.im.session.model.k0 r15 = r0.k();
    L55:
        if ((r2 & 81) == 0) goto L58;
        if (r0 == null) goto L58;
        String r32 = r0.j();
    L59:
        long r33 = r2 & 69;
        if (r33 == 0) goto L72;
        if (r0 == null) goto L63;
        UserOnlineDBBean r34 = r0.l();
    L64:
        if (r34 != null) goto L66;
        boolean r35 = true;
    L67:
        if (r33 == 0) goto L71;
        if (r35 == false) goto L70;
        r2 = r2 | 65536;
        goto L71
    L70:
        r2 = r2 | 32768;
    L71:
        long r26 = 97;
    L73:
        long r36 = r2 & r26;
        if (r36 == 0) goto L87;
        if (r0 == null) goto L77;
        boolean r37 = r0.n();
    L78:
        if (r36 == 0) goto L83;
        if (r37 == false) goto L81;
        long r38 = 4096;
    L82:
        r2 = r2 | r38;
        goto L83
    L81:
        r38 = 2048;
    L83:
        if (r37 == false) goto L85;
        int r39 = 0;
    L86:
        long r16 = r211;
        String r310 = r32;
        UserOnlineDBBean r17 = r34;
        int r18 = r39;
    L90:
        if ((r2 & 2097152) != 0) goto L92;
    L94:
        boolean r19 = false;
    L96:
        if ((32768 & r2) == 0) goto L101;
        if (r17 == null) goto L99;
        boolean r110 = r17.isOnline();
    L100:
        boolean r111 = !r110;
    L102:
        long r311 = r2 & 69;
        if (r311 == 0) goto L113;
        if (r35 == false) goto L106;
        r111 = true;
    L106:
        if (r311 == 0) goto L111;
        if (r111 == false) goto L109;
        long r312 = 256;
    L110:
        r2 = r2 | r312;
        goto L111
    L109:
        r312 = 128;
    L111:
        if (r111 == false) goto L113;
        int r112 = 8;
    L114:
        long r313 = r2 & 67;
        if (r313 == 0) goto L130;
        if (r31 == true) goto L119;
        r8 = r19;
    L119:
        if (r313 == 0) goto L124;
        if (r8 == false) goto L122;
        long r3 = r2 | 16384;
        long r113 = 262144;
    L123:
        r2 = r3 | r113;
        goto L124
    L122:
        r3 = r2 | 8192;
        r113 = 131072;
    L124:
        if (r8 == false) goto L126;
        r25 = androidx.appcompat.content.res.a.b(this.G.getContext(), R.drawable.icon_arrow_right);
    L126:
        if (r8 == true) goto L129;
        r24 = 0;
    L129:
        int r4 = r24;
        Drawable r5 = r25;
    L132:
        if ((r2 & 73) == 0) goto L135;
        com.yy.hiyo.im.session.viewmodel.n.p(this.A, r15);
        com.yy.hiyo.im.session.viewmodel.n.r(this.D, r15);
    L135:
        if ((r2 & 65) == 0) goto L138;
        com.yy.hiyo.im.session.viewmodel.n.b(this.B, r0);
        com.yy.hiyo.im.session.viewmodel.n.c(this.C, r0);
        com.yy.hiyo.im.session.viewmodel.n.e(this.E, r0);
        com.yy.hiyo.im.session.viewmodel.n.n(this.F, r0);
        com.yy.hiyo.im.session.viewmodel.n.y(this.F, r0);
        com.yy.hiyo.im.session.viewmodel.n.f(this.f982J, r0);
        com.yy.hiyo.im.session.viewmodel.n.D(this.K, r0);
        androidx.databinding.adapters.b.a(this.L, r14);
        this.L.setVisibility(r10);
        com.yy.hiyo.im.session.viewmodel.n.w(this.N, r0);
        com.yy.hiyo.im.session.viewmodel.n.T(this.N, r0);
    L138:
        if ((r2 & 67) == 0) goto L141;
        androidx.databinding.adapters.b.a(this.G, r5);
        com.yy.hiyo.im.session.viewmodel.n.l(this.R, r16, "imContactUser");
        this.S.setVisibility(r4);
        com.yy.hiyo.im.session.viewmodel.n.A(this.M, r16);
    L141:
        if ((r2 & 69) == 0) goto L144;
        this.H.setVisibility(r112);
        com.yy.hiyo.im.session.viewmodel.n.F(this.H, r17);
    L144:
        if ((97 & r2) == 0) goto L147;
        this.O.setVisibility(r18);
    L147:
        if ((r2 & 81) == 0) goto L155;
        androidx.databinding.adapters.d.d(this.P, r310);
        return;
    L155:
        return;
    L130:
        r5 = null;
        r4 = 0;
    L113:
        r112 = 0;
        goto L114
    L99:
        r110 = false;
        goto L100
    L101:
        r111 = false;
        goto L102
    L92:
        if (r16 != 13) goto L94;
        r19 = true;
        goto L96
    L85:
        r39 = 8;
        goto L86
    L77:
        r37 = false;
        goto L78
    L87:
        r16 = r211;
        r310 = r32;
        r17 = r34;
        r18 = 0;
        goto L90
    L66:
        r35 = false;
        goto L67
    L63:
        r34 = null;
        goto L64
    L72:
        r34 = null;
        r26 = 97;
        r35 = false;
    L58:
        r32 = null;
    L53:
        r15 = null;
        goto L55
    L43:
        r31 = false;
        goto L44
    L39:
        r211 = 0;
        goto L41
    L48:
        r211 = 0;
        r31 = false;
        goto L50
    L32:
        r12 = this.L.getContext();
        r13 = R.drawable.icon_female_round;
        goto L33
    L23:
        r11 = false;
        goto L25
    L20:
        r10 = 0;
        goto L21
    L12:
        r7 = false;
        r9 = 0;
        goto L13
    L34:
        r14 = null;
        r10 = 0;
        goto L35
    L88:
        r16 = 0;
        r14 = null;
        r15 = null;
        r17 = null;
        r310 = null;
        r10 = 0;
        r18 = 0;
        r31 = false;
        r35 = false;
    L150:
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
        if (this.T != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.T = 64;     // Catch: Throwable -> L8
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
        return M((com.yy.hiyo.im.session.model.j0) r2, r3);
    }
}
