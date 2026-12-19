package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class t0 {

    @NonNull
    private final TextView a;
    private f2 b;
    private f2 c;
    private f2 d;
    private f2 e;
    private f2 f;
    private f2 g;
    private f2 h;

    @NonNull
    private final f1 i;
    private int j;
    private int k;
    private Typeface l;
    private boolean m;

    class a extends androidx.core.content.res.g.e {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ WeakReference c;
        final /* synthetic */ t0 d;

        a(t0 r1, int r2, int r3, WeakReference r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // androidx.core.content.res.g.e
        public void onFontRetrievalFailed(int r1) {
        }

        @Override // androidx.core.content.res.g.e
        public void onFontRetrieved(@NonNull Typeface r3) {
            if (Build.VERSION.SDK_INT < 28) goto L11;
            int r0 = this.a;
            if (r0 == (-1)) goto L11;
            if ((this.b & 2) == 0) goto L9;
            boolean r1 = true;
        L10:
            r3 = s0.a(r3, r0, r1);
            goto L11
        L9:
            r1 = false;
        L11:
            this.d.n(this.c, r3);
        }
    }

    class b implements Runnable {
        final /* synthetic */ TextView a;
        final /* synthetic */ Typeface b;
        final /* synthetic */ int c;
        final /* synthetic */ t0 d;

        b(t0 r1, TextView r2, Typeface r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.setTypeface(this.b, this.c);
        }
    }

    t0(@NonNull TextView r2) {
        this.k = -1;
        this.a = r2;
        this.i = new f1(r2);
    }

    private void B(int r2, float r3) {
        this.i.v(r2, r3);
    }

    private void C(Context r11, h2 r12) {
        this.j = r12.k(2, this.j);
        int r0 = Build.VERSION.SDK_INT;
        boolean r4 = false;
        if (r0 < 28) goto L7;
        int r5 = r12.k(11, -1);
        this.k = r5;
        if (r5 == (-1)) goto L7;
        this.j = (this.j & 2) | 0;
    L7:
        int r6 = 10;
        if (r12.s(10) == false) goto L10;
    L25:
        this.l = null;
        if (r12.s(12) == false) goto L28;
        r6 = 12;
    L28:
        int r7 = this.k;
        int r8 = this.j;
        if (r11.isRestricted() == true) goto L50;
        a r9 = new a(this, r7, r8, new WeakReference(this.a));
        Typeface r13 = r12.j(r6, this.j, r9);     // Catch: Throwable -> L48
        if (r13 == null) goto L43;
        if (r0 >= 28) goto L35;
    L41:
        this.l = r13;     // Catch: Throwable -> L48
        goto L43
    L35:
        if (this.k == (-1)) goto L41;
        Typeface r14 = Typeface.create(r13, 0);     // Catch: Throwable -> L48
        int r1 = this.k;     // Catch: Throwable -> L48
        if ((this.j & 2) == 0) goto L39;
        boolean r10 = true;
    L40:
        r13 = s0.a(r14, r1, r10);     // Catch: Throwable -> L48
        goto L41
    L39:
        r10 = false;
    L43:
        if (this.l != null) goto L45;
        boolean r15 = true;
    L46:
        this.m = r15;     // Catch: Throwable -> L48
        goto L50
    L45:
        r15 = false;
    L50:
        if (this.l != null) goto L68;
        String r16 = r12.o(r6);
        if (r16 != null) goto L54;
        return;
    L54:
        if (Build.VERSION.SDK_INT >= 28) goto L56;
    L61:
        Typeface r17 = Typeface.create(r16, this.j);
    L62:
        this.l = r17;
        return;
    L56:
        if (this.k == (-1)) goto L61;
        Typeface r18 = Typeface.create(r16, 0);
        int r19 = this.k;
        if ((this.j & 2) == 0) goto L60;
        r4 = true;
    L60:
        r17 = s0.a(r18, r19, r4);
        goto L62
    L68:
        return;
    L10:
        if (r12.s(12) == true) goto L25;
        if (r12.s(1) == false) goto L66;
        this.m = false;
        int r110 = r12.k(1, 1);
        if (r110 == 1) goto L22;
        if (r110 != 2) goto L18;
        Typeface r111 = Typeface.SERIF;
    L23:
        this.l = r111;
        return;
    L18:
        if (r110 != 3) goto L67;
        r111 = Typeface.MONOSPACE;
        goto L23
    L67:
        return;
    L22:
        r111 = Typeface.SANS_SERIF;
        goto L23
    }

    private void a(Drawable r2, f2 r3) {
        if (r2 == null) goto L6;
        if (r3 == null) goto L7;
        g.i(r2, r3, this.a.getDrawableState());
        return;
    L7:
        return;
    }

    private static f2 d(Context r0, g r1, int r2) {
        ColorStateList r3 = r1.f(r0, r2);
        if (r3 == null) goto L6;
        f2 r4 = new f2();
        r4.d = true;
        r4.a = r3;
        return r4;
    L6:
        return null;
    }

    private void y(Drawable r6, Drawable r7, Drawable r8, Drawable r9, Drawable r10, Drawable r11) {
        if (r10 != null) goto L39;
        if (r11 != null) goto L39;
        if (r6 != null) goto L10;
        if (r7 != null) goto L10;
        if (r8 != null) goto L10;
        if (r9 != null) goto L10;
        return;
    L10:
        Drawable[] r12 = this.a.getCompoundDrawablesRelative();
        Drawable r13 = r12[0];
        if (r13 == null) goto L13;
    L29:
        TextView r14 = this.a;
        if (r7 != null) goto L33;
        r7 = r12[1];
    L33:
        Drawable r15 = r12[2];
        if (r9 != null) goto L37;
        r9 = r12[3];
    L37:
        r14.setCompoundDrawablesRelativeWithIntrinsicBounds(r13, r7, r15, r9);
        return;
    L13:
        if (r12[2] != null) goto L29;
        Drawable[] r16 = this.a.getCompoundDrawables();
        TextView r17 = this.a;
        if (r6 != null) goto L19;
        r6 = r16[0];
    L19:
        if (r7 != null) goto L22;
        r7 = r16[1];
    L22:
        if (r8 != null) goto L25;
        r8 = r16[2];
    L25:
        if (r9 != null) goto L28;
        r9 = r16[3];
    L28:
        r17.setCompoundDrawablesWithIntrinsicBounds(r6, r7, r8, r9);
        return;
    L39:
        Drawable[] r18 = this.a.getCompoundDrawablesRelative();
        TextView r19 = this.a;
        if (r10 != null) goto L43;
        r10 = r18[0];
    L43:
        if (r7 != null) goto L46;
        r7 = r18[1];
    L46:
        if (r11 != null) goto L49;
        r11 = r18[2];
    L49:
        if (r9 != null) goto L52;
        r9 = r18[3];
    L52:
        r19.setCompoundDrawablesRelativeWithIntrinsicBounds(r10, r7, r11, r9);
    }

    private void z() {
        f2 r0 = this.h;
        this.b = r0;
        this.c = r0;
        this.d = r0;
        this.e = r0;
        this.f = r0;
        this.g = r0;
    }

    @RestrictTo
    void A(int r2, float r3) {
        if (androidx.core.widget.b.W7 == false) goto L5;
        return;
    L5:
        if (l() == true) goto L9;
        B(r2, r3);
        return;
    }

    void b() {
        if (this.b == null) goto L5;
    L10:
        Drawable[] r0 = this.a.getCompoundDrawables();
        a(r0[0], this.b);
        a(r0[1], this.c);
        a(r0[2], this.d);
        a(r0[3], this.e);
    L12:
        if (this.f == null) goto L14;
    L15:
        Drawable[] r1 = this.a.getCompoundDrawablesRelative();
        a(r1[0], this.f);
        a(r1[2], this.g);
        return;
    L14:
        if (this.g != null) goto L15;
        return;
    L5:
        if (this.c != null) goto L10;
        if (this.d != null) goto L10;
        if (this.e == null) goto L12;
        goto L10
    }

    @RestrictTo
    void c() {
        this.i.a();
    }

    int e() {
        return this.i.h();
    }

    int f() {
        return this.i.i();
    }

    int g() {
        return this.i.j();
    }

    int[] h() {
        return this.i.k();
    }

    int i() {
        return this.i.l();
    }

    @Nullable
    ColorStateList j() {
        f2 r0 = this.h;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.a;
    }

    @Nullable
    PorterDuff.Mode k() {
        f2 r0 = this.h;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b;
    }

    @RestrictTo
    boolean l() {
        return this.i.p();
    }

    @SuppressLint({"NewApi"})
    void m(@Nullable AttributeSet r28, int r29) {
        Context r10 = this.a.getContext();
        g r11 = g.b();
        h2 r14 = h2.v(r10, r28, new int[]{R.attr.textAppearance, R.attr.drawableTop, R.attr.drawableBottom, R.attr.drawableLeft, R.attr.drawableRight, R.attr.drawableStart, R.attr.drawableEnd}, r29, 0);
        TextView r0 = this.a;
        ViewCompat.v0(r0, r0.getContext(), new int[]{R.attr.textAppearance, R.attr.drawableTop, R.attr.drawableBottom, R.attr.drawableLeft, R.attr.drawableRight, R.attr.drawableStart, R.attr.drawableEnd}, r28, r14.r(), r29, 0);
        int r1 = r14.n(0, -1);
        if (r14.s(3) == false) goto L6;
        this.b = d(r10, r11, r14.n(3, 0));
    L6:
        if (r14.s(1) == false) goto L9;
        this.c = d(r10, r11, r14.n(1, 0));
    L9:
        if (r14.s(4) == false) goto L12;
        this.d = d(r10, r11, r14.n(4, 0));
    L12:
        if (r14.s(2) == false) goto L14;
        this.e = d(r10, r11, r14.n(2, 0));
    L14:
        int r4 = Build.VERSION.SDK_INT;
        if (r14.s(5) == false) goto L18;
        this.f = d(r10, r11, r14.n(5, 0));
    L18:
        if (r14.s(6) == false) goto L20;
        this.g = d(r10, r11, r14.n(6, 0));
    L20:
        r14.w();
        boolean r2 = this.a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (r1 == (-1)) goto L54;
        h2 r3 = h2.t(r10, r1, new int[]{R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.live.party.R.attr.fontFamily, com.live.party.R.attr.fontVariationSettings, com.live.party.R.attr.textAllCaps, com.live.party.R.attr.textLocale});
        if (r2 == false) goto L25;
    L27:
        boolean r5 = false;
        boolean r21 = false;
    L28:
        C(r10, r3);
        if (r4 < 23) goto L31;
        int r15 = 15;
        ColorStateList r22 = null;
        ColorStateList r23 = null;
    L43:
        ColorStateList r24 = null;
    L45:
        if (r3.s(r15) == false) goto L47;
        String r25 = r3.o(r15);
        int r16 = 26;
    L48:
        if (r4 >= r16) goto L50;
    L52:
        String r26 = null;
    L53:
        r3.w();
    L55:
        h2 r6 = h2.v(r10, r28, new int[]{R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.live.party.R.attr.fontFamily, com.live.party.R.attr.fontVariationSettings, com.live.party.R.attr.textAllCaps, com.live.party.R.attr.textLocale}, r29, 0);
        if (r2 == false) goto L58;
    L60:
        boolean r17 = r21;
    L61:
        if (r4 < 23) goto L63;
    L71:
        ColorStateList r7 = r22;
        ColorStateList r8 = r23;
        ColorStateList r9 = r24;
        if (r6.s(15) == false) goto L74;
        r25 = r6.o(15);
    L74:
        String r18 = r25;
        if (r4 >= 26) goto L77;
    L79:
        String r19 = r26;
        if (r4 < 28) goto L87;
        if (r6.s(0) == false) goto L87;
        if (r6.f(0, -1) != 0) goto L87;
        this.a.setTextSize(0, 0.0f);
    L87:
        C(r10, r6);
        r6.w();
        if (r7 == null) goto L90;
        this.a.setTextColor(r7);
    L90:
        if (r8 == null) goto L92;
        this.a.setHintTextColor(r8);
    L92:
        if (r9 == null) goto L94;
        this.a.setLinkTextColor(r9);
    L94:
        if (r2 == true) goto L97;
        if (r17 == false) goto L97;
        s(r5);
    L97:
        Typeface r12 = this.l;
        if (r12 != null) goto L100;
    L103:
        if (r19 == null) goto L105;
        m0.a(this.a, r19);
    L105:
        if (r18 != null) goto L107;
    L110:
        this.i.q(r28, r29);
        if (androidx.core.widget.b.W7 == true) goto L113;
    L120:
        h2 r13 = h2.u(r10, r28, new int[]{R.attr.textAppearance, com.live.party.R.attr.autoSizeMaxTextSize, com.live.party.R.attr.autoSizeMinTextSize, com.live.party.R.attr.autoSizePresetSizes, com.live.party.R.attr.autoSizeStepGranularity, com.live.party.R.attr.autoSizeTextType, com.live.party.R.attr.drawableBottomCompat, com.live.party.R.attr.drawableEndCompat, com.live.party.R.attr.drawableLeftCompat, com.live.party.R.attr.drawableRightCompat, com.live.party.R.attr.drawableStartCompat, com.live.party.R.attr.drawableTint, com.live.party.R.attr.drawableTintMode, com.live.party.R.attr.drawableTopCompat, com.live.party.R.attr.emojiCompatEnabled, com.live.party.R.attr.firstBaselineToTopHeight, com.live.party.R.attr.fontFamily, com.live.party.R.attr.fontVariationSettings, com.live.party.R.attr.lastBaselineToBottomHeight, com.live.party.R.attr.lineHeight, com.live.party.R.attr.textAllCaps, com.live.party.R.attr.textLocale});
        int r20 = r13.n(8, -1);
        if (r20 == (-1)) goto L123;
        Drawable r27 = r11.c(r10, r20);
        int r30 = 13;
    L124:
        int r31 = r13.n(r30, -1);
        if (r31 == (-1)) goto L127;
        Drawable r32 = r11.c(r10, r31);
    L128:
        int r33 = r13.n(9, -1);
        if (r33 == (-1)) goto L131;
        Drawable r34 = r11.c(r10, r33);
        int r35 = 6;
    L132:
        int r36 = r13.n(r35, -1);
        if (r36 == (-1)) goto L135;
        Drawable r37 = r11.c(r10, r36);
    L136:
        int r38 = r13.n(10, -1);
        if (r38 == (-1)) goto L139;
        Drawable r39 = r11.c(r10, r38);
        int r40 = 7;
    L140:
        int r41 = r13.n(r40, -1);
        if (r41 == (-1)) goto L143;
        Drawable r110 = r11.c(r10, r41);
    L144:
        y(r27, r32, r34, r37, r39, r110);
        if (r13.s(11) == false) goto L148;
        TextViewCompat.i(this.a, r13.c(11));
    L148:
        if (r13.s(12) == false) goto L150;
        int r42 = -1;
        TextViewCompat.j(this.a, k1.e(r13.k(12, -1), null));
    L151:
        int r43 = r13.f(15, r42);
        int r44 = r13.f(18, r42);
        int r45 = r13.f(19, r42);
        r13.w();
        if (r43 == r42) goto L154;
        TextViewCompat.m(this.a, r43);
    L154:
        if (r44 == r42) goto L156;
        TextViewCompat.n(this.a, r44);
    L156:
        if (r45 == r42) goto L159;
        TextViewCompat.o(this.a, r45);
        return;
    L159:
        return;
    L150:
        r42 = -1;
        goto L151
    L143:
        r110 = null;
        goto L144
    L139:
        r40 = 7;
        r39 = null;
        goto L140
    L135:
        r37 = null;
        goto L136
    L131:
        r35 = 6;
        r34 = null;
        goto L132
    L127:
        r32 = null;
        goto L128
    L123:
        r30 = 13;
        r27 = null;
        goto L124
    L113:
        if (this.i.l() == 0) goto L120;
        int[] r46 = this.i.k();
        if (r46.length <= 0) goto L120;
        if (p0.a(this.a) == (-1.0f)) goto L119;
        q0.a(this.a, this.i.i(), this.i.h(), this.i.j(), 0);
        goto L120
    L119:
        r0.a(this.a, r46, 0);
        goto L120
    L107:
        if (r4 < 24) goto L109;
        o0.a(this.a, n0.a(r18));
        goto L110
    L109:
        this.a.setTextLocale(Locale.forLanguageTag(r18.substring(0, r18.indexOf(44))));
        goto L110
    L100:
        if (this.k != (-1)) goto L102;
        this.a.setTypeface(r12, this.j);
        goto L103
    L102:
        this.a.setTypeface(r12);
        goto L103
    L77:
        if (r6.s(13) == false) goto L79;
        r26 = r6.o(13);
        goto L79
    L63:
        if (r6.s(3) == false) goto L66;
        r22 = r6.c(3);
    L66:
        if (r6.s(4) == false) goto L69;
        r23 = r6.c(4);
    L69:
        if (r6.s(5) == false) goto L71;
        r24 = r6.c(5);
        goto L71
    L58:
        if (r6.s(14) == false) goto L60;
        r5 = r6.a(14, false);
        r17 = true;
        goto L61
    L50:
        if (r3.s(13) == false) goto L52;
        r26 = r3.o(13);
        goto L53
    L47:
        r16 = 26;
        r25 = null;
        goto L48
    L31:
        if (r3.s(3) == false) goto L33;
        r22 = r3.c(3);
    L35:
        if (r3.s(4) == false) goto L37;
        r23 = r3.c(4);
        int r111 = 5;
    L39:
        if (r3.s(r111) == false) goto L41;
        r24 = r3.c(r111);
        r15 = 15;
        goto L45
    L41:
        r15 = 15;
        goto L43
    L37:
        r111 = 5;
        r23 = null;
        goto L39
    L33:
        r22 = null;
        goto L35
    L25:
        if (r3.s(14) == false) goto L27;
        r5 = r3.a(14, false);
        r21 = true;
        goto L28
    L54:
        r5 = false;
        r21 = false;
        r22 = null;
        r23 = null;
        r24 = null;
        r25 = null;
        r26 = null;
        goto L55
    }

    void n(WeakReference<TextView> r3, Typeface r4) {
        if (this.m == false) goto L11;
        this.l = r4;
        TextView r5 = r3.get();
        if (r5 != null) goto L7;
        return;
    L7:
        if (ViewCompat.a0(r5) == false) goto L9;
        r5.post(new b(this, r5, r4, this.j));
        return;
    L9:
        r5.setTypeface(r4, this.j);
        return;
    }

    @RestrictTo
    void o(boolean r1, int r2, int r3, int r4, int r5) {
        if (androidx.core.widget.b.W7 == true) goto L6;
        c();
        return;
    }

    void p() {
        b();
    }

    void q(Context r5, int r6) {
        h2 r7 = h2.t(r5, r6, new int[]{R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.live.party.R.attr.fontFamily, com.live.party.R.attr.fontVariationSettings, com.live.party.R.attr.textAllCaps, com.live.party.R.attr.textLocale});
        if (r7.s(14) == false) goto L5;
        s(r7.a(14, false));
    L5:
        int r0 = Build.VERSION.SDK_INT;
        if (r0 >= 23) goto L23;
        if (r7.s(3) == false) goto L13;
        ColorStateList r1 = r7.c(3);
        if (r1 == null) goto L13;
        this.a.setTextColor(r1);
    L13:
        if (r7.s(5) == false) goto L18;
        ColorStateList r2 = r7.c(5);
        if (r2 == null) goto L18;
        this.a.setLinkTextColor(r2);
    L18:
        if (r7.s(4) == false) goto L23;
        ColorStateList r3 = r7.c(4);
        if (r3 == null) goto L23;
        this.a.setHintTextColor(r3);
    L23:
        if (r7.s(0) == true) goto L25;
    L27:
        C(r5, r7);
        if (r0 >= 26) goto L30;
    L34:
        r7.w();
        Typeface r8 = this.l;
        if (r8 == null) goto L38;
        this.a.setTypeface(r8, this.j);
        return;
    L38:
        return;
    L30:
        if (r7.s(13) == false) goto L34;
        String r9 = r7.o(13);
        if (r9 == null) goto L34;
        m0.a(this.a, r9);
        goto L34
    L25:
        if (r7.f(0, -1) != 0) goto L27;
        this.a.setTextSize(0, 0.0f);
        goto L27
    }

    void r(@NonNull TextView r3, @Nullable InputConnection r4, @NonNull EditorInfo r5) {
        if (Build.VERSION.SDK_INT >= 30) goto L7;
        if (r4 == null) goto L8;
        androidx.core.view.inputmethod.b.f(r5, r3.getText());
        return;
    L8:
        return;
    }

    void s(boolean r2) {
        this.a.setAllCaps(r2);
    }

    void t(int r2, int r3, int r4, int r5) throws IllegalArgumentException {
        this.i.r(r2, r3, r4, r5);
    }

    void u(@NonNull int[] r2, int r3) throws IllegalArgumentException {
        this.i.s(r2, r3);
    }

    void v(int r2) {
        this.i.t(r2);
    }

    void w(@Nullable ColorStateList r2) {
        if (this.h != null) goto L5;
        this.h = new f2();
    L5:
        f2 r0 = this.h;
        r0.a = r2;
        if (r2 == null) goto L8;
        boolean r3 = true;
    L9:
        r0.d = r3;
        z();
        return;
    L8:
        r3 = false;
        goto L9
    }

    void x(@Nullable PorterDuff.Mode r2) {
        if (this.h != null) goto L5;
        this.h = new f2();
    L5:
        f2 r0 = this.h;
        r0.b = r2;
        if (r2 == null) goto L8;
        boolean r3 = true;
    L9:
        r0.c = r3;
        z();
        return;
    L8:
        r3 = false;
        goto L9
    }
}
