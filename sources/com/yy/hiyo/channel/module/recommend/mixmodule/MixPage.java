package com.yy.hiyo.channel.module.recommend.mixmodule;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.w6;
import com.yy.appbase.unifyconfig.config.x6;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.bbs.base.h;
import com.yy.hiyo.bbs.base.k;
import com.yy.hiyo.channel.base.q;
import com.yy.hiyo.mvp.base.f;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MixPage extends YYFrameLayout implements h.b {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.databinding.a a;
    private int b;
    private int c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ MixPage a;
        final /* synthetic */ List<TabInfo> b;

        b(MixPage r1, List<TabInfo> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            MixPage.lc(this.a, r3, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.mixmodule.MixPage$setPresenter$2, reason: invalid class name */
    public static final class AnonymousClass2 implements com.yy.appbase.common.b<Long, String> {
        final /* synthetic */ List<TabInfo> a;
        final /* synthetic */ d b;
        final /* synthetic */ MixPage c;
        final /* synthetic */ h.a d;

        AnonymousClass2(List<TabInfo> r1, d r2, MixPage r3, h.a r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void b(List r0, d r1, MixPage r2, h.a r3) {
            e(r0, r1, r2, r3);
        }

        private static final void e(List r3, d r4, final MixPage r5, final h.a r6) {
            Intrinsics.checkNotNullParameter(r3, "$tabList");
            Intrinsics.checkNotNullParameter(r4, "$tabAdapter");
            Intrinsics.checkNotNullParameter(r5, "this$0");
            Intrinsics.checkNotNullParameter(r6, "$presenter");
            r3.add(new TabInfo(TabType.KTV_WORKS, new MixPage$setPresenter$2$onSuccess$1$1(r5, r6)));
            r4.notifyDataSetChanged();
            MixPage.jc(r5).b.r();
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void a(String r1) {
            c(r1);
        }

        public void c(@Nullable String r4) {
            MixViewPager.l = false;
            m.l("MixPage", "getKTVWorksListNum error " + r4, new Object[0]);
        }

        public void d(@Nullable Long r6) {
            if (r6 != null) goto L5;
        L7:
            MixViewPager.l = false;
            return;
        L5:
            if (r6.longValue() <= 0) goto L7;
            m.l("MixPage", "request show works tab success", new Object[0]);
            MixViewPager.l = true;
            final List<TabInfo> r7 = this.a;
            final d r0 = this.b;
            final MixPage r1 = this.c;
            final h.a r2 = this.d;
            u.X(new c(r7, r0, r1, r2), 100);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033151").p("function_id", "KTV_works_click").p("KTV_works_source", "2"));
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void onSuccess(Long r1) {
            d(r1);
        }
    }

    static {
        d = new a(null);
    }

    @JvmOverloads
    public MixPage(@NotNull final Context r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r3 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.module.recommend.databinding.a r0 = com.yy.hiyo.channel.module.recommend.databinding.a.c(r3, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Bbs…lMixPageBinding::inflate)");
        this.a = r0;
        this.c = -1;
        this.b = r7;
        r0.c.setNavigationOnClickListener(new com.yy.hiyo.channel.module.recommend.mixmodule.b(r6));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r4 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        r0 = com.yy.hiyo.channel.module.recommend.databinding.a.c(r4, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(Context r0, View r1) {
        hc(r0, r1);
    }

    private static final void hc(Context r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "$context");
        m.l("MixPage", "click back " + r2, new Object[0]);
        if ((r2 instanceof Activity) == false) goto L5;
        Activity r4 = (Activity) r2;
    L6:
        if (r4 == null) goto L9;
        r4.onBackPressed();
        return;
    L9:
        return;
    L5:
        r4 = null;
        goto L6
    }

    public static final /* synthetic */ com.yy.hiyo.channel.module.recommend.databinding.a jc(MixPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ void lc(MixPage r0, int r1, List r2) {
        r0.pc(r1, r2);
    }

    private final boolean mc() {
        w6 r0 = (w6) UnifyConfig.INSTANCE.getConfigData(BssCode.KTV_WORKS_SAVE_ENTRANCE);
        Boolean r1 = null;
        if (r0 == null) goto L5;
        x6 r2 = r0.a();
    L6:
        if (r2 == null) goto L13;
        x6 r3 = r0.a();
        if (r3 == null) goto L10;
        r1 = Boolean.valueOf(r3.a());
    L10:
        Intrinsics.e(r1);
        if (r1.booleanValue() == false) goto L13;
        return true;
    L13:
        return false;
    L5:
        r2 = null;
        goto L6
    }

    private final void pc(int r6, List<TabInfo> r7) {
        int r0 = r.o(r7);
        int r1 = this.c;
        boolean r2 = true;
        if (r1 < 0) goto L6;
        if (r1 > r0) goto L6;
        boolean r3 = true;
    L7:
        k r4 = null;
        if (r3 == false) goto L15;
        KeyEvent.Callback r5 = r7.get(r1).a();
        if ((r5 instanceof k) == false) goto L12;
        k r8 = (k) r5;
    L13:
        if (r8 == null) goto L15;
        r8.onPageHide();
        goto L15
    L12:
        r8 = null;
    L15:
        if (r6 >= 0) goto L17;
    L19:
        r2 = false;
    L20:
        if (r2 == false) goto L26;
        KeyEvent.Callback r9 = r7.get(r6).a();
        if ((r9 instanceof k) == false) goto L24;
        r4 = (k) r9;
    L24:
        if (r4 == null) goto L26;
        r4.onPageShow();
    L26:
        this.c = r6;
        return;
    L17:
        if (r6 > r.o(r7)) goto L19;
    L6:
        r3 = false;
        goto L7
    }

    @NotNull
    public View getTitleBar() {
        YYToolBar r0 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleBar");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setPresenter(@NotNull final h.a r7) {
        Intrinsics.checkNotNullParameter(r7, "presenter");
        List<TabInfo> r0 = r.r(new TabInfo[]{new TabInfo(TabType.MY_CHANNEL, new MixPage$setPresenter$tabList$1(this, r7)), new TabInfo(TabType.HISTORY, new MixPage$setPresenter$tabList$2(this))});
        d r1 = new d(r0);
        if (mc() == true) goto L5;
        MixViewPager.l = false;
    L9:
        int r8 = MixViewPager.k;
        this.a.d.setAdapter(r1);
        com.yy.hiyo.channel.module.recommend.databinding.a r2 = this.a;
        r2.b.setViewPager(r2.d);
        PagerAdapter r3 = this.a.d.getAdapter();
        if (r3 == null) goto L12;
        r3.notifyDataSetChanged();
    L12:
        int r4 = this.b;
        if (r4 < 0) goto L17;
        r8 = r4;
    L17:
        if (r8 < r0.size()) goto L19;
        r8 = 0;
    L19:
        this.a.d.setCurrentItem(r8, false);
        this.a.d.addOnPageChangeListener(new b(this, r0));
        pc(r8, r0);
        return;
    L5:
        if (MixViewPager.l == false) goto L7;
        m.l("MixPage", "has showed works tab", new Object[0]);
        r0.add(new TabInfo(TabType.KTV_WORKS, new AnonymousClass1(this, r7)));
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033151").p("function_id", "KTV_works_click").p("KTV_works_source", "2"));
        goto L9
    L7:
        m.l("MixPage", "request show works tab", new Object[0]);
        ((q) ServiceManagerProxy.getService(q.class)).Mf(new AnonymousClass2(r0, r1, this, r7));
        goto L9
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((h.a) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        f.b(this, r1);
    }
}
