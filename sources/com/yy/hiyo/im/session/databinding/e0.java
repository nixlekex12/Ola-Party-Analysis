package com.yy.hiyo.im.session.databinding;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ViewDataBinding;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;

/* JADX INFO: loaded from: classes8.dex */
public class e0 extends d0 {

    @Nullable
    private static final ViewDataBinding.i P = null;

    @Nullable
    private static final SparseIntArray Q = null;

    @NonNull
    private final YYScrollView L;
    private b M;
    private a N;
    private long O;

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
    }

    public e0(@Nullable androidx.databinding.f r4, @NonNull View r5) {
        this(r4, r5, ViewDataBinding.y(r4, r5, 6, P, Q));
    }

    private e0(androidx.databinding.f r11, View r12, Object[] r13) {
        super(r11, r12, 0, (YYView) r13[1], (YYImageView) r13[2], (YYTextView) r13[5], (YYTextView) r13[3], (YYTextView) r13[4]);
        this.O = -1;
        this.A.setTag(null);
        this.B.setTag(null);
        YYScrollView r14 = (YYScrollView) r13[0];
        this.L = r14;
        r14.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        H(r12);
        v();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean I(int r2, @Nullable Object r3) {
        if (65 != r2) goto L6;
        Q((ChatSessionViewModel) r3);
    L20:
        return true;
    L6:
        if (23 != r2) goto L9;
        M((Integer) r3);
        goto L20
    L9:
        if (45 != r2) goto L12;
        R((Boolean) r3);
        goto L20
    L12:
        if (52 != r2) goto L15;
        P((String) r3);
        goto L20
    L15:
        if (42 != r2) goto L18;
        N((Boolean) r3);
        goto L20
    L18:
        if (51 != r2) goto L21;
        O((String) r3);
        goto L20
    L21:
        return false;
    }

    @Override // com.yy.hiyo.im.session.databinding.d0
    public void M(@Nullable Integer r5) {
        this.G = r5;
        monitor-enter(this);
        this.O |= 2;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(23);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.im.session.databinding.d0
    public void N(@Nullable Boolean r5) {
        this.f970J = r5;
        monitor-enter(this);
        this.O |= 16;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(42);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.im.session.databinding.d0
    public void O(@Nullable String r5) {
        this.H = r5;
        monitor-enter(this);
        this.O |= 32;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(51);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.im.session.databinding.d0
    public void P(@Nullable String r5) {
        this.I = r5;
        monitor-enter(this);
        this.O |= 8;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(52);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.im.session.databinding.d0
    public void Q(@Nullable ChatSessionViewModel r5) {
        this.F = r5;
        monitor-enter(this);
        this.O |= 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(65);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void R(@Nullable Boolean r5) {
        this.K = r5;
        monitor-enter(this);
        this.O |= 4;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        notifyPropertyChanged(45);
        super.D();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.databinding.ViewDataBinding
    protected void m() {
        monitor-enter(this);
        long r2 = this.O;     // Catch: Throwable -> L184
        this.O = 0;     // Catch: Throwable -> L184
        monitor-exit(this);     // Catch: Throwable -> L184
        ChatSessionViewModel r0 = this.F;
        Integer r6 = this.G;
        Boolean r7 = this.K;
        String r8 = this.I;
        Boolean r9 = this.f970J;
        String r10 = this.H;
        int r21 = 8;
        boolean r22 = true;
        View.OnClickListener r23 = null;
        Drawable r11 = null;
        r23 = null;
        boolean r24 = false;
        if ((r2 & 67) == 0) goto L31;
        int r12 = ViewDataBinding.E(r6);
        if (r12 != 0) goto L11;
        boolean r13 = true;
    L13:
        if ((r2 & 66) == 0) goto L18;
        if (r13 == false) goto L16;
        r2 = ((r2 | 256) | 262144) | 268435456;
        goto L18
    L16:
        r2 = ((r2 | 128) | 131072) | 134217728;
    L18:
        if ((r2 & 67) == 0) goto L23;
        if (r13 == false) goto L21;
        r2 = r2 | 16384;
        goto L23
    L21:
        r2 = r2 | 8192;
    L23:
        if ((r2 & 66) == 0) goto L32;
        if (r13 == false) goto L26;
        int r14 = 8;
    L27:
        if (r13 == false) goto L29;
        r11 = null;
    L33:
        long r29 = r2 & 68;
        if (r29 == 0) goto L43;
        if (r7 != null) goto L37;
        boolean r210 = true;
    L38:
        if (r29 == 0) goto L44;
        if (r210 == false) goto L41;
        long r30 = 1024;
    L42:
        r2 = r2 | r30;
        goto L44
    L41:
        r30 = 512;
    L44:
        long r32 = r2 & 72;
        if (r32 == 0) goto L54;
        boolean r33 = TextUtils.isEmpty(r8);
        if (r32 == 0) goto L52;
        if (r33 == false) goto L50;
        long r34 = 16777216;
    L51:
        r2 = r2 | r34;
        goto L52
    L50:
        r34 = 8388608;
    L52:
        if (r33 == false) goto L54;
        int r15 = 8;
    L55:
        long r35 = r2 & 80;
        if (r35 == 0) goto L65;
        if (r9 != null) goto L59;
        boolean r36 = true;
    L60:
        if (r35 == 0) goto L66;
        if (r36 == false) goto L63;
        long r37 = 4096;
    L64:
        r2 = r2 | r37;
        goto L66
    L63:
        r37 = 2048;
    L66:
        long r38 = r2 & 96;
        if (r38 == 0) goto L78;
        boolean r39 = TextUtils.isEmpty(r10);
        if (r38 == 0) goto L74;
        if (r39 == false) goto L72;
        long r310 = 67108864;
    L73:
        r2 = r2 | r310;
        goto L74
    L72:
        r310 = 33554432;
    L74:
        if (r39 == false) goto L76;
        int r311 = 8;
    L77:
        int r40 = r311;
    L79:
        long r312 = r2 & 68;
        if (r312 == 0) goto L92;
        if (r210 == false) goto L83;
        boolean r16 = true;
    L84:
        if (r312 == 0) goto L89;
        if (r16 == false) goto L87;
        long r313 = 4194304;
    L88:
        r2 = r2 | r313;
        goto L89
    L87:
        r313 = 2097152;
    L89:
        if (r16 == true) goto L92;
        int r17 = 4;
    L93:
        long r314 = r2 & 80;
        if (r314 == 0) goto L106;
        if (r36 == false) goto L97;
        boolean r18 = false;
    L98:
        if (r314 == 0) goto L103;
        if (r18 == false) goto L101;
        long r315 = 65536;
    L102:
        r2 = r2 | r315;
        goto L103
    L101:
        r315 = 32768;
    L103:
        if (r18 == false) goto L105;
        r21 = 0;
    L105:
        int r19 = r21;
    L108:
        if ((r2 & 134225920) != 0) goto L110;
    L132:
        String r4 = null;
    L133:
        long r5 = r2 & 66;
        if (r5 == 0) goto L136;
        if (r13 == true) goto L136;
    L138:
        if ((1572864 & r2) != 0) goto L140;
        View.OnClickListener r1 = null;
        b r20 = null;
    L157:
        if ((8192 & r2) == 0) goto L161;
        if (r24 == true) goto L162;
        r1 = r20;
    L162:
        long r25 = 67 & r2;
        if (r25 == 0) goto L167;
        if (r13 == true) goto L167;
        r23 = r1;
    L167:
        View.OnClickListener r3 = r23;
        if ((r2 & 80) == 0) goto L171;
        this.A.setVisibility(r19);
    L171:
        if ((r2 & 68) == 0) goto L173;
        this.B.setVisibility(r17);
    L173:
        if (r5 == 0) goto L175;
        androidx.databinding.adapters.e.a(this.C, r11);
        androidx.databinding.adapters.d.d(this.C, r4);
        this.C.setVisibility(r14);
    L175:
        if (r25 == 0) goto L178;
        this.C.setOnClickListener(r3);
    L178:
        if ((r2 & 96) == 0) goto L181;
        androidx.databinding.adapters.d.d(this.D, r10);
        this.D.setVisibility(r40);
    L181:
        if ((r2 & 72) == 0) goto L189;
        androidx.databinding.adapters.d.d(this.E, r8);
        this.E.setVisibility(r15);
        return;
    L189:
        return;
    L161:
        r1 = null;
        goto L162
    L140:
        if ((r2 & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) == 0) goto L146;
        if (r0 == null) goto L146;
        b r26 = this.M;
        if (r26 != null) goto L145;
        r26 = new b();
        this.M = r26;
    L145:
        r20 = r26.a(r0);
    L148:
        if ((r2 & 1048576) == 0) goto L154;
        if (r0 == null) goto L154;
        a r27 = this.N;
        if (r27 != null) goto L153;
        r27 = new a();
        this.N = r27;
    L153:
        r1 = r27.a(r0);
    L154:
        r1 = null;
    L146:
        r20 = null;
    L136:
        r4 = null;
        goto L138
    L110:
        if (r12 == 3) goto L114;
        r22 = false;
    L114:
        if ((r2 & 8192) == 0) goto L119;
        if (r22 == false) goto L117;
        r2 = r2 | 1048576;
        goto L119
    L117:
        r2 = r2 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
    L119:
        if ((r2 & 134217728) == 0) goto L125;
        if (r22 == false) goto L122;
        long r28 = 1073741824;
    L123:
        r2 = r2 | r28;
        goto L125
    L122:
        r28 = 536870912;
    L125:
        if ((r2 & 134217728) == 0) goto L131;
        Resources r31 = this.C.getResources();
        if (r22 == false) goto L129;
        int r41 = R.string.chat_contact_btn;
    L130:
        r4 = r31.getString(r41);
        r24 = r22;
        goto L133
    L129:
        r41 = R.string.add_friends;
        goto L130
    L131:
        r24 = r22;
        goto L132
    L97:
        r18 = r9.booleanValue();
        goto L98
    L106:
        r19 = 0;
        goto L108
    L83:
        r16 = r7.booleanValue();
    L92:
        r17 = 0;
        goto L93
    L76:
        r311 = 0;
        goto L77
    L78:
        r40 = 0;
        goto L79
    L59:
        r36 = false;
        goto L60
    L65:
        r36 = false;
    L54:
        r15 = 0;
        goto L55
    L37:
        r210 = false;
        goto L38
    L43:
        r210 = false;
        goto L44
    L29:
        r11 = androidx.appcompat.content.res.a.b(this.C.getContext(), R.drawable.bg_selector_add_suggest_friend);
        goto L33
    L26:
        r14 = 0;
    L32:
        r14 = 0;
        goto L33
    L11:
        r13 = false;
        goto L13
    L31:
        r12 = 0;
        r13 = false;
    L184:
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
        if (this.O != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void v() {
        monitor-enter(this);
        this.O = 64;     // Catch: Throwable -> L8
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
