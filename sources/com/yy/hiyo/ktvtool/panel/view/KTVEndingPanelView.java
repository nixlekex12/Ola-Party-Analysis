package com.yy.hiyo.ktvtool.panel.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ProgressBar;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.w6;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.ktvtool.base.bean.KTVPopularityData;
import com.yy.hiyo.ktvtool.base.widget.KtvMedalView;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.weight.image.CircleImageView;
import java.util.Calendar;
import net.ihago.ktv.srv.popularity.PopLevelAwardConfig;
import net.ihago.ktv.srv.popularity.PopLevelInfo;
import net.ihago.ktv.srv.popularity.RoomPopStageInfo;

/* JADX INFO: loaded from: classes8.dex */
public class KTVEndingPanelView extends YYConstraintLayout implements com.yy.hiyo.ktvtool.panel.view.a, View.OnClickListener {
    private YYImageView A;
    private YYTextView B;
    private c C;
    private KTVRoomSongInfo D;
    private AnimatorSet E;
    private int F;
    private PackageGiftInfo G;
    private boolean H;
    private com.yy.base.event.kvo.helper.a I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private String f986J;
    private boolean K;
    private Runnable L;
    private YYTextView d;
    private SVGAImageView f;
    private View g;
    private YYTextView h;
    private YYTextView i;
    private CircleImageView j;
    private YYLinearLayout k;
    private YYTextView l;
    private YYTextView m;
    private RecycleImageView n;
    private RecycleImageView o;
    private YYTextView p;
    private View q;
    private View r;
    private KtvMedalView s;
    private View t;
    private CircleImageView u;
    private YYTextView v;
    private YYTextView w;
    private ProgressBar x;
    private YYTextView y;
    private YYImageView z;

    class a implements Runnable {
        final /* synthetic */ KTVEndingPanelView a;

        a(KTVEndingPanelView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KTVEndingPanelView.u3(this.a) > 0) goto L8;
            KTVEndingPanelView.w3(this.a, false);
            if (KTVEndingPanelView.y3(this.a) == null) goto L10;
            KTVEndingPanelView.y3(this.a).d();
            return;
        L10:
            return;
        L8:
            KTVEndingPanelView.z3(this.a).setText(x0.l(R.string.tips_ktv_ending_coundown, new Object[]{Integer.valueOf(KTVEndingPanelView.u3(this.a))}));
            KTVEndingPanelView.v3(this.a);
            com.yy.base.taskexecutor.u.X(KTVEndingPanelView.B3(this.a), 1000);
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ KTVEndingPanelView a;

        b(KTVEndingPanelView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r1) {
            if (KTVEndingPanelView.C3(this.a) == null) goto L6;
            KTVEndingPanelView.C3(this.a).A();
            return;
        }
    }

    public interface c extends com.yy.hiyo.ktvtool.panel.view.b {
        void a(long r1);

        void c();

        void d();

        void p();

        void t();

        void v(KTVRoomSongInfo r1, GiftItemInfo r2);

        void w();
    }

    public KTVEndingPanelView(Context r2) {
        this(r2, null);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public KTVEndingPanelView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.I = new com.yy.base.event.kvo.helper.a(this);
        this.f986J = "";
        this.K = false;
        this.L = new a(this);
        LayoutInflater.from(r3).inflate(R.layout.layout_ktv_ending_panel_channel, this, true);
        this.g = findViewById(R.id.normal_ending_layout);
        this.d = (YYTextView) findViewById(R.id.tv_countdown);
        this.h = (YYTextView) findViewById(R.id.tv_song_name);
        this.i = (YYTextView) findViewById(R.id.tv_nick);
        this.j = (CircleImageView) findViewById(R.id.civ_avatar);
        this.k = (YYLinearLayout) findViewById(R.id.layout_guide);
        this.f = (SVGAImageView) findViewById(R.id.svga_clap);
        this.r = findViewById(R.id.layout_share_container);
        this.m = (YYTextView) findViewById(R.id.btn_song_share);
        this.q = findViewById(R.id.giftLayout);
        this.n = (RecycleImageView) findViewById(R.id.giftIv);
        this.p = (YYTextView) findViewById(R.id.giftTv);
        this.o = (RecycleImageView) findViewById(R.id.emojiDiamondImg);
        View r5 = findViewById(R.id.level_ending_layout);
        this.t = r5;
        r5.setVisibility(8);
        this.u = (CircleImageView) findViewById(R.id.iv_avatar);
        this.v = (YYTextView) findViewById(R.id.tv_current_level);
        this.w = (YYTextView) findViewById(R.id.tv_next_level);
        this.x = (ProgressBar) findViewById(R.id.ktv_end_progress);
        this.y = (YYTextView) findViewById(R.id.tv_round_value);
        this.B = (YYTextView) findViewById(R.id.tv_ktv_progress);
        this.A = (YYImageView) findViewById(R.id.iv_share);
        this.z = (YYImageView) findViewById(R.id.iv_download);
        this.s = (KtvMedalView) findViewById(R.id.view_ktv_medal);
        this.m.setOnClickListener(this);
        this.A.setOnClickListener(this);
        this.z.setOnClickListener(this);
        this.j.setOnClickListener(this);
        setBackgroundResource(R.drawable.shape_ktv_panel_bg);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (D3() == false) goto L6;
        YYTextView r6 = (YYTextView) findViewById(R.id.btn_song_save);
        this.l = r6;
        r6.setVisibility(0);
        this.l.setOnTouchListener(new j(this));
        return;
    }

