package com.yy.hiyo.videorecord.video.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.hgrouter.HgRouter;
import com.live.party.R;
import com.yy.appbase.ui.widget.RadiusCardView;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x1;
import com.yy.hiyo.videorecord.IPlayerStateUpdateListener;
import com.yy.hiyo.videorecord.VideoConstant;
import com.yy.hiyo.videorecord.video.preload.f;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.Unit;

/* JADX INFO: loaded from: classes9.dex */
public class e extends RadiusCardView implements com.yy.hiyo.video.base.player.e, com.yy.hiyo.video.base.player.d, com.yy.hiyo.video.base.player.c, View.OnClickListener, SeekBar.OnSeekBarChangeListener, View.OnTouchListener {
    private YYLinearLayout A;
    private View B;
    private int C;
    private int D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f1001J;
    private boolean K;
    private boolean L;
    private boolean M;
    private View N;
    private int O;
    private float P;
    private float Q;
    private long R;
    private RecycleImageView S;
    private RecycleImageView T;
    private YYImageView U;
    private String V;
    private int W;
    private com.yy.appbase.screen.c a0;

    @VideoConstant.VideoScaleType
    private int b0;
    private int c0;
    private String j;

    @Nullable
    private com.yy.hiyo.videorecord.video.common.b k;

    @Nullable
    private d l;

    @Nullable
    private IPlayerStateUpdateListener m;
    private YYFrameLayout n;
    private YYTextView o;
    private YYTextView p;
    private SeekBar q;
    private YYImageView r;
    private LoadingStatusLayout s;
    private c t;
    private com.yy.hiyo.videorecord.d.InterfaceC2432d u;
    private com.yy.hiyo.videorecord.d.b v;
    private com.yy.hiyo.videorecord.d.c w;
    private View x;
    private YYTextView y;
    private YYTextView z;

    class a implements g.f {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            if (e.f(this.a) == null) goto L6;
            e.f(this.a).g();
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class b implements com.yy.appbase.screen.c {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.screen.c
        public void a(Context r2) {
            com.yy.hiyo.videorecord.video.common.b r3 = e.h(this.a);
            if (r3 != null) goto L6;
            return;
        L6:
            if (r3.isPlaying() == false) goto L9;
            r3.pause();
            return;
        }

        @Override // com.yy.appbase.screen.c
        public void b(Context r3) {
            com.yy.hiyo.videorecord.video.common.b r4 = e.h(this.a);
            if (r4 != null) goto L6;
            return;
        L6:
            if (r4.d() == VideoConstant.PlayState.PAUSING.getPlayState()) goto L8;
            return;
        L8:
            if (e.i(this.a) == false) goto L10;
            r4.pause();
            return;
        L10:
            this.a.resume();
        }

        @Override // com.yy.appbase.screen.c
        public /* synthetic */ void c(Context r1) {
            com.yy.appbase.screen.b.a(this, r1);
        }
    }

    private class c implements Runnable {
        final /* synthetic */ e a;

        private c(e r1) {
            this.a = r1;
        }

        /* synthetic */ c(e r1, a r2) {
            this(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            e.g(this.a, false);
        }
    }

    public interface d {
        void H();

        void d();

        void e();

        void g();

        void v();

        void y();
    }

    private e(Context r2) {
        this(r2, null);
    }

    private e(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.j = "BBSVideoView-";
        this.I = true;
        this.K = true;
        this.M = true;
        this.b0 = 2;
        this.c0 = VideoConstant.VideoType.LIST.getType();
        this.j += hashCode();
        p();
        m.l(this.j, "Init %s", new Object[]{this});
    }

    private void C() {
        int r0 = getVideoScaleType();
        com.yy.hiyo.videorecord.video.common.impl.c.x().setDisplayMode(r0);
    }

    private void E() {
        if (this.c0 == VideoConstant.VideoType.LIST.getType()) goto L5;
    L7:
        YYImageView r0 = this.U;
        int r1 = 8;
    L8:
        r0.setVisibility(r1);
        return;
    L5:
        if (this.I == false) goto L7;
        r0 = this.U;
        r1 = 0;
        goto L8
    }

