package com.yy.hiyo.tools.revenue.prop.presenter;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.a0;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.tools.f;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.tools.revenue.prop.c;
import com.yy.hiyo.tools.revenue.prop.e;
import com.yy.hiyo.wallet.base.revenue.gift.bean.d;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class RoomInnerVirtualPropPresenter extends AbsRoomPropPresenter {

    @NotNull
    private final String j;

    @Nullable
    private f k;
    private boolean l;

    @NotNull
    private final j m;

    @NotNull
    private final j n;

    @NotNull
    private final com.yy.hiyo.wallet.base.revenue.gift.event.b o;

    public final class a extends com.yy.hiyo.tools.revenue.prop.b {
        final /* synthetic */ RoomInnerVirtualPropPresenter a;

        public a(RoomInnerVirtualPropPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.tools.revenue.prop.b
        @NotNull
        protected e0 i() {
            return this.a.getChannel();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.yy.hiyo.mvp.base.h, java.lang.Object] */
        @Override // com.yy.hiyo.tools.revenue.prop.b
        @NotNull
        protected h j() {
            ?? r0 = this.a.getMvpContext();
            Intrinsics.checkNotNullExpressionValue(r0, "mvpContext");
            return r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.wallet.base.revenue.gift.event.b {
        final /* synthetic */ RoomInnerVirtualPropPresenter a;

        b(RoomInnerVirtualPropPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.b
        public void g() {
            List<WeakReference<com.yy.hiyo.wallet.base.revenue.gift.event.b>> r0 = this.a.h;
            Intrinsics.checkNotNullExpressionValue(r0, "comboCallbacks");
            if ((!r0.isEmpty()) == false) goto L10;
            List<WeakReference<com.yy.hiyo.wallet.base.revenue.gift.event.b>> r1 = this.a.h;
            Intrinsics.checkNotNullExpressionValue(r1, "comboCallbacks");
            Iterator<T> r2 = r1.iterator();
        L6:
            if (r2.hasNext() == false) goto L16;
            com.yy.hiyo.wallet.base.revenue.gift.event.b r3 = (com.yy.hiyo.wallet.base.revenue.gift.event.b) ((WeakReference) r2.next()).get();
            if (r3 == null) goto L6;
            r3.g();
            goto L6
        L16:
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.b
        public void q() {
            List<WeakReference<com.yy.hiyo.wallet.base.revenue.gift.event.b>> r0 = this.a.h;
            Intrinsics.checkNotNullExpressionValue(r0, "comboCallbacks");
            if ((!r0.isEmpty()) == false) goto L10;
            List<WeakReference<com.yy.hiyo.wallet.base.revenue.gift.event.b>> r1 = this.a.h;
            Intrinsics.checkNotNullExpressionValue(r1, "comboCallbacks");
            Iterator<T> r2 = r1.iterator();
        L6:
            if (r2.hasNext() == false) goto L16;
            com.yy.hiyo.wallet.base.revenue.gift.event.b r3 = (com.yy.hiyo.wallet.base.revenue.gift.event.b) ((WeakReference) r2.next()).get();
            if (r3 == null) goto L6;
            r3.q();
            goto L6
        L16:
            return;
        }
    }

    public RoomInnerVirtualPropPresenter() {
        this.j = e.a + "RoomInner3dPropPresenter";
        this.m = k.b(RoomInnerVirtualPropPresenter$mGiftService$2.INSTANCE);
        this.n = k.b(new RoomInnerVirtualPropPresenter$mGiftBehavior$2(this));
        this.o = new b(this);
    }

    public static /* synthetic */ void Af(RoomInnerVirtualPropPresenter r0, d r1) {
        Ef(r0, r1);
    }

    private final a Bf() {
        return (a) this.n.getValue();
    }

    private final com.yy.hiyo.tools.revenue.prop.impl.b Cf() {
        return (com.yy.hiyo.tools.revenue.prop.impl.b) this.m.getValue();
    }

    private final void Df() {
        c r0 = rf();
        f r1 = new com.yy.hiyo.tools.revenue.prop.presenter.b(this);
        this.k = r1;
        r0.H0(r1);
    }

    private static final void Ef(RoomInnerVirtualPropPresenter r0, d r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
    }

    private final void Ff(ShowGiftPanelParam r2) {
        a0.a(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        Cf().s(r2);
    }

    @Override // com.yy.hiyo.tools.revenue.prop.presenter.AbsRoomPropPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == false) goto L5;
        return;
    L5:
        rf().q(this.o);
    }

    public void Gf(int r2) {
        Hf(new ShowGiftPanelParam(r2));
    }

    public void Hf(@NotNull ShowGiftPanelParam r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Ff(r2);
    }

    @Override // com.yy.hiyo.tools.revenue.prop.presenter.AbsRoomPropPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        Df();
    }

    @Override // com.yy.hiyo.tools.revenue.prop.presenter.AbsRoomPropPresenter
    @NotNull
    protected com.yy.hiyo.wallet.base.revenue.gift.event.d nf() {
        return Bf();
    }

    @Override // com.yy.hiyo.tools.revenue.prop.presenter.AbsRoomPropPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (this.k == null) goto L5;
        rf().Z0(this.k);
    L5:
        Cf().k();
    }

    @Override // com.yy.hiyo.tools.revenue.prop.presenter.AbsRoomPropPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.tools.revenue.prop.presenter.AbsRoomPropPresenter
    @NotNull
    protected c rf() {
        return Cf();
    }

    @Override // com.yy.hiyo.tools.revenue.prop.presenter.AbsRoomPropPresenter
    public void xf() {
        if (this.l == false) goto L5;
        return;
    L5:
        this.l = true;
        Cf().m(nf().L());
        super.xf();
    }
}
