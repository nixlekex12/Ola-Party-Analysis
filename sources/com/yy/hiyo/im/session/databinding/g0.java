package com.yy.hiyo.im.session.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.im.session.model.SearchFriend;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public class g0 extends f0 {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.i f974J = null;

    @Nullable
    private static final SparseIntArray K = null;

    @NonNull
    private final YYRelativeLayout H;
    private long I;

    static {
        SparseIntArray r0 = new SparseIntArray();
        K = r0;
        r0.put(R.id.div1, 6);
    }

    public g0(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 7, f974J, K));
    }

    private g0(androidx.databinding.f r12, View r13, Object[] r14) {
        super(r12, r13, 1, (YYView) r14[6], (FollowView) r14[5], (CircleImageView) r14[1], (YYImageView) r14[2], (YYTextView) r14[4], (YYTextView) r14[3]);
        this.I = -1;
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        YYRelativeLayout r15 = (YYRelativeLayout) r14[0];
        this.H = r15;
        r15.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        H(r13);
        v();
    }

    private boolean M(SearchFriend r5, int r6) {
        if (r6 != 0) goto L12;
        monitor-enter(this);
        this.I |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L12:
        if (r6 != 56) goto L21;
        monitor-enter(this);
        this.I |= 2;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return true;
    L17:
        th = move-exception;
        throw th;
    L21:
        if (r6 != 22) goto L30;
        monitor-enter(this);
        this.I |= 4;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return true;
    L26:
        th = move-exception;
        throw th;
    L30:
        if (r6 != 29) goto L39;
        monitor-enter(this);
        this.I |= 8;     // Catch: Throwable -> L35
        monitor-exit(this);     // Catch: Throwable -> L35
        return true;
    L35:
        th = move-exception;
        throw th;
    L39:
        if (r6 != 20) goto L48;
        monitor-enter(this);
        this.I |= 16;     // Catch: Throwable -> L44
        monitor-exit(this);     // Catch: Throwable -> L44
        return true;
    L44:
        th = move-exception;
        throw th;
    L48:
        if (r6 != 12) goto L57;
        monitor-enter(this);
        this.I |= 32;     // Catch: Throwable -> L53
        monitor-exit(this);     // Catch: Throwable -> L53
        return true;
    L53:
        th = move-exception;
        throw th;
    L57:
        if (r6 != 17) goto L65;
        monitor-enter(this);
        this.I |= 64;     // Catch: Throwable -> L62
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
        N((SearchFriend) r3);
        return true;
    L5:
        return false;
    }

    public void N(@Nullable SearchFriend r5) {
        K(0, r5);
        this.G = r5;
        monitor-enter(this);
        this.I |= 1;     // Catch: Throwable -> L8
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
        long r2 = this.I;     // Catch: Throwable -> L144
        this.I = 0;     // Catch: Throwable -> L144
        monitor-exit(this);     // Catch: Throwable -> L144
        SearchFriend r0 = this.G;
        String r32 = null;
        if ((255 & r2) != 0) goto L9;
        long r41 = 0;
        Drawable r10 = null;
        String r11 = null;
        int r6 = 0;
        boolean r7 = false;
        boolean r15 = false;
    L61:
        if ((r2 & 4864) != 0) goto L63;
        String r20 = null;
    L101:
        int r12 = 0;
    L102:
        long r8 = r2 & 133;
        if (r8 == 0) goto L108;
        if (r15 == false) goto L106;
        int r33 = 8;
    L107:
        int r9 = r33;
    L110:
        if ((r2 & 2048) == 0) goto L113;
        if (r0 == null) goto L113;
        String r13 = r0.getContactNick();
    L115:
        if ((r2 & 1024) == 0) goto L118;
        if (r0 == null) goto L118;
        String r14 = r0.getDistance();
    L120:
        if ((r2 & 256) == 0) goto L124;
        if (r7 == true) goto L125;
        r13 = r14;
    L125:
        long r16 = r2 & 245;
        if (r16 == 0) goto L130;
        if (r15 == false) goto L129;
        r32 = r20;
        goto L130
    L129:
        r32 = r13;
    L130:
        String r17 = r32;
        if ((129 & r2) == 0) goto L133;
        com.yy.hiyo.im.session.viewmodel.n.d(this.B, r0);
        com.yy.hiyo.im.session.viewmodel.n.g(this.C, r0);
        com.yy.hiyo.im.session.viewmodel.n.E(this.C, r0);
    L133:
        if (r8 == 0) goto L136;
        androidx.databinding.adapters.e.a(this.D, r10);
        this.D.setVisibility(r9);
    L136:
        if ((r2 & 131) == 0) goto L138;
        com.yy.hiyo.im.session.viewmodel.n.l(this.H, r41, "imFriend");
    L138:
        if (r16 == 0) goto L141;
        androidx.databinding.adapters.d.d(this.E, r17);
    L141:
        if ((r2 & 137) == 0) goto L149;
        androidx.databinding.adapters.d.d(this.F, r11);
        return;
    L149:
        return;
    L124:
        r13 = null;
    L118:
        r14 = null;
    L113:
        r13 = null;
        goto L115
    L106:
        r33 = r12;
        goto L107
    L108:
        r9 = 0;
        goto L110
    L63:
        if ((r2 & 512) == 0) goto L66;
        if (r0 == null) goto L66;
        r20 = r0.getFrom();
    L68:
        if ((r2 & 4352) == 0) goto L101;
        if (r0 == null) goto L71;
        r6 = r0.getFromTag();
    L71:
        long r18 = 4096 & r2;
        if (r18 != 0) goto L74;
    L84:
        r12 = 0;
    L85:
        long r37 = r2 & 256;
        if (r37 == 0) goto L102;
        if (r6 != 2) goto L89;
        boolean r34 = true;
    L90:
        if (r37 == 0) goto L95;
        if (r34 == false) goto L93;
        r2 = r2 | 2048;
        goto L95
    L93:
        r2 = r2 | 1024;
    L95:
        if ((r2 & 133) == 0) goto L99;
        if (r34 == false) goto L98;
        r2 = r2 | 131072;
        goto L99
    L98:
        r2 = r2 | 65536;
    L99:
        r7 = r34;
        goto L102
    L89:
        r34 = false;
        goto L90
    L74:
        if (r6 != 3) goto L76;
        boolean r19 = true;
    L77:
        if (r18 == 0) goto L82;
        if (r19 == false) goto L80;
        long r38 = 32768;
    L81:
        r2 = r2 | r38;
        goto L82
    L80:
        r38 = 16384;
    L82:
        if (r19 == false) goto L84;
        r12 = 8;
        goto L85
    L76:
        r19 = false;
    L66:
        r20 = null;
        goto L68
    L9:
        if ((r2 & 133) == 0) goto L29;
        if (r0 == null) goto L12;
        r6 = r0.getFromTag();
    L13:
        if (r6 != 2) goto L15;
        r7 = true;
    L17:
        if ((r2 & 256) == 0) goto L22;
        if (r7 == false) goto L20;
        r2 = r2 | 2048;
        goto L22
    L20:
        r2 = r2 | 1024;
    L22:
        if ((r2 & 133) == 0) goto L26;
        if (r7 == false) goto L25;
        r2 = r2 | 131072;
        goto L26
    L25:
        r2 = r2 | 65536;
    L26:
        if (r7 == false) goto L28;
        r10 = androidx.appcompat.content.res.a.b(this.D.getContext(), R.drawable.icon_contact_little);
    L31:
        if ((r2 & 131) == 0) goto L34;
        if (r0 == null) goto L34;
        long r39 = r0.getUid();
    L35:
        long r310 = r2 & 245;
        if (r310 == 0) goto L52;
        if (r0 == null) goto L39;
        int r110 = r0.getFromType();
    L40:
        if (r110 != 2) goto L42;
        r15 = true;
    L43:
        if (r310 == 0) goto L48;
        if (r15 == false) goto L46;
        r2 = r2 | 512;
        goto L48
    L46:
        r2 = r2 | 256;
    L48:
        if ((r2 & 133) == 0) goto L54;
        if (r15 == false) goto L51;
        r2 = r2 | 8192;
        goto L54
    L51:
        r2 = r2 | 4096;
    L54:
        if ((r2 & 137) == 0) goto L57;
        if (r0 == null) goto L57;
        r11 = r0.getName();
    L58:
        r41 = r39;
    L57:
        r11 = null;
        goto L58
    L42:
        r15 = false;
        goto L43
    L39:
        r110 = 0;
        goto L40
    L52:
        r15 = false;
    L34:
        r39 = 0;
        goto L35
    L28:
        r10 = androidx.appcompat.content.res.a.b(this.D.getContext(), R.drawable.icon_nearby_little);
        goto L31
    L15:
        r7 = false;
        goto L17
    L12:
        r6 = 0;
        goto L13
    L29:
        r10 = null;
        r6 = 0;
        r7 = false;
    L144:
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
        if (this.I != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.I = 128;     // Catch: Throwable -> L8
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
        return M((SearchFriend) r2, r3);
    }
}
