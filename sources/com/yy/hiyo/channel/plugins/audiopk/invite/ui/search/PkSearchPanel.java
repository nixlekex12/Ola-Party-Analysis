package com.yy.hiyo.channel.plugins.audiopk.invite.ui.search;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.plugins.audiopk.databinding.i;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.m;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.SearchRoomsTabPage;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.SearchTabPage;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.page.SearchUserTabPage;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PkSearchPanel extends l {

    @NotNull
    private final m a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.audiopk.service.base.a b;

    @NotNull
    private final i c;

    @NotNull
    private final j d;

    @NotNull
    private final List<SearchTabPage> f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    public static final class a extends PagerAdapter {
        final /* synthetic */ PkSearchPanel h;

        a(PkSearchPanel r1) {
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
            return PkSearchPanel.Z(this.h).size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int r2) {
            return ((SearchTabPage) PkSearchPanel.Z(this.h).get(r2)).getTabName();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "container");
            SearchTabPage r4 = (SearchTabPage) PkSearchPanel.Z(this.h).get(r3);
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

    public PkSearchPanel(@NotNull Context r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.plugins.audiopk.service.base.a r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "searchService");
        super(r4);
        this.a = r5;
        this.b = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        i r9 = i.c(r8);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(LayoutCha…rchPanelBinding::inflate)");
        this.c = r9;
        this.d = k.b(new PkSearchPanel$pkSearchPanel$2(this));
        this.f = new ArrayList();
        this.g = k.b(new PkSearchPanel$mTabLayout$2(this));
        this.h = k.b(new PkSearchPanel$mViewPager$2(this));
        setContent(getPkSearchPanel());
        ViewGroup.LayoutParams r10 = getPkSearchPanel().getLayoutParams();
        Intrinsics.f(r10, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r11 = (RelativeLayout.LayoutParams) r10;
        r11.width = -1;
        r11.height = -1;
        r11.addRule(12);
        getPkSearchPanel().setLayoutParams(r11);
        ViewGroup.LayoutParams r12 = r9.f.getLayoutParams();
        r12.height = StatusBarManager.INSTANCE.getStatusBarHeightWithDefault(r4);
        r9.f.setLayoutParams(r12);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r13 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r9 = i.c(r13);
        goto L7
    }

    public static /* synthetic */ void U(PkSearchPanel r0, View r1) {
        d0(r0, r1);
    }

    public static /* synthetic */ void V(PkSearchPanel r0, View r1) {
        g0(r0, r1);
    }

    public static /* synthetic */ void W(PkSearchPanel r0, int r1) {
        c0(r0, r1);
    }

    public static /* synthetic */ boolean X(PkSearchPanel r0, TextView r1, int r2, KeyEvent r3) {
        return f0(r0, r1, r2, r3);
    }

    public static final /* synthetic */ i Y(PkSearchPanel r0) {
        return r0.c;
    }

    public static final /* synthetic */ List Z(PkSearchPanel r0) {
        return r0.f;
    }

    private final void b0(int r7) {
        List<SearchTabPage> r0 = this.f;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        r0.add(new SearchUserTabPage(r2, this.b, this.a));
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        r0.add(new SearchRoomsTabPage(r3, this.b, this.a));
        getMViewPager().setAdapter(new a(this));
        getMTabLayout().setOnTabPositionChangedListener(new d(this));
        getMTabLayout().setViewPager(getMViewPager());
        getMTabLayout().setCurrentTab(r7);
        getMTabLayout().D(r7);
    }

    private static final void c0(PkSearchPanel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.f.get(r3).r3(r2.c.b.getText().toString());
        YYEditText r4 = r2.c.b;
        if (r3 != 0) goto L5;
        int r5 = R.string.audio_pk_search_input_user_hint;
    L6:
        r4.setHint(r5);
        return;
    L5:
        r5 = R.string.audio_pk_search_input_room_hint;
        goto L6
    }

    private static final void d0(PkSearchPanel r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a0.b(r1.getContext(), r1.c.b);
        r1.hide(false);
        r1.a.G1(true);
    }

    private static final boolean f0(PkSearchPanel r0, TextView r1, int r2, KeyEvent r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2 != 3) goto L6;
        r0.h0(r1.getText().toString());
        return true;
    L6:
        return false;
    }

    private static final void g0(PkSearchPanel r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c.b.setText("");
        a0.d(r1.getContext(), r1.c.b);
    }

    private final SlidingTabLayout getMTabLayout() {
        return (SlidingTabLayout) this.g.getValue();
    }

    private final YYViewPager getMViewPager() {
        return (YYViewPager) this.h.getValue();
    }

    private final YYConstraintLayout getPkSearchPanel() {
        return (YYConstraintLayout) this.d.getValue();
    }

    private final void h0(String r3) {
        if (r3.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        this.f.get(getMViewPager().getCurrentItem()).search(r3);
        a0.b(getContext(), this.c.b);
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final void initView() {
        this.c.c.setOnClickListener(new com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.a(this));
        this.c.b.setImeActionLabel(getResources().getString(R.string.search), 3);
        this.c.b.setOnEditorActionListener(new b(this));
        this.c.d.setOnClickListener(new c(this));
        b0(0);
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        this.c.b.setText("");
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShown() {
        super.onShown();
        a0.g(getContext(), this.c.b);
    }
}
