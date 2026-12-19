package com.yy.hiyo.tools.revenue.giftwall;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.v;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.tools.revenue.giftwall.card.h;
import com.yy.hiyo.tools.revenue.prop.presenter.RoomPropPresenter;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.giftwall.CardSvgaNotify;
import net.ihago.money.api.giftwall.GiftWallNotify;
import net.ihago.money.api.giftwall.SvgaNotify;
import net.ihago.money.api.giftwall.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class GiftWallPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.wallet.base.revenue.gift.event.a {

    @NotNull
    public static final a m = null;

    @NotNull
    private final Queue<GiftWallNotify> h;

    @Nullable
    private ViewGroup i;
    private boolean j;
    private final boolean k;

    @NotNull
    private c l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends v {
        final /* synthetic */ GiftWallPresenter c;

        b(GiftWallPresenter r1) {
            this.c = r1;
            super(-128);
        }

        public static /* synthetic */ void c(Function0 r0, GiftWallPresenter r1, Boolean r2) {
            d(r0, r1, r2);
        }

        private static final void d(Function0 r0, GiftWallPresenter r1, Boolean r2) {
            Intrinsics.checkNotNullParameter(r0, "$nextCallback");
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r0.invoke();
            GiftWallPresenter.pf(r1);
        }

        @Override // com.yy.hiyo.channel.base.service.v
        public void b(@NotNull final Function0<Unit> r4) {
            Intrinsics.checkNotNullParameter(r4, "nextCallback");
            GiftWallNotify r0 = (GiftWallNotify) GiftWallPresenter.nf(this.c).poll();
            final GiftWallPresenter r1 = this.c;
            GiftWallPresenter.qf(r1, r0, new d(r4, r1));
        }
    }

    @SourceDebugExtension
    public static final class c implements f<GiftWallNotify> {
        final /* synthetic */ GiftWallPresenter a;

        c(GiftWallPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull GiftWallNotify r5) {
            Intrinsics.checkNotNullParameter(r5, "notify");
            List<Integer> r0 = r5.uris;
            if (r0 == null) goto L13;
            GiftWallPresenter r1 = this.a;
            Iterator<T> r2 = r0.iterator();
        L6:
            if (r2.hasNext() == false) goto L21;
            Integer r3 = (Integer) r2.next();
            int r4 = Uri.UriGWSvga.getValue();
            if (r3 == null) goto L6;
            if (r3.intValue() != r4) goto L6;
            GiftWallPresenter.mf(r1, r5);
            goto L6
        L21:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.giftwall";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((GiftWallNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        m = new a(null);
    }

    public GiftWallPresenter() {
        this.h = new LinkedList();
        this.l = new c(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Af(GiftWallPresenter r2, Ref$ObjectRef r3, com.yy.base.callback.a r4, Boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$cardView");
        Intrinsics.checkNotNullParameter(r4, "$onFinished");
        if (r2.j == false) goto L5;
        return;
    L5:
        m.l("GiftWallPresenter", "finish show", new Object[0]);
        r2.vf((View) r3.element);
        r4.onResponse(Boolean.TRUE);
    }

    private final void Bf() {
        r.o().S(this.l);
    }

    public static /* synthetic */ void jf(View r0, GiftWallPresenter r1) {
        xf(r0, r1);
    }

    public static /* synthetic */ void kf(GiftWallPresenter r0, com.yy.hiyo.tools.revenue.giftwall.anim.a r1, com.yy.base.callback.a r2, Boolean r3) {
        zf(r0, r1, r2, r3);
    }

    public static /* synthetic */ void lf(GiftWallPresenter r0, Ref$ObjectRef r1, com.yy.base.callback.a r2, Boolean r3) {
        Af(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void mf(GiftWallPresenter r0, GiftWallNotify r1) {
        r0.rf(r1);
    }

    public static final /* synthetic */ Queue nf(GiftWallPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void pf(GiftWallPresenter r0) {
        r0.tf();
    }

    public static final /* synthetic */ void qf(GiftWallPresenter r0, GiftWallNotify r1, com.yy.base.callback.a r2) {
        r0.yf(r1, r2);
    }

    private final void rf(GiftWallNotify r2) {
        this.h.offer(r2);
        tf();
    }

    private final ViewGroup sf() {
        if (this.i != null) goto L5;
        this.i = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);
        r0.gravity = 17;
        ef().getBaseLayer().addView(this.i, r0);
    L5:
        ViewGroup r1 = this.i;
        Intrinsics.e(r1);
        return r1;
    }

    private final void tf() {
        if (this.j == false) goto L5;
    L23:
        m.d("GiftWallPresenter", "next isDestroy %s, cid %s", new Object[]{Boolean.valueOf(this.j), l.l()});
        return;
    L5:
        if (com.yy.base.utils.r.e(l.l()) == true) goto L23;
        if (this.h.isEmpty() == false) goto L10;
        return;
    L10:
        if (this.k == false) goto L13;
        return;
    L13:
        if (this.h.peek() != null) goto L15;
    L21:
        tf();
        return;
    L15:
        if (com.yy.base.utils.r.e(l.l()) == true) goto L21;
        j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(l.l());
        if (r0 != null) goto L20;
        tf();
        return;
    L20:
        r0.U2().b(new b(this));
    }

    private final void uf() {
        r.o().B(this.l);
    }

    private final void vf(final View r2) {
        if (this.j == false) goto L5;
        return;
    L5:
        u.W(new com.yy.hiyo.tools.revenue.giftwall.a(r2, this));
    }

    static /* synthetic */ void wf(GiftWallPresenter r0, View r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.vf(r1);
    }

    private static final void xf(View r1, GiftWallPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 != null) goto L5;
        r2.sf().removeAllViews();
        return;
    L5:
        r2.sf().removeView(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.yy.hiyo.tools.revenue.giftwall.card.h] */
    private final void yf(GiftWallNotify r5, final com.yy.base.callback.a<Boolean> r6) {
        boolean r0 = true;
        if (r5 == null) goto L11;
        SvgaNotify r2 = r5.gw_svga;
        if (r2 == null) goto L11;
        String r3 = r2.svga_url;
        if (r3 == null) goto L11;
        if (CommonExtensionsKt.k(r3) != true) goto L11;
        boolean r4 = true;
    L12:
        if (r4 == false) goto L14;
        final com.yy.hiyo.tools.revenue.giftwall.anim.a r1 = new com.yy.hiyo.tools.revenue.giftwall.anim.a(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        sf().addView(r1);
        r1.c0(r5, new com.yy.hiyo.tools.revenue.giftwall.b(this, r1, r6));
        return;
    L14:
        if (r5 == null) goto L22;
        CardSvgaNotify r7 = r5.card_svga;
        if (r7 == null) goto L22;
        String r8 = r7.gift_svga;
        if (r8 == null) goto L22;
        if (CommonExtensionsKt.k(r8) != true) goto L22;
    L23:
        if (r0 == false) goto L25;
        final Ref$ObjectRef r9 = new Ref$ObjectRef();
        FragmentActivity r10 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "mvpContext.context");
        r9.element = new h(r10, new com.yy.hiyo.tools.revenue.giftwall.c(this, r9, r6));
        sf().addView((View) r9.element);
        ((h) r9.element).setData(r5);
        return;
    L25:
        r6.onResponse(Boolean.TRUE);
        return;
    L22:
        r0 = false;
    L11:
        r4 = false;
        goto L12
    }

    private static final void zf(GiftWallPresenter r1, com.yy.hiyo.tools.revenue.giftwall.anim.a r2, com.yy.base.callback.a r3, Boolean r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$giftAnimationView");
        Intrinsics.checkNotNullParameter(r3, "$onFinished");
        if (r1.j == false) goto L5;
        return;
    L5:
        r1.vf(r2);
        r3.onResponse(r4);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        uf();
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).kf(this);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Bf();
        this.h.clear();
        this.j = true;
        this.i = null;
        wf(this, null, 1, null);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.a
    public void onFinish() {
        m.l("GiftWallPresenter", "onFinish", new Object[0]);
        tf();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.a
    public void v() {
    }
}
