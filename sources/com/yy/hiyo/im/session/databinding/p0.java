package com.yy.hiyo.im.session.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.im.session.viewmodel.SearchFriendViewModel;

/* JADX INFO: loaded from: classes8.dex */
public class p0 extends o0 {

    @Nullable
    private static final ViewDataBinding.i X = null;

    @Nullable
    private static final SparseIntArray Y = null;

    @NonNull
    private final YYConstraintLayout R;
    private c S;
    private b T;
    private d U;
    private a V;
    private long W;

    public static class a implements View.OnClickListener {
        private SearchFriendViewModel a;

        public a() {
        }

        public a a(SearchFriendViewModel r1) {
            this.a = r1;
            if (r1 != null) goto L6;
            return null;
        L6:
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.Ff(r2);
        }
    }

    public static class b implements View.OnClickListener {
        private SearchFriendViewModel a;

        public b() {
        }

        public b a(SearchFriendViewModel r1) {
            this.a = r1;
            if (r1 != null) goto L6;
            return null;
        L6:
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.Ef(r2);
        }
    }

    public static class c implements TextView.OnEditorActionListener {
        private SearchFriendViewModel a;

        public c() {
        }

        public c a(SearchFriendViewModel r1) {
            this.a = r1;
            if (r1 != null) goto L6;
            return null;
        L6:
            return this;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView r2, int r3, KeyEvent r4) {
            return this.a.Gf(r2, r3, r4);
        }
    }

    public static class d implements androidx.databinding.adapters.d.InterfaceC0055d {
        private SearchFriendViewModel a;

        public d() {
        }

        public d a(SearchFriendViewModel r1) {
            this.a = r1;
            if (r1 != null) goto L6;
            return null;
        L6:
            return this;
        }

        @Override // androidx.databinding.adapters.d.InterfaceC0055d
        public void onTextChanged(CharSequence r2, int r3, int r4, int r5) {
            this.a.xf(r2, r3, r4, r5);
        }
    }

    static {
        SparseIntArray r0 = new SparseIntArray();
        Y = r0;
        r0.put(R.id.rl_search, 11);
        r0.put(R.id.sl_status, 12);
        r0.put(R.id.iv_search, 13);
        r0.put(R.id.tv_ss_tips, 14);
    }