    private void I(boolean r3) {
        if (this.M == false) goto L5;
        this.A.setVisibility(0);
    L5:
        this.r.setVisibility(0);
        this.B.setVisibility(0);
        com.yy.hiyo.videorecord.d.InterfaceC2432d r0 = this.u;
        if (r0 == null) goto L9;
        r0.m(r3);
        return;
    }

    private void L() {
        if (this.a0 == null) goto L6;
        ((com.yy.appbase.screen.a) HgRouter.g(com.yy.appbase.screen.a.class)).Gj(this.a0);
        this.a0 = null;
        return;
    }

    public static /* synthetic */ Unit c(e r0, com.yy.hiyo.videorecord.video.common.b r1) {
        return r0.r(r1);
    }

    public static /* synthetic */ Unit d(e r0, com.yy.hiyo.videorecord.video.common.b r1) {
        return r0.s(r1);
    }

    static /* synthetic */ d f(e r0) {
        return r0.l;
    }

    static /* synthetic */ void g(e r0, boolean r1) {
        r0.o(r1);
    }

    private ImageView.ScaleType getImageScaleType() {
        if (this.b0 != 1) goto L7;
        return ImageView.ScaleType.CENTER_CROP;
    L7:
        return ImageView.ScaleType.FIT_CENTER;
    }

    private int getVideoScaleType() {
        if (this.b0 != 1) goto L6;
        return 2;
    L6:
        return 1;
    }

    static /* synthetic */ com.yy.hiyo.videorecord.video.common.b h(e r0) {
        return r0.k;
    }

    static /* synthetic */ boolean i(e r0) {
        return r0.G;
    }

    private void k(float r5) {
        removeCallbacks(this.t);
        if (r5 >= 0.0f) goto L5;
        return;
    L5:
        if (r5 > this.D) goto L10;
        this.E = true;
        this.F = true;
        this.z.setText(a1.w((long) ((this.q.getProgress() / 100.0f) * this.R)));
        this.z.setVisibility(0);
        ((FrameLayout.LayoutParams) this.z.getLayoutParams()).leftMargin = (int) ((this.q.getLeft() + r5) - (this.C / 2.0f));
        return;
    }

    private void l() {
        com.yy.hiyo.videorecord.video.common.b r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.o() == false) goto L7;
        YYImageView r1 = this.U;
        int r2 = R.drawable.btn_mute;
    L8:
        r1.setImageResource(r2);
        return;
    L7:
        r1 = this.U;
        r2 = R.drawable.btn_mute_off;
        goto L8
    }

    public static e m(Context r1) {
        return new e(r1);
    }

    private void n() {
        this.z.setVisibility(8);
        this.P = 0.0f;
        if (this.E == false) goto L9;
        com.yy.hiyo.videorecord.video.common.b r0 = this.k;
        if (r0 == null) goto L9;
        if (r0.isPlaying() == false) goto L9;
        postDelayed(this.t, 3000);
    L9:
        this.E = false;
    }

