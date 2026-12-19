package com.yy.hiyo.channel.module.notice.newnotice.model;

import android.os.SystemClock;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.ProtoAdapter;
import com.yy.base.logger.m;
import com.yy.game.group.n;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.im.base.ChannelNoticeMessage;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.AckNoticeReq;
import net.ihago.channel.srv.mgr.AckNoticeRes;
import net.ihago.channel.srv.mgr.GetNoticeReq;
import net.ihago.channel.srv.mgr.NoticeItem;
import net.ihago.channel.srv.mgr.NoticeProcessStatus;
import net.ihago.channel.srv.mgr.NoticeTabType;
import net.ihago.channel.srv.mgr.Notify;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelNoticeListModel {

    @NotNull
    private final String a;

    @NotNull
    private final CopyOnWriteArrayList<Long> b;
    private long c;
    private long d;

    @Nullable
    private Page e;

    @Nullable
    private Page f;

    @Nullable
    private List<ChannelNoticeMessage> g;

    @Nullable
    private List<ChannelNoticeMessage> h;

    public static final class a extends com.yy.hiyo.proto.callback.d<AckNoticeRes> {
        final /* synthetic */ long d;
        final /* synthetic */ ChannelNoticeListModel f;

        a(long r1, ChannelNoticeListModel r3) {
            this.d = r1;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r11, @NotNull String r12, int r13) {
            Intrinsics.checkNotNullParameter(r12, "reason");
            com.yy.hiyo.channel.base.a.o("channel/getnotices", SystemClock.uptimeMillis() - this.d, false, r13);
            com.yy.base.featurelog.d.b("FTChannelNotice", "ackNotice code:%s, reason:%s", new Object[]{Integer.valueOf(r13), r12});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r11) {
            com.yy.hiyo.channel.base.a.o("channel/getnotices", SystemClock.uptimeMillis() - this.d, false, 99);
            com.yy.base.featurelog.d.b("FTChannelNotice", "ackNotice timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(AckNoticeRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull AckNoticeRes r11, long r12, @NotNull String r14) {
            Intrinsics.checkNotNullParameter(r11, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.MessageBody.MSG);
            super.l(r11, r12, r14);
            if (r.u(r12) == true) goto L6;
            com.yy.base.featurelog.d.b("FTChannelNotice", "ackNotice fail, code:%s, msg:%s", new Object[]{Long.valueOf(r12), r14});
            com.yy.hiyo.channel.base.a.o("channel/getnotices", SystemClock.uptimeMillis() - this.d, false, r12);
            return;
        L6:
            com.yy.hiyo.channel.base.a.o("channel/getnotices", SystemClock.uptimeMillis() - this.d, true, 0);
            ChannelNoticeListModel.f(this.f).clear();
            com.yy.base.featurelog.d.b("FTChannelNotice", "ackNotice success", new Object[0]);
        }
    }

    public ChannelNoticeListModel() {
        this.a = "ChannelNoticeModel";
        this.b = new CopyOnWriteArrayList();
    }

    public static final /* synthetic */ void a(ChannelNoticeListModel r0) {
        r0.n();
    }

    public static final /* synthetic */ List b(ChannelNoticeListModel r0, List r1) {
        return r0.o(r1);
    }

    public static final /* synthetic */ List c(ChannelNoticeListModel r0, List r1) {
        return r0.p(r1);
    }

    public static final /* synthetic */ List d(ChannelNoticeListModel r0, List r1) {
        return r0.q(r1);
    }

    public static final /* synthetic */ boolean e(ChannelNoticeListModel r0, NoticeTabType r1) {
        return r0.r(r1);
    }

    public static final /* synthetic */ CopyOnWriteArrayList f(ChannelNoticeListModel r0) {
        return r0.b;
    }

    public static final /* synthetic */ String g(ChannelNoticeListModel r0) {
        return r0.a;
    }

    public static final /* synthetic */ void h(ChannelNoticeListModel r0, List r1) {
        r0.x(r1);
    }

    public static final /* synthetic */ void i(ChannelNoticeListModel r0, List r1) {
        r0.y(r1);
    }

    public static final /* synthetic */ void j(ChannelNoticeListModel r0, List r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void k(ChannelNoticeListModel r0, List r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void l(ChannelNoticeListModel r0, Page r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void m(ChannelNoticeListModel r0, Page r1) {
        r0.e = r1;
    }

    private final void n() {
        if (this.b.size() != 0) goto L5;
        return;
    L5:
        long r0 = SystemClock.uptimeMillis();
        ArrayList r2 = new ArrayList(this.b);
        com.yy.base.featurelog.d.b("FTChannelNotice", "ackNotice seqList:%s", new Object[]{r2});
        r.o().M(new AckNoticeReq.Builder().seqids(r2).build(), new a(r0, this));
    }

    private final List<ChannelNoticeMessage> o(List<? extends q> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<? extends q> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L11;
        q r1 = r5.next();
        if (r1 == null) goto L4;
        ChannelNoticeMessage r2 = com.yy.hiyo.channel.module.notice.a.h(r1, true);
        if (r2 == null) goto L4;
        r0.add(r2);
        goto L4
    L11:
        return r0;
    }

    private final List<q> p(List<NoticeItem> r6) {
        ArrayList r0 = new ArrayList(r6.size());
        Iterator<NoticeItem> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L10;
        NoticeItem r1 = r7.next();
        ProtoAdapter<Notify> r2 = Notify.ADAPTER;     // Catch: Exception -> L8
        ByteString r3 = r1.payload;     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r3, "item.payload");     // Catch: Exception -> L8
        r0.add(r2.decode(r3));     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.l(this.a, "parseNotify error:%s", new Object[]{e.toString()});
        goto L4
    L10:
        ArrayList<q> r8 = com.yy.hiyo.channel.service.notify.b.k(r0);
        Intrinsics.checkNotNullExpressionValue(r8, "parseRoleMsgNotifys(notifyList)");
        return r8;
    }

    private final List<Long> q(List<? extends ChannelNoticeMessage> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<? extends ChannelNoticeMessage> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        ChannelNoticeMessage r1 = r5.next();
        if (r1 == null) goto L4;
        r0.add(Long.valueOf(r1.getChannelOwnerId()));
        goto L4
    L9:
        return r0;
    }

    private final boolean r(NoticeTabType r2) {
        if (r2 != NoticeTabType.NTT_REQUEST) goto L7;
        List<ChannelNoticeMessage> r3 = this.h;
    L11:
        return com.yy.base.utils.r.f(r3);
    L7:
        if (r2 != NoticeTabType.NTT_MESSAGE) goto L9;
        r3 = this.g;
        goto L11
    L9:
        return true;
    }

    private final void v(boolean r6, NoticeTabType r7, n<com.yy.appbase.page.a<List<ChannelNoticeMessage>>> r8) {
        NoticeTabType r0 = NoticeTabType.NTT_REQUEST;
        if (r7 != r0) goto L12;
        if (this.e == null) goto L9;
        if (r6 == true) goto L9;
        Page r2 = this.e;
        Intrinsics.e(r2);
        Long r3 = r2.snap;
        Page r4 = this.e;
        Intrinsics.e(r4);
        Long r5 = r4.offset;
        Page r9 = this.e;
        Intrinsics.e(r9);
        Page r10 = new Page(r3, r5, 20L, r9.total);
    L10:
        this.e = r10;
        Page r11 = this.e;
    L19:
        if (r11 != null) goto L21;
        return;
    L21:
        GetNoticeReq.Builder r1 = new GetNoticeReq.Builder();
        r1.page = r11;
        r1.tab_type = r7.getValue();
        if (r7 != r0) goto L24;
        NoticeProcessStatus r12 = NoticeProcessStatus.NPS_UNPROCESSED;
    L25:
        r1.process_status = r12.getValue();
        m.l(this.a, "getMsgNoticeList = " + com.yy.base.utils.json.a.o(r1.build()), new Object[0]);
        r.o().M(r1.build(), new ChannelNoticeListModel$getNoticeList$1(this, r1, r7, r8));
        return;
    L24:
        r12 = NoticeProcessStatus.NPS_NONE;
    L9:
        r10 = new Page(0L, 0L, 2L, 0L);
        goto L10
    L12:
        if (r7 == NoticeTabType.NTT_MESSAGE) goto L14;
        r11 = null;
        goto L19
    L14:
        if (this.f == null) goto L16;
        if (r6 == true) goto L16;
    L17:
        r11 = this.f;
    L16:
        this.f = new Page(0L, 0L, 20L, 0L);
        goto L17
    }

    private final void x(List<ChannelNoticeMessage> r5) {
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        ChannelNoticeMessage r0 = (ChannelNoticeMessage) r6.next();
        if (r0.getStatus() != 3) goto L4;
        d.a.k(r0.getSeqId());
        goto L4
    }

    private final void y(List<NoticeItem> r8) {
        Iterator<NoticeItem> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L16;
        NoticeItem r0 = r9.next();
        if (this.b.contains(r0.seqid) == false) goto L8;
    L10:
        long r1 = this.c;
        Long r3 = r0.seqid;
        Intrinsics.checkNotNullExpressionValue(r3, "item.seqid");
        if (r1 >= r3.longValue()) goto L13;
        Long r2 = r0.seqid;
        Intrinsics.checkNotNullExpressionValue(r2, "item.seqid");
        this.c = r2.longValue();
    L13:
        long r4 = this.d;
        Long r5 = r0.seqid;
        Intrinsics.checkNotNullExpressionValue(r5, "item.seqid");
        if (r4 <= r5.longValue()) goto L4;
        Long r6 = r0.seqid;
        Intrinsics.checkNotNullExpressionValue(r6, "item.seqid");
        this.d = r6.longValue();
        goto L4
    L8:
        if (r0.has_read.booleanValue() == true) goto L10;
        this.b.add(r0.seqid);
        goto L10
    }

    public final long s() {
        return this.c;
    }

    public final long t() {
        return this.d;
    }

    public final void u(boolean r2, @NotNull n<com.yy.appbase.page.a<List<ChannelNoticeMessage>>> r3) {
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        v(r2, NoticeTabType.NTT_MESSAGE, r3);
    }

    public final void w(boolean r2, @NotNull n<com.yy.appbase.page.a<List<ChannelNoticeMessage>>> r3) {
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        v(r2, NoticeTabType.NTT_REQUEST, r3);
    }
}
