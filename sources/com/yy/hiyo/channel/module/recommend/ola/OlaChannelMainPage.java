package com.yy.hiyo.channel.module.recommend.ola;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.module.recommend.base.OlaTabStatus;
import com.yy.hiyo.channel.module.recommend.base.h;
import com.yy.hiyo.channel.module.recommend.databinding.i2;
import com.yy.hiyo.channel.module.recommend.v3.ui.follow.FollowFloatView;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class OlaChannelMainPage extends YYFrameLayout {

    @NotNull
    private final com.yy.base.event.kvo.helper.a a;

    @NotNull
    private final i2 b;

    @NotNull
    private List<? extends Pair<OlaTopTab, ? extends h>> c;

    @NotNull
    private final YYViewPager d;

    @NotNull
    private final ViewPager.SimpleOnPageChangeListener f;

    @NotNull
    private final j g;

    @SourceDebugExtension
    public static final class a extends ViewPager.SimpleOnPageChangeListener {
        private int a;
        final /* synthetic */ OlaChannelMainPage b;

        a(OlaChannelMainPage r1) {
            this.b = r1;
            this.a = -1;
        }

        public static /* synthetic */ void a(OlaChannelMainPage r0, int r1) {
            c(r0, r1);
        }

        private final void b(ViewGroup r11, int r12) {
            Pair r0 = (Pair) OlaChannelMainPage.xc(this.b).get(r12);
            m.l("OlaChannelMainPage", "inflateTabPage " + r11 + ", pos=" + r12 + ", count=" + r11.getChildCount() + ", " + r0.getFirst(), new Object[0]);
            boolean r4 = true;
            if (((OlaTopTab) r0.getFirst()).d() != 0) goto L5;
        L6:
            v.r().a(com.yy.framework.core.d.MSG_ENTER_CHANNEL);
        L7:
            View r1 = ((h) r0.getSecond()).B();
            if (r11.indexOfChild(r1) != (-1)) goto L11;
            r4 = false;
        L11:
            if (r4 == false) goto L14;
            m.l("OlaChannelMainPage", "inflateTabPage  position " + r12 + ", view is added, do nothing", new Object[0]);
            return;
        L14:
            long r8 = System.currentTimeMillis();
            r11.removeAllViews();
            if (r1.getParent() != null) goto L17;
        L25:
            r11.addView(r1, -1, -1);
            ((h) r0.getSecond()).C();
            m.l("OlaChannelMainPage", "inflateTabPage " + r0 + ", add view " + (System.currentTimeMillis() - r8) + " ms", new Object[0]);
            return;
        L17:
            if ((r1.getParent() instanceof ViewGroup) == false) goto L25;
            ViewParent r13 = r1.getParent();     // Catch: Exception -> L20
            Intrinsics.f(r13, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L20
            ((ViewGroup) r13).removeView(r1);     // Catch: Exception -> L20
        L20:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (g.f == false) goto L25;
            throw e;
        L5:
            if (((OlaTopTab) r0.getFirst()).d() != 1) goto L7;
            goto L6
        }

        private static final void c(OlaChannelMainPage r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            ((OlaTopTab) ((Pair) OlaChannelMainPage.xc(r1).get(r2)).getFirst()).f(true);
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(final int r4) {
            super.onPageSelected(r4);
            int r0 = this.a;
            if (r0 < 0) goto L6;
            if (r0 == r4) goto L6;
            ((OlaTopTab) ((Pair) OlaChannelMainPage.xc(this.b).get(this.a)).getFirst()).f(false);
        L6:
            PagerAdapter r1 = OlaChannelMainPage.qc(this.b).l.getAdapter();
            Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.module.recommend.ola.PagerAdapter");
            ViewGroup r2 = ((com.yy.hiyo.channel.module.recommend.ola.f) r1).c(r4);
            b(r2, r4);
            View r3 = r2.getChildAt(0);
            final OlaChannelMainPage r5 = this.b;
            r3.post(new com.yy.hiyo.channel.module.recommend.ola.d(r5, r4));
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ Pair a;
        final /* synthetic */ com.yy.hiyo.channel.module.recommend.base.d b;

        public b(Pair r1, com.yy.hiyo.channel.module.recommend.base.d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((h) this.a.getSecond()).b(this.b.b(), this.b.a());
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ OlaChannelMainPage a;

        public c(OlaChannelMainPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            OlaChannelMainPage.uc(this.a).onPageShown();
            com.yy.hiyo.channel.module.recommend.v3.data.a.a.b(null, false);
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ OlaChannelMainPage a;

        public d(OlaChannelMainPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            OlaChannelMainPage.Ac(this.a);
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ OlaChannelMainPage a;

        public e(OlaChannelMainPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final OlaChannelMainPage r1 = this.a;
            ServiceManagerProxy.b(new f(new OlaChannelMainPage$setSign$1$1(r1)));
        }
    }

    @SourceDebugExtension
    public static final class f<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public f(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.newhome.v5.b.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @JvmOverloads
    public OlaChannelMainPage(@NotNull final Context r9, @Nullable AttributeSet r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        super(r9, r10);
        this.a = new com.yy.base.event.kvo.helper.a(this);
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r1 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        i2 r12 = i2.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(this, Ola…lMainTabBinding::inflate)");
        this.b = r12;
        this.c = r.m();
        YYViewPager r0 = r12.l;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.viewPager");
        this.d = r0;
        this.g = k.b(new OlaChannelMainPage$followFloatView$2(r9, this));
        m.l("OlaChannelMainPage", "init", new Object[0]);
        com.yy.weight.extensions.k.k(r12.b, 0, new AnonymousClass1(this), 1, null);
        r12.d.setOnClickListener(new com.yy.hiyo.channel.module.recommend.ola.b(this));
        r12.h.setOnClickListener(new com.yy.hiyo.channel.module.recommend.ola.c(this));
        a r13 = new a(this);
        this.f = r13;
        r12.l.addOnPageChangeListener(r13);
        Ic();
        Kc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r14 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r12 = i2.b(r14, this);
        goto L7
    }

    public /* synthetic */ OlaChannelMainPage(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ void Ac(OlaChannelMainPage r0) {
        r0.Mc();
    }

    private final void Bc() {
        v.r().b(com.yy.appbase.a.t.a, -1);
    }

    private final void Cc() {
        m.l("OlaChannelMainPage", "gotBoard : " + getTabType(), new Object[0]);
        com.yy.hiyo.channel.module.recommend.base.f r0 = (com.yy.hiyo.channel.module.recommend.base.f) ServiceManagerProxy.c().U(com.yy.hiyo.channel.module.recommend.base.f.class);
        int r1 = getTabType();
        Intrinsics.checkNotNullExpressionValue(r0, "channelListService");
        if (r1 != 0) goto L5;
        Boolean r2 = Boolean.FALSE;
    L6:
        com.yy.hiyo.channel.module.recommend.base.f.a.a(r0, null, r2, 1, null);
        return;
    L5:
        r2 = Boolean.TRUE;
        goto L6
    }

    private final List<Pair<OlaTopTab, h>> Ec(List<OlaTopTab> r4) {
        ArrayList r0 = new ArrayList(r.w(r4, 10));
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        OlaTopTab r1 = (OlaTopTab) r5.next();
        r0.add(o.a(r1, r1.c()));
        goto L4
    L6:
        return r0;
    }

    private final void Ic() {
        m.l("OlaChannelMainPage", "onTabChanged", new Object[0]);
        String r4 = x0.k(R.string.home_channel_live_title);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.home_channel_live_title)");
        String r5 = x0.k(R.string.short_tips_nav_channel);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.short_tips_nav_channel)");
        List<OlaTopTab> r1 = r.p(new OlaTopTab[]{new OlaTopTab(1, r4), new OlaTopTab(0, r5)});
        this.c = Ec(r1);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        com.yy.hiyo.channel.module.recommend.ola.f r3 = new com.yy.hiyo.channel.module.recommend.ola.f(r8, r1, null, 4, null);
        this.d.setAdapter(r3);
        this.d.setOffscreenPageLimit(r1.size());
        r3.notifyDataSetChanged();
        this.b.j.setViewPager(this.d);
        Jc();
        m.l("OlaChannelMainPage", "onTabChanged end", new Object[0]);
    }

    private final void Jc() {
        this.b.j.v(0, false);
        this.f.onPageSelected(0);
    }

    private final void Kc() {
        u.X(new e(this), 2000);
    }

    private final void Mc() {
        if (com.yy.base.utils.g.e() == true) goto L5;
        return;
    L5:
        RecycleImageView r0 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r0, "it");
        if (r0.getVisibility() == 0) goto L8;
        r0.setVisibility(0);
    L8:
        r0.setOnClickListener(new com.yy.hiyo.channel.module.recommend.ola.a());
    }

    private static final void Nc(View r1) {
        v.r().a(com.yy.framework.core.d.OPEN_SCANE);
    }

    public static /* synthetic */ void gc(View r0) {
        Nc(r0);
    }

    private final FollowFloatView getFollowFloatView() {
        return (FollowFloatView) this.g.getValue();
    }

    private final int getTabType() {
        Pair r0 = (Pair) r.k0(this.c, this.d.getCurrentItem());
        if (r0 == null) goto L7;
        OlaTopTab r1 = (OlaTopTab) r0.getFirst();
        if (r1 == null) goto L7;
        return r1.d();
    L7:
        return 0;
    }

    public static /* synthetic */ void hc(OlaChannelMainPage r0, View r1) {
        lc(r0, r1);
    }

    public static /* synthetic */ void jc(OlaChannelMainPage r0, View r1) {
        mc(r0, r1);
    }

    private static final void lc(OlaChannelMainPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Cc();
    }

    private static final void mc(OlaChannelMainPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.module.recommend.ola.e.a(r0.getTabType());
    }

    public static final /* synthetic */ void pc(OlaChannelMainPage r0) {
        r0.Bc();
    }

    public static final /* synthetic */ i2 qc(OlaChannelMainPage r0) {
        return r0.b;
    }

    public static final /* synthetic */ FollowFloatView uc(OlaChannelMainPage r0) {
        return r0.getFollowFloatView();
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a wc(OlaChannelMainPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ List xc(OlaChannelMainPage r0) {
        return r0.c;
    }

    public final void Fc() {
        Pair r0 = (Pair) r.k0(this.c, this.d.getCurrentItem());
        if (r0 == null) goto L5;
        OlaTopTab r1 = (OlaTopTab) r0.getFirst();
    L6:
        if (r1 == null) goto L9;
        r1.f(false);
    L9:
        getFollowFloatView().onPageHide();
        return;
    L5:
        r1 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "focusTabEvent", sourceClass = OlaTabStatus.class, thread = 1)
    public final void focusTabEvent(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        com.yy.hiyo.channel.module.recommend.base.d r9 = (com.yy.hiyo.channel.module.recommend.base.d) r8.o();
        if (r9 != null) goto L5;
        return;
    L5:
        Iterator<T> r0 = this.c.iterator();
        int r2 = 0;
    L7:
        if (r0.hasNext() == false) goto L15;
        Object r3 = r0.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L11;
        r.v();
    L11:
        Pair r5 = (Pair) r3;
        if (((OlaTopTab) r5.getFirst()).d() != r9.c()) goto L14;
        this.d.setCurrentItem(r2);
        m.l("OlaChannelMainPage", "switchTabEvent tabType " + getTabType() + ", index " + r2, new Object[0]);
        u.X(new b(r5, r9), 100);
    L14:
        r2 = r4;
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void z() {
        Pair r0 = (Pair) r.k0(this.c, this.d.getCurrentItem());
        if (r0 == null) goto L5;
        OlaTopTab r1 = (OlaTopTab) r0.getFirst();
    L6:
        if (r1 == null) goto L9;
        r1.f(true);
    L9:
        u.X(new c(this), 6000);
        if (com.yy.base.utils.g.e() == false) goto L13;
        u.X(new d(this), 1000);
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
