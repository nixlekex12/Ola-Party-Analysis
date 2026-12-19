package com.yy.appbase.ui.widget.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.cardview.widget.CardView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.facebook.ads.AdError;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.g;
import com.yy.base.utils.p;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.weight.image.RoundImageView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Banner extends YYFrameLayout implements ViewPager.OnPageChangeListener, g.a {
    private Context A;
    private BannerViewPager B;
    private TextView C;
    private TextView D;
    private TextView E;
    private LinearLayout F;
    private LinearLayout G;
    private LinearLayout H;
    private RoundImageView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.yy.appbase.ui.widget.banner.b f880J;
    private b K;
    private com.yy.appbase.ui.widget.banner.c L;
    private DisplayMetrics M;
    private YYRelativeLayout N;
    private long O;
    private List<View> P;
    private List<ViewGroup> Q;
    private f R;
    private boolean S;
    private final Runnable T;
    private int a;
    private int b;
    private int c;
    private int d;
    private int f;
    private int g;
    private int h;
    private int i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    protected int n;
    protected int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private List<RecycleImageView> z;

    class a implements Runnable {
        final /* synthetic */ Banner a;

        a(Banner r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Banner.hc(this.a) == false) goto L10;
            int r0 = Banner.jc(this.a).size();
            if (r0 > 0) goto L8;
            m.w("Base_Banner", "autoPlayTask fail, container size is less than zero", new Object[0]);
            return;
        L8:
            Banner.lc(this.a).setCurrentItem((this.a.getCurItem() + 1) % r0);
            Banner.qc(this.a).a(Banner.mc(this.a), Banner.pc(this.a));
            return;
        }
    }

    class b extends PagerAdapter {
        final /* synthetic */ Banner h;

        b(Banner r1) {
            this.h = r1;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup r1, int r2, Object r3) {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return Banner.jc(this.h).size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NonNull Object r1) {
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup r3, int r4) {
            View r5 = (View) Banner.jc(this.h).get(r4);
            if ((r5.getParent() instanceof ViewGroup) == false) goto L5;
            ((ViewGroup) r5.getParent()).removeView(r5);
        L5:
            r5.clearAnimation();
            r3.addView(r5, new ViewGroup.LayoutParams(-1, -1));
            return r5;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View r1, Object r2) {
            if (r1 != r2) goto L4;
            return true;
        L4:
            return false;
        }
    }

    private static class c implements View.OnClickListener {
        private final WeakReference<Banner> a;

        public c(Banner r2) {
            this.a = new WeakReference(r2);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r8) {
            Object r0 = r8.getTag();
            Banner r1 = this.a.get();
            if ((r0 instanceof Integer) == false) goto L12;
            if (r1 == null) goto L13;
            int r2 = r1.qd(((Integer) r0).intValue());
            if (Banner.uc(r1) == null) goto L14;
            long r3 = System.currentTimeMillis() - Banner.wc(r1);
            if (r3 <= r1.o) goto L10;
            Banner.xc(r1, System.currentTimeMillis());
            Banner.uc(r1).g(r2, r8);
            return;
        L10:
            m.l("Base_Banner", "onClick ignore, clickInterval: %d not match", new Object[]{Long.valueOf(r3)});
            return;
        L14:
            return;
        L13:
            return;
        }
    }

    private static class d implements View.OnTouchListener {
        private final WeakReference<Banner> a;

        public d(Banner r2) {
            this.a = new WeakReference(r2);
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r4, MotionEvent r5) {
            Object r0 = r4.getTag();
            Banner r1 = this.a.get();
            if ((r0 instanceof Integer) == false) goto L9;
            if (r1 == null) goto L11;
            int r2 = r1.qd(((Integer) r0).intValue());
            if (Banner.uc(r1) != null) goto L8;
            return false;
        L8:
            return Banner.uc(r1).h(r2, r4, r5);
        L11:
            return false;
        L9:
            return false;
        }
    }

    public Banner(Context r2) {
        this(r2, null);
    }

    public Banner(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public Banner(Context r4, AttributeSet r5, int r6) {
        super(r4, r5, r6);
        this.a = 5;
        this.g = 1;
        this.h = AdError.SERVER_ERROR_CODE;
        this.i = 800;
        this.j = true;
        this.k = true;
        this.l = R.drawable.gray_radius;
        this.m = R.drawable.white_radius;
        this.n = R.layout.layout_banner_channel;
        this.o = -1;
        this.p = -1;
        this.u = -1;
        this.v = -1;
        this.w = -1;
        this.x = -1;
        this.y = 1;
        this.z = new ArrayList(0);
        this.O = 0;
        this.P = new ArrayList(0);
        this.Q = new ArrayList(0);
        this.R = new f();
        this.S = false;
        this.T = new a(this);
        this.A = r4;
        DisplayMetrics r7 = r4.getResources().getDisplayMetrics();
        this.M = r7;
        this.d = r7.widthPixels / 80;
        Kc(r4, r5);
        addListener(this);
    }

    private boolean Ac() {
        int r0 = getCount();
        int r1 = this.Q.size();
        if (this.j == true) goto L5;
        return false;
    L5:
        if (r0 > 1) goto L7;
        return false;
    L7:
        if (r1 != (r0 + 2)) goto L12;
        return true;
    L12:
        return false;
    }

    private void Bc(int r3) {
        if (r3 >= 0) goto L4;
        return;
    L4:
        if (r3 >= this.Q.size()) goto L19;
        ViewGroup r0 = this.Q.get(r3);
        int r4 = qd(r3);
        if (r4 >= 0) goto L8;
        return;
    L8:
        if (r4 >= this.P.size()) goto L21;
        View r5 = this.P.get(r4);
        if (r5 != null) goto L12;
        return;
    L12:
        if (r5.getParent() != r0) goto L14;
        return;
    L14:
        if ((r5.getParent() instanceof ViewGroup) == false) goto L16;
        ViewGroup r1 = (ViewGroup) r5.getParent();
        r1.clearAnimation();
        r1.removeView(r5);
    L16:
        r0.addView(r5);
        return;
    L21:
        return;
    }

    private void Cc() {
        this.P.clear();
        Iterator<ViewGroup> r0 = this.Q.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        ViewGroup r1 = r0.next();
        if (r1 == null) goto L4;
        r1.removeAllViews();
        goto L4
    }

    private List<ViewGroup> Fc(int r6, List<View> r7) {
        if (r.f(r7) == false) goto L6;
        this.Q.clear();
        return this.Q;
    L6:
        this.Q.size();
        ArrayList r0 = new ArrayList(r6);
        int r1 = 0;
    L7:
        if (r1 >= r6) goto L27;
        if (r1 >= this.Q.size()) goto L11;
        ViewGroup r2 = this.Q.get(r1);
    L15:
        if (r2 == null) goto L26;
        r0.add(r2);
        if (r1 == 0) goto L26;
        if (r1 == (r6 - 1)) goto L26;
        int r3 = qd(r1);
        if (r3 < 0) goto L26;
        if (r3 >= r7.size()) goto L26;
        View r4 = r7.get(r3);
        com.yy.framework.extension.d.a(r4);
        r2.addView(r4);
    L26:
        r1 = r1 + 1;
        goto L7
    L11:
        CardView r5 = new CardView(this.A);
        int r8 = this.p;
        if (r8 <= 0) goto L14;
        r5.setRadius(r8);
    L14:
        r5.setCardElevation(0.0f);
        r5.setCardBackgroundColor(x0.b(R.color.transparent));
        r5.setTag(Integer.valueOf(r1));
        r5.setOnTouchListener(new d(this));
        r5.setOnClickListener(new c(this));
        r2 = r5;
        goto L15
    L27:
        return r0;
    }

    private void Ic(Context r4, AttributeSet r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        TypedArray r6 = r4.obtainStyledAttributes(r5, new int[]{R.attr.banner_border_radius, R.attr.banner_default_image, R.attr.banner_layout, R.attr.delay_time, R.attr.image_scale_type, R.attr.indicator_drawable_selected, R.attr.indicator_drawable_unselected, R.attr.indicator_height, R.attr.indicator_margin, R.attr.indicator_width, R.attr.is_auto_play, R.attr.scroll_time, R.attr.title_background, R.attr.title_height, R.attr.title_textcolor, R.attr.title_textsize});
        this.b = r6.getDimensionPixelSize(9, this.d);
        this.c = r6.getDimensionPixelSize(7, this.d);
        this.a = r6.getDimensionPixelSize(8, 5);
        this.l = r6.getResourceId(5, R.drawable.gray_radius);
        this.m = r6.getResourceId(6, R.drawable.white_radius);
        this.y = r6.getInt(4, this.y);
        this.h = r6.getInt(3, AdError.SERVER_ERROR_CODE);
        this.i = r6.getInt(11, 800);
        this.j = r6.getBoolean(10, true);
        this.r = r6.getColor(12, -1);
        this.p = r6.getDimensionPixelSize(0, 5);
        this.q = r6.getDimensionPixelSize(13, -1);
        this.s = r6.getColor(14, -1);
        this.t = r6.getDimensionPixelSize(15, -1);
        this.n = r6.getResourceId(2, this.n);
        this.f = r6.getResourceId(1, R.drawable.icon_default_photo);
        r6.recycle();
    }

    private void Jc(int r6) {
        this.z.clear();
        this.F.removeAllViews();
        this.G.removeAllViews();
        int r0 = 0;
    L3:
        if (r0 >= r6) goto L19;
        RecycleImageView r1 = new RecycleImageView(this.A);
        r1.setScaleType(ImageView.ScaleType.CENTER_CROP);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(this.b, this.c);
        int r3 = this.a;
        r2.leftMargin = r3;
        r2.rightMargin = r3;
        r2.height = -2;
        r2.width = -2;
        if (r0 != 0) goto L7;
        int r4 = this.l;
    L8:
        r1.setImageResource(r4);
        this.z.add(r1);
        int r5 = this.g;
        if (r5 != 1) goto L11;
    L16:
        LinearLayout r7 = this.F;
    L17:
        r7.addView(r1, r2);
    L18:
        r0 = r0 + 1;
        goto L3
    L11:
        if (r5 == 4) goto L16;
        if (r5 != 5) goto L18;
        r7 = this.G;
        goto L17
    L7:
        r4 = this.m;
        goto L8
    }

    private void Mc() {
        Field r0 = ViewPager.class.getDeclaredField("mScroller");     // Catch: Exception -> L4
        r0.setAccessible(true);     // Catch: Exception -> L4
        com.yy.appbase.ui.widget.banner.c r1 = new com.yy.appbase.ui.widget.banner.c(this.B.getContext());     // Catch: Exception -> L4
        this.L = r1;     // Catch: Exception -> L4
        r1.a(this.i);     // Catch: Exception -> L4
        r0.set(this.B, this.L);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("Base_Banner", e);
    }

    private /* synthetic */ void Oc() {
        com.yy.appbase.ui.widget.banner.b r0 = this.f880J;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.Q == null) goto L9;
        com.yy.appbase.ui.widget.banner.d.a(r0, getContext(), this.Q);
        return;
    }

    private void Sc() {
        this.R.b(this.T);
    }

    private void Uc() {
        this.R.b(this.T);
        this.R.a(this.T, this.h);
    }

    public static /* synthetic */ void gc(Banner r0) {
        r0.Oc();
    }

    private int getCount() {
        com.yy.appbase.ui.widget.banner.b r0 = this.f880J;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.d();
    }

    static /* synthetic */ boolean hc(Banner r0) {
        return r0.Ac();
    }

    private void id() {
        int r0 = this.r;
        if (r0 == (-1)) goto L6;
        this.H.setBackgroundColor(r0);
    L6:
        if (this.q == (-1)) goto L8;
        this.H.setLayoutParams(new RelativeLayout.LayoutParams(-1, this.q));
    L8:
        int r1 = this.s;
        if (r1 == (-1)) goto L11;
        this.C.setTextColor(r1);
    L11:
        int r2 = this.t;
        if (r2 == (-1)) goto L15;
        this.C.setTextSize(0, r2);
        return;
    }

    static /* synthetic */ List jc(Banner r0) {
        return r0.Q;
    }

    static /* synthetic */ BannerViewPager lc(Banner r0) {
        return r0.B;
    }

    static /* synthetic */ Runnable mc(Banner r0) {
        return r0.T;
    }

    static /* synthetic */ int pc(Banner r0) {
        return r0.h;
    }

    static /* synthetic */ f qc(Banner r0) {
        return r0.R;
    }

    private void rd(int r6) {
        Cc();
        ArrayList r0 = new ArrayList(r6);
        int r2 = 0;
    L3:
        if (r2 >= r6) goto L12;
        View r3 = null;
        com.yy.appbase.ui.widget.banner.b r4 = this.f880J;
        if (r4 == null) goto L7;
        r3 = r4.b(this.A, r2);
    L7:
        if (r3 == null) goto L11;
        setScaleType(r3);
        r0.add(r3);
        if ((r3.getParent() instanceof ViewGroup) == false) goto L11;
        ((ViewGroup) r3.getParent()).removeView(r3);
    L11:
        r2 = r2 + 1;
        goto L3
    L12:
        this.P = r0;
        List<ViewGroup> r7 = Fc(r6 + 2, r0);
        this.Q = r7;
        m.l("Base_Banner", "updateItemUI container size: %d, view size: %d", new Object[]{Integer.valueOf(r7.size()), Integer.valueOf(this.P.size())});
        b r8 = this.K;
        if (r8 != null) goto L15;
        this.K = new b(this);
        this.B.addOnPageChangeListener(this);
        this.B.setAdapter(this.K);
        this.B.setFocusable(true);
        return;
    L15:
        r8.notifyDataSetChanged();
    }

    private void sd(int r5) {
        this.v = -1;
        this.w = -1;
        this.x = -1;
        boolean r1 = false;
        m.l("Base_Banner", "updateState count: " + r5, new Object[0]);
        if (r5 > 0) goto L5;
        this.I.setVisibility(0);
        this.B.setScrollable(false);
        return;
    L5:
        this.I.setVisibility(8);
        boolean r0 = this.k;
        if (r5 > 1) goto L8;
        this.x = 1;
    L9:
        this.B.setScrollable(r1);
        this.B.setCurrentItem(1);
        int r2 = this.g;
        if (r2 != 1) goto L12;
    L15:
        Jc(r5);
    L16:
        onPageSelected(1);
        return;
    L12:
        if (r2 == 4) goto L15;
        if (r2 != 5) goto L16;
    L8:
        r1 = r0;
        goto L9
    }

    private void setScaleType(View r2) {
        if ((r2 instanceof RecycleImageView) == false) goto L17;
        RecycleImageView r3 = (RecycleImageView) r2;
        switch(this.y) {
            case 0: goto L14;
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L7;
            default: goto L18;
        };
    L7:
        ImageView.ScaleType r0 = ImageView.ScaleType.MATRIX;
    L15:
        r3.setScaleType(r0);
        return;
    L8:
        r0 = ImageView.ScaleType.FIT_XY;
        goto L15
    L9:
        r0 = ImageView.ScaleType.FIT_START;
        goto L15
    L10:
        r0 = ImageView.ScaleType.FIT_END;
        goto L15
    L11:
        r0 = ImageView.ScaleType.FIT_CENTER;
        goto L15
    L12:
        r0 = ImageView.ScaleType.CENTER_INSIDE;
        goto L15
    L13:
        r0 = ImageView.ScaleType.CENTER_CROP;
        goto L15
    L14:
        r0 = ImageView.ScaleType.CENTER;
        goto L15
    L18:
        return;
    }

    static /* synthetic */ com.yy.appbase.ui.widget.banner.b uc(Banner r0) {
        return r0.f880J;
    }

    private void vd(int r3) {
        if (r3 <= 1) goto L5;
        int r4 = 0;
    L6:
        int r1 = this.g;
        if (r1 != 1) goto L9;
        View r0 = this.F;
    L23:
        r0.setVisibility(r4);
    L24:
        int r5 = this.u;
        if (r5 == (-1)) goto L28;
        this.F.setGravity(r5);
        return;
    L28:
        return;
    L9:
        if (r1 != 2) goto L11;
        r0 = this.E;
        goto L23
    L11:
        if (r1 != 3) goto L13;
        View r2 = this.D;
    L20:
        r2.setVisibility(r4);
        id();
        goto L24
    L13:
        if (r1 != 4) goto L15;
        r2 = this.F;
        goto L20
    L15:
        if (r1 != 5) goto L24;
        r2 = this.G;
        goto L20
    L5:
        r4 = 8;
        goto L6
    }

    static /* synthetic */ long wc(Banner r2) {
        return r2.O;
    }

    static /* synthetic */ long xc(Banner r0, long r1) {
        r0.O = r1;
        return r1;
    }

    public void Ec() {
        postDelayed(new com.yy.appbase.ui.widget.banner.a(this), 2000);
    }

    protected void Kc(Context r2, AttributeSet r3) {
        Ic(r2, r3);
        View r4 = LayoutInflater.from(r2).inflate(this.n, this, true);
        this.I = (RoundImageView) r4.findViewById(R.id.bannerDefaultImage);
        this.B = (BannerViewPager) r4.findViewById(R.id.bannerViewPager);
        this.H = (LinearLayout) r4.findViewById(R.id.bannerTitleLl);
        this.F = (LinearLayout) r4.findViewById(R.id.circleIndicator);
        this.G = (LinearLayout) r4.findViewById(R.id.indicatorInside);
        this.C = (TextView) r4.findViewById(R.id.bannerTitleTv);
        this.E = (TextView) r4.findViewById(R.id.numIndicator);
        this.N = (YYRelativeLayout) r4.findViewById(R.id.card_banner);
        this.D = (TextView) r4.findViewById(R.id.numIndicatorInside);
        this.I.setImageResource(this.f);
        YYRelativeLayout r5 = this.N;
        if (r5 == null) goto L5;
        r5.setBackground(p.b(10));
    L5:
        Mc();
    }

    public Banner Nc(boolean r1) {
        this.j = r1;
        return this;
    }

    void Tc() {
        int r0 = getCount();
        vd(r0);
        rd(r0);
        sd(r0);
        if (Ac() == false) goto L6;
        od();
        return;
    }

    public Banner Vc(com.yy.appbase.ui.widget.banner.b r1) {
        this.f880J = r1;
        if (r1 == null) goto L5;
        r1.a(this);
    L5:
        return this;
    }

    public Banner Yc(int r1) {
        this.g = r1;
        return this;
    }

    public Banner ad(int r3) {
        this.p = r3;
        Iterator<ViewGroup> r4 = this.Q.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        ViewGroup r0 = r4.next();
        if ((r0 instanceof CardView) == false) goto L4;
        ((CardView) r0).setRadius(this.p);
        goto L4
    L8:
        return this;
    }

    public Banner bd(int r1) {
        this.o = r1;
        return this;
    }

    public Banner cd(int r1) {
        this.h = r1;
        return this;
    }

    public Banner dd(int r2) {
        if (r2 != 5) goto L5;
        int r3 = 19;
    L12:
        this.u = r3;
    L13:
        return this;
    L5:
        if (r2 != 6) goto L7;
        r3 = 17;
        goto L12
    L7:
        if (r2 != 7) goto L13;
        r3 = 21;
        goto L12
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r3) {
        if (Ac() == false) goto L15;
        int r0 = r3.getAction();
        if (r0 != 1) goto L7;
    L13:
        od();
        goto L15
    L7:
        if (r0 == 3) goto L13;
        if (r0 == 4) goto L13;
        if (r0 != 0) goto L15;
        pd();
    L15:
        return super.dispatchTouchEvent(r3);
    }

    public Banner ed(@DrawableRes int r1) {
        this.l = r1;
        return this;
    }

    public Banner gd(@DrawableRes int r1) {
        this.m = r1;
        return this;
    }

    public int getBorderRadius() {
        return this.p;
    }

    public long getClickInterval() {
        return this.o;
    }

    public int getCurItem() {
        return this.v;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public Banner hd(@Px int r2) {
        this.B.setPageMargin(r2);
        return this;
    }

    public Banner kd(boolean r1) {
        this.k = r1;
        return this;
    }

    public void od() {
        this.S = true;
        Uc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Ac() == false) goto L6;
        od();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pd();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int r4) {
        int r1 = 1;
        if (r4 == 0) goto L13;
        if (r4 == 1) goto L7;
        return;
    L7:
        if (getCurItem() != (getCount() + 1)) goto L10;
    L8:
        BannerViewPager r5 = this.B;
    L15:
        r5.setCurrentItem(r1, false);
        return;
    L10:
        if (getCurItem() == 0) goto L14;
        return;
    L14:
        r5 = this.B;
        r1 = getCount();
        goto L15
    L13:
        if (getCurItem() == 0) goto L14;
        if (getCurItem() == (getCount() + 1)) goto L8;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int r1, float r2, int r3) {
        if (this.x == r1) goto L9;
        this.x = r1;
        if (this.w != r1) goto L7;
        r1 = r1 + 1;
    L7:
        Bc(r1);
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int r8) {
        int r0 = this.v;
        int r1 = this.w;
        if (r0 != r8) goto L5;
        return;
    L5:
        Bc(r8);
        this.v = r8;
        int r9 = qd(r8);
        if (r9 != r1) goto L8;
        return;
    L8:
        this.w = r9;
        if (this.f880J == null) goto L25;
        if (r1 >= 0) goto L57;
    L16:
        if (r9 < 0) goto L25;
        if (r9 >= this.P.size()) goto L25;
        this.f880J.i(r9, this.P.get(r9));     // Catch: Exception -> L14
        com.yy.base.logger.perf.a.a("BannerPoll_%s", new Object[]{this.f880J});     // Catch: Exception -> L14
    L14:
        e = move-exception;
        m.c("Base_Banner", "onPageSelected error", e, new Object[0]);
        if (com.yy.base.utils.g.e() == false) goto L25;
        throw e;
    L57:
        if (r1 >= this.P.size()) goto L16;
        this.f880J.e(r1, this.P.get(r1));     // Catch: Exception -> L14
    L25:
        int r2 = this.g;
        if (r2 == 1) goto L29;
        if (r2 == 4) goto L29;
        if (r2 == 5) goto L29;
    L37:
        int r3 = this.g;
        if (r3 != 2) goto L40;
        this.E.setText((r9 + 1) + "/" + getCount());
        return;
    L40:
        if (r3 == 3) goto L49;
        if (r3 == 4) goto L44;
        if (r3 == 5) goto L44;
        return;
    L44:
        com.yy.appbase.ui.widget.banner.b r4 = this.f880J;
        if (r4 != null) goto L47;
        return;
    L47:
        if (r4.c(r9, this.C) == true) goto L53;
    L54:
        this.H.setVisibility(8);
        this.C.setVisibility(8);
        return;
    L53:
        this.H.setVisibility(0);
        this.C.setVisibility(0);
        return;
    L49:
        this.D.setText((r9 + 1) + "/" + getCount());
        com.yy.appbase.ui.widget.banner.b r5 = this.f880J;
        if (r5 != null) goto L52;
        return;
    L52:
        if (r5.c(r9, this.C) == false) goto L54;
    L29:
        if (r1 >= 0) goto L31;
    L33:
        if (r9 < 0) goto L37;
        if (r9 >= this.z.size()) goto L37;
        this.z.get(r9).setImageResource(this.l);
        goto L37
    L31:
        if (r1 >= this.z.size()) goto L33;
        this.z.get(r1).setImageResource(this.m);
        goto L33
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public /* synthetic */ void onStartAnimation(g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public void onViewInvisible(g r1) {
        pd();
    }

    @Override // com.yy.base.memoryrecycle.views.g.a
    public void onViewVisible(g r1) {
        if (Ac() == false) goto L6;
        od();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        if (this.S == false) goto L6;
        Sc();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        if (this.S == false) goto L6;
        Uc();
        return;
    }

    public void pd() {
        this.S = false;
        Sc();
    }

    int qd(int r2) {
        int r0 = getCount();
        if (r0 > 0) goto L7;
        return 0;
    L7:
        return ((r2 - 1) + r0) % r0;
    }
}
