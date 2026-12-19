package com.yy.hiyo.gamelist.home.adapter.item.coingame;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.Group;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.coins.base.CoinActivityInfo;
import com.yy.hiyo.gamelist.home.adapter.module.coinnew.CarouselData;
import com.yy.weight.image.CircleImageView;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class c extends YYConstraintLayout implements View.OnClickListener, com.scwang.smartrefresh.layout.listener.d, BaseQuickAdapter.OnItemClickListener {
    private RecycleImageView A;
    private YYImageView B;
    private YYTextView C;
    private Group D;
    private RecycleImageView E;
    private YYImageView F;
    private YYTextView G;
    private Group H;
    private RecycleImageView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private YYImageView f967J;
    private YYTextView K;
    private HomeCoinGameAdapter L;
    private GridLayoutManager M;
    private List<CoinGameItemData> N;
    private Map<Integer, Long> O;
    private int P;
    private int Q;
    private Runnable R;
    private Runnable S;
    private int d;
    private String f;
    private Context g;
    private YYImageView h;
    private com.yy.hiyo.gamelist.home.adapter.item.coingame.d i;
    private CommonStatusLayout j;
    private RecyclerView k;
    private YYTextView l;
    private YYImageView m;
    private List<CarouselData> n;
    private Group o;
    private TextSwitcher p;
    private CircleImageView q;
    private CircleImageView r;
    private FrameLayout s;
    private YYTextView t;
    private int u;
    private YYTextView v;
    private AppBarLayout w;
    private YYTextView x;
    private Toolbar y;
    private Group z;

    class a extends RecyclerView.q {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NonNull RecyclerView r1, int r2) {
            super.onScrollStateChanged(r1, r2);
            if (r2 != 0) goto L6;
            c.r3(this.a, false);
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NonNull RecyclerView r1, int r2, int r3) {
            super.onScrolled(r1, r2, r3);
        }
    }

    class b implements ViewSwitcher.ViewFactory {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.widget.ViewSwitcher.ViewFactory
        public View makeView() {
            YYTextView r0 = new YYTextView(c.s3(this.a));
            r0.setTextColor(x0.b(R.color.white));
            r0.setTextSize(2, 10.0f);
            r0.setSingleLine(true);
            r0.setEllipsize(TextUtils.TruncateAt.END);
            return r0;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.coingame.c$c, reason: collision with other inner class name */
    class C1884c implements AppBarLayout.OnOffsetChangedListener {
        final /* synthetic */ c a;

        C1884c(c r1) {
            this.a = r1;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(AppBarLayout r4, int r5) {
            if (r4 == null) goto L13;
            float r0 = 1.0f - ((Math.abs(r5 * 1.0f) / r4.getTotalScrollRange()) * 5.0f);
            if (r0 > 0.0f) goto L7;
            r0 = 0.0f;
        L7:
            c.w3(this.a).setAlpha(r0);
            c.y3(this.a).setAlpha(r0);
            double r6 = r0;
            YYTextView r7 = c.z3(this.a);
            if (r6 >= 0.2d) goto L10;
            r7.setVisibility(0);
            Toolbar r8 = c.B3(this.a);
            int r9 = R.color.coins_game_bg_color;
        L11:
            r8.setBackground(x0.e(r9));
            return;
        L10:
            r7.setVisibility(8);
            r8 = c.B3(this.a);
            r9 = R.color.transparent;
            goto L11
        }
    }

    class d implements Runnable {
        final /* synthetic */ c a;

        d(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.r3(this.a, true);
        }
    }

    class e implements Runnable {
        final /* synthetic */ c a;

        e(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.C3(this.a) != null) goto L5;
            return;
        L5:
            if (c.C3(this.a).size() > 0) goto L7;
            return;
        L7:
            if (c.D3(this.a) < c.C3(this.a).size()) goto L9;
            c.H3(this.a, 0);
        L9:
            c r0 = this.a;
            c.K3(r0, c.D3(r0));
            c.L3(this.a).setText(((CarouselData) c.C3(this.a).get(c.D3(this.a))).getInfoText());
            c.J3(this.a);
            u.Z(c.t3(this.a));
            u.X(c.t3(this.a), 3000);
        }
    }

    class f implements Runnable {
        final /* synthetic */ c a;

        f(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.u3(this.a) == null) goto L6;
            c.u3(this.a).showError();
            CoordinatorLayout.d r0 = (CoordinatorLayout.d) c.u3(this.a).getLayoutParams();
            ((ViewGroup.MarginLayoutParams) r0).height = -1;
            c.u3(this.a).setLayoutParams(r0);
            return;
        }
    }

    class g extends RecyclerView.l {
        int a;
        int b;
        int c;
        final /* synthetic */ c d;

        g(c r1) {
            this.d = r1;
            this.a = w0.d(1.0f);
            this.b = w0.d(5.0f);
            this.c = w0.d(10.0f);
        }

        private boolean b(int r1, int r2, int r3) {
            if (r1 == 0) goto L8;
            if (r1 == 1) goto L9;
            return false;
        L9:
            return true;
        L8:
            return true;
        }

        private boolean d(int r2, int r3, int r4) {
            if (r2 != (r4 - 1)) goto L5;
        L9:
            return true;
        L5:
            if (r2 != (r4 - 2)) goto L8;
            if (r3 == 0) goto L9;
        L8:
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NonNull Rect r5, @NonNull View r6, @NonNull RecyclerView r7, @NonNull RecyclerView.x r8) {
            GridLayoutManager.LayoutParams r9 = (GridLayoutManager.LayoutParams) r6.getLayoutParams();
            int r10 = r7.getChildAdapterPosition(r6);
            int r11 = r9.c();
            boolean r12 = e0.i();
            int r0 = 0;
            if (r11 != 0) goto L10;
            if (r12 == false) goto L6;
            int r1 = 0;
        L7:
            if (r12 == false) goto L9;
        L8:
            int r13 = this.c;
        L15:
            int r2 = c.v3(this.d).getItemCount();
            if (d(r10, r11, r2) == false) goto L18;
            int r3 = this.c;
        L20:
            if (b(r10, r11, r2) == false) goto L22;
            r0 = this.b;
        L22:
            r5.set(r1, r0, r13, r3);
            return;
        L18:
            r3 = 0;
        L9:
            r13 = 0;
            goto L15
        L6:
            r1 = this.c;
            goto L7
        L10:
            if (r12 == false) goto L12;
            r1 = this.c;
        L13:
            if (r12 == false) goto L8;
        L12:
            r1 = 0;
            goto L13
        }
    }

    public c(Context r2, String r3, com.yy.hiyo.gamelist.home.adapter.item.coingame.d r4) {
        super(r2);
        this.N = new ArrayList();
        this.O = new HashMap();
        this.P = -1;
        this.Q = -1;
        this.R = new e(this);
        this.S = new f(this);
        this.i = r4;
        this.g = r2;
        this.f = r3;
        O3();
        V3();
    }

    static /* synthetic */ Toolbar B3(c r0) {
        return r0.y;
    }

    static /* synthetic */ List C3(c r0) {
        return r0.n;
    }

    static /* synthetic */ int D3(c r0) {
        return r0.u;
    }

    static /* synthetic */ int H3(c r0, int r1) {
        r0.u = r1;
        return r1;
    }

    static /* synthetic */ int J3(c r2) {
        int r0 = r2.u;
        r2.u = r0 + 1;
        return r0;
    }

    static /* synthetic */ void K3(c r0, int r1) {
        r0.W3(r1);
    }

    static /* synthetic */ TextSwitcher L3(c r0) {
        return r0.p;
    }

    private void O3() {
        m.l("HomeCoinGamePage", "createView", new Object[0]);
        View.inflate(this.g, R.layout.layout_home_page_more_coins_game, this);
        this.h = (YYImageView) findViewById(R.id.ivCoinsGameBack);
        this.v = (YYTextView) findViewById(R.id.tvCompletedRate);
        this.x = (YYTextView) findViewById(R.id.topBarTitleTv);
        this.y = (Toolbar) findViewById(R.id.toolBar);
        YYTextView r0 = (YYTextView) findViewById(R.id.tvCoinsGameTitle);
        this.t = r0;
        r0.setTypeface(FontUtils.b(FontUtils.FontType.HagoTitle));
        YYTextView r1 = (YYTextView) findViewById(R.id.tvCoinsCount);
        this.l = r1;
        r1.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
        this.m = (YYImageView) findViewById(R.id.ivCoinsGameDailySignBg);
        this.z = (Group) findViewById(R.id.groupActivityLeft);
        this.A = (RecycleImageView) findViewById(R.id.ivLipsTick);
        this.B = (YYImageView) findViewById(R.id.ivLipsTickStand);
        this.C = (YYTextView) findViewById(R.id.tvLeftTask);
        this.D = (Group) findViewById(R.id.groupActivityMiddle);
        this.E = (RecycleImageView) findViewById(R.id.ivLuckNum);
        this.F = (YYImageView) findViewById(R.id.ivLuckNumStand);
        this.G = (YYTextView) findViewById(R.id.tvMidTask);
        this.H = (Group) findViewById(R.id.groupActivityRight);
        this.I = (RecycleImageView) findViewById(R.id.ivMall);
        this.f967J = (YYImageView) findViewById(R.id.ivMallStand);
        this.K = (YYTextView) findViewById(R.id.tvRightTask);
        this.o = (Group) findViewById(R.id.gpCarousel);
        this.p = (TextSwitcher) findViewById(R.id.tsCarousel);
        this.q = (CircleImageView) findViewById(R.id.cvCarouselHead);
        this.r = (CircleImageView) findViewById(R.id.cvCarouselHead1);
        this.s = (FrameLayout) findViewById(R.id.flCarouselHead);
        this.h.setOnClickListener(this);
        this.l.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.A.setOnClickListener(this);
        this.B.setOnClickListener(this);
        this.C.setOnClickListener(this);
        this.E.setOnClickListener(this);
        this.F.setOnClickListener(this);
        this.G.setOnClickListener(this);
        this.I.setOnClickListener(this);
        this.f967J.setOnClickListener(this);
        this.K.setOnClickListener(this);
        this.j = (CommonStatusLayout) findViewById(R.id.csl_status);
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
        this.j.showNetworkError();
        CoordinatorLayout.d r2 = (CoordinatorLayout.d) this.j.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r2).height = -1;
        this.j.setLayoutParams(r2);
    L6:
        this.k = new YYRecyclerView(getContext(), "HomeCoinGamePage");
        GridLayoutManager r3 = new GridLayoutManager(getContext(), 2);
        this.M = r3;
        this.k.setLayoutManager(r3);
        this.j.addView(this.k);
        HomeCoinGameAdapter r4 = new HomeCoinGameAdapter(this.N);
        this.L = r4;
        this.k.setAdapter(r4);
        this.k.addItemDecoration(new g(this));
        this.k.addOnScrollListener(new a(this));
        this.L.notifyDataSetChanged();
        this.L.setOnItemClickListener(this);
        T3();
        this.w = (AppBarLayout) findViewById(R.id.appbarLayout);
        return;
    L5:
        showLoading();
        goto L6
    }

    public static String Q3(long r1) {
        return s0.a.c(r1);
    }

    private void R3(int r4) {
        if (this.N.size() <= r4) goto L9;
        CoinGameItemData r0 = this.N.get(r4);
        Message r1 = Message.obtain();
        r1.obj = r0.itemId;
        com.yy.hiyo.gamelist.base.service.a r2 = (com.yy.hiyo.gamelist.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.a.class);
        if (r2 == null) goto L7;
        r2.vL(r1);
    L7:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "content_click").p("topentrance_gid", this.f).p("gid", this.N.get(r4).getGid()).p("row_id", String.valueOf(r4)));
        return;
    }

    private void S3(Group r2, RecycleImageView r3, TextView r4, CoinActivityInfo r5) {
        r2.setVisibility(0);
        r2.setTag(r5);
        if (TextUtils.isEmpty(r5.getCoverUrl()) == true) goto L5;
        com.yy.base.imageloader.g.Q(r3, r5.getCoverUrl());
    L5:
        r4.setText(r5.getActivityName());
    }

    private void V3() {
        this.w.addOnOffsetChangedListener(new C1884c(this));
    }

    private void W3(int r7) {
        Animation r0 = AnimationUtils.loadAnimation(this.g, R.anim.in_animation);
        Animation r1 = AnimationUtils.loadAnimation(this.g, R.anim.out_animation);
        if ((this.d % 2) != 0) goto L5;
        this.q.startAnimation(r1);
        this.r.startAnimation(r0);
        this.q.setVisibility(4);
        this.r.setVisibility(0);
        CircleImageView r2 = this.r;
        StringBuilder r3 = new StringBuilder();
    L6:
        r3.append(this.n.get(r7).getHeadUrl());
        r3.append(x1.q(20, 20));
        com.yy.base.imageloader.g.Q(r2, r3.toString());
        int r8 = this.d + 1;
        this.d = r8;
        if (r8 < 100) goto L10;
        this.d = 0;
        return;
    L10:
        return;
    L5:
        this.r.startAnimation(r1);
        this.q.startAnimation(r0);
        this.q.setVisibility(0);
        this.r.setVisibility(4);
        r2 = this.q;
        r3 = new StringBuilder();
        goto L6
    }

    static /* synthetic */ void r3(c r0, boolean r1) {
        r0.t0(r1);
    }

    static /* synthetic */ Context s3(c r0) {
        return r0.g;
    }

    private void t0(boolean r11) {
        GridLayoutManager r0 = this.M;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r11 == false) goto L8;
        this.P = -1;
        this.Q = -1;
    L8:
        int r12 = r0.findFirstCompletelyVisibleItemPosition();
        int r1 = this.M.findLastCompletelyVisibleItemPosition();
        int r2 = this.P;
        if (r2 == (-1)) goto L25;
        int r4 = this.Q;
        if (r4 == (-1)) goto L25;
        if ((r12 - r2) <= 0) goto L19;
        if (r12 > r4) goto L25;
        int r5 = r4 + 1;
    L26:
        int r3 = r1;
    L27:
        this.P = r12;
        this.Q = r1;
        m.l("HomeCoinGamePage", "contentEventReport mRecyclerView firstIndex: " + r12 + " lastIndex: " + r1, new Object[0]);
        if (this.N.size() <= r3) goto L38;
        if (r3 < r5) goto L42;
        if (r5 < 0) goto L43;
    L31:
        if (r5 > r3) goto L44;
        if (this.O.get(Integer.valueOf(r5)) != null) goto L35;
    L36:
        m.l("HomeCoinGamePage", "contentEventReport index:" + r5, new Object[0]);
        this.O.put(Integer.valueOf(r5), Long.valueOf(System.currentTimeMillis()));
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "content_show").p("topentrance_gid", this.f).p("gid", this.N.get(r5).getGid()).p("row_id", String.valueOf(r5)).p("if_coin", String.valueOf(1)).p("page_level", String.valueOf(2)).p("cube_type", String.valueOf(1)));
    L37:
        r5 = r5 + 1;
        goto L31
    L35:
        if ((System.currentTimeMillis() - this.O.get(Integer.valueOf(r5)).longValue()) <= 1000) goto L37;
    L44:
        return;
    L43:
        return;
    L42:
        return;
    L38:
        return;
    L19:
        if ((r2 - r12) <= 0) goto L24;
        if (r2 >= r1) goto L22;
        r3 = r2 - 1;
    L23:
        r5 = r12;
        goto L27
    L22:
        r3 = r1;
        goto L23
    L24:
        return;
    L25:
        r5 = r12;
        goto L26
    }

    static /* synthetic */ Runnable t3(c r0) {
        return r0.R;
    }

    static /* synthetic */ CommonStatusLayout u3(c r0) {
        return r0.j;
    }

    static /* synthetic */ HomeCoinGameAdapter v3(c r0) {
        return r0.L;
    }

    static /* synthetic */ YYTextView w3(c r0) {
        return r0.t;
    }

    static /* synthetic */ YYTextView y3(c r0) {
        return r0.l;
    }

    static /* synthetic */ YYTextView z3(c r0) {
        return r0.x;
    }

    public void M3(List<CarouselData> r2) {
        if (r2 != null) goto L4;
    L6:
        this.o.setVisibility(8);
        this.s.setVisibility(8);
        return;
    L4:
        if (r2.size() <= 0) goto L6;
        this.n = r2;
        this.o.setVisibility(0);
        this.s.setVisibility(0);
        u.Z(this.R);
        u.W(this.R);
    }

    public void N3() {
        t0(true);
    }

    public void P3() {
        u.r(new d(this), 500);
    }

    public void T3() {
        this.p.setFactory(new b(this));
        this.p.setInAnimation(AnimationUtils.loadAnimation(this.g, R.anim.in_animation));
        this.p.setOutAnimation(AnimationUtils.loadAnimation(this.g, R.anim.out_animation));
    }

    public void X3(int r5, int r6) {
        this.v.setText(p1.o(x0.k(R.string.home_coin_game_complete_rate), new Object[]{Integer.valueOf(r6), Integer.valueOf(r5)}));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2 != this.h) goto L8;
        com.yy.hiyo.gamelist.home.adapter.item.coingame.d r3 = this.i;
        if (r3 == null) goto L50;
        r3.f();
        return;
    L50:
        return;
    L8:
        if (r2 != this.m) goto L13;
        com.yy.hiyo.gamelist.home.adapter.item.coingame.d r4 = this.i;
        if (r4 == null) goto L52;
        r4.WF();
        return;
    L52:
        return;
    L13:
        if (r2 != this.A) goto L15;
    L46:
        CoinActivityInfo r5 = (CoinActivityInfo) this.z.getTag();
        com.yy.hiyo.gamelist.home.adapter.item.coingame.d r0 = this.i;
        if (r0 == null) goto L62;
        if (r5 == null) goto L63;
    L41:
        r0.xB(r5);
        return;
    L63:
        return;
    L62:
        return;
    L15:
        if (r2 == this.B) goto L46;
        if (r2 == this.C) goto L46;
        if (r2 != this.E) goto L22;
    L42:
        r5 = (CoinActivityInfo) this.D.getTag();
        r0 = this.i;
        if (r0 == null) goto L60;
        if (r5 != null) goto L41;
        return;
    L60:
        return;
    L22:
        if (r2 == this.F) goto L42;
        if (r2 == this.G) goto L42;
        if (r2 != this.I) goto L29;
    L38:
        r5 = (CoinActivityInfo) this.H.getTag();
        r0 = this.i;
        if (r0 == null) goto L57;
        if (r5 != null) goto L41;
        return;
    L57:
        return;
    L29:
        if (r2 == this.f967J) goto L38;
        if (r2 == this.K) goto L38;
        if (r2 != this.l) goto L54;
        com.yy.hiyo.gamelist.home.adapter.item.coingame.d r6 = this.i;
        if (r6 == null) goto L55;
        r6.az();
        return;
    L55:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m.l("HomeCoinGamePage", "onDetachedFromWindow", new Object[0]);
        u.Z(this.R);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
    public void onItemClick(BaseQuickAdapter r1, View r2, int r3) {
        R3(r3);
    }

    public void setActivityInfoList(List<CoinActivityInfo> r6) {
        if (r.f(r6) == false) goto L5;
        return;
    L5:
        this.z.setVisibility(4);
        this.D.setVisibility(4);
        this.H.setVisibility(4);
        int r0 = 0;
    L7:
        if (r0 >= r6.size()) goto L20;
        CoinActivityInfo r1 = r6.get(r0);
        if (r0 != 0) goto L11;
        Group r2 = this.z;
        RecycleImageView r3 = this.A;
        YYTextView r4 = this.C;
    L18:
        S3(r2, r3, r4, r1);
    L19:
        r0 = r0 + 1;
        goto L7
    L11:
        if (r0 != 1) goto L13;
        r2 = this.D;
        r3 = this.E;
        r4 = this.G;
        goto L18
    L13:
        if (r0 != 2) goto L19;
        r2 = this.H;
        r3 = this.I;
        r4 = this.K;
        goto L18
    }

    public void setCoinInfo(long r4) {
        if (r4 < 0) goto L6;
        this.l.setText(Q3(r4));
        return;
    }

    public void setData(List<CoinGameItemData> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        u.Z(this.S);
        this.N = r2;
        this.L.setNewData(r2);
        this.L.notifyDataSetChanged();
        if (r2.isEmpty() == true) goto L7;
        this.j.hideAllStatus();
        return;
    L7:
        this.j.showNoData();
        CoordinatorLayout.d r3 = (CoordinatorLayout.d) this.j.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r3).height = -1;
        this.j.setLayoutParams(r3);
    }

    public void showLoading() {
        CommonStatusLayout r0 = this.j;
        if (r0 == null) goto L6;
        r0.showLoading();
        u.Z(this.S);
        u.X(this.S, 10000);
        return;
    }

    @Override // com.scwang.smartrefresh.layout.listener.d
    public void v0(@NonNull com.scwang.smartrefresh.layout.api.i r1) {
        com.yy.hiyo.gamelist.home.adapter.item.coingame.d r2 = this.i;
        if (r2 == null) goto L6;
        r2.refresh();
        return;
    }
}
