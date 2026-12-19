package com.applovin.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.applovin.impl.a1;
import com.applovin.impl.d8;
import com.applovin.impl.go;
import com.applovin.impl.kh;
import com.applovin.impl.mh;
import com.applovin.impl.nh;
import com.applovin.impl.od;
import com.applovin.impl.p6;
import com.applovin.impl.pi;
import com.applovin.impl.qd;
import com.applovin.impl.qo;
import com.applovin.impl.r2;
import com.applovin.impl.r4;
import com.applovin.impl.s5;
import com.applovin.impl.t00;
import com.applovin.impl.u00;
import com.applovin.impl.uo;
import com.applovin.impl.we;
import com.applovin.impl.yp;
import com.applovin.impl.yq;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d extends FrameLayout {
    private final String A;
    private final Drawable B;
    private final Drawable C;
    private final float D;
    private final float E;
    private final String F;
    private final String G;
    private nh H;
    private r4 I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f817J;
    private boolean K;
    private boolean L;
    private boolean M;
    private int N;
    private int O;
    private int P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private boolean U;
    private long V;
    private long[] W;
    private final c a;
    private boolean[] a0;
    private final CopyOnWriteArrayList b;
    private long[] b0;
    private final View c;
    private boolean[] c0;
    private final View d;
    private long d0;
    private long e0;
    private final View f;
    private long f0;
    private final View g;
    private final View h;
    private final View i;
    private final ImageView j;
    private final ImageView k;
    private final View l;
    private final TextView m;
    private final TextView n;
    private final i o;
    private final StringBuilder p;
    private final Formatter q;
    private final go.b r;
    private final go.d s;
    private final Runnable t;
    private final Runnable u;
    private final Drawable v;
    private final Drawable w;
    private final Drawable x;
    private final String y;
    private final String z;

    static /* synthetic */ class a {
    }

    private static final class b {
        public static boolean a(View r0) {
            return r0.isAccessibilityFocused();
        }
    }

    private final class c implements nh.e, i.a, View.OnClickListener {
        final /* synthetic */ d a;

        private c(d r1) {
            this.a = r1;
        }

        /* synthetic */ c(d r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.impl.nh.e
        public /* synthetic */ void a() {
            u00.a(this);
        }

        @Override // com.applovin.impl.nh.e
        public /* synthetic */ void a(float r1) {
            u00.b(this, r1);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void a(int r1) {
            u00.c(this, r1);
        }

        @Override // com.applovin.impl.nh.e
        public /* synthetic */ void a(int r1, int r2) {
            u00.d(this, r1, r2);
        }

        @Override // com.applovin.exoplayer2.ui.i.a
        public void a(i r3, long r4) {
            d.a(this.a, true);
            if (d.s(this.a) == null) goto L6;
            d.s(this.a).setText(yp.a(d.t(this.a), d.b(this.a), r4));
            return;
        }

        @Override // com.applovin.exoplayer2.ui.i.a
        public void a(i r2, long r3, boolean r5) {
            d.a(this.a, false);
            if (r5 == false) goto L5;
            return;
        L5:
            if (d.c(this.a) == null) goto L9;
            d r4 = this.a;
            d.a(r4, d.c(r4), r3);
            return;
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void a(go r1, int r2) {
            u00.e(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void a(kh r1) {
            u00.f(this, r1);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void a(mh r1) {
            u00.g(this, r1);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void a(nh.b r1) {
            u00.h(this, r1);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void a(nh.f r1, nh.f r2, int r3) {
            u00.i(this, r1, r2, r3);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public void a(nh r2, nh.d r3) {
            if (r3.a(new int[]{4, 5}) == false) goto L6;
            d.a(this.a);
        L6:
            if (r3.a(new int[]{4, 5, 7}) == false) goto L9;
            d.j(this.a);
        L9:
            if (r3.a(8) == false) goto L12;
            d.o(this.a);
        L12:
            if (r3.a(9) == false) goto L15;
            d.p(this.a);
        L15:
            if (r3.a(new int[]{8, 9, 11, 0, 13}) == false) goto L18;
            d.q(this.a);
        L18:
            if (r3.a(new int[]{11, 0}) == false) goto L21;
            d.r(this.a);
            return;
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void a(od r1, int r2) {
            u00.k(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.e
        public /* synthetic */ void a(p6 r1) {
            u00.l(this, r1);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void a(qd r1) {
            u00.m(this, r1);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void a(qo r1, uo r2) {
            u00.n(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.e
        public /* synthetic */ void a(we r1) {
            u00.o(this, r1);
        }

        @Override // com.applovin.impl.nh.e
        public /* synthetic */ void a(yq r1) {
            u00.p(this, r1);
        }

        @Override // com.applovin.impl.nh.e
        public /* synthetic */ void a(List r1) {
            u00.q(this, r1);
        }

        @Override // com.applovin.impl.nh.e
        public /* synthetic */ void a(boolean r1) {
            u00.r(this, r1);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void a(boolean r1, int r2) {
            u00.s(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b() {
            t00.l(this);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void b(int r1) {
            u00.t(this, r1);
        }

        @Override // com.applovin.impl.nh.e
        public /* synthetic */ void b(int r1, boolean r2) {
            u00.u(this, r1, r2);
        }

        @Override // com.applovin.exoplayer2.ui.i.a
        public void b(i r3, long r4) {
            if (d.s(this.a) == null) goto L6;
            d.s(this.a).setText(yp.a(d.t(this.a), d.b(this.a), r4));
            return;
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void b(kh r1) {
            u00.v(this, r1);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void b(boolean r1) {
            u00.w(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b(boolean r1, int r2) {
            t00.o(this, r1, r2);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void c(int r1) {
            u00.x(this, r1);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void c(boolean r1) {
            u00.y(this, r1);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void d(boolean r1) {
            u00.z(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void e(int r1) {
            t00.s(this, r1);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void e(boolean r1) {
            t00.t(this, r1);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            nh r0 = d.c(this.a);
            if (r0 != null) goto L6;
            return;
        L6:
            if (d.d(this.a) != r4) goto L9;
            d.e(this.a).a(r0);
            return;
        L9:
            if (d.f(this.a) != r4) goto L12;
            d.e(this.a).e(r0);
            return;
        L12:
            if (d.g(this.a) != r4) goto L17;
            if (r0.o() == 4) goto L34;
            d.e(this.a).d(r0);
            return;
        L34:
            return;
        L17:
            if (d.h(this.a) != r4) goto L20;
            d.e(this.a).c(r0);
            return;
        L20:
            if (d.i(this.a) != r4) goto L23;
            d.a(this.a, r0);
            return;
        L23:
            if (d.k(this.a) != r4) goto L26;
            d.b(this.a, r0);
            return;
        L26:
            if (d.l(this.a) != r4) goto L29;
            d.e(this.a).a(r0, pi.a(r0.m(), d.m(this.a)));
            return;
        L29:
            if (d.n(this.a) != r4) goto L40;
            d.e(this.a).a(r0, !r0.r());
            return;
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.d$d, reason: collision with other inner class name */
    public interface InterfaceC0114d {
    }

    public interface e {
        void d(int r1);
    }

    static {
        d8.a("goog.exo.ui");
    }

    public d(Context r5, AttributeSet r6, int r7, AttributeSet r8) {
        super(r5, r6, r7);
        this.N = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        this.P = 0;
        this.O = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        this.V = -9223372036854775807L;
        this.Q = true;
        this.R = true;
        this.S = true;
        this.T = true;
        this.U = false;
        int r0 = R.layout.applovin_exo_player_control_view;
        if (r8 == null) goto L10;
        TypedArray r9 = r5.getTheme().obtainStyledAttributes(r8, new int[]{R.attr.al_ad_marker_color, R.attr.al_ad_marker_width, R.attr.al_bar_gravity, R.attr.al_bar_height, R.attr.al_buffered_color, R.attr.al_controller_layout_id, R.attr.al_played_ad_marker_color, R.attr.al_played_color, R.attr.al_repeat_toggle_modes, R.attr.al_scrubber_color, R.attr.al_scrubber_disabled_size, R.attr.al_scrubber_dragged_size, R.attr.al_scrubber_drawable, R.attr.al_scrubber_enabled_size, R.attr.al_show_fastforward_button, R.attr.al_show_next_button, R.attr.al_show_previous_button, R.attr.al_show_rewind_button, R.attr.al_show_shuffle_button, R.attr.al_show_timeout, R.attr.al_time_bar_min_update_interval, R.attr.al_touch_target_height, R.attr.al_unplayed_color}, r7, 0);
        this.N = r9.getInt(19, this.N);     // Catch: Throwable -> L7
        r0 = r9.getResourceId(5, R.layout.applovin_exo_player_control_view);     // Catch: Throwable -> L7
        this.P = a(r9, this.P);     // Catch: Throwable -> L7
        this.Q = r9.getBoolean(17, this.Q);     // Catch: Throwable -> L7
        this.R = r9.getBoolean(14, this.R);     // Catch: Throwable -> L7
        this.S = r9.getBoolean(16, this.S);     // Catch: Throwable -> L7
        this.T = r9.getBoolean(15, this.T);     // Catch: Throwable -> L7
        this.U = r9.getBoolean(18, this.U);     // Catch: Throwable -> L7
        setTimeBarMinUpdateInterval(r9.getInt(20, this.O));     // Catch: Throwable -> L7
        r9.recycle();
    L7:
        th = move-exception;
        r9.recycle();
        throw th;
    L10:
        this.b = new CopyOnWriteArrayList();
        this.r = new go.b();
        this.s = new go.d();
        StringBuilder r10 = new StringBuilder();
        this.p = r10;
        this.q = new Formatter(r10, Locale.getDefault());
        this.W = new long[0];
        this.a0 = new boolean[0];
        this.b0 = new long[0];
        this.c0 = new boolean[0];
        c r11 = new c(this, null);
        this.a = r11;
        this.I = new s5();
        this.t = new m(this);
        this.u = new n(this);
        LayoutInflater.from(r5).inflate(r0, this);
        setDescendantFocusability(262144);
        i r2 = (i) findViewById(R.id.al_exo_progress);
        View r3 = findViewById(R.id.al_exo_progress_placeholder);
        i r4 = r2;
        if (r2 == null) goto L13;
    L12:
        this.o = r4;
    L16:
        this.m = (TextView) findViewById(R.id.al_exo_duration);
        this.n = (TextView) findViewById(R.id.al_exo_position);
        i r12 = this.o;
        if (r12 == null) goto L19;
        r12.a(r11);
    L19:
        View r13 = findViewById(R.id.al_exo_play);
        this.f = r13;
        if (r13 == null) goto L22;
        r13.setOnClickListener(r11);
    L22:
        View r14 = findViewById(R.id.al_exo_pause);
        this.g = r14;
        if (r14 == null) goto L25;
        r14.setOnClickListener(r11);
    L25:
        View r15 = findViewById(R.id.al_exo_prev);
        this.c = r15;
        if (r15 == null) goto L28;
        r15.setOnClickListener(r11);
    L28:
        View r16 = findViewById(R.id.al_exo_next);
        this.d = r16;
        if (r16 == null) goto L31;
        r16.setOnClickListener(r11);
    L31:
        View r17 = findViewById(R.id.al_exo_rew);
        this.i = r17;
        if (r17 == null) goto L34;
        r17.setOnClickListener(r11);
    L34:
        View r18 = findViewById(R.id.al_exo_ffwd);
        this.h = r18;
        if (r18 == null) goto L37;
        r18.setOnClickListener(r11);
    L37:
        ImageView r19 = (ImageView) findViewById(R.id.al_exo_repeat_toggle);
        this.j = r19;
        if (r19 == null) goto L40;
        r19.setOnClickListener(r11);
    L40:
        ImageView r20 = (ImageView) findViewById(R.id.al_exo_shuffle);
        this.k = r20;
        if (r20 == null) goto L43;
        r20.setOnClickListener(r11);
    L43:
        View r21 = findViewById(R.id.al_exo_vr);
        this.l = r21;
        setShowVrButton(false);
        a(false, false, r21);
        Resources r22 = r5.getResources();
        this.D = r22.getInteger(R.integer.al_exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.E = r22.getInteger(R.integer.al_exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.v = r22.getDrawable(R.drawable.al_exo_controls_repeat_off);
        this.w = r22.getDrawable(R.drawable.al_exo_controls_repeat_one);
        this.x = r22.getDrawable(R.drawable.al_exo_controls_repeat_all);
        this.B = r22.getDrawable(R.drawable.al_exo_controls_shuffle_on);
        this.C = r22.getDrawable(R.drawable.al_exo_controls_shuffle_off);
        this.y = r22.getString(R.string.al_exo_controls_repeat_off_description);
        this.z = r22.getString(R.string.al_exo_controls_repeat_one_description);
        this.A = r22.getString(R.string.al_exo_controls_repeat_all_description);
        this.F = r22.getString(R.string.al_exo_controls_shuffle_on_description);
        this.G = r22.getString(R.string.al_exo_controls_shuffle_off_description);
        return;
    L13:
        if (r3 == null) goto L15;
        com.applovin.exoplayer2.ui.b r23 = new com.applovin.exoplayer2.ui.b(r5, null, 0, r8);
        r23.setId(R.id.al_exo_progress);
        r23.setLayoutParams(r3.getLayoutParams());
        ViewGroup r24 = (ViewGroup) r3.getParent();
        int r1 = r24.indexOfChild(r3);
        r24.removeView(r3);
        r24.addView(r23, r1);
        r4 = r23;
        goto L12
    L15:
        this.o = null;
        goto L16
    }

    private static int a(TypedArray r1, int r2) {
        return r1.getInt(8, r2);
    }

    static /* synthetic */ void a(d r0) {
        r0.j();
    }

    static /* synthetic */ void a(d r0, nh r1) {
        r0.b(r1);
    }

    static /* synthetic */ void a(d r0, nh r1, long r2) {
        r0.a(r1, r2);
    }

    private void a(nh r3) {
        this.I.b(r3, false);
    }

    private void a(nh r7, long r8) {
        go r0 = r7.n();
        if (this.L == true) goto L5;
    L14:
        int r2 = r7.t();
    L15:
        a(r7, r2, r8);
        k();
        return;
    L5:
        if (r0.c() == true) goto L14;
        int r1 = r0.b();
        r2 = 0;
    L7:
        long r3 = r0.a(r2, this.s).d();
        if (r8 < r3) goto L15;
        if (r2 == (r1 - 1)) goto L12;
        r8 = r8 - r3;
        r2 = r2 + 1;
        goto L7
    L12:
        r8 = r3;
        goto L15
    }

    private void a(boolean r1, boolean r2, View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.setEnabled(r2);
        if (r2 == false) goto L7;
        float r4 = this.D;
    L8:
        r3.setAlpha(r4);
        if (r1 == false) goto L11;
        int r5 = 0;
    L12:
        r3.setVisibility(r5);
        return;
    L11:
        r5 = 8;
        goto L12
    L7:
        r4 = this.E;
        goto L8
    }

    private static boolean a(int r1) {
        if (r1 != 90) goto L5;
    L20:
        return true;
    L5:
        if (r1 == 89) goto L20;
        if (r1 == 85) goto L20;
        if (r1 == 79) goto L20;
        if (r1 == 126) goto L20;
        if (r1 == 127) goto L20;
        if (r1 == 87) goto L20;
        if (r1 == 88) goto L20;
        return false;
    }

    static /* synthetic */ boolean a(d r0, boolean r1) {
        r0.M = r1;
        return r1;
    }

    private static boolean a(go r8, go.d r9) {
        if (r8.b() <= 100) goto L5;
        return false;
    L5:
        int r0 = r8.b();
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L11;
        if (r8.a(r2, r9).o == (-9223372036854775807L)) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    private boolean a(nh r2, int r3, long r4) {
        return this.I.a(r2, r3, r4);
    }

    static /* synthetic */ Formatter b(d r0) {
        return r0.q;
    }

    private void b() {
        removeCallbacks(this.u);
        if (this.N <= 0) goto L7;
        long r0 = SystemClock.uptimeMillis();
        long r2 = this.N;
        this.V = r0 + r2;
        if (this.f817J == false) goto L9;
        postDelayed(this.u, r2);
        return;
    L9:
        return;
    L7:
        this.V = -9223372036854775807L;
    }

    static /* synthetic */ void b(d r0, nh r1) {
        r0.a(r1);
    }

    private void b(nh r5) {
        int r0 = r5.o();
        if (r0 != 1) goto L6;
        this.I.b(r5);
    L8:
        this.I.b(r5, true);
        return;
    L6:
        if (r0 != 4) goto L8;
        a(r5, r5.t(), -9223372036854775807L);
        goto L8
    }

    static /* synthetic */ nh c(d r0) {
        return r0.H;
    }

    private void c(nh r3) {
        int r0 = r3.o();
        if (r0 != 1) goto L5;
    L10:
        b(r3);
        return;
    L5:
        if (r0 == 4) goto L10;
        if (r3.l() == false) goto L10;
        a(r3);
    }

    static /* synthetic */ View d(d r0) {
        return r0.d;
    }

    private void d() {
        boolean r0 = f();
        if (r0 == true) goto L7;
        View r2 = this.f;
        if (r2 == null) goto L7;
        r2.sendAccessibilityEvent(8);
        return;
    L7:
        if (r0 == false) goto L13;
        View r1 = this.g;
        if (r1 == null) goto L14;
        r1.sendAccessibilityEvent(8);
        return;
    L14:
        return;
    }

    static /* synthetic */ r4 e(d r0) {
        return r0.I;
    }

    private void e() {
        boolean r0 = f();
        if (r0 == true) goto L7;
        View r1 = this.f;
        if (r1 == null) goto L7;
        r1.requestFocus();
        return;
    L7:
        if (r0 == false) goto L13;
        View r2 = this.g;
        if (r2 == null) goto L14;
        r2.requestFocus();
        return;
    L14:
        return;
    }

    static /* synthetic */ View f(d r0) {
        return r0.c;
    }

    private boolean f() {
        nh r0 = this.H;
        if (r0 != null) goto L5;
    L11:
        return false;
    L5:
        if (r0.o() == 4) goto L11;
        if (this.H.o() == 1) goto L11;
        if (this.H.l() == false) goto L11;
        return true;
    }

    static /* synthetic */ View g(d r0) {
        return r0.h;
    }

    static /* synthetic */ View h(d r0) {
        return r0.i;
    }

    private void h() {
        j();
        i();
        l();
        m();
        n();
    }

    static /* synthetic */ View i(d r0) {
        return r0.f;
    }

    private void i() {
        if (c() == true) goto L5;
        return;
    L5:
        if (this.f817J == false) goto L28;
        nh r0 = this.H;
        boolean r1 = false;
        if (r0 == null) goto L21;
        boolean r2 = r0.b(4);
        boolean r3 = r0.b(6);
        if (r0.b(10) == true) goto L12;
    L14:
        boolean r4 = false;
    L16:
        if (r0.b(11) == true) goto L18;
    L20:
        boolean r5 = r0.b(8);
        boolean r6 = r1;
        r1 = r3;
        boolean r7 = r2;
    L22:
        a(this.S, r1, this.c);
        a(this.Q, r4, this.i);
        a(this.R, r6, this.h);
        a(this.T, r5, this.d);
        i r8 = this.o;
        if (r8 == null) goto L27;
        r8.setEnabled(r7);
        return;
    L27:
        return;
    L18:
        if (this.I.a() == false) goto L20;
        r1 = true;
        goto L20
    L12:
        if (this.I.b() == false) goto L14;
        r4 = true;
        goto L16
    L21:
        r6 = false;
        r5 = false;
        r7 = false;
        r4 = false;
        goto L22
    }

    private void j() {
        if (c() == true) goto L5;
        return;
    L5:
        if (this.f817J == false) goto L54;
        boolean r0 = f();
        View r1 = this.f;
        int r2 = 8;
        boolean r4 = true;
        if (r1 == null) goto L27;
        if (r0 == true) goto L11;
    L13:
        boolean r3 = false;
    L15:
        if (yp.a >= 21) goto L17;
        boolean r6 = r3;
    L22:
        View r7 = this.f;
        if (r0 == false) goto L25;
        int r8 = 8;
    L26:
        r7.setVisibility(r8);
    L28:
        View r9 = this.g;
        if (r9 == null) goto L47;
        if (r0 == false) goto L32;
    L34:
        boolean r10 = false;
    L35:
        r3 = r3 | r10;
        if (yp.a >= 21) goto L38;
        r4 = r3;
    L43:
        r6 = r6 | r4;
        View r5 = this.g;
        if (r0 == false) goto L46;
        r2 = 0;
    L46:
        r5.setVisibility(r2);
        goto L47
    L38:
        if (r0 == false) goto L40;
    L42:
        r4 = false;
        goto L43
    L40:
        if (b.a(this.g) == false) goto L42;
    L32:
        if (r9.isFocused() == false) goto L34;
        r10 = true;
    L47:
        if (r3 == false) goto L49;
        e();
    L49:
        if (r6 == false) goto L53;
        d();
        return;
    L53:
        return;
    L25:
        r8 = 0;
        goto L26
    L17:
        if (r0 == true) goto L19;
    L21:
        r6 = false;
        goto L22
    L19:
        if (b.a(this.f) == false) goto L21;
        r6 = true;
        goto L22
    L11:
        if (r1.isFocused() == false) goto L13;
        r3 = true;
        goto L15
    L27:
        r3 = false;
        r6 = false;
        goto L28
    }

    static /* synthetic */ void j(d r0) {
        r0.k();
    }

    static /* synthetic */ View k(d r0) {
        return r0.g;
    }

    private void k() {
        if (c() == true) goto L5;
        return;
    L5:
        if (this.f817J == false) goto L49;
        nh r0 = this.H;
        long r1 = 0;
        if (r0 == null) goto L10;
        r1 = this.d0 + r0.g();
        long r3 = this.d0 + r0.s();
    L12:
        if (r1 == this.e0) goto L14;
        boolean r5 = true;
    L15:
        this.e0 = r1;
        this.f0 = r3;
        TextView r6 = this.n;
        if (r6 != null) goto L18;
    L21:
        i r7 = this.o;
        if (r7 == null) goto L24;
        r7.setPosition(r1);
        this.o.setBufferedPosition(r3);
    L24:
        removeCallbacks(this.t);
        if (r0 != null) goto L27;
        int r4 = 1;
    L28:
        long r8 = 1000;
        if (r0 == null) goto L41;
        if (r0.isPlaying() == false) goto L41;
        i r9 = this.o;
        if (r9 == null) goto L35;
        long r10 = r9.getPreferredUpdateDelay();
    L36:
        long r2 = Math.min(r10, 1000 - (r1 % 1000));
        float r11 = r0.a().a;
        if (r11 <= 0.0f) goto L39;
        r8 = (long) (r2 / r11);
    L39:
        postDelayed(this.t, yp.b(r8, this.O, 1000));
        return;
    L35:
        r10 = 1000;
    L41:
        if (r4 == 4) goto L47;
        if (r4 == 1) goto L48;
        postDelayed(this.t, 1000);
        return;
    L48:
        return;
    L47:
        return;
    L27:
        r4 = r0.o();
        goto L28
    L18:
        if (this.M == true) goto L21;
        if (r5 == false) goto L21;
        r6.setText(yp.a(this.p, this.q, r1));
        goto L21
    L14:
        r5 = false;
        goto L15
    L10:
        r3 = 0;
        goto L12
    }

    static /* synthetic */ ImageView l(d r0) {
        return r0.j;
    }

    private void l() {
        if (c() == true) goto L5;
        return;
    L5:
        if (this.f817J == false) goto L30;
        ImageView r0 = this.j;
        if (r0 != null) goto L10;
        return;
    L10:
        if (this.P != 0) goto L13;
        a(false, false, r0);
        return;
    L13:
        nh r1 = this.H;
        if (r1 != null) goto L17;
        a(true, false, r0);
        this.j.setImageDrawable(this.v);
        this.j.setContentDescription(this.y);
        return;
    L17:
        a(true, true, r0);
        int r2 = r1.m();
        if (r2 == 0) goto L25;
        if (r2 != 1) goto L21;
        this.j.setImageDrawable(this.w);
        ImageView r3 = this.j;
        String r4 = this.z;
    L26:
        r3.setContentDescription(r4);
    L27:
        this.j.setVisibility(0);
        return;
    L21:
        if (r2 != 2) goto L27;
        this.j.setImageDrawable(this.x);
        r3 = this.j;
        r4 = this.A;
        goto L26
    L25:
        this.j.setImageDrawable(this.v);
        r3 = this.j;
        r4 = this.y;
        goto L26
    }

    static /* synthetic */ int m(d r0) {
        return r0.P;
    }

    private void m() {
        if (c() == true) goto L5;
        return;
    L5:
        if (this.f817J == false) goto L25;
        ImageView r0 = this.k;
        if (r0 == null) goto L28;
        nh r1 = this.H;
        if (this.U == true) goto L13;
        a(false, false, r0);
        return;
    L13:
        if (r1 != null) goto L17;
        a(true, false, r0);
        this.k.setImageDrawable(this.C);
        ImageView r2 = this.k;
    L15:
        String r3 = this.G;
    L16:
        r2.setContentDescription(r3);
        return;
    L17:
        a(true, true, r0);
        ImageView r4 = this.k;
        if (r1.r() == false) goto L20;
        Drawable r5 = this.B;
    L21:
        r4.setImageDrawable(r5);
        r2 = this.k;
        if (r1.r() == false) goto L15;
        r3 = this.F;
        goto L16
    L20:
        r5 = this.C;
        goto L21
    L28:
        return;
    }

    static /* synthetic */ ImageView n(d r0) {
        return r0.k;
    }

    private void n() {
        nh r1 = this.H;
        if (r1 != null) goto L5;
        return;
    L5:
        boolean r4 = true;
        if (this.K == true) goto L8;
    L10:
        boolean r2 = false;
    L11:
        this.L = r2;
        long r5 = 0;
        this.d0 = 0;
        go r3 = r1.n();
        if (r3.c() == true) goto L52;
        int r6 = r1.t();
        boolean r7 = this.L;
        if (r7 == false) goto L16;
        int r8 = 0;
    L17:
        if (r7 == false) goto L19;
        int r9 = r3.b() - 1;
    L20:
        long r10 = 0;
        int r11 = 0;
    L21:
        if (r8 > r9) goto L51;
        if (r8 != r6) goto L24;
        this.d0 = r2.b(r10);
    L24:
        r3.a(r8, this.s);
        go.d r12 = this.s;
        if (r12.o == (-9223372036854775807L)) goto L26;
        int r13 = r12.p;
    L28:
        go.d r14 = this.s;
        if (r13 > r14.q) goto L50;
        r3.a(r13, this.r);
        int r15 = this.r.f();
        int r16 = this.r.a();
    L31:
        if (r15 >= r16) goto L49;
        long r18 = this.r.b(r15);
        if (r18 != Long.MIN_VALUE) goto L38;
        long r17 = this.r.d;
        if (r17 == (-9223372036854775807L)) goto L48;
        r18 = r17;
    L48:
        r15 = r15 + 1;
    L38:
        long r19 = r18 + this.r.e();
        if (r19 < 0) goto L48;
        long[] r20 = this.W;
        if (r11 == r20.length) goto L43;
    L47:
        this.W[r11] = r2.b(r10 + r19);
        this.a0[r11] = this.r.e(r15);
        r11 = r11 + 1;
        goto L48
    L43:
        if (r20.length != 0) goto L45;
        int r21 = 1;
    L46:
        this.W = Arrays.copyOf(r20, r21);
        this.a0 = Arrays.copyOf(this.a0, r21);
        goto L47
    L45:
        r21 = r20.length * 2;
        goto L46
    L49:
        r13 = r13 + 1;
        goto L28
    L50:
        r10 = r10 + r14.o;
        r8 = r8 + 1;
        r4 = true;
        goto L21
    L26:
        a1.b(this.L ^ r4);
    L51:
        r5 = r10;
    L53:
        long r22 = r2.b(r5);
        TextView r23 = this.m;
        if (r23 == null) goto L56;
        r23.setText(yp.a(this.p, this.q, r22));
    L56:
        i r24 = this.o;
        if (r24 == null) goto L62;
        r24.setDuration(r22);
        int r25 = this.b0.length;
        int r26 = r11 + r25;
        long[] r27 = this.W;
        if (r26 <= r27.length) goto L61;
        this.W = Arrays.copyOf(r27, r26);
        this.a0 = Arrays.copyOf(this.a0, r26);
    L61:
        System.arraycopy(this.b0, 0, this.W, r11, r25);
        System.arraycopy(this.c0, 0, this.a0, r11, r25);
        this.o.a(this.W, this.a0, r26);
    L62:
        k();
        return;
    L19:
        r9 = r6;
        goto L20
    L16:
        r8 = r6;
        goto L17
    L52:
        r11 = 0;
        goto L53
    L8:
        if (a(r1.n(), this.s) == false) goto L10;
        r2 = true;
        goto L11
    }

    static /* synthetic */ void o(d r0) {
        r0.l();
    }

    static /* synthetic */ void p(d r0) {
        r0.m();
    }

    static /* synthetic */ void q(d r0) {
        r0.i();
    }

    static /* synthetic */ void r(d r0) {
        r0.n();
    }

    static /* synthetic */ TextView s(d r0) {
        return r0.n;
    }

    static /* synthetic */ StringBuilder t(d r0) {
        return r0.p;
    }

    public static /* synthetic */ void u(d r0) {
        r0.k();
    }

    public void a() {
        if (c() == false) goto L11;
        setVisibility(8);
        Iterator r0 = this.b.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        ((e) r0.next()).d(getVisibility());
        goto L6
    L8:
        removeCallbacks(this.t);
        removeCallbacks(this.u);
        this.V = -9223372036854775807L;
        return;
    }

    public void a(e r2) {
        a1.a(r2);
        this.b.add(r2);
    }

    public boolean a(KeyEvent r4) {
        int r0 = r4.getKeyCode();
        nh r1 = this.H;
        if (r1 != null) goto L5;
        return false;
    L5:
        if (a(r0) == true) goto L8;
        return false;
    L8:
        if (r4.getAction() == 0) goto L10;
        return true;
    L10:
        if (r0 != 90) goto L15;
        if (r1.o() == 4) goto L42;
        this.I.d(r1);
        return true;
    L42:
        return true;
    L15:
        if (r0 != 89) goto L18;
        this.I.c(r1);
        return true;
    L18:
        if (r4.getRepeatCount() == 0) goto L20;
        return true;
    L20:
        if (r0 != 79) goto L22;
    L36:
        c(r1);
        return true;
    L22:
        if (r0 == 85) goto L36;
        if (r0 != 87) goto L26;
        this.I.a(r1);
        return true;
    L26:
        if (r0 != 88) goto L28;
        this.I.e(r1);
        return true;
    L28:
        if (r0 != 126) goto L30;
        b(r1);
        return true;
    L30:
        if (r0 != 127) goto L50;
        a(r1);
        return true;
    L50:
        return true;
    }

    public void b(e r2) {
        this.b.remove(r2);
    }

    public boolean c() {
        if (getVisibility() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r2) {
        if (a(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (super.dispatchKeyEvent(r2) == true) goto L8;
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent r3) {
        if (r3.getAction() != 0) goto L6;
        removeCallbacks(this.u);
    L9:
        return super.dispatchTouchEvent(r3);
    L6:
        if (r3.getAction() != 1) goto L9;
        b();
        goto L9
    }

    public void g() {
        if (c() == true) goto L9;
        setVisibility(0);
        Iterator r0 = this.b.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        ((e) r0.next()).d(getVisibility());
        goto L6
    L8:
        h();
        e();
        d();
    L9:
        b();
    }

    @Nullable
    public nh getPlayer() {
        return this.H;
    }

    public int getRepeatToggleModes() {
        return this.P;
    }

    public boolean getShowShuffleButton() {
        return this.U;
    }

    public int getShowTimeoutMs() {
        return this.N;
    }

    public boolean getShowVrButton() {
        View r0 = this.l;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f817J = true;
        long r0 = this.V;
        if (r0 == (-9223372036854775807L)) goto L9;
        long r1 = r0 - SystemClock.uptimeMillis();
        if (r1 > 0) goto L7;
        a();
    L11:
        h();
        return;
    L7:
        postDelayed(this.u, r1);
        goto L11
    L9:
        if (c() == false) goto L11;
        b();
        goto L11
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f817J = false;
        removeCallbacks(this.t);
        removeCallbacks(this.u);
    }

    @Deprecated
    public void setControlDispatcher(r4 r2) {
        if (this.I == r2) goto L6;
        this.I = r2;
        i();
        return;
    }

    public void setPlayer(@Nullable nh r5) {
        boolean r2 = true;
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        if (r5 != null) goto L9;
    L12:
        a1.a(r2);
        nh r1 = this.H;
        if (r1 != r5) goto L15;
        return;
    L15:
        if (r1 == null) goto L17;
        r1.a(this.a);
    L17:
        this.H = r5;
        if (r5 == null) goto L20;
        r5.b(this.a);
    L20:
        h();
        return;
    L9:
        if (r5.p() == Looper.getMainLooper()) goto L12;
        r2 = false;
        goto L12
    L5:
        r0 = false;
        goto L6
    }

    public void setProgressUpdateListener(@Nullable InterfaceC0114d r1) {
    }

    public void setRepeatToggleModes(int r4) {
        this.P = r4;
        nh r0 = this.H;
        if (r0 == null) goto L16;
        int r1 = r0.m();
        if (r4 != 0) goto L9;
        if (r1 == 0) goto L9;
        r4 r5 = this.I;
        nh r2 = this.H;
        int r3 = 0;
    L8:
        r5.a(r2, r3);
    L9:
        r3 = 2;
        if (r4 != 1) goto L13;
        if (r1 != 2) goto L13;
        this.I.a(this.H, 1);
    L13:
        if (r4 != 2) goto L16;
        if (r1 != 1) goto L16;
        r5 = this.I;
        r2 = this.H;
    L16:
        l();
    }

    public void setShowFastForwardButton(boolean r1) {
        this.R = r1;
        i();
    }

    public void setShowMultiWindowTimeBar(boolean r1) {
        this.K = r1;
        n();
    }

    public void setShowNextButton(boolean r1) {
        this.T = r1;
        i();
    }

    public void setShowPreviousButton(boolean r1) {
        this.S = r1;
        i();
    }

    public void setShowRewindButton(boolean r1) {
        this.Q = r1;
        i();
    }

    public void setShowShuffleButton(boolean r1) {
        this.U = r1;
        m();
    }

    public void setShowTimeoutMs(int r1) {
        this.N = r1;
        if (c() == false) goto L6;
        b();
        return;
    }

    public void setShowVrButton(boolean r2) {
        View r0 = this.l;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }

    public void setTimeBarMinUpdateInterval(int r3) {
        this.O = yp.a(r3, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener r3) {
        View r0 = this.l;
        if (r0 == null) goto L10;
        r0.setOnClickListener(r3);
        boolean r1 = getShowVrButton();
        if (r3 == null) goto L7;
        boolean r4 = true;
    L8:
        a(r1, r4, this.l);
        return;
    L7:
        r4 = false;
        goto L8
    }
}
