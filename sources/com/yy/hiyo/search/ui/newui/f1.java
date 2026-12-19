package com.yy.hiyo.search.ui.newui;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ua;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.search.base.NSearchType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f1 extends YYLinearLayout implements com.yy.framework.core.t {

    @NotNull
    public static final d k = null;

    @NotNull
    private final String a;

    @NotNull
    private final View b;

    @NotNull
    private final EditText c;

    @NotNull
    private final View d;

    @NotNull
    private final SlidingTabLayout f;

    @NotNull
    private final ViewPager g;

    @NotNull
    private final NSearchInputAssociateView h;

    @NotNull
    private final List<NSearchTabPage> i;
    private boolean j;

    public static final class a implements View.OnFocusChangeListener {
        final /* synthetic */ f1 a;

        a(f1 r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(@Nullable View r2, boolean r3) {
            if (r3 == true) goto L4;
            return;
        L4:
            if (f1.H(this.a) == true) goto L6;
            f1.M(this.a, true);
            return;
        L6:
            String r4 = kotlin.text.h.f1(f1.J(this.a).getText().toString()).toString();
            if (r4.length() < 2) goto L12;
            f1.F(this.a).J(r4);
            return;
        }
    }

    public static final class b implements TextWatcher {
        final /* synthetic */ f1 a;

        b(f1 r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
            if (f1.H(this.a) == true) goto L5;
            f1.M(this.a, true);
            return;
        L5:
            f1.F(this.a).J(kotlin.text.h.f1(String.valueOf(r1)).toString());
        }
    }

    public static final class c implements NSearchInputAssociateView.a {
        final /* synthetic */ f1 a;

        c(f1 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.search.ui.newui.NSearchInputAssociateView.a
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            String r4 = kotlin.text.h.f1(r3).toString();
            f1.M(this.a, false);
            f1.J(this.a).setText(r4);
            f1.J(this.a).setSelection(r4.length());
            f1.L(this.a, r4);
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class e {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[NSearchType.values().length];
            r0[NSearchType.ROOM.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[NSearchType.USER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[NSearchType.GAME.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[NSearchType.JIAYUAN.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[NSearchType.TOPIC.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final class f extends PagerAdapter {
        final /* synthetic */ f1 h;

        f(f1 r1) {
            this.h = r1;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r1, "container");
            Intrinsics.checkNotNullParameter(r3, "any");
            if ((r3 instanceof View) == false) goto L6;
            r1.removeView((View) r3);
            return;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return f1.K(this.h).size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public CharSequence getPageTitle(int r2) {
            return ((NSearchTabPage) f1.K(this.h).get(r2)).getTabName();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "container");
            NSearchTabPage r4 = (NSearchTabPage) f1.K(this.h).get(r3);
            r2.addView(r4);
            return r4;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "any");
            return Intrinsics.c(r3, r2);
        }
    }

    public static final class g implements com.yy.weight.tablayout.e {
        final /* synthetic */ Map<Integer, String> a;

        g(Map<Integer, String> r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.e
        public void H7(int r1) {
        }

        @Override // com.yy.weight.tablayout.e
        public /* synthetic */ boolean M0(int r1) {
            return com.yy.weight.tablayout.d.a(this, r1);
        }

        @Override // com.yy.weight.tablayout.e
        public void o4(int r4) {
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_tab_show").p("tab_show_source", "3");
            String r5 = this.a.get(Integer.valueOf(r4));
            if (r5 != null) goto L5;
            r5 = "0";
        L5:
            com.yy.yylite.commonbase.hiido.i.O(r0.p("business_type", r5));
        }
    }

    @SourceDebugExtension
    public static final class h implements ViewPager.OnPageChangeListener {
        final /* synthetic */ f1 a;

        h(f1 r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(f1 r0, int r1) {
            b(r0, r1);
        }

        private static final void b(f1 r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            ((NSearchTabPage) f1.K(r1).get(r2)).s();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(final int r6) {
            Iterator r0 = f1.K(this.a).iterator();
            int r2 = 0;
        L4:
            if (r0.hasNext() == false) goto L13;
            Object r3 = r0.next();
            int r4 = r2 + 1;
            if (r2 >= 0) goto L8;
            kotlin.collections.r.v();
        L8:
            NSearchTabPage r5 = (NSearchTabPage) r3;
            if (r2 != r6) goto L11;
            boolean r7 = true;
        L12:
            r5.setCurrentTab(r7);
            r2 = r4;
            goto L4
        L11:
            r7 = false;
            goto L12
        L13:
            final f1 r1 = this.a;
            com.yy.base.taskexecutor.u.X(new g1(r1, r6), 100);
        }
    }

    static {
        k = new d(null);
    }

    public f1(@Nullable final Context r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "mDefaultKeywords");
        super(r6);
        this.a = r7;
        this.i = new ArrayList();
        com.yy.hiyo.aab.b r0 = com.yy.hiyo.aab.b.a;
        Intrinsics.e(r6);
        r0.a(r6, R.layout.n_search_result_page, this);
        View r1 = findViewById(R.id.nsrp_back);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.nsrp_back)");
        this.b = r1;
        View r2 = findViewById(R.id.nsrp_input);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.nsrp_input)");
        EditText r3 = (EditText) r2;
        this.c = r3;
        View r4 = findViewById(R.id.nsrp_clear);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.nsrp_clear)");
        this.d = r4;
        View r5 = findViewById(R.id.nsrp_tab_layout);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.nsrp_tab_layout)");
        this.f = (SlidingTabLayout) r5;
        View r8 = findViewById(R.id.nsrp_viewpager);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.nsrp_viewpager)");
        this.g = (ViewPager) r8;
        View r9 = findViewById(R.id.nsrp_associate);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.nsrp_associate)");
        NSearchInputAssociateView r10 = (NSearchInputAssociateView) r9;
        this.h = r10;
        r3.setText(r7);
        r3.setSelection(r7.length());
        r3.setOnEditorActionListener(new b1(this, r6));
        r3.setOnFocusChangeListener(new a(this));
        r3.setOnClickListener(new c1(this));
        r3.addTextChangedListener(new b(this));
        r10.setClickListener(new c(this));
        r1.setOnClickListener(new d1());
        r4.setOnClickListener(new e1(this));
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.R0, this);
        if (com.yy.base.utils.d1.g("key_window_show_focus", true) == true) goto L6;
        r3.requestFocus();
        return;
    }

    public static /* synthetic */ void A(f1 r0, View r1) {
        C(r0, r1);
    }

    private static final boolean B(f1 r0, Context r1, TextView r2, int r3, KeyEvent r4) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r3 != 3) goto L10;
        String r5 = kotlin.text.h.f1(r0.c.getText().toString()).toString();
        if (CommonExtensionsKt.k(r5) == false) goto L7;
        r0.P(r5);
        return true;
    L7:
        ToastUtils.n(r1, com.yy.base.utils.x0.k(R.string.tips_search_null));
        return true;
    L10:
        return true;
    }

    private static final void C(f1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        String r4 = kotlin.text.h.f1(r2.c.getText().toString()).toString();
        if (r4.length() < 2) goto L6;
        r2.h.J(r4);
        return;
    }

    private static final void D(View r1) {
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.CLOSE_N_HOME_SEARCH_RESULT_WINDOW);
    }

    private static final void E(f1 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.setText("");
    }

    public static final /* synthetic */ NSearchInputAssociateView F(f1 r0) {
        return r0.h;
    }

    public static final /* synthetic */ boolean H(f1 r0) {
        return r0.j;
    }

    public static final /* synthetic */ EditText J(f1 r0) {
        return r0.c;
    }

    public static final /* synthetic */ List K(f1 r0) {
        return r0.i;
    }

    public static final /* synthetic */ void L(f1 r0, String r1) {
        r0.P(r1);
    }

    public static final /* synthetic */ void M(f1 r0, boolean r1) {
        r0.j = r1;
    }

    private final void N() {
        ua r0 = (ua) UnifyConfig.INSTANCE.getConfigData(BssCode.SEARCH_TAB_ORDER);
        if (r0 == null) goto L5;
        String[] r1 = r0.a();
    L6:
        LinkedHashMap r2 = new LinkedHashMap();
        List<NSearchTabPage> r3 = this.i;
        r3.add(new NSearchAllTabPage(getContext()));
        int r4 = 0;
        if (r1 != null) goto L12;
        r3.add(new NSearchUserTabPage(getContext()));
        if (com.yy.base.env.a.e() == true) goto L11;
        r3.add(new NSearchRoomTabPage(getContext()));
    L11:
        r3.add(new NSearchGameTabPage(getContext()));
        r3.add(new NSearchJiayuanTabPage(getContext()));
        r3.add(new NSearchTopicTabPage(getContext()));
    L41:
        Iterator<T> r5 = this.i.iterator();
        int r6 = 0;
    L43:
        if (r5.hasNext() == false) goto L67;
        Object r7 = r5.next();
        int r8 = r6 + 1;
        if (r6 >= 0) goto L47;
        kotlin.collections.r.v();
    L47:
        NSearchTabPage r9 = (NSearchTabPage) r7;
        if ((r9 instanceof NSearchUserTabPage) == false) goto L52;
        Integer r10 = Integer.valueOf(r6);
        String r11 = "2";
    L50:
        r2.put(r10, r11);
    L66:
        r6 = r8;
        goto L43
    L52:
        if ((r9 instanceof NSearchGameTabPage) == false) goto L55;
        r10 = Integer.valueOf(r6);
        r11 = "6";
        goto L50
    L55:
        if ((r9 instanceof NSearchRoomTabPage) == false) goto L58;
        r10 = Integer.valueOf(r6);
        r11 = "4";
        goto L50
    L58:
        if ((r9 instanceof NSearchJiayuanTabPage) == false) goto L61;
        r10 = Integer.valueOf(r6);
        r11 = "5";
        goto L50
    L61:
        if ((r9 instanceof NSearchAllTabPage) == false) goto L64;
        r2.put(Integer.valueOf(r6), "1");
        goto L66
    L64:
        if ((r9 instanceof NSearchTopicTabPage) == false) goto L66;
        r10 = Integer.valueOf(r6);
        r11 = "7";
        goto L50
    L67:
        this.g.setAdapter(new f(this));
        this.f.setViewPager(this.g);
        this.f.setOnTabSelectListener(new g(r2));
        this.g.addOnPageChangeListener(new h(this));
        if (((com.yy.hiyo.search.base.a) ServiceManagerProxy.getService(com.yy.hiyo.search.base.a.class)).a().getSearchClickFrom() != 8) goto L81;
        Iterator<NSearchTabPage> r12 = this.i.iterator();
        int r13 = 0;
    L71:
        if (r12.hasNext() == false) goto L76;
        if ((r12.next() instanceof NSearchUserTabPage) == true) goto L77;
        r13 = r13 + 1;
    L77:
        if (r13 == (-1)) goto L81;
        r4 = r13;
        goto L81
    L76:
        r13 = -1;
    L81:
        if (r4 >= this.i.size()) goto L102;
        this.f.setCurrentTab(r4);
        this.f.D(r4);
        this.i.get(r4).setCurrentTab(true);
        com.yy.yylite.commonbase.hiido.a r14 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "active_search_tab_show").p("tab_show_source", "1");
        String r15 = (String) r2.get(Integer.valueOf(r4));
        if (r15 != null) goto L85;
        r15 = "0";
    L85:
        com.yy.yylite.commonbase.hiido.i.O(r14.p("business_type", r15));
        return;
    L102:
        return;
    L12:
        int r16 = r1.length;
        int r17 = 0;
    L13:
        if (r17 >= r16) goto L41;
        String r18 = r1[r17];
        switch(r18.hashCode()) {
            case 3165170: goto L35;
            case 3506395: goto L30;
            case 3599307: goto L26;
            case 106437350: goto L22;
            case 110546223: goto L18;
            default: goto L40;
        };
    L18:
        if (r18.equals("topic") == false) goto L40;
        NSearchTabPage r19 = new NSearchTopicTabPage(getContext());
    L33:
        r3.add(r19);
        goto L40
    L22:
        if (r18.equals("party") == false) goto L40;
        r19 = new NSearchJiayuanTabPage(getContext());
        goto L33
    L26:
        if (r18.equals("user") == false) goto L40;
        r19 = new NSearchUserTabPage(getContext());
        goto L33
    L30:
        if (r18.equals("room") == false) goto L40;
        r19 = new NSearchRoomTabPage(getContext());
        goto L33
    L35:
        if (r18.equals("game") == false) goto L40;
        if (com.yy.base.env.a.e() == true) goto L40;
        r19 = new NSearchGameTabPage(getContext());
    L40:
        r17 = r17 + 1;
        goto L13
    L5:
        r1 = null;
        goto L6
    }

    private static final void O(f1 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.N();
        r1.P(r1.a);
    }

    private final void P(String r3) {
        String r4 = kotlin.text.h.f1(r3).toString();
        this.h.setVisibility(8);
        if (r4.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        if (Intrinsics.c(r4, ((com.yy.hiyo.search.base.c) ServiceManagerProxy.getService(com.yy.hiyo.search.base.c.class)).a().curSearchContent) == true) goto L16;
        com.yy.base.utils.a0.a((Activity) getContext());
        ((com.yy.hiyo.search.base.a) ServiceManagerProxy.getService(com.yy.hiyo.search.base.a.class)).aa(r4);
        Iterator<NSearchTabPage> r1 = this.i.iterator();
    L12:
        if (r1.hasNext() == false) goto L17;
        r1.next().u(r4);
        goto L12
    L17:
        return;
    L16:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public static /* synthetic */ void r(f1 r0, View r1) {
        E(r0, r1);
    }

    public static /* synthetic */ boolean s(f1 r0, Context r1, TextView r2, int r3, KeyEvent r4) {
        return B(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void u(View r0) {
        D(r0);
    }

    public static /* synthetic */ void z(f1 r0) {
        O(r0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r5) {
        if (r5 == null) goto L42;
        Object r6 = r5.b;
        if (r6 == null) goto L43;
        Intrinsics.checkNotNullExpressionValue(r6, "extObj");
        NSearchType r7 = (NSearchType) r6;
        ua r0 = (ua) UnifyConfig.INSTANCE.getConfigData(BssCode.SEARCH_TAB_ORDER);
        if (r0 == null) goto L8;
        String[] r1 = r0.a();
    L9:
        int r8 = e.a[r7.ordinal()];
        int r2 = 2;
        if (r8 == 1) goto L36;
        if (r8 == 2) goto L30;
        r2 = 3;
        if (r8 == 3) goto L26;
        int r3 = 4;
        if (r8 != 4) goto L17;
        ViewPager r9 = this.g;
        if (r1 == null) goto L40;
        String r4 = "party";
    L39:
        r2 = kotlin.collections.j.Q(r1, r4);
    L40:
        r9.setCurrentItem(r2 + 1);
        return;
    L17:
        if (r8 != 5) goto L46;
        ViewPager r10 = this.g;
        if (r1 == null) goto L22;
        r3 = kotlin.collections.j.Q(r1, "topic");
    L22:
        r10.setCurrentItem(r3 + 1);
        return;
    L46:
        return;
    L26:
        ViewPager r11 = this.g;
        if (r1 == null) goto L29;
        String r12 = "game";
    L33:
        int r13 = kotlin.collections.j.Q(r1, r12);
    L35:
        r11.setCurrentItem(r13 + 1);
        return;
    L29:
        r13 = 1;
        goto L35
    L30:
        r11 = this.g;
        if (r1 == null) goto L34;
        r12 = "user";
        goto L33
    L34:
        r13 = 0;
        goto L35
    L36:
        r9 = this.g;
        if (r1 == null) goto L40;
        r4 = "room";
        goto L39
    L8:
        r1 = null;
        goto L9
    L43:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.base.thread.c.f(1, new a1(this), 300);
    }
}
