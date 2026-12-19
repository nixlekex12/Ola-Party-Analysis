package com.yy.hiyo.linkmic.business.invitepanel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.hiyo.linkmic.LinkMicMvpContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class LinkMicInvitePanel extends com.yy.framework.core.ui.l {

    @NotNull
    private final LinkMicMvpContext a;

    @NotNull
    private final com.yy.hiyo.linkmic.business.invitepanel.c b;
    private final boolean c;

    @NotNull
    private final Function1<String, Unit> d;

    @NotNull
    private final com.yy.hiyo.linkmic.databinding.e f;

    @NotNull
    private final YYConstraintLayout g;

    @NotNull
    private List<com.yy.appbase.data.o> h;
    private boolean i;
    private boolean j;
    private int k;

    @NotNull
    private final com.yy.appbase.ui.adapter.c l;

    @NotNull
    private final List<com.yy.hiyo.channel.paidlive.a> m;

    @NotNull
    private final me.drakeet.multitype.f n;

    public static final class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ LinkMicInvitePanel a;

        a(LinkMicInvitePanel r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            if (r3 < LinkMicInvitePanel.g0(this.a).c().size()) goto L5;
            return;
        L5:
            if (r3 == LinkMicInvitePanel.c0(this.a)) goto L9;
            this.a.getListener().invoke(LinkMicInvitePanel.g0(this.a).c().get(r3).a());
            LinkMicInvitePanel.i0(this.a, r3);
            return;
        }
    }

    public static final class b implements com.yy.hiyo.channel.paidlive.b {
        final /* synthetic */ LinkMicInvitePanel a;

        b(LinkMicInvitePanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.paidlive.b
        public void l(@NotNull com.yy.hiyo.channel.paidlive.a r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            LinkMicInvitePanel.h0(this.a, r2);
        }
    }

    public static final class c extends RecyclerView.l {
        final /* synthetic */ LinkMicInvitePanel a;

        c(LinkMicInvitePanel r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            List r6 = LinkMicInvitePanel.f0(this.a);
            if (r6 != null) goto L5;
        L8:
            boolean r7 = true;
        L9:
            if (r7 == false) goto L12;
            return;
        L12:
            if (r4.getChildAdapterPosition(r3) != 0) goto L14;
            r2.left = 0;
        L15:
            r2.right = CommonExtensionsKt.d(5).intValue();
            return;
        L14:
            r2.left = CommonExtensionsKt.d(5).intValue();
            goto L15
        L5:
            if (r6.isEmpty() == true) goto L8;
            r7 = false;
            goto L9
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LinkMicInvitePanel(@NotNull LinkMicMvpContext r7, @NotNull com.yy.hiyo.linkmic.business.invitepanel.c r8, boolean r9, @NotNull Function1<? super String, Unit> r10) {
        Intrinsics.checkNotNullParameter(r7, "lifeContext");
        Intrinsics.checkNotNullParameter(r8, "callback");
        Intrinsics.checkNotNullParameter(r10, "listener");
        super(r7.getContext());
        this.a = r7;
        this.b = r8;
        this.c = r9;
        this.d = r10;
        Context r11 = r7.getContext();
        LayoutInflater r12 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.linkmic.databinding.e r13 = com.yy.hiyo.linkmic.databinding.e.c(r12, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(lifeConte…ontainerBinding::inflate)");
        this.f = r13;
        YYConstraintLayout r14 = r13.b();
        Intrinsics.checkNotNullExpressionValue(r14, "binding.root");
        this.g = r14;
        this.h = new ArrayList();
        this.i = true;
        this.k = -1;
        com.yy.appbase.ui.adapter.c r15 = new com.yy.appbase.ui.adapter.c();
        this.l = r15;
        this.m = new ArrayList();
        this.n = new me.drakeet.multitype.f();
        setContent(r14);
        ViewGroup.LayoutParams r0 = r14.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        r1.width = -1;
        r1.height = a1.f().e() / 2;
        r1.addRule(12);
        r14.setLayoutParams(r1);
        r13.g.setAdapter(r15);
        r13.g.setOffscreenPageLimit(2);
        r13.g.addOnPageChangeListener(new a(this));
        r13.d.setViewPager(r13.g);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        this.b.t1().j(this.a, new i(this));
        r13.b.h.setOnClickListener(new j(this));
        j0();
        if (this.c == false) goto L10;
        RecycleImageView r16 = r13.c;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.paySettingsIv");
        com.yy.weight.extensions.k.Y(r16);
        YYTextView r17 = r13.h;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.waitingList");
        com.yy.weight.extensions.k.E(r17);
        com.yy.weight.extensions.k.k(r13.c, 0, new AnonymousClass4(this), 1, null);
        com.yy.weight.extensions.k.k(r13.b.b, 0, new AnonymousClass5(this), 1, null);
        return;
    L10:
        r13.d.setUnderlineHeight(0.0f);
        r13.d.setIndicatorHeight(0.0f);
        RecycleImageView r18 = r13.c;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.paySettingsIv");
        com.yy.weight.extensions.k.E(r18);
        YYTextView r19 = r13.h;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.waitingList");
        com.yy.weight.extensions.k.Y(r19);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r20 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r20, "from(context)");
        r13 = com.yy.hiyo.linkmic.databinding.e.c(r20, null, false);
        goto L7
    }

    public static /* synthetic */ void U(LinkMicInvitePanel r0, Boolean r1) {
        X(r0, r1);
    }

    public static /* synthetic */ void V(Function1 r0, Object r1) {
        k0(r0, r1);
    }

    public static /* synthetic */ void W(LinkMicInvitePanel r0, View r1) {
        Y(r0, r1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static final void X(LinkMicInvitePanel r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.j = r2.booleanValue();
        YYImageView r0 = r1.f.b.h;
        if (r2.booleanValue() == false) goto L5;
        int r3 = R.drawable.icon_link_mic_on;
    L6:
        r0.setImageResource(r3);
        com.yy.hiyo.linkmic.report.a.a.u(r1.j ? 1 : 0);
        return;
    L5:
        r3 = R.drawable.icon_off;
        goto L6
    }

    private static final void Y(LinkMicInvitePanel r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.linkmic.business.invitepanel.c r4 = r2.b;
        r4.n1(!r2.j, r4.l1());
    }

    public static final /* synthetic */ com.yy.hiyo.linkmic.databinding.e Z(LinkMicInvitePanel r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.linkmic.business.invitepanel.c b0(LinkMicInvitePanel r0) {
        return r0.b;
    }

    public static final /* synthetic */ int c0(LinkMicInvitePanel r0) {
        return r0.k;
    }

    public static final /* synthetic */ me.drakeet.multitype.f d0(LinkMicInvitePanel r0) {
        return r0.n;
    }

    public static final /* synthetic */ List f0(LinkMicInvitePanel r0) {
        return r0.m;
    }

    public static final /* synthetic */ com.yy.appbase.ui.adapter.c g0(LinkMicInvitePanel r0) {
        return r0.l;
    }

    public static final /* synthetic */ void h0(LinkMicInvitePanel r0, com.yy.hiyo.channel.paidlive.a r1) {
        r0.n0(r1);
    }

    public static final /* synthetic */ void i0(LinkMicInvitePanel r0, int r1) {
        r0.k = r1;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void j0() {
        this.n.w(com.yy.hiyo.channel.paidlive.a.class, com.yy.hiyo.channel.paidlive.m.d.a(new b(this)));
        this.n.y(this.m);
        this.f.b.c.addItemDecoration(new c(this));
        this.f.b.c.setAdapter(this.n);
        androidx.lifecycle.t<List<Long>> r0 = this.b.o1();
        LinkMicMvpContext r1 = this.a;
        final Function1<List<? extends Long>, Unit> r2 = new LinkMicInvitePanel$initPriceListView$3(this);
        r0.j(r1, new k(r2));
    }

    private static final void k0(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private final void m0() {
        this.l.notifyDataSetChanged();
        this.f.d.r();
    }

    private final void n0(com.yy.hiyo.channel.paidlive.a r10) {
        if (((int) this.b.l1()) != r10.b()) goto L6;
        com.yy.base.logger.m.l("LinkMicInvitePanel", "onPriceItemSelected: " + r10 + ".num, return!", new Object[0]);
        return;
    L6:
        Iterator<T> r0 = this.m.iterator();
        boolean r1 = false;
        int r3 = 0;
    L8:
        if (r0.hasNext() == false) goto L20;
        Object r4 = r0.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L12;
        kotlin.collections.r.v();
    L12:
        com.yy.hiyo.channel.paidlive.a r6 = (com.yy.hiyo.channel.paidlive.a) r4;
        boolean r7 = Intrinsics.c(r6.a(), r10.a());
        if (r7 == r6.c()) goto L15;
        boolean r8 = true;
    L16:
        r6.e(r7);
        if (r8 == false) goto L19;
        this.n.notifyItemChanged(r3);
        r1 = true;
    L19:
        r3 = r5;
        goto L8
    L15:
        r8 = false;
        goto L16
    L20:
        if (r1 == false) goto L26;
        this.b.n1(this.j, r10.b());
        com.yy.hiyo.linkmic.report.a.a.m(this.b.c(), r10.b());
        return;
    }

    @NotNull
    public final Function1<String, Unit> getListener() {
        return this.d;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCurrentTab(int r5) {
        if (r5 >= this.l.c().size()) goto L8;
        this.i = false;
        com.yy.base.logger.m.l("LinkMicInvitePanel", "setCurrentTab " + r5, new Object[0]);
        this.f.d.v(r5, false);
        if (r5 == this.k) goto L9;
        this.d.invoke(this.l.c().get(r5).a());
        this.k = r5;
        return;
    L9:
        return;
    }

    public final void setPageEntityList(@Nullable List<? extends com.yy.appbase.data.o> r2) {
        if (r2 == null) goto L4;
        this.h.clear();
        this.h.addAll(r2);
    L4:
        this.l.d(r2);
        m0();
        if (this.i == true) goto L7;
        return;
    L7:
        if (e0.i() == true) goto L9;
        return;
    L9:
        if (this.l.getCount() <= 0) goto L14;
        setCurrentTab(0);
        return;
    }
}
