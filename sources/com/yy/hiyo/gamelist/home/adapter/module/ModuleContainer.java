package com.yy.hiyo.gamelist.home.adapter.module;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.k;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.p;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.coins.base.GameCoinStateData;
import com.yy.hiyo.gamelist.home.adapter.module.grid.sub.BottomMoreView;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public class ModuleContainer extends YYRelativeLayout {
    private View a;
    private RoundImageView b;
    private YYLinearLayout c;
    private View d;
    private TextView f;
    private TextView g;
    private YYTextView h;
    private RecycleImageView i;
    private FrameLayout j;
    private FrameLayout k;
    private boolean l;
    private boolean m;
    private View n;
    private AModuleData o;
    private Bitmap p;
    private com.yy.base.event.kvo.helper.a q;
    private Function2<View, Boolean, Void> r;
    private GameCoinStateData s;
    private BottomMoreView t;
    private g u;

    class a implements Runnable {
        final /* synthetic */ ModuleContainer a;

        a(ModuleContainer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ModuleContainer.X(this.a, ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).CL());
            ModuleContainer.Z(this.a, new com.yy.base.event.kvo.helper.a(this));
            ModuleContainer.Y(this.a).d(ModuleContainer.V(this.a));
        }
    }

    class b implements Runnable {
        final /* synthetic */ ModuleContainer a;

        b(ModuleContainer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ModuleContainer.b0(this.a) > 0) goto L5;
            return;
        L5:
            if (ModuleContainer.c0(this.a) != null) goto L7;
            return;
        L7:
            if (ModuleContainer.d0(this.a) == null) goto L12;
            ModuleContainer r0 = this.a;
            ModuleContainer.f0(r0, ModuleContainer.c0(r0), ModuleContainer.d0(this.a).getMeasuredWidth(), ModuleContainer.b0(this.a));
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ ModuleContainer a;

        c(ModuleContainer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ModuleContainer.d0(this.a).getMeasuredHeight() <= 0) goto L6;
            ModuleContainer r0 = this.a;
            ModuleContainer.f0(r0, ModuleContainer.c0(r0), ModuleContainer.d0(this.a).getMeasuredWidth(), ModuleContainer.b0(this.a));
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ AModuleData a;
        final /* synthetic */ ModuleContainer b;

        d(ModuleContainer r1, AModuleData r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ModuleContainer.g0(this.b, this.a);
        }
    }

    class e implements com.yy.base.imageloader.g.d {
        final /* synthetic */ ModuleContainer a;

        e(ModuleContainer r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r2) {
            if (ModuleContainer.h0(this.a) == null) goto L6;
            ModuleContainer.h0(this.a).setVisibility(8);
            return;
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(Bitmap r2) {
            ModuleContainer.j0(this.a, r2);
            ModuleContainer.W(this.a);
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

    class f implements Runnable {
        final /* synthetic */ ModuleContainer a;

        f(ModuleContainer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ModuleContainer.i0(this.a) != null) goto L5;
            return;
        L5:
            if (ModuleContainer.d0(this.a) != null) goto L7;
            return;
        L7:
            if (ModuleContainer.h0(this.a) == null) goto L25;
            Bitmap r0 = ModuleContainer.i0(this.a);
            int r1 = r0.getWidth();
            int r2 = r0.getHeight();
            int r3 = ModuleContainer.d0(this.a).getMeasuredWidth();
            int r4 = (int) (((((double) r2) * 1.0d) / ((double) r1)) * ((double) r3));
            int r5 = ModuleContainer.b0(this.a);
            if (r5 <= 0) goto L12;
            r4 = Math.min(r4, r5);
        L12:
            if (r3 <= 0) goto L23;
            if (r4 <= 0) goto L26;
            ModuleContainer r6 = this.a;
            ModuleContainer.f0(r6, ModuleContainer.h0(r6), r3, r4);
            if (ModuleContainer.h0(this.a).getDrawable() != null) goto L18;
        L19:
            ModuleContainer.h0(this.a).setVisibility(0);
            ModuleContainer.h0(this.a).setImageDrawable(new BitmapDrawable(r0));
            ModuleContainer.h0(this.a).requestLayout();
            return;
        L18:
            if (ModuleContainer.h0(this.a).getVisibility() != 0) goto L19;
            return;
        L26:
            return;
        L23:
            return;
        }
    }

    public interface g {
        boolean a();
    }

    public ModuleContainer(Context r1) {
        super(r1);
        createView(r1);
    }

    public ModuleContainer(Context r1, AttributeSet r2) {
        super(r1, r2);
        createView(r1);
    }

    public ModuleContainer(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        createView(r1);
    }

    private void F0(AModuleData r6) {
        String r0 = r6.title;
        if (TextUtils.isEmpty(r0) == true) goto L15;
        TextView r1 = this.f;
        if (r1 == null) goto L15;
        r1.setVisibility(0);
        this.f.setText(r0);
        if (TextUtils.isEmpty(r6.titleColor) == true) goto L9;
        this.f.setTextColor(com.yy.base.utils.i.e(r6.titleColor));
    L9:
        int r2 = r6.titleIcon;
        if (r2 == 0) goto L19;
        Drawable r3 = x0.e(r2);
        int r4 = r6.titleIconDimension;
        if (r4 <= 0) goto L14;
        r3.setBounds(0, 0, r4, r4);
        this.f.setCompoundDrawables(r3, null, null, null);
        goto L19
    L14:
        this.f.setCompoundDrawablesWithIntrinsicBounds(r3, null, null, null);
    L19:
        if (TextUtils.isEmpty(r6.desc) == true) goto L26;
        TextView r5 = this.g;
        if (r5 == null) goto L26;
        r5.setVisibility(0);
        this.g.setText(r6.desc);
        if (TextUtils.isEmpty(r6.descColor) == true) goto L25;
        this.g.setTextColor(com.yy.base.utils.i.e(r6.descColor));
    L25:
        float r7 = 54.0f;
    L29:
        setHeaderHeight(w0.d(r7));
        return;
    L26:
        TextView r8 = this.g;
        if (r8 == null) goto L31;
        r8.setVisibility(8);
        r7 = 44.0f;
        goto L29
    L31:
        return;
    L15:
        TextView r9 = this.f;
        if (r9 == null) goto L19;
        r9.setVisibility(8);
        goto L19
    }

    private void G0(AModuleData r6) {
        this.p = null;
        z0(this.a, r6.moduleMarginLeft, r6.moduleMarginRight, r6.moduleMarginTop, r6.moduleMarginBottom);
        FrameLayout r0 = this.j;
        AModuleData.a r1 = r6.contentMargin;
        z0(r0, r1.a, r1.c, r1.b, r1.d);
        if (r6.hadTab() == false) goto L8;
        p0();
        setHeaderMargin(r6.headerMargin);
        View r2 = this.d;
        if (r2 == null) goto L7;
        r2.setVisibility(0);
    L7:
        setShowCoinAward(((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).CL());
        F0(r6);
        E0();
    L9:
        String r3 = r6.bgUrl;
        if (TextUtils.isEmpty(r3) == true) goto L19;
        n0();
        RoundImageView r7 = this.b;
        if (r7 == null) goto L14;
        r7.setVisibility(0);
        this.b.setBorderRadius(0);
    L14:
        YYLinearLayout r8 = this.c;
        if (r8 == null) goto L17;
        r8.setVisibility(8);
    L17:
        setModuleBg(r3);
        return;
    L19:
        if (TextUtils.isEmpty(r6.bgColor) == false) goto L21;
        RoundImageView r9 = this.b;
        if (r9 == null) goto L32;
        r9.setVisibility(8);
    L32:
        YYLinearLayout r10 = this.c;
        if (r10 == null) goto L39;
        r10.setVisibility(8);
        return;
    L39:
        return;
    L21:
        if (getContainerHeight() <= 0) goto L23;
        setInnerBg(r6);
    L26:
        RoundImageView r11 = this.b;
        if (r11 == null) goto L37;
        r11.setVisibility(8);
        return;
    L37:
        return;
    L23:
        View r4 = this.a;
        if (r4 == null) goto L26;
        r4.post(new d(this, r6));
        goto L26
    L8:
        m0();
        goto L9
    }

    public static /* synthetic */ void S(View r0) {
        t0(r0);
    }

    public static /* synthetic */ void T(ModuleContainer r0, View r1) {
        r0.u0(r1);
    }

    public static /* synthetic */ void U(ModuleContainer r0, View r1) {
        r0.r0(r1);
    }

    static /* synthetic */ GameCoinStateData V(ModuleContainer r0) {
        return r0.s;
    }

    static /* synthetic */ void W(ModuleContainer r0) {
        r0.w0();
    }

    static /* synthetic */ GameCoinStateData X(ModuleContainer r0, GameCoinStateData r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ com.yy.base.event.kvo.helper.a Y(ModuleContainer r0) {
        return r0.q;
    }

    static /* synthetic */ com.yy.base.event.kvo.helper.a Z(ModuleContainer r0, com.yy.base.event.kvo.helper.a r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ int b0(ModuleContainer r0) {
        return r0.getContainerHeight();
    }

    static /* synthetic */ YYLinearLayout c0(ModuleContainer r0) {
        return r0.c;
    }

    private void createView(Context r3) {
        X2CUtils.mergeInflate(r3, getLayoutId(), this);
        setDescendantFocusability(393216);
        this.a = this;
        this.j = (FrameLayout) findViewById(R.id.module_content);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        u.X(new a(this), 3000);
        setClipChildren(false);
        setClipToPadding(false);
        o0();
    }

    static /* synthetic */ View d0(ModuleContainer r0) {
        return r0.a;
    }

    static /* synthetic */ void f0(ModuleContainer r0, View r1, int r2, int r3) {
        r0.x0(r1, r2, r3);
    }

    static /* synthetic */ void g0(ModuleContainer r0, AModuleData r1) {
        r0.setInnerBg(r1);
    }

    private int getContainerHeight() {
        View r0 = this.d;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getMeasuredHeight() + this.j.getMeasuredHeight();
    }

    static /* synthetic */ RoundImageView h0(ModuleContainer r0) {
        return r0.b;
    }

    static /* synthetic */ Bitmap i0(ModuleContainer r0) {
        return r0.p;
    }

    static /* synthetic */ Bitmap j0(ModuleContainer r0, Bitmap r1) {
        r0.p = r1;
        return r1;
    }

    private void n0() {
        if (this.b != null) goto L9;
        View r0 = findViewById(R.id.bg_stub);
        if (r0 != null) goto L7;
        return;
    L7:
        RoundImageView r1 = (RoundImageView) ((ViewStub) r0).inflate();
        this.b = r1;
        r1.l(false);
        return;
    }

    private void o0() {
        View r0 = this.a;
        if (r0 != null) goto L6;
        return;
    L6:
        if ((r0.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L8;
        return;
    L8:
        if (this.a.getLayoutParams() == null) goto L10;
        ViewGroup.MarginLayoutParams r1 = new ViewGroup.MarginLayoutParams(this.a.getLayoutParams());
    L11:
        this.a.setLayoutParams(r1);
        return;
    L10:
        r1 = new ViewGroup.MarginLayoutParams(-1, -1);
        goto L11
    }

    private void p0() {
        if (this.d != null) goto L12;
        View r0 = findViewById(R.id.header_stub);
        if (r0 != null) goto L7;
        return;
    L7:
        View r1 = ((ViewStub) r0).inflate();
        this.d = r1;
        this.f = (TextView) r1.findViewById(R.id.module_title);
        this.g = (TextView) this.d.findViewById(R.id.module_desc);
        this.i = (RecycleImageView) this.d.findViewById(R.id.more_icon);
        this.h = (YYTextView) this.d.findViewById(R.id.tv_coin_award);
        this.k = (FrameLayout) this.d.findViewById(R.id.operation_stub);
        this.i.setOnClickListener(new com.yy.hiyo.gamelist.home.adapter.module.f(this));
        if (e0.f() == true) goto L10;
        RecycleImageView r2 = this.i;
        r2.setPadding(r2.getPaddingStart(), this.i.getPaddingTop(), this.i.getPaddingEnd(), this.i.getPaddingBottom());
    L10:
        this.h.setOnClickListener(new com.yy.hiyo.gamelist.home.adapter.module.g());
        return;
    }

    private void q0() {
        if (this.c != null) goto L8;
        View r0 = findViewById(R.id.inner_bg_stub);
        if (r0 != null) goto L7;
        return;
    L7:
        this.c = (YYLinearLayout) ((ViewStub) r0).inflate();
    L8:
        View r1 = this.n;
        if (r1 != null) goto L11;
        return;
    L11:
        r1.post(new b(this));
    }

    private /* synthetic */ void r0(View r3) {
        Function2<View, Boolean, Void> r0 = this.r;
        if (r0 == null) goto L6;
        r0.invoke(r3, Boolean.FALSE);
        return;
    }

    private void setBottomMoreMargin(int r3) {
        BottomMoreView r0 = this.t;
        if (r0 != null) goto L5;
        return;
    L5:
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r1;
        if (r2.topMargin == r3) goto L12;
        r2.topMargin = r3;
        this.t.setLayoutParams(r2);
        return;
    L12:
        return;
    }

    private void setHeaderHeight(int r3) {
        View r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r1;
        if (r2.height == r3) goto L12;
        r2.height = r3;
        this.d.setLayoutParams(r2);
        return;
    L12:
        return;
    }

    private void setHeaderMargin(int r3) {
        View r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r1;
        if (r2.leftMargin == r3) goto L12;
        r2.leftMargin = r3;
        this.d.setLayoutParams(r2);
        return;
    L12:
        return;
    }

    private void setInnerBg(AModuleData r3) {
        q0();
        YYLinearLayout r0 = this.c;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
        this.c.setBackground(p.c(10, com.yy.base.utils.i.e(r3.bgColor)));
        return;
    }

    private void setModuleBg(String r3) {
        if (this.b != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == true) goto L8;
        com.yy.base.imageloader.g.H(this.b.getContext(), r3, new e(this));
        return;
    L8:
        this.b.setVisibility(8);
    }

    private void setShowCoinAward(GameCoinStateData r3) {
        AModuleData r0 = this.o;
        int r1 = 0;
        if (r0 != null) goto L5;
    L10:
        boolean r4 = false;
    L11:
        this.m = r4;
        if (this.h == null) goto L24;
        g r5 = this.u;
        if (r5 != null) goto L16;
    L17:
        YYTextView r6 = this.h;
        if (this.m == true) goto L21;
        r1 = 8;
    L21:
        r6.setVisibility(r1);
    L22:
        E0();
        return;
    L16:
        if (r5.a() == true) goto L22;
    L24:
        return;
    L5:
        if (r0.isGold == false) goto L10;
        if (r3 == null) goto L10;
        if (r3.isInit == true) goto L10;
        r4 = true;
        goto L11
    }

    private static /* synthetic */ void t0(View r1) {
        com.yy.hiyo.coins.base.f.e(ServiceManagerProxy.d(), false);
    }

    private /* synthetic */ void u0(View r3) {
        Function2<View, Boolean, Void> r0 = this.r;
        if (r0 == null) goto L6;
        r0.invoke(r3, Boolean.TRUE);
        return;
    }

    private void w0() {
        if (this.p != null) goto L5;
        return;
    L5:
        if (this.b != null) goto L7;
        return;
    L7:
        if (this.n == null) goto L17;
        f r0 = new f(this);
        if (getContainerHeight() <= 0) goto L12;
        r0.run();
        return;
    L12:
        this.n.post(r0);
        return;
    }

    private void x0(View r3, int r4, int r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.height == r5) goto L9;
    L10:
        r0.width = r4;
        r0.height = r5;
        r3.setLayoutParams(r0);
        return;
    L9:
        if (r0.width != r4) goto L10;
    }

    public static void z0(View r2, int r3, int r4, int r5, int r6) {
        if (r2 != null) goto L4;
        return;
    L4:
        ViewGroup.LayoutParams r0 = r2.getLayoutParams();
        if ((r0 instanceof ViewGroup.MarginLayoutParams) == false) goto L16;
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        if (r1.leftMargin == r3) goto L9;
    L14:
        r1.leftMargin = r3;
        r1.rightMargin = r4;
        r1.topMargin = r5;
        r1.bottomMargin = r6;
        r2.setLayoutParams(r1);
        return;
    L9:
        if (r1.rightMargin != r4) goto L14;
        if (r1.topMargin != r5) goto L14;
        if (r1.bottomMargin != r6) goto L14;
        return;
    }

    public void A0(View r2) {
        FrameLayout r0 = this.k;
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r0.removeAllViews();
        this.k.addView(r2);
        return;
    L8:
        return;
    }

    public void B0() {
        AModuleData r0 = this.o;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.l == r0.visible()) goto L13;
        m.l("ModuleContainer", "bindData hide mData.showModule: %b,  title: %s", new Object[]{Boolean.valueOf(this.o.visible()), this.o.title});
        if (this.o.visible() == false) goto L10;
        setVisibility(true);
        G0(this.o);
    L11:
        this.l = this.o.visible();
        return;
    L10:
        setVisibility(false);
        goto L11
    }

    public void E0() {
        if (r.e(this.o.bottomMoreText) == false) goto L5;
        BottomMoreView r0 = this.t;
        if (r0 == null) goto L19;
        r0.setVisibility(8);
    L19:
        if (this.i != null) goto L21;
        return;
    L21:
        AModuleData r1 = this.o;
        if (r1 != null) goto L24;
    L28:
        RecycleImageView r2 = this.i;
    L29:
        r2.setVisibility(8);
        return;
    L24:
        if (r1.hasMore() == false) goto L28;
        if (this.m == true) goto L28;
        this.i.setVisibility(0);
        this.i.setImageResource(this.o.moreIconId);
        com.yy.hiyo.gamelist.home.statistics.h r3 = com.yy.hiyo.gamelist.home.statistics.h.f;
        AModuleData r4 = this.o;
        r3.f(r4.moduleId, String.valueOf(r4.tabId), "1", null);
        return;
    L5:
        if (this.t != null) goto L9;
        this.t = new BottomMoreView(getContext());
        YYPlaceHolderView r5 = (YYPlaceHolderView) findViewById(R.id.bottomMoreHolder);
        if (r5 == null) goto L9;
        r5.c(this.t);
    L9:
        setBottomMoreMargin(this.o.moduleMoreTop);
        BottomMoreView r6 = this.t;
        if (r6 == null) goto L12;
        r6.setData(this.o.bottomMoreText);
        this.t.setVisibility(0);
        com.yy.hiyo.gamelist.home.statistics.h r7 = com.yy.hiyo.gamelist.home.statistics.h.f;
        AModuleData r8 = this.o;
        r7.f(r8.moduleId, String.valueOf(r8.tabId), "2", null);
        this.t.setOnClickListener(new h(this));
    L12:
        r2 = this.i;
        if (r2 != null) goto L29;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r1) {
        super.dispatchDraw(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void draw(Canvas r1) {
        super.draw(r1);
    }

    public FrameLayout getHeaderOperationViewContainer() {
        return this.k;
    }

    protected int getLayoutId() {
        return R.layout.layout_home_module_container;
    }

    public ViewGroup getModuleContainer() {
        return this.j;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void k0(AModuleData r5) {
        if (this.o == r5) goto L10;
        this.o = r5;
        if (r5.visible() == false) goto L7;
        setVisibility(true);
        G0(r5);
    L8:
        this.l = r5.visible();
        return;
    L7:
        m.l("ModuleContainer", "bindData hide title: %s", new Object[]{this.o.title});
        setVisibility(false);
        goto L8
    }

    public void m0() {
        View r0 = this.d;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    @KvoMethodAnnotation(name = "isInit", sourceClass = GameCoinStateData.class, thread = 1)
    public void onInitChanged(com.yy.base.event.kvo.b r1) {
        setShowCoinAward((GameCoinStateData) r1.t());
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        if (this.n == null) goto L9;
        YYLinearLayout r5 = this.c;
        if (r5 == null) goto L9;
        if (r5.getVisibility() != 0) goto L9;
        this.n.post(new c(this));
    L9:
        w0();
    }

    public void setCallback(g r1) {
        this.u = r1;
    }

    public void setCoinAwardVisibility(boolean r2) {
        YYTextView r0 = this.h;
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

    public void setModuleContentView(View r4) {
        if ((r4.getParent() instanceof ViewGroup) == false) goto L5;
        ((ViewGroup) r4.getParent()).removeView(r4);
    L5:
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -2);
        this.n = r4;
        this.j.addView(r4, r0);
    }

    public void setMoreClickListener(Function2<View, Boolean, Void> r1) {
        this.r = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void setVisibility(int r2) {
        super.setVisibility(r2);
        if (r2 != 8) goto L10;
        AModuleData r3 = this.o;
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.clearMarginOnGone == false) goto L12;
        z0(this, 0, 0, 0, 0);
        return;
    L12:
        return;
    }

    public void setVisibility(boolean r4) {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        int r1 = 0;
        if (r0 == null) goto L8;
        if (r4 == false) goto L6;
        r0.height = -2;
        r0.width = -1;
    L7:
        setLayoutParams(r0);
        goto L8
    L6:
        r0.height = 0;
        r0.width = 0;
    L8:
        if (r4 == true) goto L11;
        r1 = 8;
    L11:
        setVisibility(r1);
    }

    public void v0() {
        FrameLayout r0 = this.k;
        if (r0 == null) goto L6;
        r0.removeAllViews();
        return;
    }
}
