package com.yy.hiyo.channel.module.notice.newnotice.model;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvomodule.e;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.game.group.n;
import com.yy.hiyo.im.base.ChannelNoticeMessage;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.GetNoticeReq;
import net.ihago.channel.srv.mgr.GetNoticeRes;
import net.ihago.channel.srv.mgr.NoticeItem;
import net.ihago.channel.srv.mgr.NoticeTabType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelNoticeListModel$getNoticeList$1 extends k<GetNoticeRes> {
    final /* synthetic */ ChannelNoticeListModel g;
    final /* synthetic */ GetNoticeReq.Builder h;
    final /* synthetic */ NoticeTabType i;
    final /* synthetic */ n<com.yy.appbase.page.a<List<ChannelNoticeMessage>>> j;

    ChannelNoticeListModel$getNoticeList$1(ChannelNoticeListModel r1, GetNoticeReq.Builder r2, NoticeTabType r3, n<com.yy.appbase.page.a<List<ChannelNoticeMessage>>> r4) {
        this.g = r1;
        this.h = r2;
        this.i = r3;
        this.j = r4;
    }

    private static final void A(final ChannelNoticeListModel r10, final GetNoticeRes r11, final com.yy.appbase.page.a r12, final NoticeTabType r13, final GetNoticeReq.Builder r14, final n r15) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$message");
        Intrinsics.checkNotNullParameter(r12, "$commonResData");
        Intrinsics.checkNotNullParameter(r13, "$tabType");
        Intrinsics.checkNotNullParameter(r14, "$reqBuilder");
        Intrinsics.checkNotNullParameter(r15, "$uiCallback");
        List<NoticeItem> r0 = r11.items;
        Intrinsics.checkNotNullExpressionValue(r0, "message.items");
        ChannelNoticeListModel.i(r10, r0);
        List<NoticeItem> r1 = r11.items;
        Intrinsics.checkNotNullExpressionValue(r1, "message.items");
        final List r4 = ChannelNoticeListModel.c(r10, r1);
        u.W(new b(r10, r4, r12, r11, r13, r14, r15));
    }

    private static final void B(ChannelNoticeListModel r11, List r12, com.yy.appbase.page.a r13, GetNoticeRes r14, NoticeTabType r15, GetNoticeReq.Builder r16, n r17) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        Intrinsics.checkNotNullParameter(r12, "$channelNotifyList");
        Intrinsics.checkNotNullParameter(r13, "$commonResData");
        Intrinsics.checkNotNullParameter(r14, "$message");
        Intrinsics.checkNotNullParameter(r15, "$tabType");
        Intrinsics.checkNotNullParameter(r16, "$reqBuilder");
        Intrinsics.checkNotNullParameter(r17, "$uiCallback");
        List r1 = ChannelNoticeListModel.b(r11, r12);
        ChannelNoticeListModel.h(r11, r1);
        List<Long> r8 = ChannelNoticeListModel.d(r11, r1);
        ((com.yy.appbase.kvomodule.module.c) e.i(com.yy.appbase.kvomodule.module.c.class)).z(r8, new ChannelNoticeListModel$getNoticeList$1$onResponse$1$1$1(r1, r11, r13, r14, r15, r16, r17));
    }

    public static /* synthetic */ void x(ChannelNoticeListModel r0, GetNoticeRes r1, com.yy.appbase.page.a r2, NoticeTabType r3, GetNoticeReq.Builder r4, n r5) {
        A(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void y(ChannelNoticeListModel r0, List r1, com.yy.appbase.page.a r2, GetNoticeRes r3, NoticeTabType r4, GetNoticeReq.Builder r5, n r6) {
        B(r0, r1, r2, r3, r4, r5, r6);
    }

    @Override // com.yy.hiyo.proto.callback.d
    public long j() {
        return Long.MIN_VALUE;
    }

    @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
    public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
        z((GetNoticeRes) r1, r2, r4);
    }

    @Override // com.yy.hiyo.proto.callback.k
    public void u(@Nullable String r4, int r5) {
        m.l(ChannelNoticeListModel.g(this.g), "getMsgNoticeList  onError createActivity reason = " + r4 + " , code = " + r5, new Object[0]);
        com.yy.game.group.m r6 = com.yy.game.group.m.a;
        boolean r7 = ChannelNoticeListModel.e(this.g, this.i);
        Page r0 = this.h.page;
        Intrinsics.checkNotNullExpressionValue(r0, "reqBuilder.page");
        r6.a(r7, r0, this.j);
    }

    @Override // com.yy.hiyo.proto.callback.k
    public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
        z((GetNoticeRes) r1, r2, r4);
    }

    public void z(@NotNull final GetNoticeRes r9, long r10, @Nullable String r12) {
        Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
        super.w(r9, r10, r12);
        m.s(ChannelNoticeListModel.g(this.g), "getMsgNoticeList respone = " + com.yy.base.utils.json.a.o(this.h.build()) + ' ' + com.yy.base.utils.json.a.o(r9));
        final com.yy.appbase.page.a r4 = new com.yy.appbase.page.a();
        if (r.u(r10) == false) goto L5;
        final ChannelNoticeListModel r2 = this.g;
        final NoticeTabType r5 = this.i;
        final GetNoticeReq.Builder r6 = this.h;
        final n<com.yy.appbase.page.a<List<ChannelNoticeMessage>>> r7 = this.j;
        u.q(new a(r2, r9, r4, r5, r6, r7));
        return;
    L5:
        m.l(ChannelNoticeListModel.g(this.g), "getMsgNoticeList  onResponse is fail", new Object[0]);
        com.yy.game.group.m r11 = com.yy.game.group.m.a;
        boolean r13 = ChannelNoticeListModel.e(this.g, this.i);
        Page r14 = this.h.page;
        Intrinsics.checkNotNullExpressionValue(r14, "reqBuilder.page");
        r11.a(r13, r14, this.j);
    }
}
