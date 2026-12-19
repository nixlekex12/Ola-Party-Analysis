package com.yy.hiyo.newchannellist.v5.listui.eventtab.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager2.widget.ViewPager2;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.newchannellist.databinding.n;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.l;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.views.EventIndicator;
import com.yy.hiyo.newchannellist.v5.listui.holder.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MyEventContainerHolder extends m<com.yy.hiyo.newchannellist.v5.listui.eventtab.m> {

    @NotNull
    private final n c;

    @NotNull
    private final me.drakeet.multitype.f d;

    @NotNull
    private final Runnable f;

    public static final class a extends ViewPager2.i {
        final /* synthetic */ MyEventContainerHolder a;

        a(MyEventContainerHolder r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int r5) {
            MyEventContainerHolder.I(this.a).b.setCurrentIndex(r5);
            if (MyEventContainerHolder.H(this.a).getItemCount() <= 1) goto L5;
            MyEventContainerHolder.G(this.a);
        L5:
            Object r6 = MyEventContainerHolder.H(this.a).s().get(r5);
            if ((r6 instanceof l) == false) goto L8;
            l r7 = (l) r6;
        L9:
            if (r7 == null) goto L19;
            com.yy.hiyo.newchannellist.v5.listui.eventtab.d r0 = com.yy.hiyo.newchannellist.v5.listui.eventtab.d.a;
            String r1 = r7.I().cinfo.cid;
            String r2 = "";
            if (r1 != null) goto L13;
            r1 = "";
        L13:
            String r3 = r7.I().act_info.act_id;
            if (r3 == null) goto L17;
            r2 = r3;
        L17:
            r0.e(r1, r2, com.yy.hiyo.cactivity.base.bean.b.c(r7.I().act_info));
            return;
        L19:
            return;
        L8:
            r7 = null;
            goto L9
        }
    }

    public MyEventContainerHolder(@NotNull final ViewGroup r4, @NotNull final com.yy.hiyo.newchannellist.v5.listui.n r5, @NotNull n r6) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "binding");
        EventBannerWrapper r0 = r6.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, r5);
        this.c = r6;
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.d = r1;
        this.f = new e(this);
        com.yy.hiyo.newchannellist.internal.c.a(r1, z.b(l.class), new AnonymousClass1(r4, r5));
        r6.c.setOnClickListener(new f());
        r6.d.g(new a(this));
    }

    public /* synthetic */ MyEventContainerHolder(ViewGroup r1, com.yy.hiyo.newchannellist.v5.listui.n r2, n r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = n.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void D(View r0) {
        F(r0);
    }

    public static /* synthetic */ void E(MyEventContainerHolder r0) {
        K(r0);
    }

    private static final void F(View r1) {
        com.yy.hiyo.cactivity.base.param.e r2 = new com.yy.hiyo.cactivity.base.param.e();
        r2.c("2");
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG().m(r2);
        com.yy.hiyo.newchannellist.v5.listui.eventtab.d.a.d();
    }

    public static final /* synthetic */ void G(MyEventContainerHolder r0) {
        r0.J();
    }

    public static final /* synthetic */ me.drakeet.multitype.f H(MyEventContainerHolder r0) {
        return r0.d;
    }

    public static final /* synthetic */ n I(MyEventContainerHolder r0) {
        return r0.c;
    }

    private final void J() {
        this.c.d.removeCallbacks(this.f);
        this.c.d.postDelayed(this.f, 5000);
    }

    private static final void K(MyEventContainerHolder r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        int r0 = r7.c.d.getCurrentItem();
        if (r7.c.d.getScrollState() != 0) goto L5;
        boolean r1 = true;
    L6:
        com.yy.base.logger.m.l("MyEventContainerHolder", "autoSwitch currentIndex: " + r0 + ", isIdle: " + r1, new Object[0]);
        if (r1 == true) goto L9;
        return;
    L9:
        if (r0 != (r7.d.getItemCount() - 1)) goto L11;
        r7.c.d.j(0, false);
        return;
    L11:
        r7.c.d.j(r0 + 1, true);
        return;
    L5:
        r1 = false;
        goto L6
    }

    public void L(@NotNull com.yy.hiyo.newchannellist.v5.listui.eventtab.m r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        EventIndicator r0 = this.c.b;
        if (r4.G().size() <= 1) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        this.c.b.setItemCount(r4.G().size());
        this.d.y(r4.G());
        this.c.d.setAdapter(this.d);
        this.c.d.removeCallbacks(this.f);
        return;
    L5:
        r1 = 4;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        this.c.d.removeCallbacks(this.f);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        if (this.d.getItemCount() <= 1) goto L6;
        J();
        return;
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        L((com.yy.hiyo.newchannellist.v5.listui.eventtab.m) r1);
    }
}
