package com.yy.hiyo.channel.plugins.radio.bottom;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.radio.video.UserLinkMicPresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LinkMicBottomPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements f {

    @NotNull
    private final kotlin.j h;

    @Nullable
    private AbsLinkMicEntryView i;
    private boolean j;

    @NotNull
    private final com.yy.appbase.safelivedata.a<String> k;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Integer> l;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Boolean> m;

    @Nullable
    private Boolean n;

    public static final class a implements com.yy.hiyo.linkmic.base.f {
        final /* synthetic */ LinkMicBottomPresenter a;

        a(LinkMicBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.linkmic.base.f
        public void a(boolean r1, int r2) {
            if (r1 == false) goto L5;
            LinkMicBottomPresenter.pf(this.a);
            return;
        }
    }

    public static final class b implements t {
        final /* synthetic */ LinkMicBottomPresenter a;

        b(LinkMicBottomPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            UserInfoKS r3 = (UserInfoKS) r.k0(r2, 0);
            if (r3 == null) goto L6;
            this.a.tf().q(r3.avatar);
            return;
        }
    }

    public LinkMicBottomPresenter() {
        this.h = kotlin.k.b(LinkMicBottomPresenter$linkMicService$2.INSTANCE);
        this.k = new com.yy.appbase.safelivedata.a();
        this.l = new com.yy.appbase.safelivedata.a();
        this.m = new com.yy.appbase.safelivedata.a();
    }

    private final void Bf() {
        uf().getAnchorLinkMicPrice(e()).p(mo770getLifeCycleOwner());
        uf().getAnchorLinkMicPrice(e()).j(mo770getLifeCycleOwner(), new g(this));
    }

    private static final void Cf(LinkMicBottomPresenter r2, Long r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L5;
        long r0 = 0;
    L6:
        AbsLinkMicEntryView r4 = r2.i;
        if (r4 == null) goto L10;
        r4.P3(r2.N(), r0);
        return;
    L10:
        return;
    L5:
        r0 = r3.longValue();
        goto L6
    }

    private final void Hf() {
        uf().getLatestWaitingUser(e()).p(mo770getLifeCycleOwner());
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().t3().N() == false) goto L5;
        uf().getLatestWaitingUser(e()).j(mo770getLifeCycleOwner(), new h(this));
    L5:
        AbsLinkMicEntryView r0 = this.i;
        if (r0 == null) goto L9;
        r0.K3(T3(), ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2());
        return;
    }

    private static final void If(final LinkMicBottomPresenter r7, Long r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullExpressionValue(r8, "uid");
        if (r8.longValue() > 0) goto L5;
        return;
    L5:
        final UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r8.longValue());
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoServ…        .getUserInfo(uid)");
        if (r1.ver <= 0) goto L8;
        u.W(new j(r7, r1));
        return;
    L8:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r8.longValue(), new b(r7));
    }

    private static final void Jf(LinkMicBottomPresenter r1, UserInfoKS r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$userInfoKS");
        r1.tf().q(r2.avatar);
    }

    public static /* synthetic */ void jf(LinkMicBottomPresenter r0, UserInfoKS r1) {
        Jf(r0, r1);
    }

    public static /* synthetic */ void kf(LinkMicBottomPresenter r0, Long r1) {
        Cf(r0, r1);
    }

    public static /* synthetic */ Integer lf(Set r0) {
        return vf(r0);
    }

    public static /* synthetic */ void mf(LinkMicBottomPresenter r0, View r1) {
        xf(r0, r1);
    }

    public static /* synthetic */ void nf(LinkMicBottomPresenter r0, Long r1) {
        If(r0, r1);
    }

    public static final /* synthetic */ void pf(LinkMicBottomPresenter r0) {
        r0.qf();
    }

    private final void qf() {
        if (((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.getService(com.yy.hiyo.linkmic.base.d.class)).isSupportLinkMic() == true) goto L5;
        return;
    L5:
        boolean r1 = false;
        if (com.yy.base.env.a.c() == false) goto L8;
        String r0 = "key_isSupportLinkMicHago";
    L9:
        boolean r2 = d1.g(r0, false);
        y r3 = getChannel().x();
        if (r3 == null) goto L16;
        ChannelDetailInfo r4 = r3.a1();
        if (r4 == null) goto L16;
        ChannelInfo r5 = r4.baseInfo;
        if (r5 == null) goto L16;
        Boolean r6 = Boolean.valueOf(r5.isLoopMicRoom());
    L18:
        if (com.yy.appbase.extension.a.a(r6) == true) goto L20;
        com.yy.appbase.safelivedata.a<Boolean> r7 = yf();
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().yf().isVideoMode() == false) goto L30;
        if (r2 == false) goto L30;
    L29:
        r1 = true;
    L30:
        r7.q(Boolean.valueOf(r1));
        return;
    L20:
        if (getChannel().T2().g6().hasUserInSeat() == false) goto L25;
        r7 = yf();
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().yf().isVideoMode() == false) goto L30;
        if (r2 == false) goto L30;
    L25:
        yf().q(Boolean.FALSE);
        return;
    L16:
        r6 = null;
        goto L18
    L8:
        r0 = "key_isSupportLinkMic";
        goto L9
    }

    private final com.yy.hiyo.linkmic.base.d uf() {
        return (com.yy.hiyo.linkmic.base.d) this.h.getValue();
    }

    private static final Integer vf(Set r0) {
        if (r0 == null) goto L4;
        Integer r1 = Integer.valueOf(r0.size());
    L6:
        return Integer.valueOf(CommonExtensionsKt.o(r1));
    L4:
        r1 = null;
        goto L6
    }

    private final void wf() {
        yf().p(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2());
        AbsLinkMicEntryView r0 = this.i;
        if (r0 == null) goto L5;
        r0.C3(e(), this, ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2());
    L5:
        AbsLinkMicEntryView r1 = this.i;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new i(this));
        return;
    }

    private static final void xf(LinkMicBottomPresenter r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ((UserLinkMicPresenter) r2.getPresenter(UserLinkMicPresenter.class)).pg();
        Long r4 = ((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.getService(com.yy.hiyo.linkmic.base.d.class)).getAnchorLinkMicPrice(r2.e()).f();
        if (r4 != null) goto L5;
        r4 = 0L;
    L5:
        long r0 = r4.longValue();
        com.yy.hiyo.channel.cbase.channelhiido.f.a.A(r2.getChannel().R2().yf().isPaidLive(), r0);
    }

    public void Af(int r2) {
        sf().n(Integer.valueOf(r2));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.f
    public void B2(@NotNull final Function1<? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        List<Long> r0 = uf().getWaitingUsers(e());
        if ((!r0.isEmpty()) == false) goto L5;
        com.yy.appbase.user.c.a.a(r0.get(0).longValue(), new LinkMicBottomPresenter$getFirstWaitingUserAvatar$1(r5));
        return;
    L5:
        r5.invoke("");
    }

    public final void Df(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if ((r5 instanceof YYPlaceHolderView) == false) goto L6;
        YYPlaceHolderView r6 = (YYPlaceHolderView) r5;
        Context r1 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        LinkMicEntryView r0 = new LinkMicEntryView(r1, null, 2, null);
        this.i = r0;
        Intrinsics.e(r0);
        r6.c(r0);
    L11:
        wf();
        this.j = false;
        return;
    L6:
        if (ff() == true) goto L9;
        return;
    L9:
        if ((r5 instanceof LinkMicEntryView) == false) goto L11;
        com.yy.hiyo.channel.cbase.utils.a.a(r5.getClass());
        this.i = (AbsLinkMicEntryView) r5;
        goto L11
    }

    public final void Ef(boolean r6) {
        Ff(Boolean.valueOf(!r6));
        com.yy.base.logger.m.l("LinkMicBottom", "isPaidLiveInVisible: " + ib(), new Object[0]);
        Boolean r0 = null;
        boolean r2 = true;
        if (r6 == true) goto L18;
        AbsLinkMicEntryView r4 = this.i;
        if (r4 != null) goto L7;
        Boolean r5 = null;
    L13:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L18;
        AbsLinkMicEntryView r7 = this.i;
        if (r7 == null) goto L17;
        com.yy.weight.extensions.k.E(r7);
    L17:
        com.yy.base.logger.m.l("LinkMicBottom", "setEntryViewVisibility setGone", new Object[0]);
        return;
    L7:
        if (r4.getVisibility() != 0) goto L9;
        boolean r8 = true;
    L10:
        r5 = Boolean.valueOf(r8);
        goto L13
    L9:
        r8 = false;
    L18:
        if (r6 == false) goto L36;
        AbsLinkMicEntryView r9 = this.i;
        if (r9 == null) goto L27;
        if (r9.getVisibility() == 0) goto L25;
        r2 = false;
    L25:
        r0 = Boolean.valueOf(r2);
    L27:
        if (com.yy.appbase.extension.a.a(r0) == false) goto L29;
        return;
    L29:
        if (com.yy.appbase.extension.a.a(yf().f()) == false) goto L38;
        AbsLinkMicEntryView r10 = this.i;
        if (r10 == null) goto L33;
        com.yy.weight.extensions.k.Y(r10);
    L33:
        com.yy.base.logger.m.l("LinkMicBottom", "setEntryViewVisibility setVisible", new Object[0]);
        return;
    L38:
        return;
    }

    public void Ff(@Nullable Boolean r1) {
        this.n = r1;
    }

    public final void Gf(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if ((r5 instanceof YYPlaceHolderView) == false) goto L6;
        YYPlaceHolderView r6 = (YYPlaceHolderView) r5;
        Context r1 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        PayLinkMicEntryView r0 = new PayLinkMicEntryView(r1, null, 2, null);
        this.i = r0;
        Intrinsics.e(r0);
        r6.c(r0);
    L11:
        wf();
        this.j = true;
        return;
    L6:
        if (ff() == true) goto L9;
        return;
    L9:
        if ((r5 instanceof PayLinkMicEntryView) == false) goto L11;
        com.yy.hiyo.channel.cbase.utils.a.a(r5.getClass());
        this.i = (AbsLinkMicEntryView) r5;
        goto L11
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.f
    public /* bridge */ /* synthetic */ LiveData Ib() {
        return sf();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.f
    public boolean N() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().t3().N();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.f
    public /* bridge */ /* synthetic */ LiveData P6() {
        return yf();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.f
    public /* bridge */ /* synthetic */ LiveData Rb() {
        return tf();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.f
    @NotNull
    public LiveData<Integer> T3() {
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().t3().N() == false) goto L6;
        LiveData<Integer> r0 = c0.a(uf().getWaitingListData(e()), new k());
        Intrinsics.checkNotNullExpressionValue(r0, "{\n        Transformation….orZero()\n        }\n    }");
        return r0;
    L6:
        return new com.yy.appbase.safelivedata.a();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.f
    public boolean c() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().R2().yf().isPaidLive();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.bottom.f
    @Nullable
    public Boolean ib() {
        return this.n;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r4) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.mo751if(r4);
        ((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.getService(com.yy.hiyo.linkmic.base.d.class)).isSupportLinkMic(Ze().baseInfo.ownerUid, new a(this));
        if (getChannel().R2().yf().isPaidLive() == true) goto L5;
    L7:
        Hf();
        Bf();
        return;
    L5:
        if (ib() != null) goto L7;
        Ff(Boolean.TRUE);
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (ff() == true) goto L5;
    L7:
        AbsLinkMicEntryView r0 = this.i;
        if (r0 == null) goto L10;
        r0.ec();
    L10:
        this.i = null;
        this.j = false;
        return;
    L5:
        if (TextUtils.isEmpty(tf().f()) == true) goto L7;
        tf().q("");
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public final void rf(boolean r5, @NotNull View r6, @NotNull View r7) {
        Intrinsics.checkNotNullParameter(r6, "bottomContainer");
        Intrinsics.checkNotNullParameter(r7, "payContainer");
        AbsLinkMicEntryView r0 = this.i;
        if (r0 != null) goto L7;
        com.yy.base.logger.m.l("LinkMicBottom", "checkUpdateStyleContainer null return!", new Object[0]);
        return;
    L7:
        if (r5 != this.j) goto L25;
        boolean r1 = true;
        if (r5 == true) goto L11;
    L16:
        if (r5 == false) goto L18;
    L23:
        com.yy.base.logger.m.l("LinkMicBottom", "checkUpdateStyleContainer equal return!", new Object[0]);
        return;
    L18:
        if (r7.getVisibility() == 0) goto L21;
        r1 = false;
    L21:
        if (r1 == false) goto L23;
        com.yy.weight.extensions.k.E(r7);
        goto L23
    L11:
        if (r6.getVisibility() != 0) goto L13;
        boolean r3 = true;
    L14:
        if (r3 == false) goto L16;
        com.yy.weight.extensions.k.E(r6);
        goto L23
    L13:
        r3 = false;
        goto L14
    L25:
        if (r0 == null) goto L27;
        r0.ec();
    L27:
        if (r5 == false) goto L29;
        Gf(r7);
        return;
    L29:
        Df(r6);
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Integer> sf() {
        return this.l;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<String> tf() {
        return this.k;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Boolean> yf() {
        return this.m;
    }

    public final void zf() {
        Boolean r0 = yf().f();
        qf();
        Boolean r1 = yf().f();
        y r2 = getChannel().x();
        if (r2 == null) goto L9;
        ChannelDetailInfo r3 = r2.a1();
        if (r3 == null) goto L9;
        ChannelInfo r4 = r3.baseInfo;
        if (r4 == null) goto L9;
        Boolean r5 = Boolean.valueOf(r4.isLoopMicRoom());
    L11:
        if (com.yy.appbase.extension.a.a(r5) == true) goto L13;
    L15:
        Bf();
        return;
    L13:
        if (Intrinsics.c(r0, r1) == true) goto L15;
        Hf();
    L9:
        r5 = null;
        goto L11
    }
}