    public p0(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 15, X, Y));
    }

    private p0(androidx.databinding.f r20, View r21, Object[] r22) {
        super(r20, r21, 7, (YYEditText) r22[2], (YYImageView) r22[1], (YYImageView) r22[3], (YYImageView) r22[13], (PullToRefreshListView) r22[4], (YYRelativeLayout) r22[11], (YYRelativeLayout) r22[9], (CommonStatusLayout) r22[12], (YYTextView) r22[7], (YYTextView) r22[8], (YYTextView) r22[5], (YYTextView) r22[6], (YYTextView) r22[10], (YYTextView) r22[14]);
        this.W = -1;
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.E.setTag(null);
        YYConstraintLayout r0 = (YYConstraintLayout) r22[0];
        this.R = r0;
        r0.setTag(null);
        this.G.setTag(null);
        this.I.setTag(null);
        this.f979J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        H(r21);
        v();
    }

    private boolean P(ObservableField<String> r3, int r4) {
        if (r4 != 0) goto L11;
        monitor-enter(this);
        this.W |= 4;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L11:
        return false;
    }

    private boolean Q(ObservableBoolean r3, int r4) {
        if (r4 != 0) goto L11;
        monitor-enter(this);
        this.W |= 2;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L11:
        return false;
    }

    private boolean R(ObservableBoolean r3, int r4) {
        if (r4 != 0) goto L11;
        monitor-enter(this);
        this.W |= 16;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L11:
        return false;
    }

    private boolean S(ObservableBoolean r3, int r4) {
        if (r4 != 0) goto L11;
        monitor-enter(this);
        this.W |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L11:
        return false;
    }

    private boolean T(ObservableField<String> r3, int r4) {
        if (r4 != 0) goto L11;
        monitor-enter(this);
        this.W |= 64;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L11:
        return false;
    }

    private boolean U(ObservableField<String> r3, int r4) {
        if (r4 != 0) goto L11;
        monitor-enter(this);
        this.W |= 8;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L11:
        return false;
    }

    private boolean V(ObservableBoolean r3, int r4) {
        if (r4 != 0) goto L11;
        monitor-enter(this);
        this.W |= 32;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L11:
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean I(int r3, @Nullable Object r4) {
        if (65 != r3) goto L5;
        O((SearchFriendViewModel) r4);
        return true;
    L5:
        if (1 != r3) goto L8;
        M((com.yy.hiyo.im.session.ui.adapter.f) r4);
        return true;
    L8:
        if (7 != r3) goto L10;
        N((View.OnClickListener) r4);
        return true;
    L10:
        return false;
    }

    @Override // com.yy.hiyo.im.session.databinding.o0
    public void M(@Nullable com.yy.hiyo.im.session.ui.adapter.f r5) {
        this.Q = r5;
        monitor-enter(this);
        this.W |= 256;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(1);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.im.session.databinding.o0
    public void N(@Nullable View.OnClickListener r5) {
        this.P = r5;
        monitor-enter(this);
        this.W |= 512;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(7);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.im.session.databinding.o0
    public void O(@Nullable SearchFriendViewModel r5) {
        this.O = r5;
        monitor-enter(this);
        this.W |= 128;     // Catch: Throwable -> L8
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
        long r2 = this.W;     // Catch: Throwable -> L166
        this.W = 0;     // Catch: Throwable -> L166
        monitor-exit(this);     // Catch: Throwable -> L166
        SearchFriendViewModel r0 = this.O;
        com.yy.hiyo.im.session.ui.adapter.f r6 = this.Q;
        View.OnClickListener r7 = this.P;
        if ((1279 & r2) == 0) goto L136;
        long r8 = r2 & 1153;
        if (r8 == 0) goto L25;
        if (r0 == null) goto L12;
        ObservableBoolean r9 = r0.p;
    L13:
        K(0, r9);
        if (r9 == null) goto L16;
        boolean r10 = r9.get();
    L17:
        if (r8 == 0) goto L22;
        if (r10 == false) goto L20;
        long r27 = 1048576;
    L21:
        r2 = r2 | r27;
        goto L22
    L20:
        r27 = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
    L22:
        if (r10 == true) goto L25;
        int r11 = 4;
    L26:
        long r28 = r2 & 1154;
        if (r28 == 0) goto L43;
        if (r0 == null) goto L30;
        ObservableBoolean r12 = r0.l;
    L31:
        K(1, r12);
        if (r12 == null) goto L34;
        boolean r13 = r12.get();
    L35:
        if (r28 == 0) goto L40;
        if (r13 == false) goto L38;
        long r29 = 16384;
    L39:
        r2 = r2 | r29;
        goto L40
    L38:
        r29 = 8192;
    L40:
        if (r13 == true) goto L43;
        int r14 = 8;
    L45:
        if ((r2 & 1152) == 0) goto L60;
        if (r0 == null) goto L60;
        c r15 = this.S;
        if (r15 != null) goto L50;
        r15 = new c();
        this.S = r15;
    L50:
        c r16 = r15.a(r0);
        b r17 = this.T;
        if (r17 != null) goto L53;
        r17 = new b();
        this.T = r17;
    L53:
        b r18 = r17.a(r0);
        d r19 = this.U;
        if (r19 != null) goto L56;
        r19 = new d();
        this.U = r19;
    L56:
        d r110 = r19.a(r0);
        a r111 = this.V;
        if (r111 != null) goto L59;
        r111 = new a();
        this.V = r111;
    L59:
        a r112 = r111.a(r0);
    L61:
        long r32 = r2 & 1156;
        if (r32 == 0) goto L78;
        if (r0 == null) goto L65;
        ObservableField<String> r113 = r0.k;
    L66:
        K(2, r113);
        if (r113 == null) goto L69;
        String r114 = r113.get();
    L70:
        boolean r115 = TextUtils.isEmpty(r114);
        if (r32 == 0) goto L76;
        if (r115 == false) goto L74;
        long r34 = 262144;
    L75:
        r2 = r2 | r34;
        goto L76
    L74:
        r34 = 131072;
    L76:
        if (r115 == false) goto L79;
        int r116 = 8;
    L81:
        if ((r2 & 1160) == 0) goto L88;
        if (r0 == null) goto L84;
        ObservableField<String> r4 = r0.n;
    L85:
        K(3, r4);
        if (r4 == null) goto L88;
        String r5 = r4.get();
    L89:
        long r36 = r2 & 1168;
        String r20 = r5;
        if (r36 == 0) goto L106;
        if (r0 == null) goto L93;
        ObservableBoolean r21 = r0.o;
    L94:
        int r22 = 4;
        K(4, r21);
        if (r21 == null) goto L97;
        boolean r23 = r21.get();
    L98:
        if (r36 == 0) goto L103;
        if (r23 == false) goto L101;
        long r37 = 4096;
    L102:
        r2 = r2 | r37;
        goto L103
    L101:
        r37 = 2048;
    L103:
        if (r23 == false) goto L105;
        r22 = 0;
    L105:
        long r24 = 1184;
    L107:
        long r38 = r2 & r24;
        if (r38 == 0) goto L125;
        if (r0 == null) goto L111;
        ObservableBoolean r25 = r0.z;
    L112:
        K(5, r25);
        if (r25 == null) goto L115;
        boolean r26 = r25.get();
    L116:
        if (r38 == 0) goto L121;
        if (r26 == false) goto L119;
        long r39 = 65536;
    L120:
        r2 = r2 | r39;
        goto L121
    L119:
        r39 = 32768;
    L121:
        if (r26 == false) goto L123;
        int r30 = 0;
    L124:
        long r31 = 1216;
    L127:
        if ((r2 & r31) == 0) goto L134;
        if (r0 == null) goto L130;
        ObservableField<String> r1 = r0.m;
    L131:
        K(6, r1);
        if (r1 == null) goto L134;
        String r3 = r1.get();
    L135:
        int r210 = r22;
        int r33 = r11;
        b r40 = r18;
        a r117 = r112;
        String r118 = r114;
        d r119 = r110;
        b r120 = r40;
    L137:
        long r310 = r2 & 1280;
        long r311 = r2 & 1536;
        int r211 = r14;
        if ((r2 & 1152) == 0) goto L141;
        this.A.setOnEditorActionListener(r16);
        androidx.databinding.adapters.d.e(this.A, null, r119, null, null);
        this.C.setOnClickListener(r120);
        this.G.setOnClickListener(r117);
    L141:
        if ((r2 & 1156) == 0) goto L143;
        androidx.databinding.adapters.d.d(this.A, r118);
        this.C.setVisibility(r116);
        androidx.databinding.adapters.d.d(this.M, r118);
    L143:
        if (r311 == 0) goto L145;
        this.B.setOnClickListener(r7);
    L145:
        if (r310 == 0) goto L148;
        com.yy.hiyo.im.session.viewmodel.n.K(this.E, r6);
    L148:
        if ((1184 & r2) == 0) goto L151;
        this.G.setVisibility(r30);
    L151:
        if ((r2 & 1160) == 0) goto L154;
        androidx.databinding.adapters.d.d(this.I, r20);
    L154:
        if ((r2 & 1153) == 0) goto L157;
        this.I.setVisibility(r33);
        this.f979J.setVisibility(r33);
    L157:
        if ((1216 & r2) == 0) goto L160;
        androidx.databinding.adapters.d.d(this.K, r3);
    L160:
        if ((r2 & 1154) == 0) goto L163;
        this.K.setVisibility(r211);
    L163:
        if ((r2 & 1168) == 0) goto L171;
        this.L.setVisibility(r210);
        return;
    L171:
        return;
    L130:
        r1 = null;
    L134:
        r3 = null;
        goto L135
    L123:
        r30 = 8;
        goto L124
    L115:
        r26 = false;
        goto L116
    L111:
        r25 = null;
        goto L112
    L125:
        r31 = 1216;
        r30 = 0;
        goto L127
    L97:
        r23 = false;
        goto L98
    L93:
        r21 = null;
        goto L94
    L106:
        r11 = r11;
        r24 = 1184;
        r22 = 0;
        goto L107
    L84:
        r4 = null;
    L88:
        r5 = null;
    L79:
        r116 = 0;
        goto L81
    L69:
        r114 = null;
        goto L70
    L65:
        r113 = null;
        goto L66
    L78:
        r114 = null;
    L60:
        r16 = null;
        r112 = null;
        r18 = null;
        r110 = null;
        goto L61
    L34:
        r13 = false;
        goto L35
    L30:
        r12 = null;
    L43:
        r14 = 0;
        goto L45
    L16:
        r10 = false;
        goto L17
    L12:
        r9 = null;
    L25:
        r11 = 0;
        goto L26
    L136:
        r3 = null;
        r20 = null;
        r30 = 0;
        r33 = 0;
        r14 = 0;
        r16 = null;
        r118 = null;
        r117 = null;
        r120 = null;
        r119 = null;
        r116 = 0;
        r210 = 0;
    L166:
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
        if (this.W != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.W = 1024;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean z(int r1, Object r2, int r3) {
        switch(r1) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L3;
        };
    L3:
        return false;
    L6:
        return T((ObservableField) r2, r3);
    L8:
        return V((ObservableBoolean) r2, r3);
    L10:
        return R((ObservableBoolean) r2, r3);
    L12:
        return U((ObservableField) r2, r3);
    L14:
        return P((ObservableField) r2, r3);
    L16:
        return Q((ObservableBoolean) r2, r3);
    L18:
        return S((ObservableBoolean) r2, r3);
    }
}
