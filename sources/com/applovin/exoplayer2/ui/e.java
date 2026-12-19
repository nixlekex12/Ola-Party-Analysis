package com.applovin.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.applovin.impl.a1;
import com.applovin.impl.ab;
import com.applovin.impl.df;
import com.applovin.impl.go;
import com.applovin.impl.kh;
import com.applovin.impl.mh;
import com.applovin.impl.nh;
import com.applovin.impl.od;
import com.applovin.impl.p6;
import com.applovin.impl.qd;
import com.applovin.impl.qo;
import com.applovin.impl.r4;
import com.applovin.impl.r7;
import com.applovin.impl.t;
import com.applovin.impl.t00;
import com.applovin.impl.to;
import com.applovin.impl.u00;
import com.applovin.impl.uo;
import com.applovin.impl.we;
import com.applovin.impl.yp;
import com.applovin.impl.yq;
import com.inmobi.commons.core.configs.AdConfig;
import com.live.party.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e extends FrameLayout {
    private boolean A;
    private final a a;
    private final AspectRatioFrameLayout b;
    private final View c;
    private final View d;
    private final boolean f;
    private final ImageView g;
    private final SubtitleView h;
    private final View i;
    private final TextView j;
    private final d k;
    private final FrameLayout l;
    private final FrameLayout m;
    private nh n;
    private boolean o;
    private d.e p;
    private boolean q;
    private Drawable r;
    private int s;
    private boolean t;
    private CharSequence u;
    private int v;
    private boolean w;
    private boolean x;
    private boolean y;
    private int z;

    private final class a implements nh.e, View.OnLayoutChangeListener, View.OnClickListener, d.e {
        private final go.b a;
        private Object b;
        final /* synthetic */ e c;

        public a(e r1) {
            this.c = r1;
            this.a = new go.b();
        }

        @Override // com.applovin.impl.nh.e
        public void a() {
            if (e.f(this.c) == null) goto L6;
            e.f(this.c).setVisibility(4);
            return;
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
        public void a(nh.f r1, nh.f r2, int r3) {
            if (e.k(this.c) == true) goto L5;
            return;
        L5:
            if (e.l(this.c) == false) goto L9;
            this.c.c();
            return;
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public /* synthetic */ void a(nh r1, nh.d r2) {
            u00.j(this, r1, r2);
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
        public void a(qo r4, uo r5) {
            nh r6 = (nh) a1.a(e.g(this.c));
            go r7 = r6.n();
            if (r7.c() == false) goto L6;
        L4:
            this.b = null;
        L15:
            e.a(this.c, false);
            return;
        L6:
            if (r6.k().a() == true) goto L8;
            this.b = r7.a(r6.v(), this.a, true).b;
            goto L15
        L8:
            Object r0 = this.b;
            if (r0 == null) goto L15;
            int r1 = r7.a(r0);
            if (r1 == (-1)) goto L4;
            int r8 = r7.a(r1, this.a).c;
            if (r6.t() != r8) goto L4;
        }

        @Override // com.applovin.impl.nh.e
        public /* synthetic */ void a(we r1) {
            u00.o(this, r1);
        }

        @Override // com.applovin.impl.nh.e
        public void a(yq r1) {
            e.b(this.c);
        }

        @Override // com.applovin.impl.nh.e
        public void a(List r2) {
            if (e.a(this.c) == null) goto L6;
            e.a(this.c).setCues(r2);
            return;
        }

        @Override // com.applovin.impl.nh.e
        public /* synthetic */ void a(boolean r1) {
            u00.r(this, r1);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public void a(boolean r1, int r2) {
            e.h(this.c);
            e.j(this.c);
        }

        @Override // com.applovin.impl.nh.c
        public /* synthetic */ void b() {
            t00.l(this);
        }

        @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
        public void b(int r1) {
            e.h(this.c);
            e.i(this.c);
            e.j(this.c);
        }

        @Override // com.applovin.impl.nh.e
        public /* synthetic */ void b(int r1, boolean r2) {
            u00.u(this, r1, r2);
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

        @Override // com.applovin.exoplayer2.ui.d.e
        public void d(int r1) {
            e.e(this.c);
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
        public void onClick(View r1) {
            e.d(this.c);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            e.a((TextureView) r1, e.c(this.c));
        }
    }

    public e(Context r2) {
        this(r2, null);
    }

    public e(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public e(Context r20, AttributeSet r21, int r22) {
        super(r20, r21, r22);
        a r3 = new a(this);
        this.a = r3;
        if (isInEditMode() == false) goto L10;
        this.b = null;
        this.c = null;
        this.d = null;
        this.f = false;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
        ImageView r2 = new ImageView(r20);
        if (yp.a < 23) goto L7;
        b(getResources(), r2);
    L8:
        addView(r2);
        return;
    L7:
        a(getResources(), r2);
        goto L8
    L10:
        int r4 = R.layout.applovin_exo_player_view;
        if (r21 == null) goto L18;
        TypedArray r12 = r20.getTheme().obtainStyledAttributes(r21, new int[]{R.attr.al_ad_marker_color, R.attr.al_ad_marker_width, R.attr.al_auto_show, R.attr.al_bar_height, R.attr.al_buffered_color, R.attr.al_controller_layout_id, R.attr.al_default_artwork, R.attr.al_hide_during_ads, R.attr.al_hide_on_touch, R.attr.al_keep_content_on_player_reset, R.attr.al_played_ad_marker_color, R.attr.al_played_color, R.attr.al_player_layout_id, R.attr.al_repeat_toggle_modes, R.attr.al_resize_mode, R.attr.al_scrubber_color, R.attr.al_scrubber_disabled_size, R.attr.al_scrubber_dragged_size, R.attr.al_scrubber_drawable, R.attr.al_scrubber_enabled_size, R.attr.al_show_buffering, R.attr.al_show_shuffle_button, R.attr.al_show_timeout, R.attr.al_shutter_background_color, R.attr.al_surface_type, R.attr.al_time_bar_min_update_interval, R.attr.al_touch_target_height, R.attr.al_unplayed_color, R.attr.al_use_artwork, R.attr.al_use_controller}, r22, 0);
        boolean r13 = r12.hasValue(23);     // Catch: Throwable -> L15
        int r5 = r12.getColor(23, 0);     // Catch: Throwable -> L15
        int r6 = r12.getResourceId(12, R.layout.applovin_exo_player_view);     // Catch: Throwable -> L15
        boolean r14 = r12.getBoolean(28, true);     // Catch: Throwable -> L15
        int r15 = r12.getResourceId(6, 0);     // Catch: Throwable -> L15
        boolean r7 = r12.getBoolean(29, true);     // Catch: Throwable -> L15
        int r9 = r12.getInt(24, 1);     // Catch: Throwable -> L15
        int r10 = r12.getInt(14, 0);     // Catch: Throwable -> L15
        int r8 = r12.getInt(22, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: Throwable -> L15
        boolean r17 = r12.getBoolean(8, true);     // Catch: Throwable -> L15
        boolean r18 = r12.getBoolean(2, true);     // Catch: Throwable -> L15
        int r11 = r12.getInteger(20, 0);     // Catch: Throwable -> L15
        this.t = r12.getBoolean(9, this.t);     // Catch: Throwable -> L15
        boolean r16 = r12.getBoolean(7, true);     // Catch: Throwable -> L15
        r12.recycle();
        int r19 = r11;
        boolean r110 = r17;
        boolean r23 = r16;
        boolean r111 = r7;
        r4 = r6;
        int r24 = r8;
        boolean r25 = r18;
    L19:
        LayoutInflater.from(r20).inflate(r4, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout r26 = (AspectRatioFrameLayout) findViewById(R.id.al_exo_content_frame);
        this.b = r26;
        if (r26 == null) goto L22;
        a(r26, r10);
    L22:
        View r27 = findViewById(R.id.al_exo_shutter);
        this.c = r27;
        if (r27 == null) goto L26;
        if (r13 == false) goto L26;
        r27.setBackgroundColor(r5);
    L26:
        if (r26 == null) goto L49;
        if (r9 == 0) goto L49;
        ViewGroup.LayoutParams r28 = new ViewGroup.LayoutParams(-1, -1);
        if (r9 != 2) goto L31;
        this.d = new TextureView(r20);
    L47:
        boolean r29 = false;
    L48:
        this.d.setLayoutParams(r28);
        this.d.setOnClickListener(r3);
        this.d.setClickable(false);
        r26.addView(this.d, 0);
    L50:
        this.f = r29;
        this.l = (FrameLayout) findViewById(R.id.al_exo_ad_overlay);
        this.m = (FrameLayout) findViewById(R.id.al_exo_overlay);
        ImageView r30 = (ImageView) findViewById(R.id.al_exo_artwork);
        this.g = r30;
        if (r14 == false) goto L54;
        if (r30 == null) goto L54;
        boolean r31 = true;
    L55:
        this.q = r31;
        if (r15 == 0) goto L58;
        this.r = ContextCompat.getDrawable(getContext(), r15);
    L58:
        SubtitleView r32 = (SubtitleView) findViewById(R.id.al_exo_subtitles);
        this.h = r32;
        if (r32 == null) goto L61;
        r32.c();
        r32.d();
    L61:
        View r33 = findViewById(R.id.al_exo_buffering);
        this.i = r33;
        if (r33 == null) goto L64;
        r33.setVisibility(8);
    L64:
        this.s = r19;
        TextView r34 = (TextView) findViewById(R.id.al_exo_error_message);
        this.j = r34;
        if (r34 == null) goto L67;
        r34.setVisibility(8);
    L67:
        d r35 = (d) findViewById(R.id.al_exo_controller);
        View r36 = findViewById(R.id.al_exo_controller_placeholder);
        if (r35 == null) goto L70;
        this.k = r35;
    L73:
        d r0 = this.k;
        if (r0 == null) goto L76;
        int r37 = r24;
    L77:
        this.v = r37;
        this.y = r110;
        this.w = r25;
        this.x = r23;
        if (r111 == false) goto L81;
        if (r0 == null) goto L81;
        boolean r38 = true;
    L82:
        this.o = r38;
        c();
        j();
        d r1 = this.k;
        if (r1 == null) goto L92;
        r1.a(r3);
        return;
    L92:
        return;
    L81:
        r38 = false;
        goto L82
    L76:
        r37 = 0;
        goto L77
    L70:
        if (r36 == null) goto L72;
        d r39 = new d(r20, null, 0, r21);
        this.k = r39;
        r39.setId(R.id.al_exo_controller);
        r39.setLayoutParams(r36.getLayoutParams());
        ViewGroup r40 = (ViewGroup) r36.getParent();
        int r41 = r40.indexOfChild(r36);
        r40.removeView(r36);
        r40.addView(r39, r41);
        goto L73
    L72:
        this.k = null;
    L54:
        r31 = false;
        goto L55
    L31:
        if (r9 != 3) goto L33;
        this.d = (View) Class.forName("com.applovin.impl.ok").getConstructor(new Class[]{Context.class}).newInstance(new Object[]{r20});     // Catch: Exception -> L43
        r29 = true;
    L43:
        e = move-exception;
        throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e);
    L33:
        if (r9 == 4) goto L90;
        this.d = new SurfaceView(r20);
        goto L47
    L90:
        this.d = (View) Class.forName("com.applovin.impl.sq").getConstructor(new Class[]{Context.class}).newInstance(new Object[]{r20});     // Catch: Exception -> L38
    L38:
        e = move-exception;
        throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e);
    L49:
        this.d = null;
        r29 = false;
    L15:
        th = move-exception;
        r12.recycle();
        throw th;
    L18:
        r24 = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        r5 = 0;
        r23 = true;
        r25 = true;
        r9 = 1;
        r10 = 0;
        r19 = 0;
        r110 = true;
        r13 = false;
        r14 = true;
        r15 = 0;
        r111 = true;
        goto L19
    }

    static /* synthetic */ SubtitleView a(e r0) {
        return r0.h;
    }

    private void a() {
        View r0 = this.c;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
        return;
    }

    private static void a(Resources r1, ImageView r2) {
        r2.setImageDrawable(r1.getDrawable(R.drawable.applovin_exo_edit_mode_logo));
        r2.setBackgroundColor(r1.getColor(R.color.al_exo_edit_mode_background_color));
    }

    static /* synthetic */ void a(TextureView r0, int r1) {
        b(r0, r1);
    }

    private static void a(AspectRatioFrameLayout r0, int r1) {
        r0.setResizeMode(r1);
    }

    static /* synthetic */ void a(e r0, boolean r1) {
        r0.c(r1);
    }

    private void a(boolean r3) {
        if (d() == false) goto L8;
        if (this.x == false) goto L8;
        return;
    L8:
        if (n() == true) goto L10;
        return;
    L10:
        if (this.k.c() == true) goto L12;
    L14:
        boolean r0 = false;
    L15:
        boolean r1 = e();
        if (r3 == true) goto L19;
        if (r0 == true) goto L19;
        if (r1 == true) goto L19;
        return;
    L19:
        b(r1);
        return;
    L12:
        if (this.k.getShowTimeoutMs() > 0) goto L14;
        r0 = true;
        goto L15
    }

    private boolean a(int r2) {
        if (r2 != 19) goto L5;
    L22:
        return true;
    L5:
        if (r2 == 270) goto L22;
        if (r2 == 22) goto L22;
        if (r2 == 271) goto L22;
        if (r2 == 20) goto L22;
        if (r2 == 269) goto L22;
        if (r2 == 21) goto L22;
        if (r2 == 268) goto L22;
        if (r2 == 23) goto L22;
        return false;
    }

    private boolean a(Drawable r4) {
        if (r4 == null) goto L9;
        int r1 = r4.getIntrinsicWidth();
        int r2 = r4.getIntrinsicHeight();
        if (r1 <= 0) goto L9;
        if (r2 <= 0) goto L9;
        a(this.b, r1 / r2);
        this.g.setImageDrawable(r4);
        this.g.setVisibility(0);
        return true;
    L9:
        return false;
    }

    private boolean a(qd r3) {
        byte[] r4 = r3.l;
        if (r4 != null) goto L5;
        return false;
    L5:
        Bitmap r5 = BitmapFactory.decodeByteArray(r4, 0, r4.length);
        return a(new BitmapDrawable(getResources(), r5));
    }

    private void b() {
        ImageView r0 = this.g;
        if (r0 == null) goto L6;
        r0.setImageResource(android.R.color.transparent);
        this.g.setVisibility(4);
        return;
    }

    private static void b(Resources r2, ImageView r3) {
        r3.setImageDrawable(r2.getDrawable(R.drawable.applovin_exo_edit_mode_logo, null));
        r3.setBackgroundColor(androidx.core.content.res.h.a(r2, R.color.al_exo_edit_mode_background_color, null));
    }

    private static void b(TextureView r6, int r7) {
        Matrix r0 = new Matrix();
        float r1 = r6.getWidth();
        float r2 = r6.getHeight();
        if (r1 != 0.0f) goto L5;
    L8:
        r6.setTransform(r0);
        return;
    L5:
        if (r2 == 0.0f) goto L8;
        if (r7 == 0) goto L8;
        float r5 = r1 / 2.0f;
        float r4 = r2 / 2.0f;
        r0.postRotate(r7, r5, r4);
        RectF r8 = new RectF(0.0f, 0.0f, r1, r2);
        RectF r3 = new RectF();
        r0.mapRect(r3, r8);
        r0.postScale(r1 / r3.width(), r2 / r3.height(), r5, r4);
        goto L8
    }

    static /* synthetic */ void b(e r0) {
        r0.h();
    }

    private void b(boolean r2) {
        if (n() == true) goto L5;
        return;
    L5:
        d r0 = this.k;
        if (r2 == false) goto L8;
        int r3 = 0;
    L9:
        r0.setShowTimeoutMs(r3);
        this.k.g();
        return;
    L8:
        r3 = this.v;
        goto L9
    }

    static /* synthetic */ int c(e r0) {
        return r0.z;
    }

    private void c(boolean r8) {
        nh r0 = this.n;
        if (r0 == null) goto L36;
        if (r0.k().a() == true) goto L36;
        if (r8 == true) goto L9;
    L11:
        uo r9 = r0.A();
        int r2 = 0;
    L13:
        if (r2 >= r9.a) goto L25;
        to r3 = r9.a(r2);
        if (r3 == null) goto L24;
        int r4 = 0;
    L18:
        if (r4 >= r3.b()) goto L24;
        if (df.e(r3.a(r4).m) == 2) goto L21;
        r4 = r4 + 1;
        goto L18
    L21:
        b();
        return;
    L24:
        r2 = r2 + 1;
        goto L13
    L25:
        a();
        if (m() == true) goto L28;
    L33:
        b();
        return;
    L28:
        if (a(r0.C()) == false) goto L31;
        return;
    L31:
        if (a(this.r) == false) goto L33;
        return;
    L9:
        if (this.t == true) goto L11;
        a();
    L36:
        if (this.t == true) goto L43;
        b();
        a();
        return;
    }

    private boolean d() {
        nh r0 = this.n;
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (r0.d() == false) goto L9;
        if (this.n.l() == false) goto L9;
        return true;
    }

    static /* synthetic */ boolean d(e r0) {
        return r0.g();
    }

    static /* synthetic */ void e(e r0) {
        r0.j();
    }

    private boolean e() {
        nh r0 = this.n;
        if (r0 != null) goto L5;
        return true;
    L5:
        int r1 = r0.o();
        if (this.w == false) goto L13;
        if (r1 != 1) goto L9;
        return true;
    L9:
        if (r1 != 4) goto L11;
        return true;
    L11:
        if (this.n.l() == true) goto L13;
        return true;
    L13:
        return false;
    }

    static /* synthetic */ View f(e r0) {
        return r0.c;
    }

    static /* synthetic */ nh g(e r0) {
        return r0.n;
    }

    private boolean g() {
        if (n() == true) goto L5;
        return false;
    L5:
        if (this.n != null) goto L8;
        return false;
    L8:
        if (this.k.c() == true) goto L11;
        a(true);
    L13:
        return true;
    L11:
        if (this.y == false) goto L13;
        this.k.a();
        goto L13
    }

    private void h() {
        nh r0 = this.n;
        if (r0 == null) goto L5;
        yq r1 = r0.z();
    L6:
        int r2 = r1.a;
        int r3 = r1.b;
        int r4 = r1.c;
        float r5 = 0.0f;
        if (r3 == 0) goto L11;
        if (r2 == 0) goto L11;
        float r6 = (r2 * r1.d) / r3;
    L12:
        View r7 = this.d;
        if ((r7 instanceof TextureView) == true) goto L15;
    L28:
        AspectRatioFrameLayout r8 = this.b;
        if (this.f == true) goto L32;
        r5 = r6;
    L32:
        a(r8, r5);
        return;
    L15:
        if (r6 <= 0.0f) goto L22;
        if (r4 != 90) goto L19;
    L20:
        r6 = 1.0f / r6;
        goto L22
    L19:
        if (r4 == 270) goto L20;
    L22:
        if (this.z == 0) goto L24;
        r7.removeOnLayoutChangeListener(this.a);
    L24:
        this.z = r4;
        if (r4 == 0) goto L27;
        this.d.addOnLayoutChangeListener(this.a);
    L27:
        b((TextureView) this.d, this.z);
    L11:
        r6 = 0.0f;
        goto L12
    L5:
        r1 = yq.f;
        goto L6
    }

    static /* synthetic */ void h(e r0) {
        r0.i();
    }

    private void i() {
        if (this.i == null) goto L21;
        nh r0 = this.n;
        boolean r1 = true;
        int r2 = 0;
        if (r0 != null) goto L7;
    L14:
        r1 = false;
    L15:
        View r3 = this.i;
        if (r1 == true) goto L19;
        r2 = 8;
    L19:
        r3.setVisibility(r2);
        return;
    L7:
        if (r0.o() != 2) goto L14;
        int r4 = this.s;
        if (r4 == 2) goto L15;
        if (r4 != 1) goto L14;
        if (this.n.l() == false) goto L14;
    }

    static /* synthetic */ void i(e r0) {
        r0.l();
    }

    private void j() {
        d r0 = this.k;
        String r1 = null;
        if (r0 != null) goto L5;
    L13:
        setContentDescription(r1);
        return;
    L5:
        if (this.o == false) goto L13;
        if (r0.getVisibility() == 0) goto L10;
        setContentDescription(getResources().getString(R.string.al_exo_controls_show));
        return;
    L10:
        if (this.y == false) goto L13;
        r1 = getResources().getString(R.string.al_exo_controls_hide);
        goto L13
    }

    static /* synthetic */ void j(e r0) {
        r0.k();
    }

    private void k() {
        if (d() == true) goto L5;
    L7:
        a(false);
        return;
    L5:
        if (this.x == false) goto L7;
        c();
    }

    static /* synthetic */ boolean k(e r0) {
        return r0.d();
    }

    private void l() {
        TextView r0 = this.j;
        if (r0 == null) goto L13;
        CharSequence r1 = this.u;
        if (r1 == null) goto L8;
        r0.setText(r1);
        this.j.setVisibility(0);
        return;
    L8:
        nh r2 = this.n;
        if (r2 == null) goto L11;
        r2.c();
    L11:
        this.j.setVisibility(8);
        return;
    }

    static /* synthetic */ boolean l(e r0) {
        return r0.x;
    }

    private boolean m() {
        if (this.q == false) goto L6;
        a1.b(this.g);
        return true;
    L6:
        return false;
    }

    private boolean n() {
        if (this.o == false) goto L6;
        a1.b(this.k);
        return true;
    L6:
        return false;
    }

    protected void a(AspectRatioFrameLayout r1, float r2) {
        if (r1 == null) goto L5;
        r1.setAspectRatio(r2);
        return;
    }

    public boolean a(KeyEvent r2) {
        if (n() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.k.a(r2) == false) goto L7;
        return true;
    }

    public void c() {
        d r0 = this.k;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r5) {
        nh r0 = this.n;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = a(r5.getKeyCode());
        if (r1 == false) goto L16;
        if (n() == false) goto L16;
        if (this.k.c() == true) goto L16;
    L24:
        a(true);
        return true;
    L16:
        if (a(r5) == true) goto L24;
        if (super.dispatchKeyEvent(r5) == true) goto L24;
        if (r1 == true) goto L22;
        return false;
    L22:
        if (n() == false) goto L27;
        a(true);
        return false;
    L27:
        return false;
    L5:
        if (r0.d() == false) goto L8;
        return super.dispatchKeyEvent(r5);
    }

    public void f() {
        b(e());
    }

    public List<t> getAdOverlayInfos() {
        ArrayList r0 = new ArrayList();
        FrameLayout r1 = this.m;
        if (r1 == null) goto L5;
        r0.add(new t(r1, 3, "Transparent overlay does not impact viewability"));
    L5:
        d r2 = this.k;
        if (r2 == null) goto L9;
        r0.add(new t(r2, 0));
    L9:
        return ab.a(r0);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) a1.a(this.l, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.w;
    }

    public boolean getControllerHideOnTouch() {
        return this.y;
    }

    public int getControllerShowTimeoutMs() {
        return this.v;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.r;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.m;
    }

    @Nullable
    public nh getPlayer() {
        return this.n;
    }

    public int getResizeMode() {
        a1.b(this.b);
        return this.b.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.h;
    }

    public boolean getUseArtwork() {
        return this.q;
    }

    public boolean getUseController() {
        return this.o;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        if (n() == true) goto L5;
    L18:
        return false;
    L5:
        if (this.n == null) goto L18;
        int r4 = r3.getAction();
        if (r4 == 0) goto L16;
        if (r4 == 1) goto L12;
        return false;
    L12:
        if (this.A == false) goto L15;
        this.A = false;
        performClick();
        return true;
    L15:
        return false;
    L16:
        this.A = true;
        return true;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent r1) {
        if (n() == true) goto L5;
        return false;
    L5:
        if (this.n == null) goto L11;
        a(true);
        return true;
    L11:
        return false;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return g();
    }

    public void setAspectRatioListener(@Nullable AspectRatioFrameLayout.b r2) {
        a1.b(this.b);
        this.b.setAspectRatioListener(r2);
    }

    @Deprecated
    public void setControlDispatcher(r4 r2) {
        a1.b(this.k);
        this.k.setControlDispatcher(r2);
    }

    public void setControllerAutoShow(boolean r1) {
        this.w = r1;
    }

    public void setControllerHideDuringAds(boolean r1) {
        this.x = r1;
    }

    public void setControllerHideOnTouch(boolean r2) {
        a1.b(this.k);
        this.y = r2;
        j();
    }

    public void setControllerShowTimeoutMs(int r2) {
        a1.b(this.k);
        this.v = r2;
        if (this.k.c() == false) goto L6;
        f();
        return;
    }

    public void setControllerVisibilityListener(@Nullable d.e r3) {
        a1.b(this.k);
        d.e r0 = this.p;
        if (r0 != r3) goto L5;
        return;
    L5:
        if (r0 == null) goto L7;
        this.k.b(r0);
    L7:
        this.p = r3;
        if (r3 == null) goto L11;
        this.k.a(r3);
        return;
    }

    public void setCustomErrorMessage(@Nullable CharSequence r2) {
        if (this.j == null) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        this.u = r2;
        l();
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void setDefaultArtwork(@Nullable Drawable r2) {
        if (this.r == r2) goto L6;
        this.r = r2;
        c(false);
        return;
    }

    public void setErrorMessageProvider(@Nullable r7 r1) {
        if (r1 == null) goto L5;
        l();
        return;
    }

    public void setKeepContentOnPlayerReset(boolean r2) {
        if (this.t == r2) goto L6;
        this.t = r2;
        c(false);
        return;
    }

    public void setPlayer(@Nullable nh r7) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        if (r7 != null) goto L9;
    L12:
        boolean r1 = true;
    L13:
        a1.a(r1);
        nh r2 = this.n;
        if (r2 != r7) goto L17;
        return;
    L17:
        if (r2 == null) goto L26;
        r2.a(this.a);
        if (r2.b(26) == false) goto L26;
        View r4 = this.d;
        if ((r4 instanceof TextureView) == false) goto L24;
        r2.b((TextureView) r4);
        goto L26
    L24:
        if ((r4 instanceof SurfaceView) == false) goto L26;
        r2.b((SurfaceView) r4);
    L26:
        SubtitleView r3 = this.h;
        if (r3 == null) goto L29;
        r3.setCues(null);
    L29:
        this.n = r7;
        if (n() == false) goto L32;
        this.k.setPlayer(r7);
    L32:
        i();
        l();
        c(true);
        if (r7 != null) goto L35;
        c();
        return;
    L35:
        if (r7.b(26) == false) goto L44;
        View r5 = this.d;
        if ((r5 instanceof TextureView) == false) goto L40;
        r7.a((TextureView) r5);
    L42:
        h();
        goto L44
    L40:
        if ((r5 instanceof SurfaceView) == false) goto L42;
        r7.a((SurfaceView) r5);
    L44:
        if (this.h != null) goto L46;
    L48:
        r7.b(this.a);
        a(false);
        return;
    L46:
        if (r7.b(27) == false) goto L48;
        this.h.setCues(r7.x());
        goto L48
    L9:
        if (r7.p() == Looper.getMainLooper()) goto L12;
        r1 = false;
        goto L13
    L5:
        r0 = false;
        goto L6
    }

    public void setRepeatToggleModes(int r2) {
        a1.b(this.k);
        this.k.setRepeatToggleModes(r2);
    }

    public void setResizeMode(int r2) {
        a1.b(this.b);
        this.b.setResizeMode(r2);
    }

    public void setShowBuffering(int r2) {
        if (this.s == r2) goto L6;
        this.s = r2;
        i();
        return;
    }

    public void setShowFastForwardButton(boolean r2) {
        a1.b(this.k);
        this.k.setShowFastForwardButton(r2);
    }

    public void setShowMultiWindowTimeBar(boolean r2) {
        a1.b(this.k);
        this.k.setShowMultiWindowTimeBar(r2);
    }

    public void setShowNextButton(boolean r2) {
        a1.b(this.k);
        this.k.setShowNextButton(r2);
    }

    public void setShowPreviousButton(boolean r2) {
        a1.b(this.k);
        this.k.setShowPreviousButton(r2);
    }

    public void setShowRewindButton(boolean r2) {
        a1.b(this.k);
        this.k.setShowRewindButton(r2);
    }

    public void setShowShuffleButton(boolean r2) {
        a1.b(this.k);
        this.k.setShowShuffleButton(r2);
    }

    public void setShutterBackgroundColor(int r2) {
        View r0 = this.c;
        if (r0 == null) goto L6;
        r0.setBackgroundColor(r2);
        return;
    }

    public void setUseArtwork(boolean r3) {
        if (r3 == true) goto L5;
    L8:
        boolean r1 = true;
    L9:
        a1.b(r1);
        if (this.q == r3) goto L13;
        this.q = r3;
        c(false);
        return;
    L13:
        return;
    L5:
        if (this.g != null) goto L8;
        r1 = false;
        goto L9
    }

    public void setUseController(boolean r2) {
        if (r2 == true) goto L4;
    L7:
        boolean r0 = true;
    L8:
        a1.b(r0);
        if (this.o != r2) goto L11;
        return;
    L11:
        this.o = r2;
        if (n() == false) goto L15;
        d r3 = this.k;
        nh r1 = this.n;
    L14:
        r3.setPlayer(r1);
    L18:
        j();
        return;
    L15:
        d r4 = this.k;
        if (r4 == null) goto L18;
        r4.a();
        r3 = this.k;
        r1 = null;
        goto L14
    L4:
        if (this.k != null) goto L7;
        r0 = false;
        goto L8
    }

    @Override // android.view.View
    public void setVisibility(int r3) {
        super.setVisibility(r3);
        View r0 = this.d;
        if ((r0 instanceof SurfaceView) == false) goto L6;
        r0.setVisibility(r3);
        return;
    }
}
