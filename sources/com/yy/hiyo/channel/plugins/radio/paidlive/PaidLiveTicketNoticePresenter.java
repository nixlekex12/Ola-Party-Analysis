package com.yy.hiyo.channel.plugins.radio.paidlive;

import android.view.View;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.service.a1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.paidshow.Notify;
import net.ihago.channel.srv.paidshow.TicketReceiptsNotify;
import net.ihago.channel.srv.paidshow.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PaidLiveTicketNoticePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    private final TicketNoticeEvent h;

    public static final class a implements t {
        final /* synthetic */ Function1<UserInfoKS, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super UserInfoKS, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            this.a.invoke(r3.get(0));
        }
    }

    public PaidLiveTicketNoticePresenter() {
        this.h = new TicketNoticeEvent();
    }

    public static /* synthetic */ void jf(PaidLiveTicketNoticePresenter r0, Notify r1) {
        nf(r0, r1);
    }

    public static final /* synthetic */ TicketNoticeEvent kf(PaidLiveTicketNoticePresenter r0) {
        return r0.h;
    }

    private final boolean lf() {
        return ((a1) ServiceManagerProxy.getService(a1.class)).zI(e()).getConfig().c();
    }

    private final void mf() {
        ((PaidLiveMainPresenter) getPresenter(PaidLiveMainPresenter.class)).jf().a(new c(this));
    }

    private static final void nf(final PaidLiveTicketNoticePresenter r3, Notify r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Integer r0 = r4.uri;
        int r1 = Uri.UriTicketReceipts.getValue();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.intValue() != r1) goto L12;
        m.l("PaidLiveTicketNotice", "listenTickNotify: ticket notify, isNoticeEnable: " + r3.lf(), new Object[0]);
        if (r3.lf() == true) goto L10;
        return;
    L10:
        final TicketReceiptsNotify r5 = r4.ticket_receipts;
        Long r2 = r5.uid;
        Intrinsics.checkNotNullExpressionValue(r2, "ticket.uid");
        r3.pf(r2.longValue(), new PaidLiveTicketNoticePresenter$listenTickNotify$1$1(r3, r5));
        return;
    }

    private final void pf(long r3, Function1<? super UserInfoKS, Unit> r5) {
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r3, new a(r5));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        mf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull final View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        new OnPaidLiveChangedListener((com.yy.hiyo.channel.cbase.context.c) getMvpContext(), new PaidLiveTicketNoticePresenter$setContainer$1(r4, this));
    }
}
