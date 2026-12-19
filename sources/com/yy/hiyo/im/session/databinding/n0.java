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
public class n0 extends m0 {

    @Nullable
    private static final ViewDataBinding.i T = null;

    @Nullable
    private static final SparseIntArray U = null;

    @NonNull
    private final YYConstraintLayout R;
    private long S;

    static {
        SparseIntArray r0 = new SparseIntArray();
        U = r0;
        r0.put(R.id.ll_tv_name, 15);
        r0.put(R.id.iv_mt_tag, 16);
    }

    public n0(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 17, T, U));
    }

    private n0(androidx.databinding.f r22, View r23, Object[] r24) {
        super(r22, r23, 1, (YYTextView) r24[5], (YYTextView) r24[4], (GameDownloadingView) r24[14], (HagoOfficialLabel) r24[7], (MutipleAvatarView) r24[1], (YYTextView) r24[16], (YYImageView) r24[3], (RecycleImageView) r24[2], (YYConstraintLayout) r24[15], (FriendSymbolView) r24[8], (YYTextView) r24[10], (YYTextView) r24[9], (YYTextView) r24[6], (YYTextView) r24[13], (YYTextView) r24[11], (YYTextView) r24[12]);
        this.S = -1;
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        YYConstraintLayout r0 = (YYConstraintLayout) r24[0];
        this.R = r0;
        r0.setTag(null);
        this.f978J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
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
        this.S |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L12:
        if (r6 != 4) goto L21;
        monitor-enter(this);
        this.S |= 2;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return true;
    L17:
        th = move-exception;
        throw th;
    L21:
        if (r6 != 6) goto L30;
        monitor-enter(this);
        this.S |= 4;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return true;
    L26:
        th = move-exception;
        throw th;
    L30:
        if (r6 != 9) goto L39;
        monitor-enter(this);
        this.S |= 8;     // Catch: Throwable -> L35
        monitor-exit(this);     // Catch: Throwable -> L35
        return true;
    L35:
        th = move-exception;
        throw th;
    L39:
        if (r6 != 16) goto L48;
        monitor-enter(this);
        this.S |= 16;     // Catch: Throwable -> L44
        monitor-exit(this);     // Catch: Throwable -> L44
        return true;
    L44:
        th = move-exception;
        throw th;
    L48:
        if (r6 != 47) goto L57;
        monitor-enter(this);
        this.S |= 32;     // Catch: Throwable -> L53
        monitor-exit(this);     // Catch: Throwable -> L53
        return true;
    L53:
        th = move-exception;
        throw th;
    L57:
        if (r6 != 61) goto L66;
        monitor-enter(this);
        this.S |= 64;     // Catch: Throwable -> L62
        monitor-exit(this);     // Catch: Throwable -> L62
        return true;
    L62:
        th = move-exception;
        throw th;
    L66:
        if (r6 != com.yy.hiyo.im.session.a.b) goto L75;
        monitor-enter(this);
        this.S |= 128;     // Catch: Throwable -> L71
        monitor-exit(this);     // Catch: Throwable -> L71
        return true;
    L71:
        th = move-exception;
        throw th;
    L75:
        if (r6 != 54) goto L84;
        monitor-enter(this);
        this.S |= 256;     // Catch: Throwable -> L80
        monitor-exit(this);     // Catch: Throwable -> L80
        return true;
    L80:
        th = move-exception;
        throw th;
    L84:
        if (r6 != 44) goto L93;
        monitor-enter(this);
        this.S |= 512;     // Catch: Throwable -> L89
        monitor-exit(this);     // Catch: Throwable -> L89
        return true;
    L89:
        th = move-exception;
        throw th;
    L93:
        if (r6 != 48) goto L102;
        monitor-enter(this);
        this.S |= 1024;     // Catch: Throwable -> L98
        monitor-exit(this);     // Catch: Throwable -> L98
        return true;
    L98:
        th = move-exception;
        throw th;
    L102:
        if (r6 != 49) goto L111;
        monitor-enter(this);
        this.S |= 2048;     // Catch: Throwable -> L107
        monitor-exit(this);     // Catch: Throwable -> L107
        return true;
    L107:
        th = move-exception;
        throw th;
    L111:
        if (r6 != 57) goto L119;
        monitor-enter(this);
        this.S |= 4096;     // Catch: Throwable -> L116
        monitor-exit(this);     // Catch: Throwable -> L116
        return true;
    L116:
        th = move-exception;
        throw th;
    L119:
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
        this.S |= 1;     // Catch: Throwable -> L8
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
        long r2 = this.S;     // Catch: Throwable -> L254
        this.S = 0;     // Catch: Throwable -> L254
        monitor-exit(this);     // Catch: Throwable -> L254
        ChatSession r0 = this.Q;
        Drawable r42 = null;
        if ((16383 & r2) == 0) goto L118;
        long r6 = r2 & 8193;
        if (r6 == 0) goto L22;
        if (r0 == null) goto L12;
        boolean r7 = r0.Q();
        long r44 = r0.getUid();
    L13:
        if (r6 == 0) goto L18;
        if (r7 == false) goto L16;
        long r46 = 536870912;
    L17:
        r2 = r2 | r46;
        goto L18
    L16:
        r46 = 268435456;
    L18:
        if (r7 == false) goto L20;
        Context r8 = this.R.getContext();
        int r9 = R.drawable.bg_item_msg_stick_top;
    L21:
        Drawable r10 = androidx.appcompat.content.res.a.b(r8, r9);
    L23:
        long r47 = r2 & 12289;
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
        r2 = (r2 | 131072) | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        goto L40
    L38:
        r2 = (r2 | 65536) | 262144;
    L40:
        if ((r2 & 12289) == 0) goto L46;
        if (r12 == false) goto L43;
        r2 = r2 | 32768;
        goto L46
    L43:
        r2 = r2 | 16384;
    L46:
        if ((r2 & 10241) == 0) goto L49;
        if (r0 == null) goto L49;
        long r49 = r0.C();
    L51:
        if ((r2 & 9217) == 0) goto L54;
        if (r0 == null) goto L54;
        CharSequence r13 = r0.B();
    L56:
        if ((r2 & 8209) == 0) goto L59;
        if (r0 == null) goto L59;
        int r14 = r0.l();
    L61:
        if ((r2 & 8201) == 0) goto L64;
        if (r0 == null) goto L64;
        int r51 = r0.i();
    L66:
        if ((r2 & 8449) == 0) goto L69;
        if (r0 == null) goto L69;
        boolean r52 = r0.D();
    L71:
        if ((r2 & 8195) == 0) goto L74;
        if (r0 == null) goto L74;
        int r53 = r0.h();
    L76:
        if ((r2 & 8197) == 0) goto L79;
        if (r0 == null) goto L79;
        List<String> r54 = r0.e();
    L81:
        if ((r2 & 8321) == 0) goto L84;
        if (r0 == null) goto L84;
        String r55 = r0.getTitle();
    L86:
        if ((r2 & 8225) == 0) goto L89;
        if (r0 == null) goto L89;
        int r56 = r0.A();
    L90:
        long r57 = r2 & 8257;
        if (r57 == 0) goto L102;
        if (r0 == null) goto L94;
        UserOnlineDBBean r58 = r0.H();
    L95:
        if (r58 == null) goto L97;
        boolean r59 = true;
    L98:
        if (r57 == 0) goto L103;
        if (r59 == false) goto L101;
        r2 = r2 | 33554432;
        goto L103
    L101:
        r2 = r2 | 16777216;
    L103:
        long r510 = r2 & 8705;
        if (r510 == 0) goto L117;
        if (r0 == null) goto L107;
        boolean r511 = r0.z();
    L108:
        if (r510 == 0) goto L113;
        if (r511 == false) goto L111;
        long r60 = 134217728;
    L112:
        r2 = r2 | r60;
        goto L113
    L111:
        r60 = 67108864;
    L113:
        if (r511 == false) goto L115;
        int r512 = 0;
    L116:
        long r62 = r49;
        int r15 = r51;
        boolean r16 = r52;
        int r17 = r53;
        List<String> r18 = r54;
        String r64 = r55;
        int r65 = r56;
        int r66 = r512;
    L121:
        if ((r2 & 655360) == 0) goto L136;
        if (r0 == null) goto L124;
        int r19 = r0.F();
    L126:
        if ((r2 & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) == 0) goto L129;
        if (r19 != 0) goto L129;
        boolean r110 = true;
    L131:
        if ((r2 & 131072) != 0) goto L133;
    L135:
        boolean r4 = false;
    L138:
        if ((r2 & 33554432) == 0) goto L141;
        if (r58 == null) goto L141;
        boolean r5 = r58.isOnline();
    L143:
        if ((r2 & 16384) == 0) goto L145;
        String r20 = String.valueOf(r11);
    L146:
        long r29 = r2 & 12289;
        if (r29 == 0) goto L180;
        if (r12 == false) goto L150;
        r20 = "99+";
    L150:
        if (r48 == true) goto L153;
        r4 = false;
    L153:
        if (r48 == true) goto L156;
        r110 = false;
    L156:
        if (r29 == 0) goto L162;
        if (r4 == false) goto L159;
        long r3 = r2 | 8388608;
        long r210 = 8589934592L;
    L160:
        r2 = r3 | r210;
        goto L162
    L159:
        r3 = r2 | 4194304;
        r210 = 4294967296L;
    L162:
        if ((r2 & 12289) == 0) goto L167;
        if (r110 == false) goto L165;
        long r21 = r2 | 2097152;
        long r211 = 34359738368L;
    L166:
        r2 = r21 | r211;
        goto L167
    L165:
        r21 = r2 | 1048576;
        r211 = 17179869184L;
    L167:
        if (r4 == false) goto L169;
        int r22 = 0;
    L170:
        if (r4 == false) goto L172;
        Drawable r23 = androidx.appcompat.content.res.a.b(this.N.getContext(), R.drawable.shape_unread_counts);
    L173:
        if (r110 == false) goto L175;
        int r111 = 0;
    L176:
        long r212 = r2;
        if (r110 == false) goto L179;
        r42 = androidx.appcompat.content.res.a.b(this.P.getContext(), R.drawable.shape_unread_counts);
    L179:
        String r24 = r20;
        r2 = r212;
        Drawable r25 = r42;
    L181:
        long r213 = r2 & 8257;
        if (r213 == 0) goto L190;
        if (r59 == true) goto L186;
        r5 = false;
    L186:
        if (r213 == 0) goto L192;
        if (r5 == false) goto L189;
        r2 = r2 | 137438953472L;
        goto L192
    L189:
        r2 = r2 | 68719476736L;
    L192:
        if ((r2 & 137438953472L) == 0) goto L197;
        if (r58 == null) goto L195;
        boolean r214 = r58.isInRoom();
    L196:
        boolean r215 = !r214;
    L198:
        long r30 = r2 & 8257;
        if (r30 == 0) goto L212;
        if (r5 == true) goto L203;
        r215 = false;
    L203:
        if (r30 == 0) goto L208;
        if (r215 == false) goto L206;
        long r31 = 2147483648L;
    L207:
        r2 = r2 | r31;
        goto L208
    L206:
        r31 = 1073741824;
    L208:
        if (r215 == false) goto L210;
        int r41 = 0;
    L211:
        int r112 = r41;
    L213:
        String r216 = r24;
        if ((r2 & 8193) == 0) goto L218;
        com.yy.hiyo.im.session.viewmodel.n.q(this.A, Long.valueOf(r44));
        long r26 = r44;
        com.yy.hiyo.im.session.viewmodel.n.C(this.B, r26);
        com.yy.hiyo.im.session.viewmodel.n.J(this.C, r0);
        com.yy.hiyo.im.session.viewmodel.n.B(this.D, r26);
        com.yy.hiyo.im.session.viewmodel.n.o(this.E, r0);
        androidx.databinding.adapters.e.a(this.R, r10);
        com.yy.hiyo.im.session.viewmodel.n.A(this.f978J, r26);
        com.yy.hiyo.im.session.viewmodel.n.N(this.P, r0);
    L218:
        if ((8195 & r2) == 0) goto L221;
        com.yy.hiyo.im.session.viewmodel.n.u(this.E, r17);
    L221:
        if ((8197 & r2) == 0) goto L224;
        com.yy.hiyo.im.session.viewmodel.n.v(this.E, r18);
    L224:
        if ((r2 & 8201) == 0) goto L227;
        com.yy.hiyo.im.session.viewmodel.n.x(this.E, r15);
    L227:
        if ((r2 & 8209) == 0) goto L230;
        com.yy.hiyo.im.session.viewmodel.n.H(this.E, r14);
    L230:
        if ((r2 & 8257) == 0) goto L233;
        this.G.setVisibility(r112);
    L233:
        if ((8225 & r2) == 0) goto L236;
        com.yy.hiyo.im.session.viewmodel.n.P(this.H, r65);
    L236:
        if ((r2 & 9217) == 0) goto L239;
        androidx.databinding.adapters.d.d(this.K, r13);
    L239:
        if ((8705 & r2) == 0) goto L242;
        this.L.setVisibility(r66);
    L242:
        if ((8321 & r2) == 0) goto L245;
        androidx.databinding.adapters.d.d(this.M, r64);
    L245:
        if ((r2 & 8449) == 0) goto L248;
        com.yy.hiyo.im.session.viewmodel.n.Q(this.M, r16);
    L248:
        if ((r2 & 12289) == 0) goto L251;
        androidx.databinding.adapters.e.a(this.N, r23);
        this.N.setVisibility(r22);
        androidx.databinding.adapters.e.a(this.P, r25);
        androidx.databinding.adapters.d.d(this.P, r216);
        this.P.setVisibility(r111);
    L251:
        if ((r2 & 10241) == 0) goto L259;
        com.yy.hiyo.im.session.viewmodel.n.R(this.O, r62, false);
        return;
    L259:
        return;
    L210:
        r41 = 8;
        goto L211
    L212:
        r112 = 0;
        goto L213
    L195:
        r214 = false;
        goto L196
    L197:
        r215 = false;
        goto L198
    L190:
        r5 = false;
        goto L192
    L175:
        r111 = 4;
        goto L176
    L172:
        r23 = null;
        goto L173
    L169:
        r22 = 4;
        goto L170
    L180:
        r23 = null;
        r24 = null;
        r25 = null;
        r22 = 0;
        r111 = 0;
        goto L181
    L145:
        r20 = null;
    L141:
        r5 = false;
        goto L143
    L133:
        if (r19 != 1) goto L135;
        r4 = true;
    L129:
        r110 = false;
        goto L131
    L124:
        r19 = 0;
        goto L126
    L136:
        r4 = false;
        r110 = false;
        goto L138
    L115:
        r512 = 8;
        goto L116
    L107:
        r511 = false;
        goto L108
    L117:
        r62 = r49;
        r15 = r51;
        r16 = r52;
        r17 = r53;
        r18 = r54;
        r64 = r55;
        r65 = r56;
    L119:
        r66 = 0;
        goto L121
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
        r14 = 0;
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
        r11 = 0;
        r12 = false;
        r48 = false;
        goto L46
    L20:
        r8 = this.R.getContext();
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
    L118:
        r44 = 0;
        r62 = 0;
        r10 = null;
        r13 = null;
        r18 = null;
        r58 = null;
        r64 = null;
        r11 = 0;
        r12 = false;
        r14 = 0;
        r15 = 0;
        r16 = false;
        r17 = 0;
        r48 = false;
        r59 = false;
        r65 = 0;
    L254:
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
        if (this.S != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.S = 8192;     // Catch: Throwable -> L8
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
