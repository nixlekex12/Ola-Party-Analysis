package com.yy.hiyo.ktvtool.panel;

import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoleInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.ktvtool.model.room.KTVRoomServices;
import com.yy.hiyo.ktvtool.panel.view.KTVAudiencePanelView;
import com.yy.hiyo.ktvtool.panel.view.KTVAudienceVideoPanelView;
import com.yy.hiyo.ktvtool.panel.view.KTVAudioSettingPanelView;
import com.yy.hiyo.ktvtool.panel.view.KTVEndingPanelView;
import com.yy.hiyo.ktvtool.panel.view.KTVGetReadyPanelView;
import com.yy.hiyo.ktvtool.panel.view.KTVLoadingPanelView;
import com.yy.hiyo.ktvtool.panel.view.KTVPopularityView;
import com.yy.hiyo.ktvtool.panel.view.KTVSettingPanelView;
import com.yy.hiyo.ktvtool.panel.view.KTVSingerSingingPanelView;
import com.yy.hiyo.ktvtool.panel.view.KTVSingerVideoPanelView;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class b0 extends YYFrameLayout implements com.yy.hiyo.ktvtool.panel.d, View.OnClickListener, com.yy.base.callback.a<PackageGiftInfo> {
    private int A;
    private boolean B;
    private PackageGiftInfo C;
    private PackageGiftInfo D;
    private long E;
    private long F;
    private KTVGetReadyPanelView.e G;
    private KTVLoadingPanelView.a H;
    private KTVEndingPanelView.c I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private KTVSingerSingingPanelView.a f984J;
    private KTVAudiencePanelView.a K;
    private KTVSingerVideoPanelView.a L;
    private KTVAudienceVideoPanelView.a M;
    private final com.yy.base.event.kvo.helper.a N;
    private SVGAImageView a;
    private SVGAImageView b;
    private SVGAImageView c;
    private YYFrameLayout d;
    private ViewGroup f;
    private View g;
    private TextView h;
    private ImageView i;
    private View j;
    private View k;
    private ImageView l;
    private String m;
    private KTVGetReadyPanelView n;
    private KTVSingerSingingPanelView o;
    private KTVAudiencePanelView p;
    private KTVLoadingPanelView q;
    private KTVEndingPanelView r;
    private KTVSingerVideoPanelView s;
    private KTVAudienceVideoPanelView t;
    private KTVPopularityView u;
    private com.yy.hiyo.ktvtool.panel.j v;
    private long w;
    private long x;
    private com.yy.hiyo.ktvtool.panel.utils.b y;
    private boolean z;

    class a implements KTVAudienceVideoPanelView.a {
        final /* synthetic */ b0 a;

        a(b0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudienceVideoPanelView.a
        public void M(com.yy.hiyo.ktvtool.panel.a r2) {
            b0.Ec(this.a).P2(r2);
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudienceVideoPanelView.a
        public void g(boolean r2) {
            if (b0.ed(this.a) == null) goto L5;
            b0.ed(this.a).f0(r2);
        L5:
            b0.Ec(this.a).A1(r2);
            if (r2 == false) goto L10;
            b0 r3 = this.a;
            boolean r0 = false;
        L8:
            b0.Tc(r3, r0);
            return;
        L10:
            if (b0.Ec(this.a).o3() == false) goto L12;
        L13:
            r3 = this.a;
            r0 = true;
            goto L8
        L12:
            if (b0.Ec(this.a).d0() == true) goto L13;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudienceVideoPanelView.a
        @Nullable
        public Drawable i() {
            return b0.Ec(this.a).Z0();
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.b
        public void n() {
            if (b0.Ec(this.a) == null) goto L8;
            if (b0.Nc(this.a) == null) goto L8;
            b0.Ec(this.a).R2(b0.Nc(this.a).getAvatarPoint());
        L8:
            if (b0.Oc(this.a).getVisibility() == 0) goto L11;
            b0.Sc(this.a);
            return;
        }
    }

    class b implements com.yy.hiyo.ktvtool.panel.view.z {
        final /* synthetic */ b0 a;

        b(b0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.z
        public void a() {
            if (b0.Ec(this.a) == null) goto L6;
            com.yy.hiyo.ktvtool.base.report.b.a.j(b0.Ec(this.a).getRoomId());
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.z
        public void b(@NotNull GiftItemInfo r2) {
            if (b0.Ec(this.a) == null) goto L6;
            b0.Ec(this.a).l2(r2);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.z
        public void c() {
            if (b0.Ec(this.a) == null) goto L6;
            b0.Ec(this.a).T1();
            com.yy.hiyo.ktvtool.base.report.b.a.a(b0.Ec(this.a).getRoomId());
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.z
        public void d(int r5) {
            if (b0.Ec(this.a) == null) goto L9;
            KTVRoomSongInfo r0 = b0.Ec(this.a).Kb();
            long r1 = 0;
            if (r0 == null) goto L7;
            r1 = r0.getUid();
        L7:
            com.yy.hiyo.ktvtool.base.report.b.a.i(b0.Ec(this.a).getRoomId(), r5, r1);
            return;
        }
    }

    class c extends com.yy.appbase.callback.g {
        final /* synthetic */ b0 a;

        c(b0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void b(int r1, double r2) {
            b0.Kc(this.a, r1);
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
        }
    }

    class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ b0 a;

        d(b0 r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            com.yy.base.featurelog.d.a("FTKTVPlayer", "startStageSvgaAnim error!", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r4) {
            boolean r0 = false;
            if (r4 != null) goto L5;
            com.yy.base.featurelog.d.a("FTKTVPlayer", "startStageSvgaAnim error!", new Object[0]);
            return;
        L5:
            if (b0.Fc(this.a) <= 0) goto L13;
            if (b0.Fc(this.a) >= r4.w()) goto L13;
            SVGAImageView r5 = b0.Uc(this.a);
            int r1 = b0.Fc(this.a);
            if (b0.Uc(this.a).getVisibility() != 0) goto L11;
            r0 = true;
        L11:
            r5.G(r1, r0);
            return;
        L13:
            if (b0.Uc(this.a).getVisibility() != 0) goto L18;
            b0.Uc(this.a).A();
            return;
        }
    }

    class e implements KTVGetReadyPanelView.e {
        final /* synthetic */ b0 a;

        e(b0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVGetReadyPanelView.e
        public void a(long r2) {
            if (b0.Ec(this.a) == null) goto L6;
            b0.Ec(this.a).D2(r2);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVGetReadyPanelView.e
        public void f(View r3) {
            com.yy.base.featurelog.d.a("FTKTVPlayer", "click close panel", new Object[0]);
            if (b0.Ec(this.a) == null) goto L6;
            b0.Ec(this.a).b();
            com.yy.hiyo.ktvtool.report.a.t();
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVGetReadyPanelView.e
        public boolean h() {
            if (b0.Ec(this.a) != null) goto L5;
            return false;
        L5:
            return b0.Ec(this.a).h1();
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVGetReadyPanelView.e
        public void j(View r5) {
            if (com.yy.appbase.util.v.b("ktv_skip_and_SING_CLICK") == true) goto L6;
            return;
        L6:
            if (b0.Ec(this.a) == null) goto L9;
            com.yy.hiyo.ktvtool.report.a.r(b0.Yc(this.a) + "", System.currentTimeMillis() + "");
            b0.Ec(this.a).W1();
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVGetReadyPanelView.e
        public void m(boolean r2) {
            if (b0.Ec(this.a) == null) goto L6;
            b0.Ec(this.a).r2(r2);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.b
        public void n() {
            if (b0.Ec(this.a) != null) goto L5;
            return;
        L5:
            if (b0.Vc(this.a) == null) goto L9;
            b0.Ec(this.a).R2(b0.Vc(this.a).getAvatarPoint());
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVGetReadyPanelView.e
        public void q() {
            if (b0.Ec(this.a) == null) goto L6;
            b0.Ec(this.a).T1();
            com.yy.hiyo.ktvtool.base.report.b.a.a(b0.Ec(this.a).getRoomId());
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVGetReadyPanelView.e
        public void s(View r1, boolean r2) {
            if (b0.Ec(this.a) == null) goto L6;
            b0.Ec(this.a).A7();
            com.yy.hiyo.ktvtool.report.a.F("1");
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVGetReadyPanelView.e
        public boolean z() {
            if (b0.Ec(this.a) != null) goto L5;
            return false;
        L5:
            return b0.Ec(this.a).f1();
        }
    }

    class f implements KTVLoadingPanelView.a {
        final /* synthetic */ b0 a;

        f(b0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVLoadingPanelView.a
        public void f(View r3) {
            com.yy.base.featurelog.d.a("FTKTVPlayer", "click close panel", new Object[0]);
            if (b0.Ec(this.a) == null) goto L6;
            b0.Ec(this.a).b();
            com.yy.hiyo.ktvtool.report.a.t();
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.b
        public void n() {
            if (b0.Ec(this.a) != null) goto L5;
            return;
        L5:
            if (b0.ad(this.a) == null) goto L9;
            b0.Ec(this.a).R2(b0.ad(this.a).getAvatarPoint());
            return;
        }
    }

    class g implements KTVEndingPanelView.c {
        final /* synthetic */ b0 a;

        g(b0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVEndingPanelView.c
        public void a(long r2) {
            if (b0.Ec(this.a) == null) goto L6;
            b0.Ec(this.a).D2(r2);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVEndingPanelView.c
        public void c() {
            b0.Ec(this.a).C2();
            com.yy.hiyo.ktvtool.report.a.m(b0.Ec(this.a).d7(), b0.Ec(this.a).O8(), "2");
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVEndingPanelView.c
        public void d() {
            if (b0.bd(this.a).getVisibility() == 0) goto L5;
            return;
        L5:
            if (b0.Ec(this.a) != null) goto L7;
            return;
        L7:
            if (b0.Ec(this.a).k().b() == null) goto L19;
            com.yy.hiyo.ktvtool.base.common.d r0 = b0.Ec(this.a).k().b();
            KTVRoomSongInfo r1 = r0.a().getCurrentKTVRoomData().getCurrentSongInfo();
            boolean r2 = r0.a().getCurrentKTVRoomData().hasSkipSongPolicy();
            boolean r3 = r0.a().getCurrentKTVRoomData().hasCloseKTVPolicy();
            boolean r4 = b0.Ec(this.a).t1();
            if (p1.E(r1.getSongId()) == false) goto L12;
            b0 r5 = this.a;
            r5.ie(b0.Ec(r5).k().g().getSeatData().isInSeat(com.yy.appbase.account.b.n()), r3);
        L15:
            b0.Ec(this.a).C1(r1);
            return;
        L12:
            if (r1.getStatus() == 0) goto L14;
            b0 r6 = this.a;
            r6.se(r4, r1, b0.Ec(r6).s1());
            goto L15
        L14:
            this.a.fe(r4, r2, false, r1);
            goto L15
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.b
        public void n() {
            if (b0.Ec(this.a) != null) goto L5;
            return;
        L5:
            if (b0.bd(this.a) == null) goto L9;
            b0.Ec(this.a).G1();
            b0.Ec(this.a).R2(b0.bd(this.a).getAvatarPoint());
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVEndingPanelView.c
        public void p() {
            b0.Ec(this.a).i2();
            com.yy.hiyo.ktvtool.report.a.m(b0.Ec(this.a).d7(), b0.Ec(this.a).O8(), "1");
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVEndingPanelView.c
        public void t() {
            if (b0.Ec(this.a) == null) goto L6;
            com.yy.hiyo.ktvtool.base.report.b.a.h(b0.Ec(this.a).getRoomId());
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVEndingPanelView.c
        public void v(KTVRoomSongInfo r2, GiftItemInfo r3) {
            b0.Ec(this.a).j2(r2, r3);
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVEndingPanelView.c
        public void w() {
            com.yy.hiyo.ktvtool.report.a.u(b0.Ec(this.a).d7(), b0.Ec(this.a).t1(), b0.Ec(this.a).O8());
        }
    }

    class h implements KTVSingerSingingPanelView.a {
        final /* synthetic */ b0 a;

        h(b0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVSingerSingingPanelView.a
        public void a(long r2) {
            if (b0.Ec(this.a) == null) goto L6;
            b0.Ec(this.a).D2(r2);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVSingerSingingPanelView.a
        public boolean l() {
            if (b0.dd(this.a).getVisibility() != 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.b
        public void n() {
            if (b0.Ec(this.a) != null) goto L5;
            return;
        L5:
            if (b0.cd(this.a) == null) goto L9;
            b0.Ec(this.a).R2(b0.cd(this.a).getAvatarPoint());
            return;
        }
    }

    class i implements KTVAudiencePanelView.a {
        final /* synthetic */ b0 a;

        i(b0 r1) {
            this.a = r1;
        }

        public static /* synthetic */ void b(com.yy.hiyo.ktvtool.base.bean.b r0) {
            e(r0);
        }

        private static /* synthetic */ void e(com.yy.hiyo.ktvtool.base.bean.b r0) {
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudiencePanelView.a
        public void a(long r2) {
            if (b0.Ec(this.a) == null) goto L6;
            b0.Ec(this.a).D2(r2);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.b
        public void n() {
            if (b0.Ec(this.a) != null) goto L5;
            return;
        L5:
            if (b0.ed(this.a) == null) goto L11;
            b0.Ec(this.a).R2(b0.ed(this.a).getAvatarPoint());
            if (b0.Ic(this.a) == true) goto L12;
            b0 r0 = this.a;
            b0.Jc(r0, b0.Mc(r0, b0.ed(r0).getAvatarPoint()));
            return;
        L12:
            return;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudiencePanelView.a
        public boolean x() {
            if (b0.Nc(this.a).getVisibility() != 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVAudiencePanelView.a
        public void y() {
            if (b0.Ec(this.a) == null) goto L6;
            b0.Ec(this.a).P2(new c0());
            return;
        }
    }

    class j implements KTVSingerVideoPanelView.a {
        final /* synthetic */ b0 a;

        j(b0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.KTVSingerVideoPanelView.a
        public void g(boolean r2) {
            if (b0.cd(this.a) == null) goto L5;
            b0.cd(this.a).y3(r2);
        L5:
            b0.Ec(this.a).M1(r2);
            if (r2 == false) goto L10;
            b0 r3 = this.a;
            boolean r0 = false;
        L8:
            b0.Tc(r3, r0);
            return;
        L10:
            if (b0.Ec(this.a).o3() == false) goto L12;
        L13:
            r3 = this.a;
            r0 = true;
            goto L8
        L12:
            if (b0.Ec(this.a).d0() == true) goto L13;
        }

        @Override // com.yy.hiyo.ktvtool.panel.view.b
        public void n() {
            if (b0.Ec(this.a) != null) goto L5;
            return;
        L5:
            if (b0.dd(this.a) == null) goto L13;
            b0.Ec(this.a).R2(b0.dd(this.a).getAvatarPoint());
            if (b0.dd(this.a).getVisibility() == 0) goto L9;
            return;
        L9:
            if (b0.Oc(this.a).getVisibility() == 0) goto L15;
            b0.Sc(this.a);
            return;
        L15:
            return;
        }
    }

    public b0(Context r3, String r4) {
        super(r3);
        this.m = "";
        this.E = 10;
        this.G = new e(this);
        this.H = new f(this);
        this.I = new g(this);
        this.f984J = new h(this);
        this.K = new i(this);
        this.L = new j(this);
        this.M = new a(this);
        this.N = new com.yy.base.event.kvo.helper.a(this);
        LayoutInflater.from(r3).inflate(R.layout.layout_panel_container_channel, this);
        this.a = (SVGAImageView) findViewById(R.id.svga_panel_bg);
        this.c = (SVGAImageView) findViewById(R.id.svga_panel_stage);
        this.b = (SVGAImageView) findViewById(R.id.svga_gift);
        this.d = (YYFrameLayout) findViewById(R.id.panel_container);
        this.f = (ViewGroup) findViewById(R.id.control_layout);
        this.g = findViewById(R.id.rlyt_song_list);
        this.h = (TextView) findViewById(R.id.tv_song_list_size);
        this.i = (ImageView) findViewById(R.id.iv_song_lib);
        this.j = findViewById(R.id.iv_skip);
        this.k = findViewById(R.id.iv_audio_effect);
        this.l = (ImageView) findViewById(R.id.iv_video_setting);
        this.s = (KTVSingerVideoPanelView) findViewById(R.id.video_preview_layout);
        this.t = (KTVAudienceVideoPanelView) findViewById(R.id.audience_video_view);
        this.u = (KTVPopularityView) findViewById(R.id.popularGiftLayout);
        this.t.setOperator(this.M);
        this.h.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        this.y = new com.yy.hiyo.ktvtool.panel.utils.b();
        this.g.setOnClickListener(this);
        this.i.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.l.setOnClickListener(this);
        this.u.setOnPopularityListener(new b(this));
        wd();
        vd();
        xd();
        rd();
        sd(r4);
    }

    public static /* synthetic */ void Ac(b0 r0, Boolean r1) {
        r0.Qd(r1);
    }

    public static /* synthetic */ void Bc(com.yy.hiyo.ktvtool.base.bean.b r0) {
        yd(r0);
    }

    private /* synthetic */ void Bd(PackageGiftInfo r2) {
        this.r.setGiftInfo(r2);
    }

    public static /* synthetic */ void Cc(com.yy.hiyo.ktvtool.base.bean.b r0) {
        Pd(r0);
    }

    private static /* synthetic */ void Cd(boolean r1, com.yy.hiyo.ktvtool.base.bean.b r2) {
        r2.f(true);
        r2.g(true);
        r2.h(r1);
        r2.i(false);
    }

    private static /* synthetic */ void Dd(com.yy.hiyo.ktvtool.base.bean.b r1) {
        r1.h(false);
        r1.i(false);
    }

    static /* synthetic */ com.yy.hiyo.ktvtool.panel.j Ec(b0 r0) {
        return r0.v;
    }

    static /* synthetic */ int Fc(b0 r0) {
        return r0.A;
    }

    private static /* synthetic */ void Fd(com.yy.hiyo.ktvtool.base.bean.b r1) {
        r1.h(false);
        r1.i(true);
    }

    private void Fe(boolean r3) {
        if (r3 == false) goto L6;
        this.a.setVisibility(0);
        this.y.b(this.a);
        if (TextUtils.isEmpty(this.m) == true) goto L8;
        this.c.setVisibility(0);
        this.c.A();
        return;
    L8:
        return;
    L6:
        this.a.I();
        this.a.setVisibility(8);
        this.c.I();
        this.c.setVisibility(8);
    }

    private static /* synthetic */ void Gd(boolean r1, com.yy.hiyo.ktvtool.base.bean.b r2) {
        r2.h(false);
        r2.i(r1);
    }

    static /* synthetic */ boolean Ic(b0 r0) {
        return r0.B;
    }

    static /* synthetic */ boolean Jc(b0 r0, boolean r1) {
        r0.B = r1;
        return r1;
    }

    static /* synthetic */ int Kc(b0 r0, int r1) {
        r0.A = r1;
        return r1;
    }

    private static /* synthetic */ void Kd(com.yy.hiyo.ktvtool.base.bean.b r1) {
        r1.f(false);
        r1.g(false);
    }

    private static /* synthetic */ void Ld(com.yy.hiyo.ktvtool.base.bean.b r1) {
        r1.f(false);
        r1.g(false);
        r1.e().g(false);
    }

    static /* synthetic */ boolean Mc(b0 r0, Point r1) {
        return r0.Xd(r1);
    }

    private static /* synthetic */ void Md(com.yy.hiyo.ktvtool.base.bean.b r1) {
        r1.f(true);
        r1.g(true);
        r1.e().h(false);
    }

    static /* synthetic */ KTVAudienceVideoPanelView Nc(b0 r0) {
        return r0.t;
    }

    static /* synthetic */ KTVPopularityView Oc(b0 r0) {
        return r0.u;
    }

    private static /* synthetic */ void Od(com.yy.hiyo.ktvtool.base.bean.b r1) {
        r1.f(true);
        r1.g(true);
        r1.e().g(true);
    }

    private static /* synthetic */ void Pd(com.yy.hiyo.ktvtool.base.bean.b r1) {
        r1.f(true);
        r1.g(true);
        r1.e().g(false);
    }

    private /* synthetic */ void Qd(Boolean r3) {
        PackageGiftInfo r4 = this.D;
        if (r4 != null) goto L5;
    L7:
        com.yy.base.logger.m.l("KTVPanelView", "startCountDown bindData mGiftItemInfo", new Object[0]);
        this.u.Y3();
        PackageGiftInfo r5 = this.C;
    L8:
        hd(r5);
        return;
    L5:
        if (r4.getCount() <= 0) goto L7;
        com.yy.base.logger.m.l("KTVPanelView", "startCountDown bindData mFreeGuideGiftItemInfo", new Object[0]);
        r5 = this.D;
        goto L8
    }

    static /* synthetic */ void Sc(b0 r0) {
        r0.oe();
    }

    static /* synthetic */ void Tc(b0 r0, boolean r1) {
        r0.Fe(r1);
    }

    static /* synthetic */ SVGAImageView Uc(b0 r0) {
        return r0.c;
    }

    static /* synthetic */ KTVGetReadyPanelView Vc(b0 r0) {
        return r0.n;
    }

    private void Vd(com.yy.hiyo.ktvtool.panel.view.a r1, boolean r2) {
        if (r1 == null) goto L5;
        r1.q4(r2);
        return;
    }

    private boolean Xd(Point r5) {
        if (r5.y > 0) goto L5;
    L13:
        return false;
    L5:
        if (getHeight() <= 0) goto L13;
        if (getWidth() <= 0) goto L13;
        if (this.c.getLayoutParams() == null) goto L13;
        float r2 = getHeight() * 0.425f;
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r0).height = getHeight();
        ((ViewGroup.MarginLayoutParams) r0).width = getWidth();
        ((ViewGroup.MarginLayoutParams) r0).topMargin = r5.y - ((int) r2);
        this.c.setLayoutParams(r0);
        com.yy.base.logger.m.l("FTKTVRoomService", "resetStageBgPoint topMargin:" + ((ViewGroup.MarginLayoutParams) r0).topMargin + ",height:" + ((ViewGroup.MarginLayoutParams) r0).height, new Object[0]);
        return true;
    }

    static /* synthetic */ long Yc(b0 r2) {
        return r2.x;
    }

    private void Zd() {
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.f.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r0).height = 0;
        r0.h = this.d.getId();
        r0.k = this.d.getId();
        this.f.setLayoutParams(r0);
    }

    static /* synthetic */ KTVLoadingPanelView ad(b0 r0) {
        return r0.q;
    }

    static /* synthetic */ KTVEndingPanelView bd(b0 r0) {
        return r0.r;
    }

    static /* synthetic */ KTVSingerSingingPanelView cd(b0 r0) {
        return r0.o;
    }

    private void ce() {
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.f.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r0).height = -2;
        r0.h = -1;
        r0.k = this.d.getId();
        this.f.setLayoutParams(r0);
    }

    static /* synthetic */ KTVSingerVideoPanelView dd(b0 r0) {
        return r0.s;
    }

    private void de(KTVRoomSongInfo r8) {
        ue(this.p);
        String r2 = r8.getSongName();
        String r3 = r8.getNick();
        String r4 = r8.getAvatar();
        long r5 = r8.getUid();
        this.p.d0(r2, r3, r4, r5);
        this.v.V0(this);
    }

    static /* synthetic */ KTVAudiencePanelView ed(b0 r0) {
        return r0.p;
    }

    public static /* synthetic */ void gc(com.yy.hiyo.ktvtool.base.bean.b r0) {
        Fd(r0);
    }

    private void gd() {
        if (this.s.getVisibility() != 0) goto L5;
    L12:
        ce();
        return;
    L5:
        if (this.t.getVisibility() == 0) goto L12;
        com.yy.hiyo.ktvtool.panel.view.a r0 = getCurrentPanel();
        if ((r0 instanceof KTVAudiencePanelView) == true) goto L10;
    L11:
        Zd();
        return;
    L10:
        if (((KTVAudiencePanelView) r0).b0() == false) goto L12;
        goto L11
    }

    public static /* synthetic */ void hc(boolean r0, com.yy.hiyo.ktvtool.base.bean.b r1) {
        zd(r0, r1);
    }

    private void hd(PackageGiftInfo r4) {
        if (r4 == null) goto L10;
        this.N.b("kvo_package_gift_info");
        this.N.e("kvo_package_gift_info", r4);
        if (ServiceManagerProxy.getService(com.yy.hiyo.channel.gift.b.class) != null) goto L7;
    L9:
        this.u.W3(r4);
        return;
    L7:
        if (((com.yy.hiyo.channel.gift.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.gift.b.class)).dz() == false) goto L9;
        this.N.b("kvo_package_gift_count");
        this.N.e("kvo_package_gift_count", r4);
        return;
    L10:
        this.u.W3(null);
    }

    private void id() {
        com.yy.base.featurelog.d.a("FTKTVPlayer", "skip song on get ready panel", new Object[0]);
        if (com.yy.appbase.util.v.b("ktv_skip_and_SING_CLICK") == true) goto L5;
        return;
    L5:
        com.yy.hiyo.ktvtool.panel.j r0 = this.v;
        if (r0 == null) goto L18;
        r0.o6();
        if (this.v.t1() == false) goto L13;
        if (this.v.d7() == false) goto L13;
        String r1 = "1&2";
    L16:
        com.yy.hiyo.ktvtool.report.a.o(r1);
        return;
    L13:
        if (this.v.t1() == false) goto L15;
        r1 = "2";
        goto L16
    L15:
        r1 = "1";
        goto L16
    }

    public static /* synthetic */ void jc(com.yy.hiyo.ktvtool.base.bean.b r0) {
        Ld(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void kd(View r2) {
        if (r2 != 0) goto L4;
        return;
    L4:
        if (r2.getVisibility() != 0) goto L10;
        r2.setVisibility(8);
        if ((r2 instanceof com.yy.hiyo.ktvtool.panel.view.a) == false) goto L11;
        ((com.yy.hiyo.ktvtool.panel.view.a) r2).t7();
        return;
    L11:
        return;
    }

    public static /* synthetic */ void lc(com.yy.hiyo.ktvtool.base.bean.b r0) {
        Kd(r0);
    }

    public static /* synthetic */ void mc(com.yy.hiyo.ktvtool.base.bean.b r0) {
        Dd(r0);
    }

    private void od(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.getVisibility() == 0) goto L14;
        r2.setVisibility(0);
        if ((r2 instanceof KTVAudiencePanelView) == false) goto L8;
    L11:
        oe();
        return;
    L8:
        if ((r2 instanceof KTVSingerSingingPanelView) == true) goto L11;
        this.u.setVisibility(8);
        return;
    }

    private void oe() {
        com.yy.hiyo.ktvtool.panel.j r0 = this.v;
        if (r0 == null) goto L5;
        r0.V0(this);
        this.u.X3(this.v.U0());
    L5:
        this.u.setVisibility(0);
    }

    public static /* synthetic */ void pc(boolean r0, com.yy.hiyo.ktvtool.base.bean.b r1) {
        Cd(r0, r1);
    }

    private void pe() {
        this.v.R1(this.z);
    }

    public static /* synthetic */ void qc(boolean r0, com.yy.hiyo.ktvtool.base.bean.b r1) {
        Gd(r0, r1);
    }

    private void rd() {
        if (this.p != null) goto L6;
        KTVAudiencePanelView r1 = new KTVAudiencePanelView(getContext());
        this.p = r1;
        r1.setOpeartionCallback(this.K);
        this.d.addView(this.p);
        this.p.setVisibility(8);
        return;
    }

    private void re(KTVRoomSongInfo r8) {
        ue(this.o);
        String r2 = r8.getSongName();
        String r3 = r8.getNick();
        String r4 = r8.getAvatar();
        long r5 = r8.getUid();
        this.o.w3(r2, r3, r4, r5);
        this.v.V0(this);
    }

    private void sd(String r3) {
        if (this.r != null) goto L6;
        KTVEndingPanelView r1 = new KTVEndingPanelView(getContext());
        this.r = r1;
        r1.setCurrentCid(r3);
        this.d.addView(this.r);
        this.r.setVisibility(8);
        this.r.setOnEndingPanelListner(this.I);
        return;
    }

    public static /* synthetic */ void uc(com.yy.hiyo.ktvtool.base.bean.b r0) {
        Od(r0);
    }

    private void vd() {
        if (this.n != null) goto L6;
        KTVGetReadyPanelView r1 = new KTVGetReadyPanelView(getContext());
        this.n = r1;
        this.d.addView(r1);
        this.n.setVisibility(8);
        this.n.setOnGetReadyPanelListener(this.G);
        return;
    }

    public static /* synthetic */ void wc(com.yy.hiyo.ktvtool.base.bean.b r0) {
        Md(r0);
    }

    private void wd() {
        if (this.q != null) goto L6;
        KTVLoadingPanelView r1 = new KTVLoadingPanelView(getContext());
        this.q = r1;
        this.d.addView(r1);
        this.q.setVisibility(8);
        this.q.setOnLoadinganelListener(this.H);
        return;
    }

    public static /* synthetic */ void xc(b0 r0, PackageGiftInfo r1) {
        r0.Bd(r1);
    }

    private void xd() {
        if (this.o != null) goto L6;
        KTVSingerSingingPanelView r1 = new KTVSingerSingingPanelView(getContext());
        this.o = r1;
        this.d.addView(r1);
        this.o.setVisibility(8);
        this.o.setMSingSongListener(this.f984J);
        return;
    }

    private void xe(boolean r5) {
        if (this.c.getCallback() != null) goto L5;
        this.c.setCallback(new c(this));
    L5:
        if (r5 == true) goto L7;
    L11:
        com.yy.framework.core.ui.svga.i.l(this.c, this.m, new d(this));
        return;
    L7:
        if (com.yy.base.g.a() == 1) goto L11;
        if (this.c.getVisibility() != 0) goto L11;
        com.yy.base.ani.g.d(this.c, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{1.0f, 0.5f, 1.0f})}).setDuration(500).start();
        goto L11
    }

    private static /* synthetic */ void yd(com.yy.hiyo.ktvtool.base.bean.b r1) {
        r1.h(false);
        r1.i(false);
    }

    private static /* synthetic */ void zd(boolean r0, com.yy.hiyo.ktvtool.base.bean.b r1) {
        r1.h(r0);
        r1.i(r0);
    }

    public void Ae(PackageGiftInfo r3) {
        this.C = r3;
        PackageGiftInfo r0 = this.D;
        if (r0 == null) goto L7;
        if (r0 == r3) goto L7;
        com.yy.base.logger.m.l("KTVPanelView", "updateGiftInfo return", new Object[0]);
        return;
    L7:
        hd(r3);
    }

    public void Be(int r8, int r9) {
        if (this.v != null) goto L5;
        return;
    L5:
        long r0 = System.currentTimeMillis();
        if ((r0 - this.w) < 3000) goto L9;
        com.yy.base.featurelog.d.b("FTKTVPlayer", "current time: %s,totalDuration: %s", new Object[]{Integer.valueOf(r8), Integer.valueOf(r9)});
        this.w = r0;
    L9:
        if (this.v.t1() == false) goto L13;
        KTVSingerSingingPanelView r1 = this.o;
        if (r1 == null) goto L17;
        r1.D3(r8, r9);
        return;
    L17:
        return;
    L13:
        KTVAudiencePanelView r2 = this.p;
        if (r2 == null) goto L19;
        r2.m0(r8, r9);
        return;
    }

    public void De(String r4) {
        com.yy.base.logger.m.l("FTKTVRoomService", "updatePanelResource: " + r4, new Object[0]);
        KTVAudiencePanelView r0 = this.p;
        if (r0 == null) goto L6;
        r0.j0(r4);
        return;
    }

    public void Ee(com.yy.hiyo.ktvtool.base.bean.e r4) {
        this.u.X3(r4);
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.a() != null) goto L12;
        if (TextUtils.isEmpty(this.m) == true) goto L29;
        this.c.setVisibility(8);
        this.m = "";
        return;
    L29:
        return;
    L12:
        if (p1.k(this.m, r4.a().magic_resources) == false) goto L14;
        return;
    L14:
        if (p1.k(this.m, r4.a().magic_resources_low) == true) goto L31;
        boolean r0 = !TextUtils.isEmpty(this.m);
        if (com.yy.base.g.a() == 1) goto L19;
    L21:
        String r5 = r4.a().magic_resources;
    L22:
        this.m = r5;
        if (this.t.getVisibility() != 0) goto L25;
    L27:
        xe(r0);
        return;
    L25:
        if (this.s.getVisibility() == 0) goto L27;
        this.c.setVisibility(0);
        goto L27
    L19:
        if (TextUtils.isEmpty(r4.a().magic_resources_low) == true) goto L21;
        r5 = r4.a().magic_resources_low;
        goto L22
    }

    public void Sd(String r2) {
        com.yy.hiyo.ktvtool.panel.j r0 = this.v;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.t1() == false) goto L10;
        KTVSingerSingingPanelView r1 = this.o;
        if (r1 == null) goto L12;
        r1.v3(r2);
        return;
    L12:
        return;
    L10:
        this.p.c0(r2);
    }

    public void Ud() {
        KTVPopularityView r0 = this.u;
        if (r0 == null) goto L5;
        r0.c4();
    L5:
        KTVEndingPanelView r1 = this.r;
        if (r1 == null) goto L9;
        r1.L3();
        return;
    }

    public void Wd(PackageGiftInfo r1) {
        Ae(r1);
    }

    public void be(int r2, boolean r3) {
        if (r2 != (-1)) goto L6;
        this.n.setSelectSongPolicy(r3);
        return;
    }

    public void destroy() {
        SVGAImageView r0 = this.a;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        SVGAImageView r1 = this.c;
        if (r1 == null) goto L8;
        r1.setCallback(null);
        this.c.I();
    L8:
        KTVPopularityView r2 = this.u;
        if (r2 == null) goto L11;
        r2.destroy();
    L11:
        this.D = null;
        this.C = null;
        this.E = 0;
        this.F = 0;
        this.b.I();
        this.p.destroy();
        this.o.destroy();
        KTVEndingPanelView r3 = this.r;
        if (r3 == null) goto L15;
        r3.destroy();
        return;
    }

    public void ee(boolean r3, KTVRoomSongInfo r4) {
        com.yy.base.featurelog.d.a("FTKTVPlayer", "show ending panel isSinger=%s", new Object[]{Boolean.valueOf(r3)});
        this.r.setKTVRoomSongInfo(r4);
        this.v.V0(new r(this));
        ue(this.r);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.isSinger() == false) goto L9;
        com.yy.hiyo.ktvtool.report.a.n(this.v.d7(), this.v.O8());
        return;
    }

    public void fe(boolean r12, final boolean r13, boolean r14, KTVRoomSongInfo r15) {
        com.yy.base.featurelog.d.a("FTKTVPlayer", "show get ready panel", new Object[0]);
        ue(this.n);
        this.n.W3(r12, r14);
        String r3 = r15.getSongName();
        String r4 = r15.getNick();
        String r5 = r15.getAvatar();
        String r6 = r15.getComposer();
        String r7 = r15.getSongWriter();
        this.n.M3(r3, r4, r5, r6, r7, this.v.I0(), r15.getUid());
        this.x = System.currentTimeMillis();
        com.yy.hiyo.ktvtool.report.a.x();
        this.v.P2(new x(r13));
        oe();
        this.n.Y3(false);
    }

    public void ge(long r2, long r4) {
        KTVGetReadyPanelView r0 = this.n;
        if (r0 == null) goto L6;
        r0.V3(r2, r4);
        return;
    }

    public com.yy.hiyo.ktvtool.panel.view.a getCurrentPanel() {
        int r0 = 0;
    L4:
        if (r0 >= this.d.getChildCount()) goto L11;
        KeyEvent.Callback r1 = this.d.getChildAt(r0);
        if ((r1 instanceof com.yy.hiyo.ktvtool.panel.view.a) == false) goto L10;
        com.yy.hiyo.ktvtool.panel.view.a r2 = (com.yy.hiyo.ktvtool.panel.view.a) r1;
        if (r2.isShowing() == false) goto L10;
        return r2;
    L10:
        r0 = r0 + 1;
        goto L4
    L11:
        return null;
    }

    public com.yy.hiyo.channel.cbase.module.ktv.live.d getKtvLiveView() {
        return this.s;
    }

    public View getKtvPanelView() {
        return this;
    }

    public com.yy.hiyo.channel.cbase.module.ktv.live.f getKtvPlayView() {
        return this.t;
    }

    @Override // com.yy.hiyo.ktvtool.panel.d
    public List<View> getScrollViews() {
        return Arrays.asList(new View[]{this.f, this.u});
    }

    public KTVSingerSingingPanelView getSingerSingingPanelView() {
        return this.o;
    }

    public KTVSingerVideoPanelView getSingerVideoPanelView() {
        return this.s;
    }

    public View getSongLibView() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void he(boolean r4) {
        com.yy.base.featurelog.d.a("FTKTVPlayer", "show loading panel", new Object[0]);
        ue(this.q);
        KTVLoadingPanelView r0 = this.q;
        if (r0 == null) goto L6;
        r0.setCloseVisible(r4);
        return;
    }

    public void i5(String r3, com.yy.hiyo.ktvtool.panel.b r4) {
        this.y.c(this.b, r3, r4);
    }

    public void ie(boolean r4, boolean r5) {
        com.yy.base.featurelog.d.a("FTKTVPlayer", "show no song panel", new Object[0]);
        ue(this.n);
        this.n.T3(r4, r5);
        this.v.P2(new o());
        com.yy.hiyo.ktvtool.report.a.E();
        this.u.setVisibility(8);
        this.n.Y3(true);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N.d((KTVRoomServices) this.v.k().b().a());
        this.N.d(this.v.k().b().a().getCurrentKTVRoomData().getRoleInfo());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.rlyt_song_list) goto L8;
        com.yy.hiyo.ktvtool.panel.j r4 = this.v;
        if (r4 == null) goto L27;
        r4.i7();
        com.yy.hiyo.ktvtool.report.a.G("4");
        return;
    L27:
        return;
    L8:
        if (r3.getId() != R.id.iv_song_lib) goto L13;
        com.yy.hiyo.ktvtool.panel.j r5 = this.v;
        if (r5 == null) goto L29;
        r5.A7();
        com.yy.hiyo.ktvtool.report.a.F("2");
        return;
    L29:
        return;
    L13:
        if (r3.getId() != R.id.iv_skip) goto L16;
        id();
        return;
    L16:
        if (r3.getId() != R.id.iv_video_setting) goto L24;
        com.yy.hiyo.ktvtool.base.bean.b r6 = this.v.S0();
        if (r6.e().d() == false) goto L21;
        this.v.P1(r6.e().c());
        return;
    L21:
        if (com.yy.base.utils.xml.a.e(700) == true) goto L33;
        this.t.u3();
        return;
    L33:
        return;
    L24:
        if (r3.getId() != R.id.iv_audio_effect) goto L35;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.r0();
        pe();
        return;
    }

    @KvoMethodAnnotation(name = "closeKTVPolicy", sourceClass = KTVRoleInfo.class, thread = 1)
    public void onCloseKTVPolicyChanged(com.yy.base.event.kvo.b r6) {
        boolean r2 = false;
        com.yy.base.logger.m.l("FTKTVRoomService", "onCloseKTVPolicyChanged oldValue: %s , newValue: %s", new Object[]{r6.p(), r6.o()});
        if (((Integer) r6.n(0)).intValue() != 1) goto L5;
        r2 = true;
    L5:
        KTVLoadingPanelView r7 = this.q;
        if (r7 == null) goto L8;
        r7.setCloseVisible(r2);
    L8:
        KTVGetReadyPanelView r8 = this.n;
        if (r8 == null) goto L12;
        r8.setCloseVisible(r2);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.N.a();
    }

    @KvoMethodAnnotation(name = "kvo_package_gift_count", sourceClass = PackageGiftInfo.class, thread = 1)
    public void onGiftCountChanged(com.yy.base.event.kvo.b r8) {
        com.yy.base.logger.m.l("KTVPanelView", "onGiftCountChanged oldValue: %s , newValue: %s", new Object[]{r8.p(), r8.o()});
        PackageGiftInfo r9 = (PackageGiftInfo) r8.t();
        this.u.W3(r9);
        KTVEndingPanelView r0 = this.r;
        if (r0 == null) goto L6;
        r0.setGiftInfo(r9);
    L6:
        if (r9.getCount() <= 0) goto L8;
    L10:
        this.F = r9.getCount();
        return;
    L8:
        if (this.F == r9.getCount()) goto L10;
        com.yy.base.logger.m.l("KTVPanelView", "onGiftCountChanged req getGiftInfo", new Object[0]);
        this.D = null;
        this.E = 0;
        this.v.V0(this);
        goto L10
    }

    @KvoMethodAnnotation(name = "kvo_package_gift_info", sourceClass = PackageGiftInfo.class, thread = 1)
    public void onGiftInfoChanged(com.yy.base.event.kvo.b r9) {
        PackageGiftInfo r10 = (PackageGiftInfo) r9.t();
        Object[] r0 = new Object[2];
        r0[0] = Integer.valueOf(r10.getPropId());
        if (r10.getGiftItemInfo() != null) goto L5;
        boolean r1 = true;
    L6:
        r0[1] = Boolean.valueOf(r1);
        com.yy.base.logger.m.l("KTVPanelView", "onGiftInfoChanged newValue: %s, getGiftItemInfo null %s", r0);
        if (r10.getGiftItemInfo() == null) goto L16;
        this.u.W3(r10);
        if (this.E <= 0) goto L17;
        PackageGiftInfo r2 = this.D;
        if (r2 != null) goto L13;
        return;
    L13:
        if (r2.getPropId() != r10.getPropId()) goto L19;
        com.yy.base.logger.m.l("KTVPanelView", "startCountDown getGiftInfo %s", new Object[]{Integer.valueOf(r10.getPropId())});
        we(r10, this.E);
        return;
    L19:
        return;
    L17:
        return;
    L16:
        return;
    L5:
        r1 = false;
        goto L6
    }

    @KvoMethodAnnotation(name = "mKTVRoomSongInfoList", sourceClass = KTVRoomServices.class)
    public void onKTVRoomSongListChanged(com.yy.base.event.kvo.b r4) {
        com.yy.base.featurelog.d.b("FTKTVRoomService", "onKTVRoomSongListChanged", new Object[0]);
        List<KTVRoomSongInfo> r5 = ((KTVRoomServices) r4.t()).getKTVRoomSongInfoList();
        if (com.yy.base.utils.r.f(r5) == true) goto L6;
        int r6 = r5.size();
        this.h.setText(r6 + "");
        return;
    }

    @KvoMethodAnnotation(name = "pauseSongPolicy", sourceClass = KTVRoleInfo.class, thread = 1)
    public void onPauseSongPolicyChanged(com.yy.base.event.kvo.b r6) {
        boolean r2 = false;
        com.yy.base.logger.m.l("FTKTVRoomService", "onPauseSongPolicyChanged oldValue: %s , newValue: %s", new Object[]{r6.p(), r6.o()});
        if (((Integer) r6.n(0)).intValue() != 1) goto L5;
        r2 = true;
    L5:
        this.z = r2;
    }

    @Override // com.yy.base.callback.a
    public /* bridge */ /* synthetic */ void onResponse(PackageGiftInfo r1) {
        Wd(r1);
    }

    @KvoMethodAnnotation(name = "cutSongPolicy", sourceClass = KTVRoleInfo.class, thread = 1)
    public void onSkipSongPolicyChanged(com.yy.base.event.kvo.b r6) {
        final boolean r2 = false;
        com.yy.base.logger.m.l("FTKTVRoomService", "onSkipSongPolicyChanged oldValue: %s , newValue: %s", new Object[]{r6.p(), r6.o()});
        if (this.n != null) goto L5;
        return;
    L5:
        if (((Integer) r6.n(0)).intValue() != 1) goto L8;
        r2 = true;
    L8:
        if (com.yy.base.utils.r.f(this.v.k().b().a().getKTVRoomSongInfoList()) == false) goto L10;
        com.yy.hiyo.ktvtool.panel.j r7 = this.v;
        com.yy.hiyo.ktvtool.panel.a r0 = new y();
    L11:
        r7.P2(r0);
        return;
    L10:
        r7 = this.v;
        r0 = new z(r2);
        goto L11
    }

    public boolean pd() {
        com.yy.hiyo.ktvtool.panel.j r0 = this.v;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (this.p != null) goto L8;
        return false;
    L8:
        if (r0.t1() == false) goto L12;
        return this.o.t3();
    L12:
        return this.p.Y();
    }

    public void q4(boolean r2) {
        Vd(this.n, r2);
        Vd(this.p, r2);
        Vd(this.o, r2);
        Vd(this.r, r2);
    }

    public void qd(boolean r2) {
        com.yy.hiyo.ktvtool.panel.j r0 = this.v;
        if (r0 == null) goto L6;
        r0.i1(r2);
        return;
    }

    public void se(boolean r4, KTVRoomSongInfo r5, final boolean r6) {
        com.yy.base.featurelog.d.a("FTKTVPlayer", "show singing panel", new Object[0]);
        KTVEndingPanelView r0 = this.r;
        if (r0 != null) goto L5;
    L6:
        if (r4 == false) goto L8;
        re(r5);
        this.v.P2(new a0());
    L9:
        Fe(true);
        return;
    L8:
        this.v.P2(new p(r6));
        de(r5);
        goto L9
    L5:
        if (r0.isShowing() == false) goto L6;
    }

    /* JADX INFO: renamed from: setPresenter, reason: avoid collision after fix types in other method */
    public void setPresenter2(com.yy.hiyo.ktvtool.panel.c r2) {
        com.yy.hiyo.ktvtool.panel.j r3 = (com.yy.hiyo.ktvtool.panel.j) r2;
        this.v = r3;
        this.s.setPanelPresenter(r3);
        this.s.setSingerVideoCallback(this.L);
    }

    @Override // com.yy.appbase.basecontract.b
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.ktvtool.panel.c r1) {
        setPresenter2(r1);
    }

    public void ue(View r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (this.v == null) goto L73;
        KTVEndingPanelView r0 = this.r;
        if (r0 == null) goto L13;
        if (r6 == r0) goto L13;
        if (r0.isShowing() == false) goto L13;
        return;
    L13:
        if (r6.equals(this.q) == false) goto L17;
        this.v.P2(new s());
        if (this.q.getVisibility() != 8) goto L19;
        this.q.mc(this.v.t1(), this.v.d0());
        od(this.q);
    L19:
        if (r6.equals(this.n) == false) goto L23;
        this.v.P2(new t());
        if (this.n.getVisibility() != 8) goto L25;
        this.n.O3(this.v.t1(), this.v.d0());
        od(this.n);
    L25:
        if (this.v.t1() == false) goto L27;
    L33:
        kd(this.p);
    L34:
        boolean r2 = false;
        if (this.v.t1() == true) goto L37;
    L41:
        kd(this.o);
        this.v.j1();
        Fe(false);
        if (r6 != this.r) goto L44;
    L45:
        this.m = "";
    L47:
        if (r6.equals(this.r) == false) goto L55;
        this.v.P2(new w());
        if (this.r.getVisibility() != 8) goto L54;
        this.r.M3(this.v.t1(), this.v.d0());
        com.yy.hiyo.ktvtool.panel.j r7 = this.v;
        if (r7 == null) goto L53;
        this.r.setShareAndSaveShow(r7.p1());
    L53:
        od(this.r);
    L54:
        com.yy.hiyo.ktvtool.report.a.v(this.v.d7(), this.v.t1(), this.v.O8());
    L56:
        com.yy.hiyo.ktvtool.panel.j r8 = this.v;
        if (r8 != null) goto L59;
        return;
    L59:
        if (r8.k() != null) goto L61;
    L63:
        boolean r9 = false;
    L64:
        KTVSettingPanelView.setHasHeadset(r9);
        KTVAudioSettingPanelView.a r10 = KTVAudioSettingPanelView.F;
        if (this.v.k() != null) goto L67;
    L69:
        r10.a(r2);
        return;
    L67:
        if (this.v.k().b().a().hasHeadset() == false) goto L69;
        r2 = true;
        goto L69
    L61:
        if (this.v.k().b().a().hasHeadset() == false) goto L63;
        r9 = true;
        goto L64
    L55:
        kd(this.r);
        goto L56
    L44:
        if (r6 != this.n) goto L47;
    L37:
        if (r6.equals(this.o) == false) goto L41;
        this.v.P2(new v());
        if (this.o.getVisibility() != 8) goto L47;
        this.o.z3(this.v.t1(), this.v.d0());
        od(this.o);
        goto L47
    L27:
        if (r6.equals(this.p) == false) goto L33;
        this.v.P2(new u());
        KTVAudiencePanelView r1 = this.p;
        if (r1 == null) goto L34;
        if (r1.getVisibility() != 8) goto L34;
        this.p.g0(this.v.t1(), this.v.d0());
        od(this.p);
        goto L34
    L23:
        kd(this.n);
        goto L25
    L17:
        kd(this.q);
        goto L19
    }

    public void we(PackageGiftInfo r3, long r4) {
        if (r3 == null) goto L9;
        this.D = r3;
        if (r3.getGiftItemInfo() != null) goto L7;
        com.yy.base.logger.m.l("KTVPanelView", "startCountDown return", new Object[0]);
        this.E = r4;
        return;
    L7:
        this.E = 0;
        this.u.i4(r3, r4, new q(this));
        return;
    }

    public void ze(com.yy.hiyo.ktvtool.base.bean.b r6) {
        View r0 = this.j;
        if (r6.c() == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        View r2 = this.k;
        if (r6.d() == false) goto L9;
        int r3 = 0;
    L10:
        r2.setVisibility(r3);
        ImageView r4 = this.i;
        if (r6.a() == false) goto L13;
        int r5 = 0;
    L14:
        r4.setVisibility(r5);
        if (r6.a() == false) goto L17;
        this.v.L0();
    L17:
        View r7 = this.g;
        if (r6.b() == false) goto L20;
        int r8 = 0;
    L21:
        r7.setVisibility(r8);
        boolean r9 = true;
        if (r6.e().d() == true) goto L24;
        ImageView r10 = this.l;
        if (r6.e().b() == false) goto L37;
        int r11 = 0;
    L38:
        r10.setVisibility(r11);
    L39:
        ImageView r12 = this.l;
        if (r6.e().d() == false) goto L42;
        int r13 = R.drawable.selector_voice_room_video_scheme;
    L43:
        r12.setImageResource(r13);
        this.l.setSelected(r6.e().c());
        if (r6.a() == false) goto L46;
    L55:
        ViewGroup r14 = this.f;
        if (r9 == false) goto L58;
        int r15 = 0;
    L59:
        r14.setVisibility(r15);
        if (r6.c() == true) goto L62;
    L70:
        KTVGetReadyPanelView r16 = this.n;
        if (r9 == false) goto L76;
        if (r16 == null) goto L81;
        int r17 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int r18 = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f.measure(r18, r17);
        this.n.setPaddingRelative(this.f.getMeasuredWidth(), 0, 0, 0);
        KTVEndingPanelView r19 = this.r;
        if (r19 == null) goto L81;
        r19.setPaddingRelative(this.f.getMeasuredWidth(), 0, 0, 0);
    L81:
        gd();
        return;
    L76:
        if (r16 == null) goto L78;
        r16.setPaddingRelative(0, 0, 0, 0);
    L78:
        KTVEndingPanelView r20 = this.r;
        if (r20 == null) goto L81;
        r20.setPaddingRelative(0, 0, 0, 0);
        goto L81
    L62:
        if (r6.d() == false) goto L70;
        if (this.v.o3() == false) goto L66;
    L69:
        this.j.setVisibility(8);
        this.k.setVisibility(0);
        goto L70
    L66:
        if (this.v.d0() == true) goto L69;
        this.j.setVisibility(0);
        this.k.setVisibility(8);
        goto L70
    L58:
        r15 = 8;
        goto L59
    L46:
        if (r6.b() == true) goto L55;
        if (r6.c() == true) goto L55;
        if (r6.d() == true) goto L55;
        if (r6.e().b() == true) goto L55;
        r9 = false;
        goto L55
    L42:
        r13 = R.drawable.selector_voice_room_audience_video_scheme;
        goto L43
    L37:
        r11 = 8;
        goto L38
    L24:
        if (r6.e().b() == true) goto L26;
    L28:
        boolean r21 = false;
    L29:
        ImageView r22 = this.l;
        if (r21 == false) goto L32;
        int r23 = 0;
    L33:
        r22.setVisibility(r23);
        goto L39
    L32:
        r23 = 8;
        goto L33
    L26:
        if (r6.e().a() == false) goto L28;
        r21 = true;
        goto L29
    L20:
        r8 = 8;
        goto L21
    L13:
        r5 = 8;
        goto L14
    L9:
        r3 = 8;
        goto L10
    L5:
        r1 = 8;
        goto L6
    }
}
