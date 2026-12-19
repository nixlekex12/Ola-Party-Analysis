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
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.ui.widget.MutipleAvatarView;
import com.yy.hiyo.relation.base.symbol.FriendSymbolView;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class x0 extends w0 {

    @Nullable
    private static final ViewDataBinding.i V = null;

    @Nullable
    private static final SparseIntArray W = null;

    @NonNull
    private final YYConstraintLayout S;

    @NonNull
    private final YYImageView T;
    private long U;

    static {
        SparseIntArray r0 = new SparseIntArray();
        W = r0;
        r0.put(R.id.ll_tv_name, 17);
        r0.put(R.id.iv_mt_tag, 18);
    }

    public x0(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 19, V, W));
    }

    private x0(androidx.databinding.f r23, View r24, Object[] r25) {
        super(r23, r24, 1, (YYTextView) r25[6], (YYTextView) r25[5], (GameDownloadingView) r25[16], (HagoOfficialLabel) r25[9], (MutipleAvatarView) r25[1], (YYTextView) r25[18], (YYImageView) r25[3], (RecycleImageView) r25[2], (YYConstraintLayout) r25[17], (FriendSymbolView) r25[10], (YYTextView) r25[12], (YYTextView) r25[8], (YYTextView) r25[11], (YYTextView) r25[7], (YYTextView) r25[15], (YYTextView) r25[13], (YYTextView) r25[14]);
        this.U = -1;
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        YYConstraintLayout r0 = (YYConstraintLayout) r25[0];
        this.S = r0;
        r0.setTag(null);
        YYImageView r1 = (YYImageView) r25[4];
        this.T = r1;
        r1.setTag(null);
        this.f981J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        this.O.setTag(null);
        this.P.setTag(null);
        this.Q.setTag(null);
        H(r24);
        v();
    }

    private boolean M(ChatSession r5, int r6) {
        if (r6 != 0) goto L12;
        monitor-enter(this);
        this.U |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L12:
        if (r6 != 4) goto L21;
        monitor-enter(this);
        this.U |= 2;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return true;
    L17:
        th = move-exception;
        throw th;
    L21:
        if (r6 != 6) goto L30;
        monitor-enter(this);
        this.U |= 4;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return true;
    L26:
        th = move-exception;
        throw th;
    L30:
        if (r6 != 9) goto L39;
        monitor-enter(this);
        this.U |= 8;     // Catch: Throwable -> L35
        monitor-exit(this);     // Catch: Throwable -> L35
        return true;
    L35:
        th = move-exception;
        throw th;
    L39:
        if (r6 != 16) goto L48;
        monitor-enter(this);
        this.U |= 16;     // Catch: Throwable -> L44
        monitor-exit(this);     // Catch: Throwable -> L44
        return true;
    L44:
        th = move-exception;
        throw th;
    L48:
        if (r6 != 47) goto L57;
        monitor-enter(this);
        this.U |= 32;     // Catch: Throwable -> L53
        monitor-exit(this);     // Catch: Throwable -> L53
        return true;
    L53:
        th = move-exception;
        throw th;
    L57:
        if (r6 != 61) goto L66;
        monitor-enter(this);
        this.U |= 64;     // Catch: Throwable -> L62
        monitor-exit(this);     // Catch: Throwable -> L62
        return true;
    L62:
        th = move-exception;
        throw th;
    L66:
        if (r6 != com.yy.hiyo.im.session.a.b) goto L75;
        monitor-enter(this);
        this.U |= 128;     // Catch: Throwable -> L71
        monitor-exit(this);     // Catch: Throwable -> L71
        return true;
    L71:
        th = move-exception;
        throw th;
    L75:
        if (r6 != 54) goto L84;
        monitor-enter(this);
        this.U |= 256;     // Catch: Throwable -> L80
        monitor-exit(this);     // Catch: Throwable -> L80
        return true;
    L80:
        th = move-exception;
        throw th;
    L84:
        if (r6 != 13) goto L93;
        monitor-enter(this);
        this.U |= 512;     // Catch: Throwable -> L89
        monitor-exit(this);     // Catch: Throwable -> L89
        return true;
    L89:
        th = move-exception;
        throw th;
    L93:
        if (r6 != 44) goto L102;
        monitor-enter(this);
        this.U |= 1024;     // Catch: Throwable -> L98
        monitor-exit(this);     // Catch: Throwable -> L98
        return true;
    L98:
        th = move-exception;
        throw th;
    L102:
        if (r6 != 48) goto L111;
        monitor-enter(this);
        this.U |= 2048;     // Catch: Throwable -> L107
        monitor-exit(this);     // Catch: Throwable -> L107
        return true;
    L107:
        th = move-exception;
        throw th;
    L111:
        if (r6 != 49) goto L120;
        monitor-enter(this);
        this.U |= 4096;     // Catch: Throwable -> L116
        monitor-exit(this);     // Catch: Throwable -> L116
        return true;
    L116:
        th = move-exception;
        throw th;
    L120:
        if (r6 != 57) goto L128;
        monitor-enter(this);
        this.U |= 8192;     // Catch: Throwable -> L125
        monitor-exit(this);     // Catch: Throwable -> L125
        return true;
    L125:
        th = move-exception;
        throw th;
    L128:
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
        this.R = r5;
        monitor-enter(this);
        this.U |= 1;     // Catch: Throwable -> L8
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
        long r2 = this.U;     // Catch: Throwable -> L285
        this.U = 0;     // Catch: Throwable -> L285
        monitor-exit(this);     // Catch: Throwable -> L285
        ChatSession r0 = this.R;
        int r36 = 8;
        if ((32767 & r2) == 0) goto L132;
        long r6 = r2 & 16385;
        if (r6 == 0) goto L22;
        if (r0 == null) goto L12;
        boolean r7 = r0.Q();
        long r44 = r0.getUid();
    L13:
        if (r6 == 0) goto L18;
        if (r7 == false) goto L16;
        long r46 = 17179869184L;
    L17:
        r2 = r2 | r46;
        goto L18
    L16:
        r46 = 8589934592L;
    L18:
        if (r7 == false) goto L20;
        Context r8 = this.S.getContext();
        int r9 = R.drawable.bg_item_msg_stick_top;
    L21:
        Drawable r10 = androidx.appcompat.content.res.a.b(r8, r9);
    L23:
        long r47 = r2 & 24577;
        if (r47 == 0) goto L44;
        if (r0 == null) goto L27;
        int r11 = r0.E();
    L28:
        if (r11 <= 0) goto L30;
        boolean r48 = true;
    L32:
        if (r11 <= 99) goto L34;
        boolean r12 = true;
    L35:
        if (r47 == 0) goto L40;
        if (r48 == false) goto L38;
        r2 = (r2 | 262144) | 1048576;
        goto L40
    L38:
        r2 = (r2 | 131072) | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
    L40:
        if ((r2 & 24577) == 0) goto L46;
        if (r12 == false) goto L43;
        r2 = r2 | 65536;
        goto L46
    L43:
        r2 = r2 | 32768;
    L46:
        if ((r2 & 20481) == 0) goto L49;
        if (r0 == null) goto L49;
        long r49 = r0.C();
    L51:
        if ((r2 & 18433) == 0) goto L54;
        if (r0 == null) goto L54;
        CharSequence r13 = r0.B();
    L56:
        if ((r2 & 16401) == 0) goto L59;
        if (r0 == null) goto L59;
        int r50 = r0.l();
    L61:
        if ((r2 & 16393) == 0) goto L64;
        if (r0 == null) goto L64;
        int r51 = r0.i();
    L66:
        if ((r2 & 16641) == 0) goto L69;
        if (r0 == null) goto L69;
        boolean r52 = r0.D();
    L71:
        if ((r2 & 16387) == 0) goto L74;
        if (r0 == null) goto L74;
        int r53 = r0.h();
    L76:
        if ((r2 & 16389) == 0) goto L79;
        if (r0 == null) goto L79;
        List<String> r54 = r0.e();
    L81:
        if ((r2 & 16513) == 0) goto L84;
        if (r0 == null) goto L84;
        String r55 = r0.getTitle();
        long r41 = 16417;
    L86:
        if ((r2 & r41) == 0) goto L89;
        if (r0 == null) goto L89;
        int r56 = r0.A();
    L90:
        long r57 = r2 & 16449;
        if (r57 == 0) goto L102;
        if (r0 == null) goto L94;
        UserOnlineDBBean r58 = r0.H();
    L95:
        if (r58 == null) goto L97;
        boolean r59 = true;
    L98:
        if (r57 == 0) goto L103;
        if (r59 == false) goto L101;
        r2 = r2 | 268435456;
        goto L103
    L101:
        r2 = r2 | 134217728;
    L103:
        long r510 = r2 & 17409;
        if (r510 == 0) goto L116;
        if (r0 == null) goto L107;
        boolean r511 = r0.z();
    L108:
        if (r510 == 0) goto L113;
        if (r511 == false) goto L111;
        long r60 = 4294967296L;
    L112:
        r2 = r2 | r60;
        goto L113
    L111:
        r60 = 2147483648L;
    L113:
        if (r511 == true) goto L116;
        int r512 = 8;
    L117:
        long r61 = r2 & 16897;
        if (r61 == 0) goto L131;
        if (r0 == null) goto L121;
        boolean r62 = r0.K();
    L122:
        if (r61 == 0) goto L127;
        if (r62 == false) goto L125;
        long r63 = 16777216;
    L126:
        r2 = r2 | r63;
        goto L127
    L125:
        r63 = 8388608;
    L127:
        if (r62 == false) goto L129;
        int r64 = 0;
    L130:
        long r65 = r49;
        int r14 = r50;
        int r15 = r51;
        boolean r66 = r52;
        int r16 = r53;
        List<String> r17 = r54;
        String r67 = r55;
        int r68 = r56;
        UserOnlineDBBean r18 = r58;
        int r19 = r512;
        int r69 = r64;
    L135:
        if ((r2 & 1310720) == 0) goto L150;
        if (r0 == null) goto L138;
        int r110 = r0.F();
    L140:
        if ((r2 & 1048576) == 0) goto L143;
        if (r110 != 0) goto L143;
        boolean r28 = true;
    L145:
        if ((r2 & 262144) == 0) goto L149;
        boolean r4 = true;
        if (r110 != 1) goto L149;
    L152:
        if ((r2 & 268435456) == 0) goto L155;
        if (r18 == null) goto L155;
        boolean r5 = r18.isOnline();
    L157:
        if ((r2 & 32768) == 0) goto L159;
        String r20 = String.valueOf(r11);
    L160:
        long r29 = r2 & 24577;
        if (r29 == 0) goto L194;
        if (r12 == false) goto L164;
        r20 = "99+";
    L164:
        if (r48 == true) goto L167;
        r4 = false;
    L167:
        if (r48 == true) goto L170;
        r28 = false;
    L170:
        if (r29 == 0) goto L176;
        if (r4 == false) goto L173;
        long r3 = r2 | 67108864;
        long r210 = 274877906944L;
    L174:
        r2 = r3 | r210;
        goto L176
    L173:
        r3 = r2 | 33554432;
        r210 = 137438953472L;
    L176:
        if ((r2 & 24577) == 0) goto L181;
        if (r28 == false) goto L179;
        long r21 = r2 | 4194304;
        long r211 = 4398046511104L;
    L180:
        r2 = r21 | r211;
        goto L181
    L179:
        r21 = r2 | 2097152;
        r211 = 2199023255552L;
    L181:
        if (r4 == false) goto L183;
        int r22 = 0;
    L184:
        if (r4 == false) goto L186;
        Drawable r23 = androidx.appcompat.content.res.a.b(this.O.getContext(), R.drawable.shape_unread_counts);
    L187:
        if (r28 == false) goto L189;
        int r111 = 0;
    L190:
        if (r28 == false) goto L192;
        Drawable r24 = androidx.appcompat.content.res.a.b(this.Q.getContext(), R.drawable.shape_unread_counts);
    L193:
        Drawable r610 = r23;
        Drawable r25 = r24;
        r2 = r2;
        int r26 = r111;
        String r112 = r20;
        Drawable r27 = r610;
    L195:
        long r212 = r2 & 16449;
        if (r212 == 0) goto L204;
        if (r59 == true) goto L200;
        r5 = false;
    L200:
        if (r212 == 0) goto L206;
        if (r5 == false) goto L203;
        r2 = (r2 | 1073741824) | 17592186044416L;
        goto L206
    L203:
        r2 = (r2 | 536870912) | 8796093022208L;
    L206:
        if ((r2 & 17593259786240L) == 0) goto L213;
        if (r18 == null) goto L209;
        boolean r213 = r18.isInRoom();
    L211:
        if ((r2 & 17592186044416L) == 0) goto L214;
        boolean r30 = !r213;
    L215:
        long r31 = r2 & 16449;
        if (r31 == 0) goto L240;
        if (r5 == true) goto L220;
        r213 = false;
    L220:
        if (r5 == true) goto L223;
        r30 = false;
    L223:
        if (r31 == 0) goto L229;
        if (r213 == false) goto L226;
        long r32 = 1099511627776L;
    L227:
        r2 = r2 | r32;
        goto L229
    L226:
        r32 = 549755813888L;
    L229:
        if ((r2 & 16449) == 0) goto L234;
        if (r30 == false) goto L232;
        long r33 = 68719476736L;
    L233:
        r2 = r2 | r33;
        goto L234
    L232:
        r33 = 34359738368L;
    L234:
        if (r213 == false) goto L236;
        int r214 = 0;
    L237:
        if (r30 == false) goto L239;
        r36 = 0;
    L239:
        int r113 = r36;
        int r34 = r214;
    L241:
        Drawable r35 = r25;
        if ((r2 & 16385) == 0) goto L246;
        com.yy.hiyo.im.session.viewmodel.n.q(this.A, Long.valueOf(r44));
        long r37 = r44;
        com.yy.hiyo.im.session.viewmodel.n.C(this.B, r37);
        com.yy.hiyo.im.session.viewmodel.n.J(this.C, r0);
        com.yy.hiyo.im.session.viewmodel.n.B(this.D, r37);
        com.yy.hiyo.im.session.viewmodel.n.m(this.E, r0);
        androidx.databinding.adapters.e.a(this.S, r10);
        com.yy.hiyo.im.session.viewmodel.n.A(this.f981J, r37);
        com.yy.hiyo.im.session.viewmodel.n.N(this.Q, r0);
    L246:
        if ((16387 & r2) == 0) goto L249;
        com.yy.hiyo.im.session.viewmodel.n.u(this.E, r16);
    L249:
        if ((16389 & r2) == 0) goto L252;
        com.yy.hiyo.im.session.viewmodel.n.v(this.E, r17);
    L252:
        if ((r2 & 16393) == 0) goto L255;
        com.yy.hiyo.im.session.viewmodel.n.x(this.E, r15);
    L255:
        if ((r2 & 16401) == 0) goto L258;
        com.yy.hiyo.im.session.viewmodel.n.H(this.E, r14);
    L258:
        if ((r2 & 16449) == 0) goto L261;
        this.G.setVisibility(r113);
        this.T.setVisibility(r34);
        com.yy.hiyo.im.session.viewmodel.n.G(this.T, r18);
    L261:
        if ((16417 & r2) == 0) goto L264;
        com.yy.hiyo.im.session.viewmodel.n.P(this.H, r68);
    L264:
        if ((r2 & 18433) == 0) goto L267;
        androidx.databinding.adapters.d.d(this.K, r13);
    L267:
        if ((16897 & r2) == 0) goto L270;
        this.L.setVisibility(r69);
    L270:
        if ((17409 & r2) == 0) goto L273;
        this.M.setVisibility(r19);
    L273:
        if ((16513 & r2) == 0) goto L276;
        androidx.databinding.adapters.d.d(this.N, r67);
    L276:
        if ((r2 & 16641) == 0) goto L279;
        com.yy.hiyo.im.session.viewmodel.n.Q(this.N, r66);
    L279:
        if ((r2 & 24577) == 0) goto L282;
        androidx.databinding.adapters.e.a(this.O, r27);
        this.O.setVisibility(r22);
        androidx.databinding.adapters.e.a(this.Q, r35);
        androidx.databinding.adapters.d.d(this.Q, r112);
        this.Q.setVisibility(r26);
    L282:
        if ((r2 & 20481) == 0) goto L290;
        com.yy.hiyo.im.session.viewmodel.n.R(this.P, r65, false);
        return;
    L290:
        return;
    L236:
        r214 = 8;
        goto L237
    L240:
        r34 = 0;
        r113 = 0;
    L214:
        r30 = false;
        goto L215
    L209:
        r213 = false;
        goto L211
    L213:
        r213 = false;
        goto L214
    L204:
        r5 = false;
        goto L206
    L192:
        r24 = null;
        goto L193
    L189:
        r111 = 4;
        goto L190
    L186:
        r23 = null;
        goto L187
    L183:
        r22 = 4;
        goto L184
    L194:
        r25 = null;
        r26 = 0;
        r22 = 0;
        r27 = null;
        r112 = null;
        goto L195
    L159:
        r20 = null;
    L155:
        r5 = false;
    L149:
        r4 = false;
    L143:
        r28 = false;
        goto L145
    L138:
        r110 = 0;
        goto L140
    L150:
        r19 = r19;
        r4 = false;
        r28 = false;
        goto L152
    L129:
        r64 = 8;
        goto L130
    L121:
        r62 = false;
        goto L122
    L131:
        r65 = r49;
        r14 = r50;
        r15 = r51;
        r66 = r52;
        r16 = r53;
        r17 = r54;
        r67 = r55;
        r68 = r56;
        r18 = r58;
        r19 = r512;
    L133:
        r69 = 0;
        goto L135
    L107:
        r511 = false;
    L116:
        r512 = 0;
        goto L117
    L97:
        r59 = false;
        goto L98
    L94:
        r58 = null;
        goto L95
    L102:
        r58 = null;
        r59 = false;
    L89:
        r56 = 0;
    L84:
        r41 = 16417;
        r55 = null;
    L79:
        r54 = null;
    L74:
        r53 = 0;
    L69:
        r52 = false;
    L64:
        r51 = 0;
    L59:
        r50 = 0;
    L54:
        r13 = null;
    L49:
        r49 = 0;
        goto L51
    L34:
        r12 = false;
        goto L35
    L30:
        r48 = false;
        goto L32
    L27:
        r11 = 0;
        goto L28
    L44:
        r12 = false;
        r11 = 0;
        r48 = false;
        goto L46
    L20:
        r8 = this.S.getContext();
        r9 = R.drawable.bg_item_transparent_selector;
        goto L21
    L12:
        r44 = 0;
        r7 = false;
        goto L13
    L22:
        r44 = 0;
        r10 = null;
        goto L23
    L132:
        r44 = 0;
        r65 = 0;
        r10 = null;
        r13 = null;
        r12 = false;
        r11 = 0;
        r14 = 0;
        r15 = 0;
        r16 = 0;
        r17 = null;
        r18 = null;
        r19 = 0;
        r48 = false;
        r59 = false;
        r66 = false;
        r67 = null;
        r68 = 0;
    L285:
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
        if (this.U != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.U = 16384;     // Catch: Throwable -> L8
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
