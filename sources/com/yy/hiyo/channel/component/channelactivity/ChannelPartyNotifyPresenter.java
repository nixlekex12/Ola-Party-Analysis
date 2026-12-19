package com.yy.hiyo.channel.component.channelactivity;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.activity.ChannelActivityEntranceLayout;
import com.yy.hiyo.channel.base.service.channelpartyactivity.ChannelActivityModuleData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.widget.ChannelActivityGuideLayout;
import com.yy.hiyo.channel.widget.ChannelPartyNotifyLayout;
import com.yy.weight.YYPlaceHolderView;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.ActStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelPartyNotifyPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements e {

    @NotNull
    public static final a p = null;

    @Nullable
    private ActInfo h;

    @Nullable
    private ChannelPartyNotifyLayout i;

    @Nullable
    private ChannelActivityGuideLayout j;

    @Nullable
    private ChannelActivityEntranceLayout k;

    @Nullable
    private YYPlaceHolderView l;

    @Nullable
    private com.yy.hiyo.channel.base.service.channelpartyactivity.b m;

    @NotNull
    private final j n;
    private boolean o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.base.service.channelpartyactivity.b a;
        final /* synthetic */ ChannelPartyNotifyPresenter b;

        public b(com.yy.hiyo.channel.base.service.channelpartyactivity.b r1, ChannelPartyNotifyPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.EC(this.b.e());
        }
    }

    public static final class c implements ChannelPartyNotifyLayout.a {
        final /* synthetic */ ChannelPartyNotifyPresenter a;

        c(ChannelPartyNotifyPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.widget.ChannelPartyNotifyLayout.a
        public void a() {
            ActInfo r0 = ChannelPartyNotifyPresenter.mf(this.a);
            if (r0 == null) goto L5;
            ((i0) ServiceManagerProxy.getService(i0.class)).nO(r0.jump_url);
        L5:
            c();
            com.yy.hiyo.cactivity.base.report.a r1 = com.yy.hiyo.cactivity.base.report.a.a;
            ActInfo r2 = ChannelPartyNotifyPresenter.mf(this.a);
            String r3 = null;
            if (r2 == null) goto L8;
            String r4 = r2.cid;
        L9:
            ActInfo r5 = ChannelPartyNotifyPresenter.mf(this.a);
            if (r5 == null) goto L12;
            r3 = r5.act_id;
        L12:
            r1.g("appoint_note_popup_click", r4, r3);
            return;
        L8:
            r4 = null;
            goto L9
        }

        @Override // com.yy.hiyo.channel.widget.ChannelPartyNotifyLayout.a
        public void c() {
            ChannelPartyNotifyPresenter.nf(this.a);
            this.a.Bf();
        }
    }

    static {
        p = new a(null);
    }

    public ChannelPartyNotifyPresenter() {
        this.n = k.b(new ChannelPartyNotifyPresenter$mBinder$2(this));
    }

    private final void Af(ActInfo r3, boolean r4) {
        if (r4 == false) goto L7;
        ChannelPartyNotifyLayout r5 = this.i;
        if (r5 == null) goto L6;
        r5.setData(r3);
    L6:
        zf();
        d1.u("key_channel_activity_is_show_cid_" + r3.act_id + this.o, true);
        com.yy.hiyo.cactivity.base.report.a.a.g("appoint_note_popup_show", r3.cid, r3.act_id);
        return;
    L7:
        yf();
    }

    private static final void Cf(ChannelPartyNotifyPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.sf();
    }

    public static /* synthetic */ void jf(ChannelPartyNotifyPresenter r0, com.yy.hiyo.channel.base.service.channelpartyactivity.b r1) {
        vf(r0, r1);
    }

    public static /* synthetic */ void kf(ChannelPartyNotifyPresenter r0, View r1) {
        Cf(r0, r1);
    }

    public static /* synthetic */ void lf(ChannelPartyNotifyPresenter r0, com.yy.hiyo.channel.base.service.channelpartyactivity.b r1) {
        wf(r0, r1);
    }

    public static final /* synthetic */ ActInfo mf(ChannelPartyNotifyPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void nf(ChannelPartyNotifyPresenter r0) {
        r0.yf();
    }

    private final void pf() {
        this.k = null;
    }

    private final com.yy.base.event.kvo.helper.a qf() {
        return (com.yy.base.event.kvo.helper.a) this.n.getValue();
    }

    private final void rf(ActInfo r4) {
        com.yy.hiyo.channel.base.service.channelpartyactivity.b r0 = this.m;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        this.o = r1;
        Af(r4, uf(r4));
        return;
    L5:
        if (r0.Tc(r4) != true) goto L7;
        goto L7
    }

    private final boolean uf(ActInfo r4) {
        boolean r0 = d1.g("key_channel_activity_is_show_cid_" + r4.act_id + this.o, false);
        Integer r5 = r4.status;
        int r2 = ActStatus.ACT_STATUS_PLANNING.getValue();
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5.intValue() != r2) goto L10;
        if (r0 == true) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    private static final void vf(ChannelPartyNotifyPresenter r1, com.yy.hiyo.channel.base.service.channelpartyactivity.b r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.m = r2;
        r2.getConfig();
        u.X(new b(r2, r1), 500);
    }

    private static final void wf(ChannelPartyNotifyPresenter r1, com.yy.hiyo.channel.base.service.channelpartyactivity.b r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.qf().d(r2.Li());
    }

    private final void yf() {
        ChannelPartyNotifyLayout r0 = this.i;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.E(r0);
        return;
    }

    private final void zf() {
        ChannelPartyNotifyLayout r0 = this.i;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.Y(r0);
        return;
    }

    public final void Bf() {
        com.yy.hiyo.channel.base.service.d1 r0 = getChannel().t3();
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L11;
        return;
    L11:
        if (d1.g("key_channel_activity_guide_is_show", false) == true) goto L16;
        YYPlaceHolderView r2 = this.l;
        if (r2 == null) goto L17;
        FragmentActivity r3 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        ChannelActivityGuideLayout r4 = new ChannelActivityGuideLayout(r3);
        r2.c(r4);
        r4.setClickListener(new com.yy.hiyo.channel.component.channelactivity.c(this));
        this.j = r4;
        return;
    L17:
        return;
    L16:
        return;
    L5:
        if (r0.O(com.yy.appbase.account.b.n()) == true) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        ServiceManagerProxy.c().d(com.yy.hiyo.channel.base.service.channelpartyactivity.b.class, new com.yy.hiyo.channel.component.channelactivity.b(this));
    }

    @KvoMethodAnnotation(name = "kvo_room_channel_activity", sourceClass = ChannelActivityModuleData.class, thread = 1)
    public final void onChannelActivityInfoChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        ActInfo r4 = (ActInfo) r3.o();
        if (r4 != null) goto L6;
        return;
    L6:
        if (this.h == null) goto L20;
        Integer r0 = r4.status;
        int r1 = ActStatus.ACT_STATUS_CANCELED.getValue();
        if (r0 != null) goto L11;
    L12:
        Integer r2 = r4.status;
        int r5 = ActStatus.ACT_STATUS_END.getValue();
        if (r2 == null) goto L20;
        if (r2.intValue() != r5) goto L20;
    L17:
        ActInfo r6 = this.h;
        Intrinsics.e(r6);
        if (Intrinsics.c(r6.act_id, r4.act_id) == true) goto L20;
        return;
    L11:
        if (r0.intValue() == r1) goto L17;
    L20:
        this.h = r4;
        rf(r4);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        qf().a();
        ((com.yy.hiyo.channel.base.service.channelpartyactivity.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.channelpartyactivity.b.class)).clear();
        this.i = null;
        pf();
        if (this.j != null) goto L5;
        return;
    L5:
        if (d1.g("key_channel_activity_guide_is_show", false) == true) goto L9;
        sf();
        return;
    }

    public final void sf() {
        d1.u("key_channel_activity_guide_is_show", true);
        ChannelActivityGuideLayout r0 = this.j;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.E(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        if ((r3 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        ChannelPartyNotifyLayout r0 = new ChannelPartyNotifyLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        ((YYPlaceHolderView) r3).c(r0);
        r0.setMListener(new c(this));
        this.i = r0;
        yf();
        ServiceManagerProxy.c().d(com.yy.hiyo.channel.base.service.channelpartyactivity.b.class, new com.yy.hiyo.channel.component.channelactivity.a(this));
    }

    public final void tf(@NotNull YYPlaceHolderView r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        this.l = r2;
    }

    public final void xf(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if ((r5 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        pf();
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        e0 r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.channel");
        ChannelActivityEntranceLayout r0 = new ChannelActivityEntranceLayout(r1, r2);
        ((YYPlaceHolderView) r5).c(r0);
        this.k = r0;
    }
}
