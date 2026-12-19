package com.yy.hiyo.im.session.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.ui.widget.MutipleAvatarView;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class v0 extends u0 {

    @Nullable
    private static final ViewDataBinding.i Q = null;

    @Nullable
    private static final SparseIntArray R = null;

    @NonNull
    private final YYRelativeLayout M;

    @NonNull
    private final YYTextView N;

    @NonNull
    private final CheckBox O;
    private long P;

    static {
        SparseIntArray r0 = new SparseIntArray();
        R = r0;
        r0.put(R.id.div1, 12);
    }

    public v0(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 13, Q, R));
    }

    private v0(androidx.databinding.f r16, View r17, Object[] r18) {
        super(r16, r17, 2, (YYView) r18[12], (GameDownloadingView) r18[11], (MutipleAvatarView) r18[1], (RecycleImageView) r18[2], (YYTextView) r18[10], (YYTextView) r18[7], (YYTextView) r18[8], (YYTextView) r18[3], (YYTextView) r18[4], (YYTextView) r18[9]);
        this.P = -1;
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        YYRelativeLayout r0 = (YYRelativeLayout) r18[0];
        this.M = r0;
        r0.setTag(null);
        YYTextView r1 = (YYTextView) r18[5];
        this.N = r1;
        r1.setTag(null);
        CheckBox r2 = (CheckBox) r18[6];
        this.O = r2;
        r2.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.f980J.setTag(null);
        H(r17);
        v();
    }

    private boolean M(ChatSession r5, int r6) {
        if (r6 != 0) goto L12;
        monitor-enter(this);
        this.P |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    L8:
        th = move-exception;
        throw th;
    L12:
        if (r6 != 9) goto L21;
        monitor-enter(this);
        this.P |= 4;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return true;
    L17:
        th = move-exception;
        throw th;
    L21:
        if (r6 != 16) goto L30;
        monitor-enter(this);
        this.P |= 8;     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return true;
    L26:
        th = move-exception;
        throw th;
    L30:
        if (r6 != 4) goto L39;
        monitor-enter(this);
        this.P |= 16;     // Catch: Throwable -> L35
        monitor-exit(this);     // Catch: Throwable -> L35
        return true;
    L35:
        th = move-exception;
        throw th;
    L39:
        if (r6 != 6) goto L48;
        monitor-enter(this);
        this.P |= 32;     // Catch: Throwable -> L44
        monitor-exit(this);     // Catch: Throwable -> L44
        return true;
    L44:
        th = move-exception;
        throw th;
    L48:
        if (r6 != 47) goto L57;
        monitor-enter(this);
        this.P |= 64;     // Catch: Throwable -> L53
        monitor-exit(this);     // Catch: Throwable -> L53
        return true;
    L53:
        th = move-exception;
        throw th;
    L57:
        if (r6 != 49) goto L66;
        monitor-enter(this);
        this.P |= 128;     // Catch: Throwable -> L62
        monitor-exit(this);     // Catch: Throwable -> L62
        return true;
    L62:
        th = move-exception;
        throw th;
    L66:
        if (r6 != 25) goto L75;
        monitor-enter(this);
        this.P |= 256;     // Catch: Throwable -> L71
        monitor-exit(this);     // Catch: Throwable -> L71
        return true;
    L71:
        th = move-exception;
        throw th;
    L75:
        if (r6 != 57) goto L84;
        monitor-enter(this);
        this.P |= 512;     // Catch: Throwable -> L80
        monitor-exit(this);     // Catch: Throwable -> L80
        return true;
    L80:
        th = move-exception;
        throw th;
    L84:
        if (r6 != 38) goto L93;
        monitor-enter(this);
        this.P |= 1024;     // Catch: Throwable -> L89
        monitor-exit(this);     // Catch: Throwable -> L89
        return true;
    L89:
        th = move-exception;
        throw th;
    L93:
        if (r6 != com.yy.hiyo.im.session.a.b) goto L102;
        monitor-enter(this);
        this.P |= 2048;     // Catch: Throwable -> L98
        monitor-exit(this);     // Catch: Throwable -> L98
        return true;
    L98:
        th = move-exception;
        throw th;
    L102:
        if (r6 != 54) goto L111;
        monitor-enter(this);
        this.P |= 4096;     // Catch: Throwable -> L107
        monitor-exit(this);     // Catch: Throwable -> L107
        return true;
    L107:
        th = move-exception;
        throw th;
    L111:
        if (r6 != 48) goto L119;
        monitor-enter(this);
        this.P |= 8192;     // Catch: Throwable -> L116
        monitor-exit(this);     // Catch: Throwable -> L116
        return true;
    L116:
        th = move-exception;
        throw th;
    L119:
        return false;
    }

    private boolean N(ObservableBoolean r3, int r4) {
        if (r4 != 0) goto L11;
        monitor-enter(this);
        this.P |= 2;     // Catch: Throwable -> L8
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
        if (com.yy.hiyo.im.session.a.a != r2) goto L6;
        O((ChatSession) r3);
    L8:
        return true;
    L6:
        if (37 != r2) goto L9;
        P((ObservableBoolean) r3);
        goto L8
    L9:
        return false;
    }

    public void O(@Nullable ChatSession r5) {
        K(0, r5);
        this.L = r5;
        monitor-enter(this);
        this.P |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(com.yy.hiyo.im.session.a.a);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void P(@Nullable ObservableBoolean r5) {
        K(1, r5);
        this.K = r5;
        monitor-enter(this);
        this.P |= 2;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(37);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void m() {
        monitor-enter(this);
        long r2 = this.P;     // Catch: Throwable -> L312
        this.P = 0;     // Catch: Throwable -> L312
        monitor-exit(this);     // Catch: Throwable -> L312
        ChatSession r0 = this.L;
        ObservableBoolean r6 = this.K;
        Drawable r16 = null;
        int r39 = 0;
        if ((32765 & r2) == 0) goto L112;
        long r7 = r2 & 16897;
        if (r7 == 0) goto L29;
        if (r0 == null) goto L12;
        int r8 = r0.E();
    L13:
        if (r8 <= 0) goto L15;
        boolean r9 = true;
    L17:
        if (r8 <= 99) goto L19;
        boolean r15 = true;
    L20:
        if (r7 == 0) goto L25;
        if (r9 == false) goto L23;
        r2 = (r2 | 4194304) | 16777216;
        goto L25
    L23:
        r2 = (r2 | 2097152) | 8388608;
    L25:
        if ((r2 & 16897) == 0) goto L30;
        if (r15 == false) goto L28;
        r2 = r2 | 262144;
        goto L30
    L28:
        r2 = r2 | 131072;
    L30:
        long r42 = r2 & 16769;
        if (r42 == 0) goto L39;
        if (r0 == null) goto L34;
        long r43 = r0.C();
        boolean r44 = r0.p();
    L35:
        if (r42 == 0) goto L41;
        if (r44 == false) goto L38;
        r2 = r2 | 67108864;
        goto L41
    L38:
        r2 = r2 | 33554432;
    L41:
        if ((r2 & 24577) == 0) goto L44;
        if (r0 == null) goto L44;
        CharSequence r40 = r0.B();
    L46:
        if ((r2 & 16393) == 0) goto L49;
        if (r0 == null) goto L49;
        int r45 = r0.l();
    L51:
        if ((r2 & 16389) == 0) goto L54;
        if (r0 == null) goto L54;
        int r46 = r0.i();
    L56:
        if ((r2 & 20481) == 0) goto L59;
        if (r0 == null) goto L59;
        boolean r47 = r0.D();
    L61:
        if ((r2 & 16401) == 0) goto L64;
        if (r0 == null) goto L64;
        int r48 = r0.h();
    L66:
        if ((r2 & 17409) == 0) goto L69;
        if (r0 == null) goto L69;
        boolean r49 = r0.x();
    L71:
        if ((r2 & 16417) == 0) goto L74;
        if (r0 == null) goto L74;
        List<String> r50 = r0.e();
    L75:
        long r51 = r2 & 16385;
        if (r51 == 0) goto L101;
        if (r0 == null) goto L79;
        UserInfoKS r13 = r0.c();
    L80:
        if (r13 == null) goto L82;
        String r14 = r13.birthday;
        int r17 = r13.sex;
    L83:
        String r10 = com.yy.appbase.util.i0.a.a(r14);
        int r11 = com.yy.base.utils.m.e(r14);
        if (r17 != 1) goto L86;
        boolean r12 = true;
    L87:
        if (r51 == 0) goto L92;
        if (r12 == false) goto L90;
        long r3 = r2 | 65536;
        long r18 = 17179869184L;
    L91:
        r2 = r3 | r18;
        goto L92
    L90:
        r3 = r2 | 32768;
        r18 = 8589934592L;
    L92:
        String r19 = String.valueOf(r11);
        Context r110 = this.G.getContext();
        if (r12 == false) goto L95;
        int r111 = R.drawable.icon_male_white;
    L96:
        Drawable r112 = androidx.appcompat.content.res.a.b(r110, r111);
        if (r12 == false) goto L99;
        Context r113 = this.G.getContext();
        int r114 = R.drawable.bg_stranger_male;
    L100:
        Drawable r115 = androidx.appcompat.content.res.a.b(r113, r114);
    L103:
        if ((r2 & 18433) == 0) goto L106;
        if (r0 == null) goto L106;
        String r116 = r0.getTitle();
    L108:
        if ((r2 & 16449) == 0) goto L111;
        if (r0 == null) goto L111;
        CharSequence r56 = r40;
        long r57 = r43;
        int r59 = r45;
        int r60 = r46;
        boolean r61 = r47;
        int r62 = r48;
        boolean r63 = r49;
        List<String> r64 = r50;
        int r65 = r0.A();
    L115:
        if ((r2 & 16899) == 0) goto L147;
        if (r6 == null) goto L118;
        boolean r20 = r6.get();
    L120:
        if ((r2 & 16386) == 0) goto L125;
        if (r20 == false) goto L123;
        long r410 = 1048576;
    L124:
        r2 = r2 | r410;
        goto L125
    L123:
        r410 = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
    L125:
        int r41 = 8;
        if ((r2 & 16386) == 0) goto L128;
        if (r20 == true) goto L128;
        int r411 = 8;
    L130:
        boolean r21 = !r20;
        if ((r2 & 16899) == 0) goto L136;
        if (r21 == false) goto L134;
        r2 = r2 | 1099511627776L;
        goto L136
    L134:
        r2 = r2 | 549755813888L;
    L136:
        if ((r2 & 16386) == 0) goto L142;
        if (r21 == false) goto L139;
        long r54 = 17592186044416L;
    L140:
        r2 = r2 | r54;
        goto L142
    L139:
        r54 = 8796093022208L;
    L142:
        if ((r2 & 16386) == 0) goto L146;
        if (r21 == false) goto L145;
        r41 = 0;
    L145:
        int r66 = r41;
        int r67 = r411;
    L149:
        if ((r2 & 1099578867712L) != 0) goto L151;
        String r22 = null;
    L174:
        boolean r23 = false;
    L176:
        if ((r2 & 16897) == 0) goto L179;
        if (r15 == false) goto L181;
        r22 = "99+";
    L181:
        if ((r2 & 16769) == 0) goto L186;
        if (r44 == true) goto L185;
        r23 = false;
    L185:
        boolean r117 = r23;
    L187:
        long r24 = r2 & 16899;
        if (r24 == 0) goto L197;
        if (r21 == false) goto L191;
        boolean r25 = r9;
    L192:
        if (r24 == 0) goto L199;
        if (r25 == false) goto L195;
        long r4 = r2 | 4294967296L;
        long r26 = 274877906944L;
    L196:
        r2 = r4 | r26;
        goto L199
    L195:
        r4 = r2 | 2147483648L;
        r26 = 137438953472L;
    L199:
        if ((r2 & 279193845760L) == 0) goto L214;
        if (r0 == null) goto L202;
        int r68 = r0.F();
    L203:
        int r5 = r68;
        if ((r2 & 4311744512L) == 0) goto L207;
        if (r5 != 0) goto L207;
        boolean r27 = true;
    L208:
        long r28 = 0;
        boolean r29 = r27;
        if ((r2 & 274882101248L) == 0) goto L213;
        boolean r30 = true;
        if (r5 != 1) goto L213;
    L215:
        long r412 = r2 & 16897;
        if (r412 == r28) goto L240;
        if (r9 == false) goto L219;
        boolean r31 = r30;
    L220:
        if (r9 == false) goto L222;
        boolean r32 = r29;
    L223:
        if (r412 == r28) goto L229;
        if (r31 == false) goto L226;
        long r413 = 1073741824;
    L227:
        r2 = r2 | r413;
        goto L229
    L226:
        r413 = 536870912;
    L229:
        if ((r2 & 16897) == 0) goto L234;
        if (r32 == false) goto L232;
        long r414 = 68719476736L;
    L233:
        r2 = r2 | r414;
        goto L234
    L232:
        r414 = 34359738368L;
    L234:
        if (r31 == false) goto L236;
        Drawable r33 = androidx.appcompat.content.res.a.b(this.N.getContext(), R.drawable.shape_unread_counts);
    L237:
        if (r32 == false) goto L239;
        r16 = androidx.appcompat.content.res.a.b(this.I.getContext(), R.drawable.shape_unread_counts);
    L239:
        Drawable r34 = r33;
        Drawable r35 = r16;
        r2 = r2;
    L241:
        long r415 = r2 & 16899;
        if (r415 == 0) goto L267;
        if (r25 == true) goto L246;
        r29 = false;
    L246:
        if (r25 == true) goto L249;
        r30 = false;
    L249:
        if (r415 == 0) goto L255;
        if (r29 == false) goto L252;
        long r416 = 4398046511104L;
    L253:
        r2 = r2 | r416;
        goto L255
    L252:
        r416 = 2199023255552L;
    L255:
        if ((r2 & 16899) == 0) goto L260;
        if (r30 == false) goto L258;
        long r417 = 268435456;
    L259:
        r2 = r2 | r417;
        goto L260
    L258:
        r417 = 134217728;
    L260:
        if (r29 == false) goto L262;
        int r36 = 0;
    L263:
        if (r30 == true) goto L266;
        r39 = 4;
    L266:
        int r37 = r39;
    L269:
        if ((r2 & 16385) == 0) goto L273;
        com.yy.hiyo.im.session.viewmodel.n.J(this.B, r0);
        com.yy.hiyo.im.session.viewmodel.n.m(this.C, r0);
        androidx.databinding.adapters.d.d(this.G, r19);
        androidx.databinding.adapters.e.a(this.G, r115);
        androidx.databinding.adapters.d.b(this.G, r112);
        androidx.databinding.adapters.d.d(this.f980J, r10);
        com.yy.hiyo.im.session.viewmodel.n.S(this.f980J, r14);
    L273:
        if ((r2 & 16389) == 0) goto L276;
        com.yy.hiyo.im.session.viewmodel.n.x(this.C, r60);
    L276:
        if ((r2 & 16393) == 0) goto L279;
        com.yy.hiyo.im.session.viewmodel.n.H(this.C, r59);
    L279:
        if ((r2 & 16401) == 0) goto L282;
        com.yy.hiyo.im.session.viewmodel.n.u(this.C, r62);
    L282:
        if ((16417 & r2) == 0) goto L285;
        com.yy.hiyo.im.session.viewmodel.n.v(this.C, r64);
    L285:
        if ((16449 & r2) == 0) goto L288;
        com.yy.hiyo.im.session.viewmodel.n.P(this.D, r65);
    L288:
        if ((r2 & 16897) == 0) goto L291;
        androidx.databinding.adapters.e.a(this.N, r34);
        androidx.databinding.adapters.e.a(this.I, r35);
        androidx.databinding.adapters.d.d(this.I, r22);
    L291:
        if ((r2 & 16899) == 0) goto L294;
        this.N.setVisibility(r37);
        this.I.setVisibility(r36);
    L294:
        if ((r2 & 16386) == 0) goto L297;
        this.O.setVisibility(r67);
        this.H.setVisibility(r66);
    L297:
        if ((r2 & 17409) == 0) goto L300;
        androidx.databinding.adapters.a.a(this.O, r63);
    L300:
        if ((r2 & 24577) == 0) goto L303;
        androidx.databinding.adapters.d.d(this.E, r56);
    L303:
        if ((18433 & r2) == 0) goto L306;
        androidx.databinding.adapters.d.d(this.F, r116);
    L306:
        if ((r2 & 20481) == 0) goto L309;
        com.yy.hiyo.im.session.viewmodel.n.Q(this.F, r61);
    L309:
        if ((r2 & 16769) == 0) goto L317;
        com.yy.hiyo.im.session.viewmodel.n.R(this.H, r57, r117);
        return;
    L317:
        return;
    L262:
        r36 = 4;
        goto L263
    L267:
        r37 = 0;
        r36 = 0;
        goto L269
    L236:
        r33 = null;
        goto L237
    L222:
        r32 = false;
        goto L223
    L219:
        r31 = false;
        goto L220
    L240:
        r35 = null;
        r34 = null;
    L213:
        r30 = false;
    L207:
        r27 = false;
        goto L208
    L202:
        r68 = 0;
        goto L203
    L214:
        r28 = 0;
        r30 = false;
        r29 = false;
        goto L215
    L191:
        r25 = false;
        goto L192
    L197:
        r25 = false;
        goto L199
    L186:
        r117 = false;
        goto L187
    L179:
        r22 = null;
        goto L181
    L151:
        if ((r2 & 1099511758848L) == 0) goto L168;
        if (r0 == null) goto L155;
        r8 = r0.E();
    L155:
        if ((r2 & 1099511627776L) == 0) goto L166;
        if (r8 <= 0) goto L158;
        r9 = true;
    L160:
        if ((r2 & 16897) == 0) goto L166;
        if (r9 == false) goto L163;
        long r38 = r2 | 4194304;
        long r418 = 16777216;
    L164:
        r2 = r38 | r418;
        goto L166
    L163:
        r38 = r2 | 2097152;
        r418 = 8388608;
        goto L164
    L158:
        r9 = false;
    L166:
        if ((r2 & 131072) == 0) goto L168;
        r22 = String.valueOf(r8);
    L170:
        if ((r2 & 67108864) == 0) goto L174;
        if (r0 == null) goto L174;
        r23 = r0.R();
    L168:
        r22 = null;
        goto L170
    L146:
        r67 = r411;
        r66 = 0;
    L128:
        r411 = 0;
        goto L130
    L118:
        r20 = false;
        goto L120
    L147:
        r21 = false;
        r66 = 0;
        r67 = 0;
    L111:
        r56 = r40;
        r57 = r43;
        r59 = r45;
        r60 = r46;
        r61 = r47;
        r62 = r48;
        r63 = r49;
        r64 = r50;
    L113:
        r65 = 0;
    L106:
        r116 = null;
        goto L108
    L99:
        r113 = this.G.getContext();
        r114 = R.drawable.bg_stranger_female;
        goto L100
    L95:
        r111 = R.drawable.icon_female;
        goto L96
    L86:
        r12 = false;
        goto L87
    L82:
        r14 = null;
        r17 = 0;
        goto L83
    L79:
        r13 = null;
        goto L80
    L101:
        r10 = null;
        r19 = null;
        r115 = null;
        r112 = null;
        r14 = null;
    L74:
        r50 = null;
    L69:
        r49 = false;
    L64:
        r48 = 0;
    L59:
        r47 = false;
    L54:
        r46 = 0;
    L49:
        r45 = 0;
    L44:
        r40 = null;
        goto L46
    L34:
        r43 = 0;
        r44 = false;
        goto L35
    L39:
        r43 = 0;
        r44 = false;
        goto L41
    L19:
        r15 = false;
        goto L20
    L15:
        r9 = false;
        goto L17
    L12:
        r8 = 0;
        goto L13
    L29:
        r8 = 0;
        r9 = false;
        r15 = false;
        goto L30
    L112:
        r57 = 0;
        r10 = null;
        r19 = null;
        r115 = null;
        r112 = null;
        r116 = null;
        r14 = null;
        r56 = null;
        r64 = null;
        r8 = 0;
        r9 = false;
        r15 = false;
        r44 = false;
        r59 = 0;
        r60 = 0;
        r61 = false;
        r62 = 0;
        r63 = false;
    L312:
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
        if (this.P != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.P = 16384;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean z(int r2, Object r3, int r4) {
        if (r2 == 0) goto L10;
        if (r2 == 1) goto L8;
        return false;
    L8:
        return N((ObservableBoolean) r3, r4);
    L10:
        return M((ChatSession) r3, r4);
    }
}
