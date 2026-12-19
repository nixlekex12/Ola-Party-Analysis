package com.yy.hiyo.component.publicscreen.reply;

import biz.IMSecType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ReplyTextMsg;
import com.yy.im.cim.CIMProxy;
import com.yy.im.cim.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.CRC32;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ReplyDetailService implements com.yy.hiyo.component.publicscreen.reply.b {

    @NotNull
    public static final a b = null;

    @NotNull
    private final kotlin.j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements y.c {
        final /* synthetic */ Function1<CIMProxy.b, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super CIMProxy.b, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            m.l("ReplyDetailService", "getAppSession fail code = " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@NotNull String r6, @NotNull ChannelDetailInfo r7) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r7, "info");
            CRC32 r0 = new CRC32();
            byte[] r1 = r6.getBytes(kotlin.text.b.b);
            Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).getBytes(charset)");
            r0.update(r1);
            long r2 = r0.getValue();
            String r8 = r7.baseInfo.region.region;
            Intrinsics.checkNotNullExpressionValue(r8, "info.baseInfo.region.region");
            Locale r3 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(r3, "ENGLISH");
            String r9 = r8.toLowerCase(r3);
            Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toLowerCase(locale)");
            CIMProxy.b r4 = new CIMProxy.b(r6, r2, r9);
            this.a.invoke(r4);
        }
    }

    static {
        b = new a(null);
    }

    public ReplyDetailService() {
        this.a = kotlin.k.b(ReplyDetailService$data$2.INSTANCE);
    }

    public static final /* synthetic */ List b(ReplyDetailService r0, List r1) {
        return r0.h(r1);
    }

    public static final /* synthetic */ ReplyDetailData c(ReplyDetailService r0) {
        return r0.l();
    }

    public static final /* synthetic */ CIMProxy.MessageReference d(ReplyDetailService r0) {
        return r0.n();
    }

    public static final /* synthetic */ void e(ReplyDetailService r0, CIMProxy.n r1) {
        r0.p(r1);
    }

    public static final /* synthetic */ void f(ReplyDetailService r0) {
        r0.q();
    }

    private final List<Object> h(List<CIMProxy.n> r7) {
        ArrayList r0 = new ArrayList();
        Iterator<CIMProxy.n> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L38;
        CIMProxy.n r1 = r8.next();
        if ((r1.b() instanceof t) == false) goto L4;
        CIMProxy.h r3 = r1.b();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.im.cim.GroupCimMsg");
        t r4 = (t) r3;
        if (r4.f() == null) goto L4;
        BaseImMsg r5 = com.yy.hiyo.component.publicscreen.j.C0(r4.f().msgid, r4.f(), null);
        Intrinsics.checkNotNullExpressionValue(r5, "transformMsgItem(\n      …       null\n            )");
        if (r5.isValid() == false) goto L4;
        if ((r5 instanceof SysTextMsg) == false) goto L23;
        if (((SysTextMsg) r5).getMsgType() != IMSecType.IST_WITHDRAW.getValue()) goto L23;
        if (r1.p() == false) goto L4;
        CIMProxy.u r6 = r1.g();
        Intrinsics.e(r6);
        if (r6.c() == false) goto L4;
        PureTextMsg r9 = new PureTextMsg(r5);
        r9.getSections().get(0).setType(IMSecType.IST_REVOKE_MSG.getValue());
        r5 = r9;
    L23:
        r5.setMsgState(1);
        if ((r1.l() instanceof CIMProxy.n.f) == false) goto L27;
        r5.getSections().get(0).setType(IMSecType.IST_REVOKE_MSG.getValue());
    L27:
        if (r1.p() == false) goto L32;
        CIMProxy.u r2 = r1.g();
        Intrinsics.e(r2);
        if (r2.c() == false) goto L32;
        CIMProxy.u r10 = r1.g();
        Intrinsics.e(r10);
        r5.setReplyCount(r10.a());
    L32:
        if ((r5 instanceof PureTextMsg) == true) goto L37;
        if ((r5 instanceof ReplyTextMsg) == true) goto L37;
        if ((r5 instanceof ImageMsg) == false) goto L4;
    L37:
        r0.add(r5);
        goto L4
    L38:
        m.l("ReplyDetailService", "convertList msgs size = " + r0.size(), new Object[0]);
        return r0;
    }

    private final void i(Function1<? super CIMProxy.b, Unit> r3) {
        BaseImMsg r0 = l().getEnterMsg();
        Intrinsics.e(r0);
        String r1 = r0.getCid();
        ((l) ServiceManagerProxy.getService(l.class)).tm(r1).x().zb(new b(r3));
    }

    private final ReplyDetailData l() {
        return (ReplyDetailData) this.a.getValue();
    }

    private final CIMProxy.MessageReference n() {
        if (l().getEnterMsg() != null) goto L7;
        m.d("ReplyDetailService", "getRootReference enterMsg is null", new Object[0]);
        return CIMProxy.MessageReference.b.a();
    L7:
        if ((l().getEnterMsg() instanceof ReplyTextMsg) == false) goto L9;
        BaseImMsg r1 = l().getEnterMsg();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.component.publicscreen.msg.ReplyTextMsg");
        String r2 = ((ReplyTextMsg) r1).getRootId();
        BaseImMsg r3 = l().getEnterMsg();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.component.publicscreen.msg.ReplyTextMsg");
        return new CIMProxy.MessageReference(r2, ((ReplyTextMsg) r3).getRootTs(), CIMProxy.MessageReference.Type.Root);
    L9:
        BaseImMsg r4 = l().getEnterMsg();
        Intrinsics.e(r4);
        String r5 = r4.getMsgId();
        BaseImMsg r6 = l().getEnterMsg();
        Intrinsics.e(r6);
        return new CIMProxy.MessageReference(r5, r6.getTs() * ((long) 1000), CIMProxy.MessageReference.Type.Root);
    }

    private final void p(CIMProxy.n r6) {
        if (r6 != null) goto L4;
        l().setNextAnchor(null);
        return;
    L4:
        l().setNextAnchor(new CIMProxy.MessageReference(r6.o(), r6.n(), CIMProxy.MessageReference.Type.Children));
    }

    private final void q() {
        if (r.f(l().getDataList()) == false) goto L5;
        ReplyDetailData r0 = l();
        ReplyDetailData.Status r1 = ReplyDetailData.Status.Error;
    L6:
        r0.setStatus(r1);
        return;
    L5:
        r0 = l();
        r1 = ReplyDetailData.Status.ShowData;
        goto L6
    }

    @Override // com.yy.hiyo.component.publicscreen.reply.b
    public void B() {
        i(new ReplyDetailService$requestRefresh$1(this));
    }

    @Override // com.yy.hiyo.component.publicscreen.reply.b
    public void F1() {
        if (l().getLoadingMore() == false) goto L5;
        return;
    L5:
        m.l("ReplyDetailService", "requestLoadMore start", new Object[0]);
        l().setLoadingMore(true);
        final CIMProxy.v r0 = new CIMProxy.v().d(n()).c(l().getNextAnchor()).b(20);
        i(new ReplyDetailService$requestLoadMore$1(r0, this));
    }

    @Override // com.yy.hiyo.component.publicscreen.reply.b
    @NotNull
    public ReplyDetailData a() {
        return l();
    }
}