    private void o(boolean r3) {
        this.r.setVisibility(8);
        this.A.setVisibility(8);
        this.B.setVisibility(8);
        com.yy.hiyo.videorecord.d.InterfaceC2432d r0 = this.u;
        if (r0 == null) goto L6;
        r0.p(r3);
        return;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void p() {
        setCardElevation(0.0f);
        X2CUtils.mergeInflate(getContext(), R.layout.layout_video_bbs_view, this);
        this.n = (YYFrameLayout) findViewById(R.id.container);
        this.o = (YYTextView) findViewById(R.id.tvVideoStart);
        this.p = (YYTextView) findViewById(R.id.tvVideoEnd);
        this.q = (SeekBar) findViewById(R.id.videoProgress);
        this.r = (YYImageView) findViewById(R.id.imPause);
        this.s = (LoadingStatusLayout) findViewById(R.id.llLoading);
        this.x = findViewById(R.id.video_error);
        this.y = (YYTextView) findViewById(R.id.tvReload);
        this.z = (YYTextView) findViewById(R.id.tvProgress);
        this.A = (YYLinearLayout) findViewById(R.id.llProgress);
        this.B = findViewById(R.id.videoBottomShadow);
        this.T = (RecycleImageView) findViewById(R.id.imageIv);
        this.S = (RecycleImageView) findViewById(R.id.playIv);
        YYImageView r0 = (YYImageView) findViewById(R.id.imageMute);
        this.U = r0;
        r0.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.S.setOnClickListener(this);
        this.q.setOnSeekBarChangeListener(this);
        this.q.setOnTouchListener(this);
        this.t = new c(this, null);
        this.y.setOnClickListener(this);
        this.Q = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.s.uc(60, 25);
        ViewGroup.LayoutParams r1 = this.s.getLayoutParams();
        if (r1 != null) goto L5;
        return;
    L5:
        if ((r1 instanceof FrameLayout.LayoutParams) == false) goto L9;
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r1;
        r2.gravity = 17;
        this.s.setLayoutParams(r2);
        return;
    }

    private /* synthetic */ Unit r(com.yy.hiyo.videorecord.video.common.b r5) {
        if (this.k != null) goto L5;
        return null;
    L5:
        this.n.removeAllViews();
        C();
        TextureView r0 = r5.j();
        if (r0 == null) goto L12;
        ViewParent r2 = r0.getParent();
        if (r2 == null) goto L11;
        if (r2 == this) goto L11;
        ((ViewGroup) r2).removeView(r5.j());
    L11:
        this.n.addView(r0, new ViewGroup.LayoutParams(-1, -1));
    L12:
        return null;
    }

    private /* synthetic */ Unit s(com.yy.hiyo.videorecord.video.common.b r5) {
        if (this.k != null) goto L5;
        return null;
    L5:
        this.n.removeAllViews();
        C();
        TextureView r0 = r5.j();
        if (r0 == null) goto L12;
        ViewParent r2 = r0.getParent();
        if (r2 == null) goto L11;
        if (r2 == this) goto L11;
        ((ViewGroup) r2).removeView(r5.j());
    L11:
        this.n.addView(r0, new ViewGroup.LayoutParams(-1, -1));
    L12:
        return null;
    }

    private void y() {
        if (this.a0 != null) goto L6;
        this.a0 = new b(this);
        ((com.yy.appbase.screen.a) HgRouter.g(com.yy.appbase.screen.a.class)).n3(this.a0);
        return;
    }

    public void A(long r2) {
        com.yy.hiyo.videorecord.video.common.b r0 = this.k;
        if (r0 == null) goto L6;
        r0.i(r2);
        return;
    }

    public void B(float r1, float r2, float r3, float r4) {
        b(r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.video.base.player.d
    public void Ca(long r3) {
        this.p.setText(a1.w(r3));
        this.R = r3;
        com.yy.hiyo.videorecord.d.b r0 = this.v;
        if (r0 == null) goto L6;
        r0.a(r3);
        return;
    }

    public void D() {
        com.yy.hiyo.videorecord.video.common.b r0 = this.k;
        if (r0 == null) goto L6;
        r0.e(this.K);
        l();
        return;
    }

    public void F(com.yy.hiyo.videorecord.base.a r7, com.yy.weight.span.d r8) {
        this.I = false;
        this.T.setScaleType(getImageScaleType());
        this.T.setVisibility(0);
        if (r8 != null) goto L5;
        int r1 = 0;
    L6:
        if (r8 != null) goto L8;
        int r9 = 0;
    L9:
        String r2 = p1.I(r7.c());
        if (r2.contains("resize") == true) goto L15;
        if (r1 <= 0) goto L14;
        if (r9 <= 0) goto L14;
        String r3 = x1.v(r1, r9, true);
    L17:
        if (r7.a() != null) goto L19;
    L22:
        g.W(this.T, r2 + r3, r7.b(), o.s(r1, false), o.s(r9, false));
        return;
    L19:
        if (r7.a().length == 0) goto L22;
        g.Y(this.T, r2 + r3, r7.a(), o.s(r1, false), o.s(r9, false));
        return;
    L14:
        r3 = x1.q(360, 360);
        goto L17
    L15:
        r3 = "";
        goto L17
    L8:
        r9 = r8.b;
        goto L9
    L5:
        r1 = r8.a;
        goto L6
    }

    public void G(com.yy.hiyo.videorecord.base.a r12, com.yy.weight.span.d r13) {
        this.I = true;
        this.T.setScaleType(getImageScaleType());
        this.T.setVisibility(0);
        if (r13 != null) goto L5;
        int r1 = 0;
    L6:
        if (r13 != null) goto L8;
        int r14 = 0;
    L9:
        String r3 = p1.I(r12.c());
        if (r3.contains("resize") == true) goto L15;
        if (r1 <= 0) goto L14;
        if (r14 <= 0) goto L14;
        String r0 = x1.v(r1, r14, true);
    L17:
        if (r12.a() != null) goto L19;
    L22:
        g.X(this.T, r3 + r0, r12.b(), o.s(r1, false), o.s(r14, false), new a(this));
        return;
    L19:
        if (r12.a().length == 0) goto L22;
        g.Y(this.T, r3 + r0, r12.a(), o.s(r1, false), o.s(r14, false));
        return;
    L14:
        r0 = x1.q(220, 220);
        goto L17
    L15:
        r0 = "";
        goto L17
    L8:
        r14 = r13.b;
        goto L9
    L5:
        r1 = r13.a;
        goto L6
    }

    public void H() {
        this.S.setVisibility(8);
        this.U.setVisibility(8);
        setRadius(0.0f);
        removeCallbacks(this.t);
        if (this.c0 == VideoConstant.VideoType.DETAIL.getType()) goto L6;
        I(false);
        postDelayed(this.t, 3000);
        return;
    }

    public boolean J() {
        com.yy.hiyo.videorecord.video.common.b r0 = this.k;
        if (r0 != null) goto L5;
        return false;
    L5:
        int r2 = r0.k();
        int r1 = r0.m();
        m.l(this.j, "played =  " + r2 + " , cache = " + r1, new Object[0]);
        if (r2 != 0) goto L14;
        if (r1 != 0) goto L14;
        com.yy.hiyo.videorecord.video.preload.request.c r3 = com.yy.hiyo.videorecord.video.preload.request.b.a(this.V);
        if (r3 != null) goto L11;
        return true;
    L11:
        if (r3.d() <= 0) goto L20;
        return false;
    L20:
        return true;
    L14:
        if (r1 != 100) goto L16;
        return false;
    L16:
        if (r1 <= r2) goto L21;
        return false;
    L21:
        return true;
    }

    public void K() {
        o(false);
        setRadius(a1.f().b(5));
        l();
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_music_show"));
    }

    public void M(boolean r2) {
        if (r2 != this.M) goto L5;
        return;
    L5:
        this.M = r2;
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void O6() {
        this.r.setImageResource(R.drawable.video_play);
        this.S.setVisibility(8);
        this.x.setVisibility(8);
        if (J() == false) goto L5;
        this.s.setVisibility(0);
    L6:
        com.yy.hiyo.videorecord.video.common.b r0 = this.k;
        if (r0 != null) goto L9;
    L11:
        setRealPause(false);
        return;
    L9:
        if (r0.d() != VideoConstant.PlayState.LOADING.getPlayState()) goto L11;
        this.o.setText("00:00");
        this.p.setText("00:00");
        this.q.setEnabled(false);
        goto L11
    L5:
        this.s.setVisibility(8);
        goto L6
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void S6() {
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void e() {
        RecycleImageView r0 = this.T;
        if (r0 == null) goto L5;
        r0.setVisibility(8);
    L5:
        D();
        E();
        d r1 = this.l;
        if (r1 == null) goto L9;
        r1.e();
        return;
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void g6() {
        if (this.I == false) goto L6;
        this.S.setVisibility(0);
        this.s.setVisibility(8);
        return;
    L6:
        this.r.setImageResource(R.drawable.video_pause);
        this.x.setVisibility(8);
        I(false);
        this.q.setEnabled(true);
        if (this.r.getVisibility() != 0) goto L10;
        removeCallbacks(this.t);
        return;
    }

    public YYFrameLayout getContainer() {
        return this.n;
    }

    public int getCurPosition() {
        com.yy.hiyo.videorecord.video.common.b r0 = this.k;
        if (r0 == null) goto L7;
        return r0.c();
    L7:
        if (com.yy.hiyo.videorecord.video.common.impl.c.x().g() == this) goto L9;
        return -1;
    L9:
        return com.yy.hiyo.videorecord.video.common.impl.c.x().c();
    }

    @Nullable
    public Bitmap getCurrentFrame() {
        com.yy.hiyo.videorecord.video.common.b r0 = this.k;
        if (r0 == null) goto L7;
        TextureView r1 = r0.j();
        if (r1 == null) goto L7;
        Bitmap r2 = r1.getBitmap();
    L8:
        if (r2 == null) goto L10;
        return r2;
    L10:
        return g.m(this.T.getDrawable());
    L7:
        r2 = null;
        goto L8
    }

    public com.yy.hiyo.videorecord.video.common.b getIVideoPlayerManager() {
        return this.k;
    }

    public boolean getMuteImageVisible() {
        return this.U.isShown();
    }

    public String getUrl() {
        return this.V;
    }

    public int getVideoDuring() {
        com.yy.hiyo.videorecord.video.common.b r0 = this.k;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.b();
    }

    public void j() {
        com.yy.hiyo.videorecord.video.common.impl.c r0 = com.yy.hiyo.videorecord.video.common.impl.c.x().M(com.yy.hiyo.videorecord.video.common.impl.d.a()).O(this).P(this).N(this).R(this.W);
        this.k = r0;
        r0.f(this.m);
        m.l(this.j, "addListener mIVideoPlayerManager %s", new Object[]{r0});
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void l5() {
        this.r.setVisibility(8);
        this.q.setEnabled(false);
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void m7() {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        y();
        m.l(this.j, "onAttachedToWindow", new Object[0]);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r10) {
        com.yy.hiyo.videorecord.video.common.b r0 = this.k;
        if (r10.getId() != R.id.container) goto L45;
        if (this.I == false) goto L13;
        com.yy.hiyo.camera.base.b.a.c(this.n);
        if (r0 == null) goto L9;
        r0.pause();
    L9:
        d r11 = this.l;
        if (r11 == null) goto L78;
        r11.v();
        return;
    L78:
        return;
    L13:
        if (r0 != null) goto L16;
        return;
    L16:
        if (r0.d() != VideoConstant.PlayState.IDLE.getPlayState()) goto L18;
        return;
    L18:
        if (r0.d() == VideoConstant.PlayState.ERROR.getPlayState()) goto L79;
        int r12 = this.O;
        if (r12 == 1) goto L33;
        if (r12 != 2) goto L25;
        return;
    L25:
        if (r0.isPlaying() == true) goto L27;
        return;
    L27:
        if (this.r.isShown() == true) goto L31;
        I(true);
        this.r.setImageResource(R.drawable.video_play);
        if (this.c0 == VideoConstant.VideoType.DETAIL.getType()) goto L82;
        postDelayed(this.t, 3000);
        return;
    L82:
        return;
    L31:
        removeCallbacks(this.t);
        o(true);
        return;
    L33:
        if (r0.isPlaying() == false) goto L37;
        setRealPause(true);
        r0.pause();
        this.r.setImageResource(R.drawable.video_pause);
        removeCallbacks(this.t);
        d r13 = this.l;
        if (r13 == null) goto L85;
    L55:
        r13.H();
        return;
    L85:
        return;
    L37:
        setRealPause(false);
        this.F = true;
        r0.resume();
        this.r.setImageResource(R.drawable.video_play);
        if (this.c0 == VideoConstant.VideoType.DETAIL.getType()) goto L40;
        postDelayed(this.t, 3000);
    L40:
        d r14 = this.l;
        if (r14 == null) goto L86;
    L61:
        r14.y();
        return;
    L86:
        return;
    L79:
        return;
    L45:
        if (r10.getId() != R.id.imPause) goto L63;
        if (this.I == false) goto L49;
        return;
    L49:
        if (r0 != null) goto L52;
        return;
    L52:
        if (r0.isPlaying() == false) goto L56;
        setRealPause(true);
        r0.pause();
        this.r.setImageResource(R.drawable.video_pause);
        removeCallbacks(this.t);
        r13 = this.l;
        if (r13 != null) goto L55;
        return;
    L56:
        setRealPause(false);
        this.F = true;
        r0.resume();
        this.r.setImageResource(R.drawable.video_play);
        if (this.c0 == VideoConstant.VideoType.DETAIL.getType()) goto L59;
        postDelayed(this.t, 3000);
    L59:
        r14 = this.l;
        if (r14 != null) goto L61;
        return;
    L63:
        if (r10.getId() != R.id.playIv) goto L68;
        d r15 = this.l;
        if (r15 == null) goto L91;
        r15.d();
        return;
    L91:
        return;
    L68:
        if (r10.getId() != R.id.imageMute) goto L76;
        if (r0 == null) goto L71;
        boolean r16 = !this.K;
        this.K = r16;
        r0.p(r16);
        D();
    L71:
        com.yy.yylite.commonbase.hiido.a r17 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_music_click");
        if (this.K == false) goto L74;
        String r1 = "-1";
    L75:
        i.O(r17.p("switcht_type", r1));
        return;
    L74:
        r1 = "1";
        goto L75
    L76:
        r10.getId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m.l(this.j, "onDetachedFromWindow %s %s", new Object[]{Boolean.valueOf(this.H), getParent()});
        if (this.H == false) goto L5;
        return;
    L5:
        removeCallbacks(this.t);
        com.yy.hiyo.videorecord.video.common.b r0 = this.k;
        if (r0 != null) goto L8;
    L11:
        L();
        return;
    L8:
        if (r0.isPlaying() == false) goto L10;
        r0.stop();
    L10:
        r0.a();
        release();
        goto L11
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        this.C = this.z.getWidth();
        this.D = this.q.getWidth();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar r1, int r2, boolean r3) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar r1) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar r6) {
        this.F = true;
        this.o.setText(a1.w((long) ((this.q.getProgress() / 100.0f) * this.R)));
        A((long) ((this.R * ((long) r6.getProgress())) / 100.0f));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r3, MotionEvent r4) {
        int r5 = r4.getAction();
        if (r5 != 0) goto L5;
        float r6 = r4.getX();
    L14:
        this.P = r6;
        return false;
    L5:
        if (r5 != 1) goto L7;
        n();
        return false;
    L7:
        if (r5 != 2) goto L19;
        r6 = r4.getX();
        if (Math.abs(r4.getX() - this.P) <= this.Q) goto L17;
        k(r4.getX());
        goto L14
    L17:
        return false;
    L19:
        return false;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View r6, int r7) {
        super.onVisibilityChanged(r6, r7);
        com.yy.hiyo.videorecord.video.common.b r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.L == false) goto L7;
        return;
    L7:
        if (r0.g() == this) goto L10;
        return;
    L10:
        if (r7 != 0) goto L21;
        if (r0.d() != VideoConstant.PlayState.PAUSING.getPlayState()) goto L21;
        if (this.G == false) goto L17;
        r0.pause();
        return;
    L17:
        if (this.N != r6) goto L19;
        r0.resume();
        this.N = null;
        m.l(this.j, "Video Resume %s By View %s ", new Object[]{Integer.valueOf(hashCode()), r6});
        return;
    L19:
        m.l(this.j, "Video Ignore Resume %s By View %s  But %s", new Object[]{Integer.valueOf(hashCode()), r6, this.N});
        return;
    L21:
        if (r0.d() != VideoConstant.PlayState.PLAYING.getPlayState()) goto L24;
        r0.pause();
        this.N = r6;
        m.l(this.j, "Video Pause %s By View %s ", new Object[]{Integer.valueOf(hashCode()), r6});
    L24:
        if (this.f1001J == false) goto L32;
        r0.resume();
        setDetailBack(false);
        return;
    }

    @Override // com.yy.hiyo.video.base.player.d
    public void p8(long r5) {
        if (this.E == true) goto L5;
        this.q.setProgress((int) (((r5 * 1.0f) / this.R) * 100.0f));
    L5:
        this.o.setText(a1.w(r5));
        com.yy.hiyo.videorecord.d.c r0 = this.w;
        if (r0 == null) goto L9;
        r0.a(r5);
        return;
    }

    public boolean q() {
        return this.I;
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void rb() {
        this.x.setVisibility(8);
        this.s.setVisibility(8);
        this.q.setEnabled(true);
        if (this.F == false) goto L5;
        return;
    L5:
        if (this.I == false) goto L9;
        this.A.setVisibility(8);
        return;
    }

    @Override // com.yy.hiyo.video.base.player.c
    public void release() {
        m.l(this.j, "release", new Object[0]);
        this.n.removeAllViews();
        this.k = null;
        this.s.setVisibility(8);
        this.T.setVisibility(0);
        this.S.setVisibility(0);
        this.U.setImageResource(R.drawable.btn_mute_off);
        this.U.setVisibility(8);
        o(false);
    }

    @Override // com.yy.hiyo.video.base.player.e
    public void resume() {
        if (this.k != null) goto L6;
        this.k = com.yy.hiyo.videorecord.video.common.impl.c.x();
    L6:
        if (this.k.isPlaying() == true) goto L8;
    L14:
        C();
        D();
        setChangeState(false);
        E();
        return;
    L8:
        if (this.I == false) goto L10;
        this.S.setVisibility(8);
        goto L14
    L10:
        this.r.setImageResource(R.drawable.video_play);
        if (this.c0 != VideoConstant.VideoType.DETAIL.getType()) goto L13;
        o(false);
        goto L14
    L13:
        removeCallbacks(this.t);
        postDelayed(this.t, 3000);
        goto L14
    }

    public void setBBSVideoViewListener(d r1) {
        this.l = r1;
    }

    public void setChangeState(boolean r1) {
        this.L = r1;
    }

    public void setContainerClickStrategy(int r1) {
        this.O = r1;
    }

    public void setDetachedNotRecycled(boolean r1) {
        this.H = r1;
    }

    public void setDetailBack(boolean r1) {
        this.f1001J = r1;
    }

    public void setMute(boolean r1) {
        this.K = r1;
    }

    public void setMuteImage(int r2) {
        this.U.setVisibility(r2);
    }

    public void setPlayerStateUpdateListener(@Nullable IPlayerStateUpdateListener r2) {
        this.m = r2;
        com.yy.hiyo.videorecord.video.common.b r0 = this.k;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    public void setPosition(int r1) {
        this.W = r1;
    }

    public void setRealPause(boolean r1) {
        this.G = r1;
    }

    public void setUrl(String r1) {
        this.V = r1;
    }

    public void setVideoLengthUpdateListener(com.yy.hiyo.videorecord.d.b r1) {
        this.v = r1;
    }

    public void setVideoProgressChangeListener(com.yy.hiyo.videorecord.d.c r1) {
        this.w = r1;
    }

    public void setVideoProgressLayoutListener(com.yy.hiyo.videorecord.d.InterfaceC2432d r1) {
        this.u = r1;
    }

    public void setVideoScaleType(@VideoConstant.VideoScaleType int r4) {
        this.b0 = r4;
        m.l(this.j, "setVideoScaleType %s", new Object[]{Integer.valueOf(r4)});
    }

    public void setVideoWindowType(int r2) {
        this.c0 = r2;
        if (r2 != VideoConstant.VideoType.DETAIL.getType()) goto L5;
        this.T.setBackgroundColor(-16777216);
        return;
    L5:
        this.T.setBackgroundToNull();
    }

    public void t(String r4) {
        w(r4, f.a.a(), false, -1);
    }

    public void u(String r2, int r3, int r4) {
        w(r2, r3, false, r4);
    }

    public void v(String r2, int r3, boolean r4) {
        w(r2, r3, r4, -1);
    }

    public void w(String r10, int r11, boolean r12, int r13) {
        j();
        final com.yy.hiyo.videorecord.video.common.b r6 = this.k;
        if (r6 != null) goto L7;
        m.d(this.j, "Play url %s Failed??", new Object[]{r10});
        return;
    L7:
        if (TextUtils.equals(r6.l(), r10) == true) goto L9;
    L14:
        Context r4 = getContext();
        if (r13 == (-1)) goto L17;
        r6.h(r10, r11, r13, r4, new com.yy.hiyo.videorecord.video.view.c(this, r6));
    L19:
        if (this.r.isShown() == false) goto L21;
        o(false);
    L21:
        O6();
        m.l(this.j, "Player %s Play url %s DataSource %s AutoPlay %s", new Object[]{Integer.valueOf(r6.hashCode()), r10, Integer.valueOf(r11), Boolean.valueOf(r12)});
        return;
    L17:
        r6.n(r10, r11, r12, r4, new com.yy.hiyo.videorecord.video.view.d(this, r6));
        goto L19
    L9:
        if (r6.d() != VideoConstant.PlayState.PAUSING.getPlayState()) goto L14;
        if (r6.j().getParent() != this.n) goto L14;
        r6.resume();
    }

    public void x() {
        setContainerClickStrategy(0);
        M(true);
        setVideoProgressChangeListener(null);
        setVideoLengthUpdateListener(null);
    }

    public e z() {
        this.G = false;
        this.E = false;
        this.F = false;
        this.I = true;
        return this;
    }
}
