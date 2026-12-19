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
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.im.session.model.ChannelEntranceSession;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public class k extends j {

    @Nullable
    private static final ViewDataBinding.i W = null;

    @Nullable
    private static final SparseIntArray X = null;

    @NonNull
    private final YYConstraintLayout N;

    @NonNull
    private final YYTextView O;

    @NonNull
    private final YYTextView P;

    @NonNull
    private final YYFrameLayout Q;

    @NonNull
    private final RoundImageView R;

    @NonNull
    private final YYTextView S;

    @NonNull
    private final RecycleImageView T;

    @NonNull
    private final RecycleImageView U;
    private long V;

    static {
        SparseIntArray r0 = new SparseIntArray();
        X = r0;
        r0.put(R.id.fl_avatar, 17);
        r0.put(R.id.ll_tv_name, 18);
        r0.put(R.id.ll_tv_content, 19);
    }

    public k(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 20, W, X));
    }

    private k(androidx.databinding.f r18, View r19, Object[] r20) {
        super(r18, r19, 1, (YYFrameLayout) r20[17], (RoundImageView) r20[1], (YYLinearLayout) r20[19], (YYConstraintLayout) r20[18], (YYTextView) r20[7], (YYTextView) r20[12], (YYTextView) r20[8], (YYTextView) r20[10], (YYTextView) r20[9], (YYTextView) r20[13], (YYTextView) r20[14], (YYTextView) r20[11]);
        this.V = -1;
        this.B.setTag(null);
        YYConstraintLayout r0 = (YYConstraintLayout) r20[0];
        this.N = r0;
        r0.setTag(null);
        YYTextView r1 = (YYTextView) r20[15];
        this.O = r1;
        r1.setTag(null);
        YYTextView r2 = (YYTextView) r20[16];
        this.P = r2;
        r2.setTag(null);
        YYFrameLayout r3 = (YYFrameLayout) r20[2];
        this.Q = r3;
        r3.setTag(null);
        RoundImageView r4 = (RoundImageView) r20[3];
        this.R = r4;
        r4.setTag(null);
        YYTextView r5 = (YYTextView) r20[4];
        this.S = r5;
        r5.setTag(null);
        RecycleImageView r6 = (RecycleImageView) r20[5];
        this.T = r6;
        r6.setTag(null);
        RecycleImageView r7 = (RecycleImageView) r20[6];
        this.U = r7;
        r7.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.f976J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        H(r19);
        v();
    }

    private boolean M(ChannelEntranceSession r5, int r6) {
        if (r6 != 0) goto L12;
        monitor-enter(this);
        this.V |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L12:
        if (r6 != 31) goto L21;
        monitor-enter(this);
        this.V |= 2;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return true;
    L17:
        th = move-exception;
        throw th;
    L21:
        if (r6 != 5) goto L30;
        monitor-enter(this);
        this.V |= 4;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return true;
    L26:
        th = move-exception;
        throw th;
    L30:
        if (r6 != 16) goto L39;
        monitor-enter(this);
        this.V |= 8;     // Catch: Throwable -> L35
        monitor-exit(this);     // Catch: Throwable -> L35
        return true;
    L35:
        th = move-exception;
        throw th;
    L39:
        if (r6 != com.yy.hiyo.im.session.a.b) goto L48;
        monitor-enter(this);
        this.V |= 16;     // Catch: Throwable -> L44
        monitor-exit(this);     // Catch: Throwable -> L44
        return true;
    L44:
        th = move-exception;
        throw th;
    L48:
        if (r6 != 32) goto L57;
        monitor-enter(this);
        this.V |= 32;     // Catch: Throwable -> L53
        monitor-exit(this);     // Catch: Throwable -> L53
        return true;
    L53:
        th = move-exception;
        throw th;
    L57:
        if (r6 != 26) goto L66;
        monitor-enter(this);
        this.V |= 64;     // Catch: Throwable -> L62
        monitor-exit(this);     // Catch: Throwable -> L62
        return true;
    L62:
        th = move-exception;
        throw th;
    L66:
        if (r6 != 30) goto L75;
        monitor-enter(this);
        this.V |= 128;     // Catch: Throwable -> L71
        monitor-exit(this);     // Catch: Throwable -> L71
        return true;
    L71:
        th = move-exception;
        throw th;
    L75:
        if (r6 != 24) goto L84;
        monitor-enter(this);
        this.V |= 256;     // Catch: Throwable -> L80
        monitor-exit(this);     // Catch: Throwable -> L80
        return true;
    L80:
        th = move-exception;
        throw th;
    L84:
        if (r6 != 54) goto L93;
        monitor-enter(this);
        this.V |= 512;     // Catch: Throwable -> L89
        monitor-exit(this);     // Catch: Throwable -> L89
        return true;
    L89:
        th = move-exception;
        throw th;
    L93:
        if (r6 != 44) goto L102;
        monitor-enter(this);
        this.V |= 1024;     // Catch: Throwable -> L98
        monitor-exit(this);     // Catch: Throwable -> L98
        return true;
    L98:
        th = move-exception;
        throw th;
    L102:
        if (r6 != 59) goto L111;
        monitor-enter(this);
        this.V |= 2048;     // Catch: Throwable -> L107
        monitor-exit(this);     // Catch: Throwable -> L107
        return true;
    L107:
        th = move-exception;
        throw th;
    L111:
        if (r6 != 49) goto L120;
        monitor-enter(this);
        this.V |= 4096;     // Catch: Throwable -> L116
        monitor-exit(this);     // Catch: Throwable -> L116
        return true;
    L116:
        th = move-exception;
        throw th;
    L120:
        if (r6 != 57) goto L129;
        monitor-enter(this);
        this.V |= 8192;     // Catch: Throwable -> L125
        monitor-exit(this);     // Catch: Throwable -> L125
        return true;
    L125:
        th = move-exception;
        throw th;
    L129:
        if (r6 != 46) goto L137;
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
        N((ChannelEntranceSession) r3);
        return true;
    L5:
        return false;
    }

    public void N(@Nullable ChannelEntranceSession r5) {
        K(0, r5);
        this.M = r5;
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
        long r2 = this.V;     // Catch: Throwable -> L282
        this.V = 0;     // Catch: Throwable -> L282
        monitor-exit(this);     // Catch: Throwable -> L282
        ChannelEntranceSession r0 = this.M;
        if ((65535 & r2) == 0) goto L184;
        long r6 = r2 & 32769;
        if (r6 == 0) goto L22;
        if (r0 == null) goto L12;
        boolean r7 = r0.Q();
        CharSequence r8 = r0.B();
    L13:
        if (r6 == 0) goto L18;
        if (r7 == false) goto L16;
        long r44 = 549755813888L;
    L17:
        r2 = r2 | r44;
        goto L18
    L16:
        r44 = 274877906944L;
    L18:
        if (r7 == false) goto L20;
        Context r9 = this.N.getContext();
        int r15 = R.drawable.bg_item_msg_stick_top;
    L21:
        Drawable r10 = androidx.appcompat.content.res.a.b(r9, r15);
    L23:
        long r45 = r2 & 40961;
        if (r45 == 0) goto L44;
        if (r0 == null) goto L27;
        int r14 = r0.E();
    L28:
        if (r14 <= 0) goto L30;
        boolean r46 = true;
    L32:
        if (r14 <= 99) goto L34;
        boolean r11 = true;
    L35:
        if (r45 == 0) goto L40;
        if (r46 == false) goto L38;
        r2 = (r2 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) | 8388608;
        goto L40
    L38:
        r2 = (r2 | 262144) | 4194304;
    L40:
        if ((r2 & 40961) == 0) goto L45;
        if (r11 == false) goto L43;
        r2 = r2 | 131072;
        goto L45
    L43:
        r2 = r2 | 65536;
    L45:
        long r49 = r2 & 32833;
        int r12 = 8;
        if (r49 == 0) goto L64;
        if (r0 == null) goto L49;
        com.yy.hiyo.im.session.model.e r410 = r0.q();
    L50:
        if (r410 == null) goto L52;
        MyJoinChannelItem r411 = r410.a();
    L53:
        if (r411 == null) goto L55;
        boolean r412 = r411.isCrawler();
    L56:
        if (r49 == 0) goto L61;
        if (r412 == false) goto L59;
        long r50 = 34359738368L;
    L60:
        r2 = r2 | r50;
        goto L61
    L59:
        r50 = 17179869184L;
    L61:
        if (r412 == true) goto L64;
        int r16 = 8;
    L66:
        if ((r2 & 36865) == 0) goto L69;
        if (r0 == null) goto L69;
        long r413 = r0.C();
    L71:
        if ((r2 & 32777) == 0) goto L74;
        if (r0 == null) goto L74;
        int r51 = r0.l();
    L75:
        long r52 = r2 & 32897;
        if (r52 == 0) goto L88;
        if (r0 == null) goto L79;
        boolean r53 = r0.r();
    L80:
        if (r52 == 0) goto L85;
        if (r53 == false) goto L83;
        long r54 = 134217728;
    L84:
        r2 = r2 | r54;
        goto L85
    L83:
        r54 = 67108864;
    L85:
        if (r53 == true) goto L88;
        int r55 = 4;
    L90:
        if ((r2 & 33281) == 0) goto L93;
        if (r0 == null) goto L93;
        boolean r56 = r0.D();
    L94:
        long r57 = r2 & 32801;
        if (r57 == 0) goto L107;
        if (r0 == null) goto L98;
        boolean r58 = r0.t();
    L99:
        if (r57 == 0) goto L104;
        if (r58 == false) goto L102;
        long r59 = 2147483648L;
    L103:
        r2 = r2 | r59;
        goto L104
    L102:
        r59 = 1073741824;
    L104:
        if (r58 == true) goto L107;
        int r510 = 4;
    L109:
        if ((r2 & 34817) == 0) goto L112;
        if (r0 == null) goto L112;
        CharSequence r511 = r0.G();
    L114:
        if ((r2 & 32785) == 0) goto L117;
        if (r0 == null) goto L117;
        String r512 = r0.getTitle();
    L118:
        long r513 = r2 & 49153;
        if (r513 == 0) goto L131;
        if (r0 == null) goto L122;
        boolean r514 = r0.P();
    L123:
        if (r513 == 0) goto L128;
        if (r514 == false) goto L126;
        long r515 = 2097152;
    L127:
        r2 = r2 | r515;
        goto L128
    L126:
        r515 = 1048576;
    L128:
        if (r514 == true) goto L131;
        int r516 = 4;
    L132:
        long r517 = r2 & 33025;
        if (r517 == 0) goto L147;
        if (r0 == null) goto L136;
        String r518 = r0.o();
    L137:
        if (r518 != null) goto L139;
        boolean r519 = true;
    L140:
        if (r517 == 0) goto L145;
        if (r519 == false) goto L143;
        long r60 = 137438953472L;
    L144:
        r2 = r2 | r60;
        goto L145
    L143:
        r60 = 68719476736L;
    L145:
        if (r519 == false) goto L148;
        int r520 = 4;
    L149:
        long r61 = r2 & 32771;
        if (r61 == 0) goto L164;
        if (r0 == null) goto L153;
        boolean r62 = r0.s();
    L154:
        if (r61 == 0) goto L159;
        if (r62 == false) goto L157;
        long r3 = r2 | 2199023255552L;
        long r63 = 8796093022208L;
    L158:
        r2 = r3 | r63;
        goto L159
    L157:
        r3 = r2 | 1099511627776L;
        r63 = 4398046511104L;
    L159:
        if (r62 == false) goto L161;
        int r64 = 8;
    L162:
        if (r62 == false) goto L165;
        r12 = 0;
    L165:
        long r65 = r2 & 33793;
        if (r65 == 0) goto L178;
        if (r0 == null) goto L169;
        boolean r66 = r0.z();
    L170:
        if (r65 == 0) goto L175;
        if (r66 == false) goto L173;
        long r67 = 8589934592L;
    L174:
        r2 = r2 | r67;
        goto L175
    L173:
        r67 = 4294967296L;
    L175:
        if (r66 == true) goto L178;
        int r68 = 4;
    L180:
        if ((r2 & 32773) == 0) goto L183;
        if (r0 == null) goto L183;
        long r13 = r413;
        int r17 = r51;
        int r18 = r55;
        boolean r69 = r56;
        int r610 = r510;
        CharSequence r611 = r511;
        String r612 = r512;
        int r613 = r516;
        String r70 = r518;
        int r71 = r520;
        int r72 = r68;
        int r73 = r64;
        String r74 = r0.getAvatarUrl();
    L186:
        if ((r2 & 8912896) == 0) goto L201;
        if (r0 == null) goto L189;
        long r75 = r13;
        int r19 = r0.F();
        long r521 = r75;
    L191:
        if ((r2 & 8388608) == 0) goto L194;
        if (r19 != 0) goto L194;
        boolean r110 = true;
    L196:
        if ((r2 & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) == 0) goto L200;
        boolean r4 = true;
        if (r19 != 1) goto L200;
    L203:
        if ((r2 & 65536) == 0) goto L205;
        String r5 = String.valueOf(r14);
    L206:
        long r32 = r2 & 40961;
        if (r32 == 0) goto L235;
        if (r11 == false) goto L210;
        r5 = "99+";
    L210:
        String r42 = r5;
        if (r46 == true) goto L214;
        r4 = false;
    L214:
        if (r46 == true) goto L217;
        r110 = false;
    L217:
        if (r32 == 0) goto L223;
        if (r4 == false) goto L220;
        long r33 = 536870912;
    L221:
        r2 = r2 | r33;
        goto L223
    L220:
        r33 = 268435456;
    L223:
        if ((r2 & 40961) == 0) goto L228;
        if (r110 == false) goto L226;
        long r34 = 33554432;
    L227:
        r2 = r2 | r34;
        goto L228
    L226:
        r34 = 16777216;
    L228:
        if (r4 == false) goto L230;
        int r20 = 0;
    L231:
        if (r110 == false) goto L233;
        int r43 = 0;
    L234:
        String r21 = r42;
        int r22 = r43;
    L237:
        if ((r2 & 32771) == 0) goto L240;
        this.B.setVisibility(r73);
        this.Q.setVisibility(r12);
    L240:
        if ((r2 & 32773) == 0) goto L243;
        com.yy.hiyo.im.session.viewmodel.n.t(this.B, r74);
    L243:
        if ((r2 & 32769) == 0) goto L246;
        androidx.databinding.adapters.e.a(this.N, r10);
        androidx.databinding.adapters.d.d(this.F, r8);
        com.yy.hiyo.im.session.viewmodel.n.N(this.K, r0);
    L246:
        if ((r2 & 40961) == 0) goto L249;
        this.O.setVisibility(r20);
        androidx.databinding.adapters.d.d(this.K, r21);
        this.K.setVisibility(r22);
    L249:
        if ((49153 & r2) == 0) goto L252;
        this.P.setVisibility(r613);
    L252:
        if ((r2 & 32777) == 0) goto L255;
        com.yy.hiyo.im.session.viewmodel.n.z(this.R, r17);
    L255:
        if ((32785 & r2) == 0) goto L258;
        String r23 = r612;
        androidx.databinding.adapters.d.d(this.S, r23);
        androidx.databinding.adapters.d.d(this.I, r23);
    L258:
        if ((32801 & r2) == 0) goto L261;
        this.T.setVisibility(r610);
    L261:
        if ((r2 & 32833) == 0) goto L264;
        this.U.setVisibility(r16);
    L264:
        if ((r2 & 32897) == 0) goto L267;
        this.E.setVisibility(r18);
    L267:
        if ((33025 & r2) == 0) goto L270;
        androidx.databinding.adapters.d.d(this.G, r70);
        this.G.setVisibility(r71);
    L270:
        if ((33793 & r2) == 0) goto L273;
        this.H.setVisibility(r72);
    L273:
        if ((r2 & 33281) == 0) goto L276;
        com.yy.hiyo.im.session.viewmodel.n.Q(this.I, r69);
    L276:
        if ((r2 & 36865) == 0) goto L279;
        com.yy.hiyo.im.session.viewmodel.n.R(this.f976J, r521, false);
    L279:
        if ((r2 & 34817) == 0) goto L287;
        androidx.databinding.adapters.d.d(this.L, r611);
        return;
    L287:
        return;
    L233:
        r43 = 4;
        goto L234
    L230:
        r20 = 4;
        goto L231
    L235:
        r21 = null;
        r20 = 0;
        r22 = 0;
        goto L237
    L205:
        r5 = null;
    L200:
        r4 = false;
    L194:
        r110 = false;
        goto L196
    L189:
        r521 = r13;
        r19 = 0;
        goto L191
    L201:
        r521 = r13;
        r4 = false;
        r110 = false;
    L183:
        r74 = null;
        r13 = r413;
        r17 = r51;
        r18 = r55;
        r69 = r56;
        r610 = r510;
        r611 = r511;
        r612 = r512;
        r613 = r516;
        r70 = r518;
        r71 = r520;
        r72 = r68;
        r73 = r64;
        goto L186
    L169:
        r66 = false;
    L178:
        r68 = 0;
        goto L180
    L161:
        r64 = 0;
        goto L162
    L153:
        r62 = false;
        goto L154
    L164:
        r12 = 0;
        r64 = 0;
    L148:
        r520 = 0;
        goto L149
    L139:
        r519 = false;
        goto L140
    L136:
        r518 = null;
        goto L137
    L147:
        r518 = null;
        goto L148
    L122:
        r514 = false;
    L131:
        r516 = 0;
    L117:
        r512 = null;
    L112:
        r511 = null;
        goto L114
    L98:
        r58 = false;
    L107:
        r510 = 0;
    L93:
        r56 = false;
        goto L94
    L79:
        r53 = false;
    L88:
        r55 = 0;
    L74:
        r51 = 0;
    L69:
        r413 = 0;
        goto L71
    L55:
        r412 = false;
        goto L56
    L52:
        r411 = null;
        goto L53
    L49:
        r410 = null;
    L64:
        r16 = 0;
        goto L66
    L34:
        r11 = false;
        goto L35
    L30:
        r46 = false;
        goto L32
    L27:
        r14 = 0;
        goto L28
    L44:
        r11 = false;
        r14 = 0;
        r46 = false;
        goto L45
    L20:
        r9 = this.N.getContext();
        r15 = R.drawable.bg_item_transparent_selector;
        goto L21
    L12:
        r8 = null;
        r7 = false;
        goto L13
    L22:
        r10 = null;
        r8 = null;
        goto L23
    L184:
        r13 = 0;
        r10 = null;
        r8 = null;
        r611 = null;
        r612 = null;
        r70 = null;
        r74 = null;
        r11 = false;
        r12 = 0;
        r17 = 0;
        r18 = 0;
        r14 = 0;
        r16 = 0;
        r46 = false;
        r69 = false;
        r610 = 0;
        r613 = 0;
        r71 = 0;
        r72 = 0;
        r73 = 0;
    L282:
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
        return M((ChannelEntranceSession) r2, r3);
    }
}
