package com.yy.hiyo.channel.plugins.general.party.entrance;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.f1;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.compat.GroupOptPresenter;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.invite.channel.ChannelInvitePresenter;
import com.yy.hiyo.channel.plugins.general.bottombar.BasicBottomPresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.GameOpenChannelPresenter;
import com.yy.hiyo.channel.plugins.general.party.main.PartyModel;
import com.yy.hiyo.channel.plugins.general.party.main.PartyPresenter;
import com.yy.hiyo.channel.plugins.general.topbar.GeneralTopPresenter;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.hiyo.proto.r;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class PartyEntrancePresenterV2 extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a l = null;
    private long h;

    @Nullable
    private PartyEntranceViewV3 i;

    @Nullable
    private com.yy.base.taskexecutor.g j;

    @NotNull
    private final com.yy.hiyo.channel.base.callback.h k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements PartyModel.a {
        final /* synthetic */ PartyEntrancePresenterV2 a;

        b(PartyEntrancePresenterV2 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.general.party.main.PartyModel.a
        public void a(@NotNull ArrayList<f1> r7, @NotNull ThemeItemBean r8, @Nullable List<Long> r9) {
            Intrinsics.checkNotNullParameter(r7, "roomList");
            Intrinsics.checkNotNullParameter(r8, "themeItemBean");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ArrayList r10 = new ArrayList();
            Iterator<T> r11 = r7.iterator();
        L7:
            if (r11.hasNext() == false) goto L14;
            Object r12 = r11.next();
            f1 r0 = (f1) r12;
            if (r0.a().ownerUid != com.yy.appbase.account.b.n()) goto L11;
            boolean r1 = false;
        L12:
            if (r1 == true) goto L7;
            r10.add(r12);
            goto L7
        L11:
            r1 = r0.a().isPrivate;
            goto L12
        L14:
            int r13 = r10.size();
            PartyEntranceViewV3 r14 = PartyEntrancePresenterV2.qf(this.a);
            if (r14 == null) goto L23;
            r14.r3(r13);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.general.party.main.PartyModel.a
        public void b(long r1, @Nullable String r3) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            PartyEntranceViewV3 r2 = PartyEntrancePresenterV2.qf(this.a);
            if (r2 == null) goto L9;
            r2.r3(0);
            return;
        }
    }

    static {
        l = new a(null);
    }

    public PartyEntrancePresenterV2() {
        this.k = new e(this);
    }

    private final void Af() {
        PartyModel.a.c(e(), new b(this));
    }

    public static /* synthetic */ void jf(PartyEntrancePresenterV2 r0) {
        uf(r0);
    }

    public static /* synthetic */ void kf(PartyEntrancePresenterV2 r0) {
        xf(r0);
    }

    public static /* synthetic */ void lf(PartyEntrancePresenterV2 r0, Object r1) {
        zf(r0, r1);
    }

    public static /* synthetic */ void mf(PartyEntrancePresenterV2 r0) {
        sf(r0);
    }

    public static /* synthetic */ void nf(PartyEntrancePresenterV2 r0, String r1, q r2) {
        tf(r0, r1, r2);
    }

    public static /* synthetic */ void pf(PartyEntrancePresenterV2 r0, View r1) {
        wf(r0, r1);
    }

    public static final /* synthetic */ PartyEntranceViewV3 qf(PartyEntrancePresenterV2 r0) {
        return r0.i;
    }

    private final void rf() {
        if (this.j != null) goto L5;
        return;
    L5:
        if (isDestroyed() == true) goto L11;
        com.yy.base.taskexecutor.g r0 = this.j;
        if (r0 == null) goto L12;
        r0.execute(n.f(this, new j(this)));
        return;
    L12:
        return;
    }

    private static final void sf(PartyEntrancePresenterV2 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        BasePresenter r4 = r3.getPresenter(PartyPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r4, "getPresenter(PartyPresenter::class.java)");
        PartyPresenter.yf((PartyPresenter) r4, false, 1, null);
    }

    private static final void tf(final PartyEntrancePresenterV2 r2, String r3, q r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r4.b != q.b.m0) goto L10;
        q.a r5 = r4.c;
        if (r5 == null) goto L11;
        NotifyDataDefine.ChannelRoomPartyEntry r6 = r5.f0;
        if (r6 == null) goto L12;
        m.l("PartyEntrancePresenter", "pluginType:" + r6.pluginType + " nick:" + r6.nick, new Object[0]);
        u.W(new h(r2));
        return;
    L12:
        return;
    L11:
        return;
    }

    private static final void uf(PartyEntrancePresenterV2 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Af();
    }

    private static final void wf(PartyEntrancePresenterV2 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.yf();
    }

    private static final void xf(PartyEntrancePresenterV2 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Af();
    }

    private final void yf() {
        if (((GameOpenChannelPresenter) getPresenter(GameOpenChannelPresenter.class)).jf() == false) goto L7;
        ((InvitePresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(InvitePresenter.class)).ag();
        return;
    L7:
        if (Ze().baseInfo.isCrawler() == false) goto L10;
        ((ChannelInvitePresenter) getPresenter(ChannelInvitePresenter.class)).gg(true);
    L14:
        ((BasicBottomPresenter) getPresenter(BasicBottomPresenter.class)).Jh();
        Af();
        if (Ze().baseInfo.isFamily() == false) goto L18;
        com.yy.hiyo.channel.plugins.family.base.g r0 = com.yy.hiyo.channel.plugins.family.base.g.a;
        r0.I(String.valueOf(getChannel().t3().d4()));
        r0.H(String.valueOf(getChannel().t3().d4()));
        return;
    L18:
        return;
    L10:
        if (((GroupOptPresenter) getPresenter(GroupOptPresenter.class)).kf() == false) goto L13;
        ((GroupOptPresenter) getPresenter(GroupOptPresenter.class)).lf(new i(this));
        return;
    L13:
        ((GeneralTopPresenter) getPresenter(GeneralTopPresenter.class)).Vg();
        ((PartyPresenter) getPresenter(PartyPresenter.class)).xf(false);
        goto L14
    }

    private static final void zf(PartyEntrancePresenterV2 r0, Object r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.yf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void Hc(@Nullable String r3, long r4) {
        super.Hc(r3, r4);
        if (r4 == this.h) goto L6;
        this.h = r4;
        rf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        ((l) ServiceManagerProxy.getService(l.class)).Cb(this.k);
        EnterParam r3 = getChannel().v();
        if (r3 == null) goto L5;
        Boolean r4 = Boolean.valueOf(r3.openParty);
    L7:
        if (com.yy.appbase.extension.a.a(r4) == false) goto L10;
        ((GeneralTopPresenter) getPresenter(GeneralTopPresenter.class)).Vg();
        return;
    L10:
        return;
    L5:
        r4 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((l) ServiceManagerProxy.getService(l.class)).Fl(this.k);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r2, int r3) {
        m.l("PartyEntrancePresenter", r2 + " onMyRoleChanged " + r3, new Object[0]);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "container");
        if ((r8 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        PartyEntranceViewV3 r0 = new PartyEntranceViewV3(r2, null, 0, 6, null);
        r0.setOnClickListener(new f(this));
        ((YYPlaceHolderView) r8).c(r0);
        this.i = r0;
        if (this.j != null) goto L8;
        this.j = u.h(5000, true);
    L8:
        u.X(new g(this), 2000);
    }

    public void vf(@Nullable com.yy.hiyo.channel.component.invite.online.data.h r5) {
        ArrayList r0 = new ArrayList();
        List<com.yy.hiyo.channel.component.invite.base.b> r1 = null;
        if (r5 == null) goto L5;
        List<com.yy.hiyo.channel.component.invite.base.b> r2 = r5.c();
    L6:
        if (r2 == null) goto L8;
        List<com.yy.hiyo.channel.component.invite.base.b> r3 = r5.c();
        Intrinsics.checkNotNullExpressionValue(r3, "data.partyList");
        r0.addAll(r3);
    L8:
        if (r5 == null) goto L10;
        r1 = r5.a();
    L10:
        if (r1 == null) goto L13;
        List<com.yy.hiyo.channel.component.invite.base.b> r4 = r5.a();
        Intrinsics.checkNotNullExpressionValue(r4, "data.onlineList");
        r0.addAll(r4);
    L13:
        if (r0.size() >= 3) goto L15;
        return;
    L15:
        PartyEntranceViewV3 r6 = this.i;
        if (r6 == null) goto L24;
        if (r5 == null) goto L21;
        r.d r7 = r5.b();
        if (r7 == null) goto L21;
        long r8 = r7.d;
    L22:
        r6.s3(r8);
        return;
    L21:
        r8 = 0;
        goto L22
    L24:
        return;
    L5:
        r2 = null;
        goto L6
    }
}
