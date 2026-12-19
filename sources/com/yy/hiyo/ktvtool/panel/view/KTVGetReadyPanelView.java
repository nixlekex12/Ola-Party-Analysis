package com.yy.hiyo.ktvtool.panel.view;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.ads.AdError;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.w6;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.ktvtool.widget.KTVPanelButton;
import com.yy.weight.FixCrashViewFlipper;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class KTVGetReadyPanelView extends YYConstraintLayout implements View.OnClickListener, com.yy.hiyo.ktvtool.panel.view.a {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private long E;
    private Context F;
    private e G;
    private Runnable H;
    private Runnable I;
    private ImageView d;
    private FrameLayout f;
    private TextView g;
    private CircleImageView h;
    private TextView i;
    private LinearLayout j;
    private KTVPanelButton k;
    private View l;
    private LinearLayout m;
    private ProgressBar n;
    private TextView o;
    private FixCrashViewFlipper p;
    private View q;
    private View r;
    private TextView s;
    private View t;
    private CheckBox u;
    private ImageView v;
    private YYSvgaImageView w;
    private YYView x;
    private final int y;
    private boolean z;

    class a implements Runnable {
        final /* synthetic */ KTVGetReadyPanelView a;

        a(KTVGetReadyPanelView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KTVGetReadyPanelView.v3(this.a) == null) goto L6;
            KTVGetReadyPanelView.v3(this.a).setFlipInterval(1000);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ KTVGetReadyPanelView a;

        b(KTVGetReadyPanelView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KTVGetReadyPanelView.v3(this.a) == null) goto L6;
            KTVGetReadyPanelView.v3(this.a).stopFlipping();
            return;
        }
    }

    class c implements h0 {
        final /* synthetic */ View a;
        final /* synthetic */ KTVGetReadyPanelView b;

        c(KTVGetReadyPanelView r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            if (KTVGetReadyPanelView.w3(this.b) == null) goto L6;
            KTVGetReadyPanelView.w3(this.b).f(this.a);
            return;
        }
    }

    class d implements com.yy.appbase.common.b<Long, String> {
        final /* synthetic */ KTVGetReadyPanelView a;

        class a implements Runnable {
            final /* synthetic */ Long a;
            final /* synthetic */ d b;

            a(d r1, Long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                int r1 = 0;
                if (KTVGetReadyPanelView.y3(this.b.a) != null) goto L7;
                com.yy.base.logger.m.l("KTVGetReadyPanelView", "loadKtvWorksBtnState mKtvWorksBtn null", new Object[0]);
                return;
            L7:
                if (this.a.longValue() <= 0) goto L9;
                ImageView r0 = KTVGetReadyPanelView.y3(this.b.a);
            L10:
                r0.setVisibility(r1);
                return;
            L9:
                r0 = KTVGetReadyPanelView.y3(this.b.a);
                r1 = 8;
                goto L10
            }
        }

        class b implements Runnable {
            final /* synthetic */ d a;

            b(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (KTVGetReadyPanelView.y3(this.a.a) != null) goto L5;
                return;
            L5:
                KTVGetReadyPanelView.y3(this.a.a).setVisibility(8);
            }
        }

        d(KTVGetReadyPanelView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void a(String r1) {
            b(r1);
        }

        public void b(String r3) {
            com.yy.base.logger.m.l("KTVGetReadyPanelView", "loadKtvWorksBtnState error: " + r3, new Object[0]);
            com.yy.base.taskexecutor.u.W(new b(this));
        }

        public void c(Long r4) {
            com.yy.base.logger.m.l("KTVGetReadyPanelView", "loadKtvWorksBtnState data: " + r4, new Object[0]);
            com.yy.base.taskexecutor.u.W(new a(this, r4));
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void onSuccess(Long r1) {
            c(r1);
        }
    }

    public interface e extends com.yy.hiyo.ktvtool.panel.view.b {
        void a(long r1);

        void f(View r1);

        boolean h();

        void j(View r1);

        void m(boolean r1);

        void q();

        void s(View r1, boolean r2);

        boolean z();
    }

    public KTVGetReadyPanelView(Context r2) {
        this(r2, null);
        this.F = r2;
    }

    public KTVGetReadyPanelView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.y = w0.d(52.0f);
        this.H = new a(this);
        this.I = new b(this);
        LayoutInflater.from(r2).inflate(R.layout.layout_ktv_get_ready_panel_channel, this, true);
        Q3();
        this.d = (ImageView) findViewById(R.id.iv_close_panel);
        this.h = (CircleImageView) findViewById(R.id.civ_avatar);
        this.i = (TextView) findViewById(R.id.tv_nick);
        this.j = (LinearLayout) findViewById(R.id.llyt_no_song);
        this.k = (KTVPanelButton) findViewById(R.id.btn_panel);
        this.l = findViewById(R.id.audience_tip_layout);
        this.f = (FrameLayout) findViewById(R.id.layout_get_ready_avatar);
        this.g = (TextView) findViewById(R.id.tv_next_tip);
        this.m = (LinearLayout) findViewById(R.id.ll_ktv_progress);
        this.n = (ProgressBar) findViewById(R.id.ktv_progress_bar);
        this.o = (TextView) findViewById(R.id.tv_ktv_progress);
        this.p = (FixCrashViewFlipper) findViewById(R.id.view_flipper);
        this.q = findViewById(R.id.mIconInfoSinger);
        this.r = findViewById(R.id.mIconInfoMusic);
        this.s = (TextView) findViewById(R.id.tv_song_name);
        this.t = findViewById(R.id.ll_record);
        this.u = (CheckBox) findViewById(R.id.cb_record);
        this.v = (ImageView) findViewById(R.id.iv_ktv_works);
        this.w = (YYSvgaImageView) findViewById(R.id.svga_stage_persent);
        this.x = (YYView) findViewById(R.id.iv_ktv_ready_end_barrier);
        this.w.setOnClickListener(this);
        this.v.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.h.setOnClickListener(this);
        this.u.setOnCheckedChangeListener(new n(this));
    }

    private YYTextView B3(String r3) {
        YYTextView r0 = new YYTextView(this.F);
        r0.setGravity(16);
        r0.setTextSize(12.0f);
        r0.setIncludeFontPadding(false);
        r0.setSingleLine(true);
        r0.setTextColor(-1);
        r0.setTypeface(Typeface.DEFAULT_BOLD);
        r0.setText(r3);
        r0.setLayoutParams(new ConstraintLayout.LayoutParams(-2, -2));
        return r0;
    }

    private boolean C3() {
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

    private /* synthetic */ void D3(CompoundButton r3, boolean r4) {
        com.yy.base.logger.m.l("check box", "ischeck : %s", new Object[]{Boolean.valueOf(r4)});
        e r5 = this.G;
        if (r5 == null) goto L6;
        r5.m(r4);
    L6:
        if (r4 == false) goto L8;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20033151");
        String r0 = "record_guide_select_click";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r6.p("function_id", r0));
        return;
    L8:
        r6 = com.yy.yylite.commonbase.hiido.a.o().d("20033151");
        r0 = "record_guide_no_select_click";
        goto L9
    }

    private /* synthetic */ void H3() {
        this.G.n();
    }

    private /* synthetic */ void J3(boolean r7) {
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.f.getLayoutParams();
        boolean r1 = true;
        int r2 = 0;
        if (r7 == false) goto L10;
        if (this.k.getVisibility() == 0) goto L10;
        if (((ViewGroup.MarginLayoutParams) r0).bottomMargin != 0) goto L12;
    L13:
        r1 = false;
    L14:
        if (r1 == false) goto L22;
        this.f.setLayoutParams(r0);
        if (getVisibility() != 0) goto L23;
        if (r7 == true) goto L19;
        return;
    L19:
        if (this.G == null) goto L25;
        post(new p(this));
        return;
    L25:
        return;
    L23:
        return;
    L22:
        return;
    L12:
        ((ViewGroup.MarginLayoutParams) r0).bottomMargin = r2;
    L10:
        if (((ViewGroup.MarginLayoutParams) r0).bottomMargin == w0.d(12.0f)) goto L13;
        r2 = w0.d(12.0f);
        goto L12
    }

    private /* synthetic */ void K3() {
        this.G.n();
    }

    private void L3() {
        com.yy.base.logger.m.l("KTVGetReadyPanelView", "loadKtvWorksBtnState", new Object[0]);
        if (C3() == true) goto L6;
        com.yy.base.logger.m.l("KTVGetReadyPanelView", "isKtvWorksEntranceShow false", new Object[0]);
        return;
    L6:
        com.yy.hiyo.ktvtool.model.record.l.a.p(new d(this));
    }

    private void N3(ArrayList<String> r5) {
        P3();
        Iterator<String> r0 = r5.iterator();
    L4:
        if (r0.hasNext() == false) goto L7;
        String r1 = r0.next();
        this.p.addView(B3(r1));
        goto L4
    L7:
        if (r5.size() != 3) goto L11;
        this.p.startFlipping();
        this.p.postDelayed(this.H, 1000);
        FixCrashViewFlipper r6 = this.p;
        Runnable r2 = this.I;
        long r3 = CrashConfig.DEFAULT_ANR_WATCHDOG_INTERVAL;
    L9:
        r6.postDelayed(r2, r3);
        return;
    L11:
        if (r5.size() != 2) goto L15;
        this.p.startFlipping();
        this.p.postDelayed(this.H, 1000);
        r6 = this.p;
        r2 = this.I;
        r3 = 3500;
        goto L9
    }

    private void Q3() {
        setBackground(x0.e(R.drawable.shape_ktv_panel_bg));
    }

    private void R3(boolean r4) {
        this.j.setVisibility(8);
        this.w.setVisibility(8);
        this.d.setVisibility(8);
        this.k.setVisibility(8);
        this.m.setVisibility(8);
        setUpSongInfoVisible(true);
        this.l.setVisibility(0);
        if (r4 == false) goto L13;
        LinearLayout r5 = this.m;
        if (r5 == null) goto L7;
        r5.setVisibility(0);
    L7:
        ProgressBar r6 = this.n;
        if (r6 == null) goto L10;
        r6.setProgress(0);
    L10:
        TextView r7 = this.o;
        if (r7 == null) goto L14;
        r7.setText(x0.k(R.string.short_tips_ktv_download_hint));
    L14:
        this.t.setVisibility(8);
        return;
    L13:
        this.k.mc();
        goto L14
    }

    private void S3(boolean r4) {
        this.d.setVisibility(8);
        setUpSongInfoVisible(false);
        this.l.setVisibility(8);
        this.g.setVisibility(8);
        this.m.setVisibility(8);
        this.j.setVisibility(0);
        this.w.setVisibility(0);
        this.k.setVisibility(0);
        this.k.jc();
        if (r4 == false) goto L6;
        this.d.setVisibility(0);
        return;
    }

    private void X3(boolean r4) {
        this.j.setVisibility(8);
        this.w.setVisibility(8);
        this.d.setVisibility(8);
        this.l.setVisibility(8);
        this.m.setVisibility(8);
        this.g.setVisibility(0);
        setUpSongInfoVisible(true);
        this.k.setVisibility(0);
        if (r4 == false) goto L13;
        this.k.setVisibility(8);
        LinearLayout r5 = this.m;
        if (r5 == null) goto L7;
        r5.setVisibility(0);
    L7:
        ProgressBar r6 = this.n;
        if (r6 == null) goto L10;
        r6.setProgress(0);
    L10:
        TextView r7 = this.o;
        if (r7 == null) goto L14;
        r7.setText(x0.k(R.string.short_tips_ktv_download_hint));
    L14:
        e r8 = this.G;
        if (r8 != null) goto L17;
    L22:
        this.t.setVisibility(8);
        return;
    L17:
        if (r8.z() == false) goto L22;
        this.t.setVisibility(0);
        e r9 = this.G;
        if (r9 == null) goto L21;
        r9.m(r9.h());
    L21:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033151").p("function_id", "record_guide_show"));
        return;
    L13:
        this.k.setVisibility(0);
        this.k.mc();
        goto L14
    }

    public static /* synthetic */ void r3(KTVGetReadyPanelView r0) {
        r0.H3();
    }

    public static /* synthetic */ void s3(KTVGetReadyPanelView r0) {
        r0.K3();
    }

    private void setUpSongInfoVisible(final boolean r3) {
        if (r3 == true) goto L4;
        int r0 = 8;
    L5:
        this.f.setVisibility(r0);
        this.r.setVisibility(r0);
        this.q.setVisibility(r0);
        this.i.setVisibility(r0);
        this.s.setVisibility(r0);
        post(new m(this, r3));
        return;
    L4:
        r0 = 0;
        goto L5
    }

    public static /* synthetic */ void t3(KTVGetReadyPanelView r0, CompoundButton r1, boolean r2) {
        r0.D3(r1, r2);
    }

    public static /* synthetic */ void u3(KTVGetReadyPanelView r0, boolean r1) {
        r0.J3(r1);
    }

    static /* synthetic */ FixCrashViewFlipper v3(KTVGetReadyPanelView r0) {
        return r0.p;
    }

    static /* synthetic */ e w3(KTVGetReadyPanelView r0) {
        return r0.G;
    }

    static /* synthetic */ ImageView y3(KTVGetReadyPanelView r0) {
        return r0.v;
    }

    private void z3(View r4) {
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).x(new f0.e().c(true).e(x0.k(R.string.short_tips_close_prepare)).d(new c(this, r4)).a());
    }

    public void M3(String r1, String r2, String r3, String r4, String r5, boolean r6, long r7) {
        this.E = r7;
        ArrayList<String> r8 = new ArrayList();
        this.s.setText(r1);
        r8.add(r1);
        if (r6 == true) goto L5;
    L10:
        N3(r8);
        this.i.setText(r2);
        com.yy.base.imageloader.g.R(this.h, r3 + x1.s(75), R.drawable.icon_default_photo);
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L8;
        r8.add(x0.k(R.string.title_ktv_composer) + ": " + r4);
    L8:
        if (TextUtils.isEmpty(r5) == true) goto L10;
        r8.add(x0.k(R.string.title_ktv_song_writer) + ": " + r5);
        goto L10
    }

    public void O3(boolean r1, boolean r2) {
        this.z = true;
        setAlpha(1.0f);
        this.f.setScaleX(1.0f);
        this.f.setScaleY(1.0f);
    }

    public void P3() {
        FixCrashViewFlipper r0 = this.p;
        if (r0 == null) goto L6;
        r0.removeAllViews();
        this.p.removeCallbacks(this.H);
        this.p.removeCallbacks(this.I);
        this.p.stopFlipping();
        this.p.setAnimateFirstView(false);
        this.p.setFlipInterval(AdError.SERVER_ERROR_CODE);
        return;
    }

    public void T3(boolean r3, boolean r4) {
        this.A = false;
        this.B = false;
        this.D = false;
        this.C = r3;
        S3(r4);
        this.t.setVisibility(8);
        L3();
        DyResLoader.a.m(this.w, com.yy.hiyo.ktvtool.a.f, true);
    }

    public void V3(long r7, long r9) {
        if (r7 != 0) goto L6;
        com.yy.base.logger.m.l("KTVProgress", "total:%s", new Object[]{0});
        return;
    L6:
        int r8 = (int) ((r9 / r7) * 100.0f);
        ProgressBar r10 = this.n;
        if (r10 == null) goto L9;
        r10.setProgress(r8);
    L9:
        com.yy.base.logger.m.l("KTVProgress", "progress:%s", new Object[]{Integer.valueOf(r8)});
        TextView r11 = this.o;
        if (r11 == null) goto L13;
        r11.setText(x0.l(R.string.short_tips_ktv_download, new Object[]{Integer.valueOf(r8)}));
        return;
    }

    public void W3(boolean r2, boolean r3) {
        this.A = true;
        this.B = r2;
        this.C = false;
        this.D = r3;
        if (r2 == false) goto L5;
        X3(r3);
    L6:
        L3();
        if (this.G == null) goto L10;
        post(new o(this));
        return;
    L10:
        return;
    L5:
        R3(r3);
        goto L6
    }

    public void Y3(boolean r3) {
        if ((this.x.getTag() instanceof Boolean) == true) goto L5;
    L7:
        this.x.setTag(Boolean.valueOf(r3));
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.x.getLayoutParams();
        if (r3 == false) goto L10;
        int r4 = 0;
    L11:
        ((ViewGroup.MarginLayoutParams) r0).rightMargin = r4;
        ((ViewGroup.MarginLayoutParams) r0).leftMargin = r4;
        this.x.setLayoutParams(r0);
        return;
    L10:
        r4 = this.y;
        goto L11
    L5:
        if (((Boolean) this.x.getTag()).booleanValue() != r3) goto L7;
    }

    public Point getAvatarPoint() {
        int[] r0 = new int[2];
        com.yy.weight.f.a.a(this.h, false, r0);
        return new Point(r0[0], r0[1]);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public boolean isShowing() {
        return this.z;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r6) {
        int r0 = r6.getId();
        if (r0 != R.id.iv_close_panel) goto L6;
        z3(r6);
        return;
    L6:
        if (r0 != R.id.btn_panel) goto L21;
        if (this.A == true) goto L10;
        e r1 = this.G;
        if (r1 == null) goto L40;
        r1.s(r6, this.C);
        return;
    L40:
        return;
    L10:
        if (this.D == false) goto L13;
        return;
    L13:
        if (this.B == false) goto L37;
        e r2 = this.G;
        if (r2 == null) goto L38;
        r2.j(r6);
        return;
    L38:
        return;
    L37:
        return;
    L21:
        if (r0 != R.id.iv_ktv_works) goto L24;
        com.yy.framework.core.v.r().a(com.yy.appbase.a.d.s0);
        com.yy.hiyo.ktvtool.report.a.h("1");
        return;
    L24:
        if (r0 != R.id.civ_avatar) goto L31;
        e r7 = this.G;
        if (r7 == null) goto L43;
        long r3 = this.E;
        if (r3 <= 0) goto L44;
        r7.a(r3);
        return;
    L44:
        return;
    L43:
        return;
    L31:
        if (r0 != R.id.svga_stage_persent) goto L46;
        e r8 = this.G;
        if (r8 == null) goto L47;
        r8.q();
        return;
    L47:
        return;
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void q4(boolean r1) {
    }

    public void setCloseVisible(boolean r2) {
        ImageView r0 = this.d;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public void setOnGetReadyPanelListener(e r1) {
        this.G = r1;
    }

    public void setSelectSongPolicy(boolean r1) {
        if (r1 == false) goto L6;
        KTVPanelButton r2 = this.k;
        if (r2 == null) goto L10;
        r2.jc();
        return;
    L10:
        return;
    L6:
        KTVPanelButton r3 = this.k;
        if (r3 == null) goto L12;
        r3.lc();
        return;
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void t7() {
        this.z = false;
        this.k.gc();
    }
}
