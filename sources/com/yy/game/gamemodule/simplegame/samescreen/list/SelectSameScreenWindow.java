package com.yy.game.gamemodule.simplegame.samescreen.list;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import androidx.cardview.widget.CardView;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.k;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.game.gamemodule.simplegame.samescreen.list.costom.SameScreenGuide;
import com.yy.game.gamemodule.simplegame.samescreen.list.costom.SameScreenNameView;
import com.yy.hiyo.game.base.bean.SameScreenGameBean;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SelectSameScreenWindow extends DefaultWindow {
    private static final float o = 0.0f;
    private com.yy.game.gamemodule.simplegame.samescreen.list.a a;
    private ViewPager b;
    private CommonStatusLayout c;
    private com.yy.game.gamemodule.simplegame.samescreen.list.costom.a d;
    private View f;
    private SameScreenNameView g;
    private SameScreenNameView h;
    private CardView i;
    private int j;
    private View k;
    private Rect l;
    private i m;
    private Runnable n;

    class a implements Runnable {
        final /* synthetic */ SelectSameScreenWindow a;

        a(SelectSameScreenWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SelectSameScreenWindow.uc(this.a) == null) goto L6;
            SelectSameScreenWindow.uc(this.a).setVisibility(0);
            SelectSameScreenWindow.uc(this.a).showError();
            return;
        }
    }

    class b implements View.OnTouchListener {
        final /* synthetic */ SelectSameScreenWindow a;

        b(SelectSameScreenWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r1, MotionEvent r2) {
            return SelectSameScreenWindow.wc(this.a, r2);
        }
    }

    class c implements Runnable {
        final /* synthetic */ SelectSameScreenWindow a;

        c(SelectSameScreenWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SelectSameScreenWindow.Ec(this.a).getHitRect(SelectSameScreenWindow.Cc(this.a));
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ SelectSameScreenWindow a;

        d(SelectSameScreenWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            SelectSameScreenWindow.Fc(this.a).FO();
        }
    }

    class e extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ SelectSameScreenWindow a;

        e(SelectSameScreenWindow r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r2, float r3, int r4) {
            super.onPageScrolled(r2, r3, r4);
            float r5 = r3 - 0.5f;
            SelectSameScreenWindow.Jc(this.a).b(Math.abs(r5) * 2.0f);
            SelectSameScreenWindow.Kc(this.a).b(Math.abs(r5) * 2.0f);
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            SelectSameScreenWindow.Ic(this.a, r2);
            ((com.yy.hiyo.game.service.e) SelectSameScreenWindow.Fc(this.a).getServiceManager().U(com.yy.hiyo.game.service.e.class)).play("samescreenSwitchGame");
        }
    }

    class f implements com.yy.appbase.ui.widget.status.b {
        final /* synthetic */ SelectSameScreenWindow a;

        f(SelectSameScreenWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.widget.status.b
        public void a(int r1) {
            if (SelectSameScreenWindow.Mc(this.a) == false) goto L6;
            SelectSameScreenWindow.Fc(this.a).PO();
            return;
        }
    }

    class g implements com.yy.base.imageloader.g.d {
        final /* synthetic */ SelectSameScreenWindow a;

        g(SelectSameScreenWindow r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
            SelectSameScreenWindow.xc(this.a);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r3) {
            if (SelectSameScreenWindow.Ac(this.a) == null) goto L6;
            BitmapDrawable r0 = new BitmapDrawable(this.a.getResources(), r3);
            SelectSameScreenWindow.Ac(this.a).setBackground(r0);
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    class h implements Runnable {
        final /* synthetic */ SelectSameScreenWindow a;

        h(SelectSameScreenWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SelectSameScreenWindow.Bc(this.a);
        }
    }

    private static class i {
        private final int a;
        private float b;
        private float c;
        private float d;
        private float e;

        i(Context r1) {
            this.a = ViewConfiguration.get(r1).getScaledTouchSlop();
        }

        static /* synthetic */ boolean a(i r0) {
            return r0.c();
        }

        private boolean c() {
            if (Math.abs(this.d - this.b) < this.a) goto L5;
        L7:
            return false;
        L5:
            if (Math.abs(this.e - this.c) >= this.a) goto L7;
            return true;
        }

        public void b(float r1, float r2) {
            this.b = r1;
            this.c = r2;
        }

        public void d(float r1, float r2) {
            this.d = r1;
            this.e = r2;
        }
    }

    static {
        o = w0.d(10.0f);
    }

    public SelectSameScreenWindow(Context r2, g0 r3) {
        super(r2, r3, "SelectSameScreen");
        this.j = -1;
        this.l = new Rect();
        this.n = new a(this);
        this.a = (com.yy.game.gamemodule.simplegame.samescreen.list.a) r3;
        Oc();
        setNeedFullScreen(true);
    }

    static /* synthetic */ View Ac(SelectSameScreenWindow r0) {
        return r0.f;
    }

    static /* synthetic */ void Bc(SelectSameScreenWindow r0) {
        r0.Yc();
    }

    static /* synthetic */ Rect Cc(SelectSameScreenWindow r0) {
        return r0.l;
    }

    static /* synthetic */ ViewPager Ec(SelectSameScreenWindow r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.game.gamemodule.simplegame.samescreen.list.a Fc(SelectSameScreenWindow r0) {
        return r0.a;
    }

    static /* synthetic */ void Ic(SelectSameScreenWindow r0, int r1) {
        r0.Vc(r1);
    }

    static /* synthetic */ SameScreenNameView Jc(SelectSameScreenWindow r0) {
        return r0.g;
    }

    static /* synthetic */ SameScreenNameView Kc(SelectSameScreenWindow r0) {
        return r0.h;
    }

    static /* synthetic */ boolean Mc(SelectSameScreenWindow r0) {
        return r0.Nc();
    }

    private boolean Nc() {
        if (this.c != null) goto L6;
        return true;
    L6:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L9;
        this.c.setVisibility(0);
        this.c.showNetworkError();
        return false;
    L9:
        this.c.setVisibility(0);
        this.c.showLoading();
        u.Z(this.n);
        u.X(this.n, 5000);
        return true;
    }

    private void Oc() {
        getBaseLayer().setBackgroundColor(-1);
        this.f = View.inflate(getContext(), R.layout.game_samescreen_select, null);
        getBaseLayer().addView(this.f, new RelativeLayout.LayoutParams(-1, -1));
        this.f = findViewById(R.id.samescreenRoot);
        this.c = (CommonStatusLayout) findViewById(R.id.status_layout);
        this.b = (ViewPager) findViewById(R.id.samescreen_viewpager);
        this.g = (SameScreenNameView) findViewById(R.id.samescreen_game_name_top);
        this.h = (SameScreenNameView) findViewById(R.id.samescreen_game_name_bottom);
        this.k = findViewById(R.id.exit_select);
        this.b.setPageMargin(w0.d(16.0f));
        this.b.setPageTransformer(true, new com.yy.game.gamemodule.simplegame.samescreen.list.costom.b());
        this.m = new i(getContext());
        this.f.setOnTouchListener(new b(this));
        this.b.post(new c(this));
        this.k.setOnClickListener(new d(this));
        com.yy.game.gamemodule.simplegame.samescreen.list.costom.a r0 = new com.yy.game.gamemodule.simplegame.samescreen.list.costom.a(getContext(), this.a);
        this.d = r0;
        this.b.setAdapter(r0);
        this.b.addOnPageChangeListener(new e(this));
        this.c.setRequestCallback(new f(this));
    }

    private boolean Sc(MotionEvent r5) {
        if (this.l.contains((int) r5.getX(), (int) r5.getY()) == true) goto L5;
        int r0 = r5.getAction();
        if (r0 != 0) goto L9;
        this.m.b(r5.getX(), r5.getY());
        goto L5
    L9:
        if (r0 != 1) goto L5;
        this.m.d(r5.getX(), r5.getY());
        if (i.a(this.m) == false) goto L5;
        MotionEvent r6 = MotionEvent.obtain(r5);
        r6.setAction(3);
        this.b.dispatchTouchEvent(r6);
        r6.recycle();
        return true;
    L5:
        return this.b.dispatchTouchEvent(r5);
    }

    private void Tc() {
        if (this.j != (-1)) goto L5;
        this.j = 0;
    L5:
        this.d.notifyDataSetChanged();
        this.b.setOffscreenPageLimit(this.a.HO().size());
        this.b.setCurrentItem(this.j, false);
        Vc(this.j);
    }

    private String Uc(String r4) {
        return r4 + x1.v(a1.f().m(), a1.f().e(), false);
    }

    private void Vc(int r4) {
        this.j = r4;
        if (r4 <= this.a.HO().size()) goto L5;
        return;
    L5:
        this.a.RO(r4);
        SameScreenGameBean r5 = this.a.HO().get(this.j);
        SameScreenNameView r0 = this.g;
        if (r0 == null) goto L8;
        r0.d(r5.name, r5.bannerImgUrl);
    L8:
        SameScreenNameView r1 = this.h;
        if (r1 == null) goto L11;
        r1.d(r5.name, r5.bannerImgUrl);
    L11:
        CardView r6 = this.i;
        if (r6 == null) goto L14;
        r6.setCardElevation(0.0f);
    L14:
        String r7 = this.a.HO().get(this.j).gameBackGroundImgUrl;
        if (p1.E(r7) == true) goto L17;
        com.yy.base.imageloader.g.H(getContext(), Uc(r7), new g(this));
    L18:
        Yc();
        return;
    L17:
        ad();
        goto L18
    }

    private void Yc() {
        CardView r0 = this.d.d(this.j);
        this.i = r0;
        if (r0 == null) goto L5;
        r0.setCardElevation(o);
        return;
    L5:
        ViewPager r1 = this.b;
        if (r1 == null) goto L10;
        r1.postDelayed(new h(this), 100);
        return;
    }

    private void ad() {
        View r0 = this.f;
        if (r0 == null) goto L6;
        r0.setBackgroundResource(R.drawable.bg_game_same_screen_select);
        return;
    }

    static /* synthetic */ CommonStatusLayout uc(SelectSameScreenWindow r0) {
        return r0.c;
    }

    static /* synthetic */ boolean wc(SelectSameScreenWindow r0, MotionEvent r1) {
        return r0.Sc(r1);
    }

    static /* synthetic */ void xc(SelectSameScreenWindow r0) {
        r0.ad();
    }

    public void bd(List<SameScreenGameBean> r1) {
        if (r.f(r1) == true) goto L9;
        u.Z(this.n);
        CommonStatusLayout r2 = this.c;
        if (r2 == null) goto L7;
        r2.hideAllStatus();
    L7:
        Tc();
        return;
    }

    public void cd(int r2, float r3) {
        this.d.e(r2, r3);
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        int r1 = d1.l("SAME_SCREEN_GUIDE_SHOW_COUNT", 0);
        if (r1 >= 3) goto L6;
        getBaseLayer().addView(new SameScreenGuide(getContext()), new RelativeLayout.LayoutParams(-1, -1));
        d1.w("SAME_SCREEN_GUIDE_SHOW_COUNT", r1 + 1);
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20024421").p("function_id", "show"));
        if (r.f(this.a.HO()) == false) goto L5;
        Nc();
        return;
    L5:
        u.Z(this.n);
        CommonStatusLayout r0 = this.c;
        if (r0 == null) goto L9;
        r0.hideAllStatus();
    L9:
        if (this.j != (-1)) goto L13;
        Tc();
        return;
    }

    public void setCurrentPosition(int r3) {
        ViewPager r0 = this.b;
        if (r0 == null) goto L6;
        r0.setCurrentItem(r3, false);
        Vc(r3);
        return;
    }
}
