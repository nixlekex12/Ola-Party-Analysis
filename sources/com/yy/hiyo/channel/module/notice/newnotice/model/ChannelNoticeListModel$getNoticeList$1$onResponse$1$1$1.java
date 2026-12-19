package com.yy.hiyo.channel.module.notice.newnotice.model;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.game.group.m;
import com.yy.game.group.n;
import com.yy.hiyo.im.base.ChannelNoticeMessage;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetNoticeReq;
import net.ihago.channel.srv.mgr.GetNoticeRes;
import net.ihago.channel.srv.mgr.NoticeTabType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelNoticeListModel$getNoticeList$1$onResponse$1$1$1 implements a0 {
    final /* synthetic */ List<ChannelNoticeMessage> a;
    final /* synthetic */ ChannelNoticeListModel b;
    final /* synthetic */ com.yy.appbase.page.a<List<ChannelNoticeMessage>> c;
    final /* synthetic */ GetNoticeRes d;
    final /* synthetic */ NoticeTabType f;
    final /* synthetic */ GetNoticeReq.Builder g;
    final /* synthetic */ n<com.yy.appbase.page.a<List<ChannelNoticeMessage>>> h;

    ChannelNoticeListModel$getNoticeList$1$onResponse$1$1$1(List<ChannelNoticeMessage> r1, ChannelNoticeListModel r2, com.yy.appbase.page.a<List<ChannelNoticeMessage>> r3, GetNoticeRes r4, NoticeTabType r5, GetNoticeReq.Builder r6, n<com.yy.appbase.page.a<List<ChannelNoticeMessage>>> r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    public static /* synthetic */ void c(ChannelNoticeListModel r0, String r1, NoticeTabType r2, GetNoticeReq.Builder r3, n r4) {
        d(r0, r1, r2, r3, r4);
    }

    private static final void d(ChannelNoticeListModel r1, String r2, NoticeTabType r3, GetNoticeReq.Builder r4, n r5) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$msg");
        Intrinsics.checkNotNullParameter(r3, "$tabType");
        Intrinsics.checkNotNullParameter(r4, "$reqBuilder");
        Intrinsics.checkNotNullParameter(r5, "$uiCallback");
        ChannelNoticeListModel.a(r1);
        m r6 = m.a;
        boolean r7 = ChannelNoticeListModel.e(r1, r3);
        Page r8 = r4.page;
        Intrinsics.checkNotNullExpressionValue(r8, "reqBuilder.page");
        r6.a(r7, r8, r5);
    }

    @Override // com.yy.appbase.service.callback.a0
    public void a(int r7, @NotNull final String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r9, "response");
        final ChannelNoticeListModel r1 = this.b;
        final NoticeTabType r3 = this.f;
        final GetNoticeReq.Builder r4 = this.g;
        final n<com.yy.appbase.page.a<List<ChannelNoticeMessage>>> r5 = this.h;
        u.W(new c(r1, r8, r3, r4, r5));
    }

    @Override // com.yy.appbase.service.callback.a0
    public void b(int r11, @NotNull List<? extends UserInfoKS> r12) {
        Intrinsics.checkNotNullParameter(r12, "userInfoKSList");
        Iterator r13 = new ArrayList(this.a).iterator();
    L4:
        if (r13.hasNext() == false) goto L18;
        ChannelNoticeMessage r0 = (ChannelNoticeMessage) r13.next();
        if (r0 == null) goto L4;
        Iterator<? extends UserInfoKS> r1 = r12.iterator();
    L10:
        if (r1.hasNext() == false) goto L4;
        UserInfoKS r2 = r1.next();
        if (r2 == null) goto L10;
        if (r0.getChannelOwnerId() != r2.uid) goto L10;
        r0.setChannelOwnerAvatar(r2.avatar);
        List<ChannelNoticeMessage> r3 = this.a;
        r3.set(r3.indexOf(r0), r0);
        goto L4
    L18:
        if (this.a.size() <= 0) goto L20;
        z.i().l(y.b(com.yy.appbase.notify.a.L, this.a.get(0)));
    L20:
        ChannelNoticeListModel.a(this.b);
        this.c.d(this.a);
        this.c.g(true);
        ArrayList r14 = new ArrayList();
        Iterator<T> r15 = this.a.iterator();
    L22:
        if (r15.hasNext() == false) goto L24;
        r14.add((ChannelNoticeMessage) r15.next());
        goto L22
    L24:
        m r4 = m.a;
        boolean r5 = ChannelNoticeListModel.e(this.b, this.f);
        boolean r6 = r.f(r14);
        Page r7 = this.g.page;
        Intrinsics.checkNotNullExpressionValue(r7, "reqBuilder.page");
        Page r8 = this.d.page;
        Intrinsics.checkNotNullExpressionValue(r8, "message.page");
        com.yy.appbase.page.a<List<ChannelNoticeMessage>> r9 = this.c;
        n<com.yy.appbase.page.a<List<ChannelNoticeMessage>>> r10 = this.h;
        final NoticeTabType r16 = this.f;
        final ChannelNoticeListModel r17 = this.b;
        final GetNoticeRes r18 = this.d;
        r4.b(r5, r6, r7, r8, r9, r10, new ChannelNoticeListModel$getNoticeList$1$onResponse$1$1$1$onSuccess$2(r16, r17, r18));
        if (r.f(r14) == true) goto L45;
        NoticeTabType r19 = this.f;
        if (r19 != NoticeTabType.NTT_REQUEST) goto L30;
        ChannelNoticeListModel.k(this.b, r14);
        return;
    L30:
        if (r19 != NoticeTabType.NTT_MESSAGE) goto L47;
        ChannelNoticeListModel.j(this.b, r14);
        return;
    L47:
        return;
    }

    @Override // com.yy.appbase.service.callback.a0
    public /* synthetic */ int id() {
        return com.yy.appbase.service.callback.z.a(this);
    }
}
