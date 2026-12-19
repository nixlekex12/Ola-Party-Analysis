package com.yy.hiyo.im.session.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import com.live.party.R;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.ui.widget.MutipleAvatarView;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class b1 extends a1 {

    @Nullable
    private static final ViewDataBinding.i W = null;

    @Nullable
    private static final SparseIntArray X = null;

    @NonNull
    private final YYRelativeLayout R;

    @NonNull
    private final YYTextView S;

    @NonNull
    private final YYView T;

    @NonNull
    private final YYImageView U;
    private long V;

    static {
        SparseIntArray r0 = new SparseIntArray();
        X = r0;
        r0.put(R.id.isns_main_content_layout, 18);
        r0.put(R.id.div1, 19);
    }

    public b1(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 20, W, X));
    }

    private b1(androidx.databinding.f r22, View r23, Object[] r24) {
        super(r22, r23, 1, (YYView) r24[19], (GameDownloadingView) r24[2], (YYTextView) r24[10], (YYTextView) r24[7], (YYLinearLayout) r24[18], (YYTextView) r24[5], (YYView) r24[6], (YYLinearLayout) r24[16], (YYTextView) r24[11], (MutipleAvatarView) r24[1], (YYImageView) r24[4], (RecycleImageView) r24[3], (YYTextView) r24[15], (YYTextView) r24[8], (YYTextView) r24[12], (YYTextView) r24[13]);
        this.V = -1;
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.f969J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        YYRelativeLayout r0 = (YYRelativeLayout) r24[0];
        this.R = r0;
        r0.setTag(null);
        YYTextView r1 = (YYTextView) r24[14];
        this.S = r1;
        r1.setTag(null);
        YYView r2 = (YYView) r24[17];
        this.T = r2;
        r2.setTag(null);
        YYImageView r3 = (YYImageView) r24[9];
        this.U = r3;
        r3.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        this.O.setTag(null);
        this.P.setTag(null);
        H(r23);
        v();
    }

    private boolean M(ChatSession r5, int r6) {
        if (r6 != 0) goto L12;
        monitor-enter(this);
        this.V |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L12:
        if (r6 != 9) goto L21;
        monitor-enter(this);
        this.V |= 2;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return true;
    L17:
        th = move-exception;
        throw th;
    L21:
        if (r6 != 16) goto L30;
        monitor-enter(this);
        this.V |= 4;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return true;
    L26:
        th = move-exception;
        throw th;
    L30:
        if (r6 != 4) goto L39;
        monitor-enter(this);
        this.V |= 8;     // Catch: Throwable -> L35
        monitor-exit(this);     // Catch: Throwable -> L35
        return true;
    L35:
        th = move-exception;
        throw th;
    L39:
        if (r6 != 6) goto L48;
        monitor-enter(this);
        this.V |= 16;     // Catch: Throwable -> L44
        monitor-exit(this);     // Catch: Throwable -> L44
        return true;
    L44:
        th = move-exception;
        throw th;
    L48:
        if (r6 != 47) goto L57;
        monitor-enter(this);
        this.V |= 32;     // Catch: Throwable -> L53
        monitor-exit(this);     // Catch: Throwable -> L53
        return true;
    L53:
        th = move-exception;
        throw th;
    L57:
        if (r6 != 61) goto L66;
        monitor-enter(this);
        this.V |= 64;     // Catch: Throwable -> L62
        monitor-exit(this);     // Catch: Throwable -> L62
        return true;
    L62:
        th = move-exception;
        throw th;
    L66:
        if (r6 != 34) goto L75;
        monitor-enter(this);
        this.V |= 128;     // Catch: Throwable -> L71
        monitor-exit(this);     // Catch: Throwable -> L71
        return true;
    L71:
        th = move-exception;
        throw th;
    L75:
        if (r6 != 17) goto L84;
        monitor-enter(this);
        this.V |= 256;     // Catch: Throwable -> L80
        monitor-exit(this);     // Catch: Throwable -> L80
        return true;
    L80:
        th = move-exception;
        throw th;
    L84:
        if (r6 != com.yy.hiyo.im.session.a.b) goto L93;
        monitor-enter(this);
        this.V |= 512;     // Catch: Throwable -> L89
        monitor-exit(this);     // Catch: Throwable -> L89
        return true;
    L89:
        th = move-exception;
        throw th;
    L93:
        if (r6 != 54) goto L102;
        monitor-enter(this);
        this.V |= 1024;     // Catch: Throwable -> L98
        monitor-exit(this);     // Catch: Throwable -> L98
        return true;
    L98:
        th = move-exception;
        throw th;
    L102:
        if (r6 != 49) goto L111;
        monitor-enter(this);
        this.V |= 2048;     // Catch: Throwable -> L107
        monitor-exit(this);     // Catch: Throwable -> L107
        return true;
    L107:
        th = move-exception;
        throw th;
    L111:
        if (r6 != 57) goto L120;
        monitor-enter(this);
        this.V |= 4096;     // Catch: Throwable -> L116
        monitor-exit(this);     // Catch: Throwable -> L116
        return true;
    L116:
        th = move-exception;
        throw th;
    L120:
        if (r6 != 48) goto L129;
        monitor-enter(this);
        this.V |= 8192;     // Catch: Throwable -> L125
        monitor-exit(this);     // Catch: Throwable -> L125
        return true;
    L125:
        th = move-exception;
        throw th;
    L129:
        if (r6 != 21) goto L137;
        monitor-enter(this);
        this.V |= 16384;     // Catch: Throwable -> L134
        monitor-exit(this);     // Catch: Throwable -> L134
        return true;
    L134:
        th = move-exception;
        throw th;
    L137:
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
        this.Q = r5;
        monitor-enter(this);
        this.V |= 1;     // Catch: Throwable -> L8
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
        long r2 = this.V;     // Catch: Throwable -> L273
        this.V = 0;     // Catch: Throwable -> L273
        monitor-exit(this);     // Catch: Throwable -> L273
        ChatSession r0 = this.Q;
        int r36 = 8;
        if ((65535 & r2) == 0) goto L147;
        long r6 = r2 & 32769;
        if (r6 == 0) goto L40;
        if (r0 == null) goto L12;
        boolean r7 = r0.Q();
        UserInfoKS r8 = r0.c();
    L13:
        if (r6 == 0) goto L18;
        if (r7 == false) goto L16;
        long r46 = 34359738368L;
    L17:
        r2 = r2 | r46;
        goto L18
    L16:
        r46 = 17179869184L;
    L18:
        if (r7 == false) goto L20;
        Context r9 = this.R.getContext();
        int r10 = R.drawable.bg_item_msg_stick_top;
    L21:
        Drawable r11 = androidx.appcompat.content.res.a.b(r9, r10);
        if (r8 == null) goto L24;
        String r12 = r8.birthday;
        int r13 = r8.sex;
    L25:
        String r14 = com.yy.appbase.util.i0.a.a(r12);
        int r15 = com.yy.base.utils.m.e(r12);
        if (r13 != 1) goto L28;
        boolean r16 = true;
    L30:
        if ((r2 & 32769) == 0) goto L35;
        if (r16 == false) goto L33;
        long r49 = 2147483648L;
    L34:
        r2 = r2 | r49;
        goto L35
    L33:
        r49 = 1073741824;
    L35:
        String r17 = String.valueOf(r15);
        if (r16 == false) goto L38;
        Context r18 = this.U.getContext();
        int r19 = R.drawable.icon_strange_session_male;
    L39:
        Drawable r20 = androidx.appcompat.content.res.a.b(r18, r19);
    L41:
        long r410 = r2 & 36865;
        if (r410 == 0) goto L62;
        if (r0 == null) goto L45;
        int r21 = r0.E();
    L46:
        if (r21 <= 0) goto L48;
        boolean r50 = true;
    L50:
        if (r21 <= 99) goto L52;
        boolean r110 = true;
    L53:
        if (r410 == 0) goto L58;
        if (r50 == false) goto L56;
        r2 = (r2 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) | 2097152;
        goto L58
    L56:
        r2 = (r2 | 262144) | 1048576;
    L58:
        if ((r2 & 36865) == 0) goto L64;
        if (r110 == false) goto L61;
        r2 = r2 | 131072;
        goto L64
    L61:
        r2 = r2 | 65536;
    L64:
        if ((r2 & 34817) == 0) goto L67;
        if (r0 == null) goto L67;
        long r53 = r0.C();
    L69:
        if ((r2 & 40961) == 0) goto L72;
        if (r0 == null) goto L72;
        CharSequence r111 = r0.B();
    L73:
        long r55 = r2 & 33153;
        if (r55 == 0) goto L83;
        if (r0 == null) goto L77;
        String r56 = r0.u();
    L78:
        boolean r57 = TextUtils.isEmpty(r56);
        if (r55 == 0) goto L85;
        if (r57 == false) goto L82;
        r2 = r2 | 549755813888L;
        goto L85
    L82:
        r2 = r2 | 274877906944L;
    L85:
        if ((r2 & 32773) == 0) goto L88;
        if (r0 == null) goto L88;
        int r112 = r0.l();
    L90:
        if ((r2 & 32771) == 0) goto L93;
        if (r0 == null) goto L93;
        int r58 = r0.i();
    L95:
        if ((r2 & 33793) == 0) goto L98;
        if (r0 == null) goto L98;
        boolean r59 = r0.D();
    L100:
        if ((r2 & 32777) == 0) goto L103;
        if (r0 == null) goto L103;
        int r510 = r0.h();
        long r51 = 49153;
    L104:
        long r60 = r2 & r51;
        if (r60 == 0) goto L121;
        if (r0 == null) goto L108;
        boolean r61 = r0.n();
    L109:
        if (r60 == 0) goto L114;
        if (r61 == false) goto L112;
        long r3 = r2 | 134217728;
        long r62 = 536870912;
    L113:
        r2 = r3 | r62;
        goto L114
    L112:
        r3 = r2 | 67108864;
        r62 = 268435456;
    L114:
        if (r61 == false) goto L116;
        int r63 = 0;
    L117:
        if (r61 == false) goto L119;
        int r64 = 8;
    L120:
        long r47 = 32785;
    L123:
        if ((r2 & r47) == 0) goto L126;
        if (r0 == null) goto L126;
        List<String> r65 = r0.e();
        long r43 = 33281;
    L128:
        if ((r2 & r43) == 0) goto L131;
        if (r0 == null) goto L131;
        String r66 = r0.getTitle();
    L133:
        if ((r2 & 32801) == 0) goto L136;
        if (r0 == null) goto L136;
        int r67 = r0.A();
    L138:
        if ((r2 & 32833) == 0) goto L141;
        if (r0 == null) goto L141;
        UserOnlineDBBean r68 = r0.H();
    L143:
        if ((r2 & 33025) == 0) goto L146;
        if (r0 == null) goto L146;
        String r69 = r0.getDistance();
        long r610 = r53;
        String r113 = r56;
        int r114 = r58;
        boolean r71 = r59;
        int r72 = r510;
        int r73 = r64;
        int r74 = r63;
        List<String> r75 = r65;
        String r76 = r66;
        int r77 = r67;
        UserOnlineDBBean r78 = r68;
    L149:
        if ((r2 & 2621440) == 0) goto L163;
        if (r0 == null) goto L152;
        int r115 = r0.F();
    L154:
        if ((r2 & 2097152) == 0) goto L157;
        if (r115 != 0) goto L157;
        boolean r30 = true;
    L159:
        if ((r2 & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) == 0) goto L162;
        if (r115 != 1) goto L162;
        boolean r5 = true;
    L165:
        if ((r2 & 274877906944L) == 0) goto L169;
        if (r0 == null) goto L168;
        r69 = r0.getDistance();
    L168:
        boolean r116 = TextUtils.isEmpty(r69);
        String r4 = r69;
    L171:
        if ((r2 & 65536) == 0) goto L173;
        String r22 = String.valueOf(r21);
    L174:
        long r31 = r2 & 36865;
        if (r31 == 0) goto L208;
        if (r110 == false) goto L178;
        r22 = "99+";
    L178:
        if (r50 == true) goto L181;
        r5 = false;
    L181:
        if (r50 == true) goto L184;
        r30 = false;
    L184:
        if (r31 == 0) goto L190;
        if (r5 == false) goto L187;
        long r23 = r2 | 33554432;
        long r32 = 2199023255552L;
    L188:
        r2 = r23 | r32;
        goto L190
    L187:
        r23 = r2 | 16777216;
        r32 = 1099511627776L;
    L190:
        if ((r2 & 36865) == 0) goto L195;
        if (r30 == false) goto L193;
        long r24 = r2 | 8388608;
        long r33 = 137438953472L;
    L194:
        r2 = r24 | r33;
        goto L195
    L193:
        r24 = r2 | 4194304;
        r33 = 68719476736L;
    L195:
        if (r5 == false) goto L197;
        int r117 = 0;
    L198:
        if (r5 == false) goto L200;
        Drawable r25 = androidx.appcompat.content.res.a.b(this.S.getContext(), R.drawable.shape_unread_counts);
    L201:
        if (r30 == false) goto L203;
        int r26 = 0;
    L204:
        if (r30 == false) goto L206;
        Drawable r27 = androidx.appcompat.content.res.a.b(this.P.getContext(), R.drawable.shape_unread_counts);
    L207:
        int r28 = r117;
        Drawable r118 = r27;
        int r34 = r26;
        r2 = r2;
        boolean r81 = r116;
        String r119 = r22;
        Drawable r29 = r25;
        boolean r35 = r81;
    L209:
        long r37 = r2 & 33153;
        if (r37 == 0) goto L223;
        if (r57 == false) goto L213;
        boolean r411 = true;
    L214:
        if (r37 == 0) goto L219;
        if (r411 == false) goto L217;
        long r38 = 8589934592L;
    L218:
        r2 = r2 | r38;
        goto L219
    L217:
        r38 = 4294967296L;
    L219:
        if (r411 == true) goto L222;
        r36 = 0;
    L222:
        int r120 = r36;
    L224:
        Drawable r39 = r118;
        if ((r2 & 32769) == 0) goto L228;
        com.yy.hiyo.im.session.viewmodel.n.J(this.B, r0);
        androidx.databinding.adapters.d.d(this.C, r17);
        com.yy.hiyo.im.session.viewmodel.n.h(this.H, r0);
        androidx.databinding.adapters.d.d(this.I, r14);
        com.yy.hiyo.im.session.viewmodel.n.m(this.f969J, r0);
        androidx.databinding.adapters.e.a(this.R, r11);
        androidx.databinding.adapters.e.a(this.U, r20);
    L228:
        if ((r2 & 33025) == 0) goto L231;
        androidx.databinding.adapters.d.d(this.D, r4);
    L231:
        if ((32897 & r2) == 0) goto L234;
        androidx.databinding.adapters.d.d(this.F, r113);
    L234:
        if ((r2 & 33153) == 0) goto L237;
        this.G.setVisibility(r120);
    L237:
        if ((49153 & r2) == 0) goto L240;
        this.H.setVisibility(r74);
        this.T.setVisibility(r73);
    L240:
        if ((r2 & 32771) == 0) goto L243;
        com.yy.hiyo.im.session.viewmodel.n.x(this.f969J, r114);
    L243:
        if ((r2 & 32773) == 0) goto L246;
        com.yy.hiyo.im.session.viewmodel.n.H(this.f969J, r112);
    L246:
        if ((32777 & r2) == 0) goto L249;
        com.yy.hiyo.im.session.viewmodel.n.u(this.f969J, r72);
    L249:
        if ((32785 & r2) == 0) goto L252;
        com.yy.hiyo.im.session.viewmodel.n.v(this.f969J, r75);
    L252:
        if ((32833 & r2) == 0) goto L255;
        com.yy.hiyo.im.session.viewmodel.n.F(this.K, r78);
    L255:
        if ((32801 & r2) == 0) goto L258;
        com.yy.hiyo.im.session.viewmodel.n.P(this.L, r77);
    L258:
        if ((r2 & 36865) == 0) goto L261;
        androidx.databinding.adapters.e.a(this.S, r29);
        this.S.setVisibility(r28);
        androidx.databinding.adapters.e.a(this.P, r39);
        androidx.databinding.adapters.d.d(this.P, r119);
        this.P.setVisibility(r34);
    L261:
        if ((r2 & 40961) == 0) goto L264;
        androidx.databinding.adapters.d.d(this.M, r111);
    L264:
        if ((33281 & r2) == 0) goto L267;
        androidx.databinding.adapters.d.d(this.N, r76);
    L267:
        if ((r2 & 33793) == 0) goto L270;
        com.yy.hiyo.im.session.viewmodel.n.Q(this.N, r71);
    L270:
        if ((r2 & 34817) == 0) goto L278;
        com.yy.hiyo.im.session.viewmodel.n.O(this.O, r610);
        return;
    L278:
        return;
    L213:
        r411 = r35;
        goto L214
    L223:
        r120 = 0;
        goto L224
    L206:
        r27 = null;
        goto L207
    L203:
        r26 = 4;
        goto L204
    L200:
        r25 = null;
        goto L201
    L197:
        r117 = 4;
        goto L198
    L208:
        r35 = r116;
        r28 = 0;
        r29 = null;
        r119 = null;
        r118 = null;
        r34 = 0;
        goto L209
    L173:
        r22 = null;
        goto L174
    L169:
        r4 = r69;
        r116 = false;
    L162:
        r5 = false;
    L157:
        r30 = false;
        goto L159
    L152:
        r115 = 0;
        goto L154
    L163:
        r111 = r111;
        r5 = false;
        r30 = false;
    L146:
        r610 = r53;
        r113 = r56;
        r114 = r58;
        r71 = r59;
        r72 = r510;
        r73 = r64;
        r74 = r63;
        r75 = r65;
        r76 = r66;
        r77 = r67;
        r78 = r68;
        r69 = null;
    L141:
        r68 = null;
    L136:
        r67 = 0;
    L131:
        r66 = null;
    L126:
        r43 = 33281;
        r65 = null;
        goto L128
    L119:
        r64 = 0;
        goto L120
    L116:
        r63 = 8;
        goto L117
    L108:
        r61 = false;
        goto L109
    L121:
        r47 = 32785;
        r64 = 0;
        r63 = 0;
    L103:
        r51 = 49153;
        r510 = 0;
    L98:
        r59 = false;
    L93:
        r58 = 0;
    L88:
        r112 = 0;
        goto L90
    L77:
        r56 = null;
        goto L78
    L83:
        r56 = null;
        r57 = false;
    L72:
        r111 = null;
    L67:
        r53 = 0;
        goto L69
    L52:
        r110 = false;
        goto L53
    L48:
        r50 = false;
        goto L50
    L45:
        r21 = 0;
        goto L46
    L62:
        r21 = 0;
        r110 = false;
        r50 = false;
        goto L64
    L38:
        r18 = this.U.getContext();
        r19 = R.drawable.icon_strange_session_female;
        goto L39
    L28:
        r16 = false;
        goto L30
    L24:
        r13 = 0;
        r12 = null;
        goto L25
    L20:
        r9 = this.R.getContext();
        r10 = R.drawable.bg_item_new_strange_session;
        goto L21
    L12:
        r7 = false;
        r8 = null;
        goto L13
    L40:
        r11 = null;
        r20 = null;
        r17 = null;
        r14 = null;
        goto L41
    L147:
        r610 = 0;
        r11 = null;
        r20 = null;
        r21 = 0;
        r17 = null;
        r14 = null;
        r111 = null;
        r110 = false;
        r112 = 0;
        r113 = null;
        r114 = 0;
        r50 = false;
        r57 = false;
        r69 = null;
        r71 = false;
        r72 = 0;
        r73 = 0;
        r74 = 0;
        r75 = null;
        r76 = null;
        r77 = 0;
        r78 = null;
    L273:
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
        if (this.V != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.V = 32768;     // Catch: Throwable -> L8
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
