package com.yy.hiyo.channel.plugins.radio.paidlive;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.ihago.channel.srv.paidshow.Notify;
import net.ihago.channel.srv.paidshow.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class OnPaidLiveChangedListener {

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<? extends com.yy.hiyo.channel.cbase.c> a;

    @NotNull
    private final Function2<String, Boolean, Unit> b;

    @Nullable
    private Boolean c;

    @NotNull
    private final a d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.paidlive.OnPaidLiveChangedListener$1, reason: invalid class name */
    final class AnonymousClass1 extends Lambda implements Function2<String, Boolean, Unit> {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        AnonymousClass1() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String r1, Boolean r2) {
            invoke(r1, r2.booleanValue());
            return Unit.a;
        }

        public final void invoke(@NotNull String r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r1, "<anonymous parameter 0>");
        }
    }

    public static final class a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ OnPaidLiveChangedListener a;

        a(OnPaidLiveChangedListener r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@NotNull String r2, @Nullable ChannelPluginData r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r2, r3);
            OnPaidLiveChangedListener.c(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void n9(@NotNull String r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r2, r3);
            OnPaidLiveChangedListener.c(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(@NotNull String r2, @Nullable ChannelPluginData r3, @Nullable ChannelPluginData r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            com.yy.hiyo.channel.base.service.plugin.b.c(this, r2, r3, r4);
            OnPaidLiveChangedListener.c(this.a, r2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnPaidLiveChangedListener(@NotNull com.yy.hiyo.channel.cbase.context.c<? extends com.yy.hiyo.channel.cbase.c> r3, @NotNull Function2<? super String, ? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "onPaidLiveChanged");
        this.a = r3;
        this.b = r4;
        a r5 = new a(this);
        this.d = r5;
        r3.getLifecycle().a(new AnonymousClass2(this));
        r3.getChannel().R2().Y2(r5);
        ((PaidLiveMainPresenter) r3.getPresenter(PaidLiveMainPresenter.class)).jf().a(new com.yy.hiyo.channel.plugins.radio.paidlive.a(this));
    }

    public static /* synthetic */ void a(OnPaidLiveChangedListener r0, Notify r1) {
        b(r0, r1);
    }

    private static final void b(OnPaidLiveChangedListener r2, Notify r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Integer r4 = r3.uri;
        int r0 = Uri.UriTicketReceipts.getValue();
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.intValue() != r0) goto L9;
        m.l("OnPaidLiveChangedListener", "notify TicketReceipts", new Object[0]);
        String r5 = r2.a.getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r5, "mvpContext.channel.channelId");
        r2.f(r5);
        return;
    }

    public static final /* synthetic */ void c(OnPaidLiveChangedListener r0, String r1) {
        r0.f(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.context.c d(OnPaidLiveChangedListener r0) {
        return r0.a;
    }

    public static final /* synthetic */ a e(OnPaidLiveChangedListener r0) {
        return r0.d;
    }

    private final void f(String r5) {
        boolean r0 = this.a.getChannel().R2().yf().isPaidLive();
        Boolean r1 = this.c;
        if (r1 != null) goto L5;
    L6:
        m.l("OnPaidLiveChangedListener", "onPaidLiveChanged: from " + this.c + ", to " + r0, new Object[0]);
        this.c = Boolean.valueOf(r0);
        this.b.invoke(r5, Boolean.valueOf(r0));
        return;
    L5:
        if (Intrinsics.c(r1, Boolean.valueOf(r0)) == false) goto L6;
    }
}