    static /* synthetic */ Runnable B3(KTVEndingPanelView r0) {
        return r0.L;
    }

    static /* synthetic */ SVGAImageView C3(KTVEndingPanelView r0) {
        return r0.f;
    }

    private boolean D3() {
        w6 r0 = (w6) UnifyConfig.INSTANCE.getConfigData(BssCode.KTV_WORKS_SAVE_ENTRANCE);
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.a() != null) goto L7;
        return false;
    L7:
        if (r0.a().a() == false) goto L13;
        return true;
    L13:
        return false;
    }

    private /* synthetic */ boolean H3(View r3, MotionEvent r4) {
        if (r4.getAction() != 0) goto L6;
        this.l.setAlpha(0.6f);
    L6:
        if (r4.getAction() != 3) goto L9;
        this.l.setAlpha(1.0f);
    L9:
        if (r4.getAction() != 1) goto L15;
        this.l.setAlpha(1.0f);
        if (this.C == null) goto L15;
        if (com.yy.appbase.util.v.b("ktv_works_save_click") == false) goto L15;
        this.C.p();
    L15:
        return true;
    }

    private /* synthetic */ void J3() {
        c r0 = this.C;
        if (r0 == null) goto L6;
        r0.n();
        return;
    }

    private /* synthetic */ void K3() {
        this.C.n();
    }

    private void N3() {
        KTVRoomSongInfo r1 = this.D;
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.isSinger() == false) goto L35;
        KTVPopularityData r2 = ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().W2(this.f986J);
        if (r2.getSingEndVersion().b() == this.D.getUid()) goto L10;
        return;
    L10:
        if (p1.k(r2.getSingEndVersion().a(), this.D.getSongId()) == false) goto L36;
        RoomPopStageInfo r3 = r2.getStageInfo().get(r2.getStageInfoKey(this.D.getUid(), this.D.getSongId()));
        if (r3 != null) goto L15;
        return;
    L15:
        if (r3.stage_value.longValue() <= 0) goto L37;
        PopLevelInfo r4 = r2.getLevelInfo().get(Long.valueOf(this.D.getUid()));
        if (r4 != null) goto L20;
        return;
    L20:
        this.t.setVisibility(0);
        this.g.setVisibility(8);
        c r5 = this.C;
        if (r5 == null) goto L23;
        r5.t();
        post(new k(this));
    L23:
        this.s.U(r4.level.intValue(), r4.uid.longValue());
        this.v.setText(String.format(x0.k(R.string.user_level_lv_prefix), new Object[]{r4.level}));
        if (((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().h(r4.level.intValue() + 1) != null) goto L26;
        this.w.setVisibility(8);
    L27:
        this.y.setText("+" + r3.stage_value);
        com.yy.base.imageloader.g.U(this.u, this.D.getAvatar() + x1.s(75), x0.e(R.drawable.profile_default_header));
        PopLevelAwardConfig r0 = ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().h(r4.level.intValue());
        if (r0 != null) goto L30;
        return;
    L30:
        this.x.setProgress((int) ((r4.score.floatValue() / r0.score.longValue()) * 100.0f));
        this.B.setText(p1.o("%d/%d", new Object[]{r4.score, r0.score}));
        return;
    L26:
        this.w.setVisibility(0);
        this.w.setText(String.format(x0.k(R.string.user_level_lv_prefix), new Object[]{Integer.valueOf(r4.level.intValue() + 1)}));
        goto L27
    L37:
        return;
    L36:
        return;
    }

    private void O3() {
        DyResLoader.a.k(this.f, com.yy.hiyo.ktvtool.a.d, new b(this));
    }

    private void P3() {
        if (this.E != null) goto L5;
        AnimatorSet r0 = com.yy.base.ani.f.a();
        this.E = r0;
        com.yy.base.ani.a.c(r0, this.k, "");
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.k, "translationY", new float[]{0.0f, 15.0f, 0.0f, -15.0f, 0.0f});
        r1.setDuration(2000);
        r1.setInterpolator(new LinearInterpolator());
        r1.setRepeatCount(-1);
        PropertyValuesHolder r3 = PropertyValuesHolder.ofFloat("alpha", new float[]{0.0f, 1.0f});
        PropertyValuesHolder r4 = PropertyValuesHolder.ofFloat("scaleX", new float[]{0.0f, 1.0f});
        PropertyValuesHolder r5 = PropertyValuesHolder.ofFloat("scaleY", new float[]{0.0f, 1.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.d(this.k, new PropertyValuesHolder[]{r3, r4, r5});
        r2.setDuration(500);
        this.E.play(r1).with(r2);
    L5:
        this.E.start();
        this.k.setVisibility(0);
        c r6 = this.C;
        if (r6 == null) goto L9;
        r6.w();
        return;
    }

    public static /* synthetic */ void r3(KTVEndingPanelView r0) {
        r0.J3();
    }

    public static /* synthetic */ void s3(KTVEndingPanelView r0) {
        r0.K3();
    }

    public static /* synthetic */ boolean t3(KTVEndingPanelView r0, View r1, MotionEvent r2) {
        return r0.H3(r1, r2);
    }

    static /* synthetic */ int u3(KTVEndingPanelView r0) {
        return r0.F;
    }

    static /* synthetic */ int v3(KTVEndingPanelView r2) {
        int r0 = r2.F;
        r2.F = r0 - 1;
        return r0;
    }

    static /* synthetic */ boolean w3(KTVEndingPanelView r0, boolean r1) {
        r0.H = r1;
        return r1;
    }

    static /* synthetic */ c y3(KTVEndingPanelView r0) {
        return r0.C;
    }

    static /* synthetic */ YYTextView z3(KTVEndingPanelView r0) {
        return r0.d;
    }

    public void L3() {
        this.K = true;
        setGiftInfo(this.G);
    }

    public void M3(boolean r6, boolean r7) {
        if (this.D != null) goto L6;
        com.yy.base.featurelog.d.a("FTKTVPlayer", "show KTVEndingPanelView songInfo=null", new Object[0]);
        return;
    L6:
        this.H = true;
        if (ServiceManagerProxy.d() != null) goto L9;
    L11:
        this.t.setVisibility(8);
        this.g.setVisibility(0);
        N3();
        if (this.D.isSinger() == false) goto L14;
        this.k.setVisibility(8);
        this.q.setVisibility(8);
        this.r.setVisibility(0);
    L25:
        this.h.setText(this.D.getSongName());
        this.i.setText(p1.v(R.string.tips_ktv_ending_singer, new Object[]{com.yy.appbase.util.x.b(this.D.getNick(), 9)}));
        com.yy.base.imageloader.g.U(this.j, this.D.getAvatar() + x1.s(75), x0.e(R.drawable.profile_default_header));
        this.F = 10;
        com.yy.base.taskexecutor.u.W(this.L);
        if (this.C == null) goto L29;
        post(new l(this));
        return;
    L29:
        return;
    L14:
        this.r.setVisibility(8);
        if (this.q.getTag() == null) goto L17;
        this.q.setVisibility(0);
    L18:
        String r2 = d1.p("key_ktv_ending_gift_guide", "");
        String r3 = com.yy.base.utils.m.c(Calendar.getInstance().getTime(), "yyyy-MM-dd");
        if (p1.k(r2, r3) == false) goto L21;
    L23:
        this.k.setVisibility(8);
    L24:
        O3();
        goto L25
    L21:
        if (this.q.getTag() == null) goto L23;
        P3();
        d1.y("key_ktv_ending_gift_guide", r3);
        goto L24
    L17:
        this.q.setVisibility(8);
        goto L18
    L9:
        if (ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class) == null) goto L11;
        ((com.yy.hiyo.game.service.e) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class)).play("ktv_song_ending_show");
        goto L11
    }

    public void destroy() {
        this.I.a();
        this.K = false;
        this.G = null;
        com.yy.base.taskexecutor.u.Y(this.L);
        this.C = null;
    }

    @Nullable
    public Point getAvatarPoint() {
        int[] r0 = new int[2];
        if (this.t.getVisibility() != 0) goto L5;
        com.yy.weight.f r1 = com.yy.weight.f.a;
        CircleImageView r3 = this.u;
    L6:
        r1.a(r3, false, r0);
        return new Point(r0[0], r0[1]);
    L5:
        r1 = com.yy.weight.f.a;
        r3 = this.j;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public boolean isShowing() {
        return this.H;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.btn_song_share) goto L5;
    L28:
        c r4 = this.C;
        if (r4 == null) goto L42;
        r4.c();
        return;
    L42:
        return;
    L5:
        if (r3.getId() == R.id.iv_share) goto L28;
        if (r3.getId() != R.id.giftLayout) goto L17;
        if (this.C != null) goto L12;
        return;
    L12:
        if ((r3.getTag() instanceof GiftItemInfo) == false) goto L33;
        KTVRoomSongInfo r0 = this.D;
        if (r0 == null) goto L34;
        this.C.v(r0, (GiftItemInfo) r3.getTag());
        return;
    L34:
        return;
    L33:
        return;
    L17:
        if (r3.getId() != R.id.civ_avatar) goto L24;
        c r5 = this.C;
        if (r5 == null) goto L36;
        KTVRoomSongInfo r1 = this.D;
        if (r1 == null) goto L37;
        r5.a(r1.getUid());
        return;
    L37:
        return;
    L36:
        return;
    L24:
        if (r3.getId() != R.id.iv_download) goto L39;
        c r6 = this.C;
        if (r6 == null) goto L40;
        r6.p();
        return;
    L40:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_singEnd", sourceClass = KTVPopularityData.class, thread = 1)
    public void onKtvEndingNotify(com.yy.base.event.kvo.b r6) {
        if ((r6.o() instanceof com.yy.hiyo.ktvtool.base.bean.j) == false) goto L11;
        com.yy.hiyo.ktvtool.base.bean.j r7 = (com.yy.hiyo.ktvtool.base.bean.j) r6.o();
        if (r7.b() > 0) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r7.a()) == true) goto L13;
        N3();
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void q4(boolean r1) {
    }

    public void setCurrentCid(String r3) {
        this.f986J = r3;
        this.I.d(((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg().W2(r3));
    }

    public void setGiftInfo(@Nullable PackageGiftInfo r5) {
        this.G = r5;
        if (r5 != null) goto L5;
    L14:
        this.q.setTag(null);
        this.q.setOnClickListener(null);
        this.q.setVisibility(8);
        return;
    L5:
        if (r5.getGiftItemInfo() == null) goto L14;
        if (this.K == false) goto L14;
        this.q.setTag(r5.getGiftItemInfo());
        com.yy.base.imageloader.g.Q(this.n, r5.getGiftItemInfo().getStaticIcon() + x1.s(75));
        if (r5.getCount() <= 0) goto L12;
        this.o.setVisibility(8);
        YYTextView r0 = this.p;
        String r6 = "x" + r5.getCount();
    L13:
        r0.setText(r6);
        this.q.setOnClickListener(this);
        return;
    L12:
        this.o.setVisibility(0);
        r0 = this.p;
        r6 = String.valueOf(com.yy.hiyo.wallet.base.revenue.gift.c.o(r5.getGiftItemInfo()));
        goto L13
    }

    public void setKTVRoomSongInfo(KTVRoomSongInfo r1) {
        this.D = r1;
    }

    public void setOnEndingPanelListner(c r1) {
        this.C = r1;
    }

    public void setShareAndSaveShow(boolean r3) {
        if (this.r != null) goto L5;
        return;
    L5:
        KTVRoomSongInfo r0 = this.D;
        if (r0 != null) goto L8;
    L14:
        com.yy.base.logger.m.l("KTVEndingPanelView", "setShareAndSaveShow is not singer", new Object[0]);
        return;
    L8:
        if (r0.isSinger() == false) goto L14;
        if (r3 == false) goto L12;
        this.r.setVisibility(0);
        return;
    L12:
        this.r.setVisibility(8);
        O3();
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void t7() {
        this.F = 0;
        this.H = false;
        com.yy.base.taskexecutor.u.Y(this.L);
        AnimatorSet r0 = this.E;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }
}
