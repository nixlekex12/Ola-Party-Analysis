package com.yy.im.chatim;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.y0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.base.q;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.relation.base.RelationModuleData;
import com.yy.im.cim.CIMProxy;
import com.yy.im.protocol.MsgProtocolProxy;
import ikxd.msg.IM;
import ikxd.msg.PullType;
import ikxd.msg.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class MsgReceiveService implements com.yy.hiyo.im.k, t {

    @NotNull
    private static final b i = null;

    @NotNull
    private final Context a;

    @Nullable
    private com.yy.im.parse.d b;
    private final List<String> c;

    @NotNull
    private final com.yy.base.taskexecutor.j d;

    @NotNull
    private final com.yy.base.taskexecutor.g f;

    @NotNull
    private final ArrayList<com.yy.hiyo.im.base.o> g;

    @NotNull
    private final com.yy.im.chatim.hiido.a h;

    public static final class a implements com.yy.hiyo.proto.callback.f<IM> {
        final /* synthetic */ MsgReceiveService a;

        a(MsgReceiveService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull IM r4) {
            Intrinsics.checkNotNullParameter(r4, "im");
            com.yy.base.featurelog.d.b("FTMessage", "收到消息通知", new Object[0]);
            if (r4.uri != Uri.kUriNotifyPullMsg) goto L6;
            this.a.b(PullType.Default.getValue());
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "ikxd_msg_d";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((IM) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements MsgProtocolProxy.f {
        final /* synthetic */ MsgReceiveService a;

        c(MsgReceiveService r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(MsgReceiveService r0, List r1, com.yy.base.event.kvo.list.a r2) {
            g(r0, r1, r2);
        }

        public static /* synthetic */ void d(MsgReceiveService r0, CIMProxy.n r1) {
            j(r0, r1);
        }

        public static /* synthetic */ void e(MsgReceiveService r0) {
            h(r0);
        }

        public static /* synthetic */ void f(MsgReceiveService r0, Ref$ObjectRef r1) {
            i(r0, r1);
        }

        private static final void g(MsgReceiveService r1, List r2, com.yy.base.event.kvo.list.a r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$msgDataList");
            Intrinsics.checkNotNullParameter(r3, "$blackList");
            MsgReceiveService.k(r1, r2, r3);
            com.yy.base.featurelog.d.b("FTMessage", "CIM收取到消息", new Object[0]);
            MsgReceiveService.m(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.ArrayList] */
        private static final void h(final MsgReceiveService r5) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            final Ref$ObjectRef r0 = new Ref$ObjectRef();
            ArrayList r1 = MsgReceiveService.h(r5);
            monitor-enter(r1);
            ?? r2 = new ArrayList(MsgReceiveService.h(r5).size());     // Catch: Throwable -> L10
            r0.element = r2;     // Catch: Throwable -> L10
            ArrayList r3 = (ArrayList) r2;     // Catch: Throwable -> L10
            r2.addAll(MsgReceiveService.h(r5));     // Catch: Throwable -> L10
            MsgReceiveService.h(r5).clear();     // Catch: Throwable -> L10
            Unit r4 = Unit.a;     // Catch: Throwable -> L10
            monitor-exit(r1);
            if (((ArrayList) r0.element).size() <= 0) goto L15;
            MsgReceiveService.i(r5).execute(new m(r5, r0), 0);
            return;
        L15:
            return;
        L10:
            th = move-exception;
            throw th;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static final void i(MsgReceiveService r2, Ref$ObjectRef r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "$cacheDataListToHandle");
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L9;
            com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
            if (r1 == null) goto L9;
            RelationModuleData r4 = r1.M();
            if (r4 == null) goto L9;
            com.yy.base.event.kvo.list.a<BlacklistInfo> r5 = r4.getBlacklist();
        L10:
            MsgReceiveService.k(r2, (List) r3.element, r5);
            if (com.yy.base.utils.g.e() == false) goto L14;
            com.yy.base.logger.m.l("MsgReceiveService", "handle onRecv msg num:%d", new Object[]{Integer.valueOf(((ArrayList) r3.element).size())});
            return;
        L14:
            return;
        L9:
            r5 = null;
            goto L10
        }

        private static final void j(MsgReceiveService r1, CIMProxy.n r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$message");
            MsgReceiveService.l(r1, r2);
        }

        @Override // com.yy.im.protocol.MsgProtocolProxy.f
        public void a(@NotNull final CIMProxy.n r5) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            final MsgReceiveService r0 = this.a;
            Runnable r1 = new j(r0, r5);
            if (y0.e() == false) goto L5;
            u.q(r1);
            return;
        L5:
            MsgReceiveService.i(this.a).execute(r1, 0);
        }

        @Override // com.yy.im.protocol.MsgProtocolProxy.f
        @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
        public void b(@NotNull final List<? extends com.yy.hiyo.im.base.o> r4) {
            Intrinsics.checkNotNullParameter(r4, "msgDataList");
            if (y0.e() == false) goto L5;
            final com.yy.base.event.kvo.list.a<BlacklistInfo> r0 = ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).M().getBlacklist();
            final MsgReceiveService r1 = this.a;
            u.q(new k(r1, r4, r0));
            return;
        L5:
            ArrayList r2 = MsgReceiveService.h(this.a);
            MsgReceiveService r3 = this.a;
            monitor-enter(r2);
            MsgReceiveService.h(r3).addAll(r4);     // Catch: Throwable -> L11
            monitor-exit(r2);
            com.yy.base.taskexecutor.g r5 = MsgReceiveService.j(this.a);
            final MsgReceiveService r6 = this.a;
            r5.execute(new l(r6));
            return;
        L11:
            th = move-exception;
            throw th;
        }
    }

    public static final class d implements MsgProtocolProxy.h {
        final /* synthetic */ MsgReceiveService a;
        final /* synthetic */ List<BlacklistInfo> b;

        d(MsgReceiveService r1, List<BlacklistInfo> r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void c(List r0, MsgReceiveService r1, List r2, MsgProtocolProxy.h.a r3) {
            d(r0, r1, r2, r3);
        }

        private static final void d(List r1, MsgReceiveService r2, List r3, MsgProtocolProxy.h.a r4) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r1 == null) goto L8;
            List<String> r5 = MsgReceiveService.k(r2, r1, r3);
            if (r4 == null) goto L9;
            r4.a(r5);
            return;
        L9:
            return;
        }

        @Override // com.yy.im.protocol.MsgProtocolProxy.h
        public void a(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            com.yy.base.featurelog.d.b("FTMessage", "IM pull msg fail, code:%s, reason:%s", new Object[]{Long.valueOf(r2), r4});
        }

        @Override // com.yy.im.protocol.MsgProtocolProxy.h
        public void b(@Nullable final List<? extends com.yy.hiyo.im.base.o> r4, @Nullable final MsgProtocolProxy.h.a r5) {
            StringBuilder r0 = new StringBuilder();
            r0.append("handleReceiveMsg ");
            if (r4 == null) goto L5;
            Integer r1 = Integer.valueOf(r4.size());
        L6:
            r0.append(r1);
            com.yy.base.logger.m.b("MsgReceiveService", r0.toString(), new Object[0]);
            final MsgReceiveService r2 = this.a;
            final List<BlacklistInfo> r3 = this.b;
            Runnable r6 = new n(r4, r2, r3, r5);
            if (y0.e() == false) goto L9;
            u.q(r6);
            return;
        L9:
            MsgReceiveService.i(this.a).execute(r6, 0);
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class e<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public e(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.appbase.service.j.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    static {
        i = new b(null);
    }

    public MsgReceiveService(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this.a = r3;
        this.c = Collections.synchronizedList(new ArrayList());
        com.yy.base.taskexecutor.j r4 = u.k();
        Intrinsics.checkNotNullExpressionValue(r4, "createAQueueExcuter()");
        this.d = r4;
        com.yy.base.taskexecutor.g r5 = u.h(100, false);
        Intrinsics.checkNotNullExpressionValue(r5, "createAFrequencyLimitExecut(100, false)");
        this.f = r5;
        this.g = new ArrayList();
        this.h = new com.yy.im.chatim.hiido.a();
        z.i().p(com.yy.framework.core.e.e, this);
        r.o().B(new a(this));
        ServiceManagerProxy.b(new e(AnonymousClass2.INSTANCE));
    }

    private final void A(boolean r5) {
        if (r5 == true) goto L4;
        return;
    L4:
        if (com.yy.appbase.account.b.n() <= 0) goto L8;
        com.yy.base.logger.m.l("App", "N_FOREGROUND_CHANGE", new Object[0]);
        b(PullType.Default.getValue());
        return;
    }

    private final void B() {
        if (com.yy.base.g.f == false) goto L16;
        List<String> r0 = q.c();
        Intrinsics.checkNotNullExpressionValue(r0, "tagList");
        monitor-enter(r0);
        Iterator<String> r1 = r0.iterator();     // Catch: Throwable -> L13
    L8:
        if (r1.hasNext() == false) goto L10;
        com.yy.base.logger.m.l("MsgReceiveService", "提交的标签:" + r1.next(), new Object[0]);     // Catch: Throwable -> L13
        goto L8
    L10:
        Unit r2 = Unit.a;     // Catch: Throwable -> L13
        monitor-exit(r0);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void d(ImMessageDBBean r0, MsgReceiveService r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void e(List r0) {
        q(r0);
    }

    public static /* synthetic */ void f(CIMProxy.n r0, com.yy.appbase.data.j r1, MsgReceiveService r2, ArrayList r3) {
        t(r0, r1, r2, r3);
    }

    public static /* synthetic */ void g(List r0) {
        p(r0);
    }

    public static final /* synthetic */ ArrayList h(MsgReceiveService r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.base.taskexecutor.j i(MsgReceiveService r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.base.taskexecutor.g j(MsgReceiveService r0) {
        return r0.f;
    }

    public static final /* synthetic */ List k(MsgReceiveService r0, List r1, List r2) {
        return r0.o(r1, r2);
    }

    public static final /* synthetic */ void l(MsgReceiveService r0, CIMProxy.n r1) {
        r0.s(r1);
    }

    public static final /* synthetic */ void m(MsgReceiveService r0) {
        r0.B();
    }

    private final String n(ImMessageDBBean r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        String r0 = r3.getReserve2();
        if (x(r0) == true) goto L11;
        String r1 = r3.getReserve5();
        if (x(r1) == false) goto L10;
        return r1;
    L10:
        return r3.getContent();
    L11:
        return r0;
    }

    private final List<String> o(final List<? extends com.yy.hiyo.im.base.o> r19, List<BlacklistInfo> r20) {
        ArrayList r1 = new ArrayList(r19.size());
        final ArrayList r2 = new ArrayList(r19.size());
        ArrayList r3 = new ArrayList(r19.size());
        Iterator<? extends com.yy.hiyo.im.base.o> r4 = r19.iterator();
    L3:
        com.yy.appbase.data.j r8 = null;
        ImMessageDBBean r9 = null;
        r8 = null;
        if (r4.hasNext() == false) goto L50;
        com.yy.hiyo.im.base.o r5 = r4.next();
        if (r5 == null) goto L3;
        com.yy.base.logger.m.l("MsgReceiveService", "收到的消息: %s, 发送时间: %d, type: %d, innerType: %d, pushId: %d, 内容: %s", new Object[]{r5.m(), Long.valueOf(r5.l()), Long.valueOf(r5.f()), Long.valueOf(r5.e()), Long.valueOf(r5.j()), r5.d()});
        if (this.c.contains(r5.m()) == true) goto L10;
        this.c.add(r5.m());
        String r10 = r5.m();
        Intrinsics.checkNotNullExpressionValue(r10, "item.seq");
        r1.add(r10);
        if (r20 == null) goto L24;
        Iterator<T> r11 = r20.iterator();
    L15:
        if (r11.hasNext() == false) goto L22;
        Object r12 = r11.next();
        if (((BlacklistInfo) r12).getUid() != r5.b()) goto L19;
        boolean r13 = true;
    L20:
        if (r13 == false) goto L15;
    L23:
        BlacklistInfo r14 = (BlacklistInfo) r12;
    L25:
        if (r14 != null) goto L3;
        if (v(r5) == true) goto L29;
        if (this.b != null) goto L33;
        this.b = new com.yy.im.parse.d(this.a);
    L33:
        com.yy.im.parse.d r6 = this.b;
        if (r6 == null) goto L36;
        com.yy.hiyo.im.base.data.c r7 = r6.h(r5);
    L37:
        this.h.d(r5);
        if (r7 == null) goto L40;
        r9 = r7.a();
    L40:
        if (r9 == null) goto L3;
        ImMessageDBBean r15 = r7.a();
        if (r15 == null) goto L45;
        r15.setRead(false);
    L45:
        ImMessageDBBean r16 = r7.a();
        if (r16 == null) goto L3;
        r2.add(r16);
        if (z(r16) == false) goto L3;
        r3.add(r16);
        goto L3
    L36:
        r7 = null;
        goto L37
    L29:
        com.yy.base.logger.m.l("MsgReceiveService", "interceptMsg msgInnertype: " + r5.e() + ", seq: " + r5.m() + ", msg: " + r5.d(), new Object[0]);
        goto L3
    L19:
        r13 = false;
        goto L20
    L22:
        r12 = null;
        goto L23
    L24:
        r14 = null;
        goto L25
    L10:
        com.yy.base.logger.m.l("MsgReceiveService", "mSeqList contains, msgInnertype: " + r5.e() + ", seq: " + r5.m(), new Object[0]);
        goto L3
    L50:
        c0 r17 = ServiceManagerProxy.d();
        if (r17 == null) goto L55;
        com.yy.appbase.service.o r18 = (com.yy.appbase.service.o) r17.U(com.yy.appbase.service.o.class);
        if (r18 == null) goto L55;
        r8 = r18.Pk(ImMessageDBBean.class);
    L55:
        if (r8 == null) goto L57;
        r8.v(r3);
    L59:
        if (r2.size() <= 0) goto L61;
        u.W(new f(r2));
    L61:
        com.yy.base.logger.m.l("MsgReceiveService", "发送Ack消息时应用的前后台:" + com.yy.base.g.t, new Object[0]);
        if ((!r19.isEmpty()) == false) goto L64;
        u.W(new g(r19));
    L64:
        return r1;
    L57:
        com.yy.base.logger.m.d("MsgReceiveService", "handleReceiveMsg messageBox==null", new Object[0]);
        goto L59
    }

    private static final void p(List r2) {
        Intrinsics.checkNotNullParameter(r2, "$receiveMsgList");
        z.i().l(y.b(com.yy.im.msg.b.F, r2));
        z.i().l(y.b(com.yy.hiyo.im.q.a, r2));
    }

    private static final void q(List r2) {
        Intrinsics.checkNotNullParameter(r2, "$msgItemList");
        z.i().l(y.b(com.yy.hiyo.im.q.o, r2));
    }

    private final void r(List<BlacklistInfo> r4, int r5) {
        com.yy.base.logger.m.l("MsgReceiveService", "拉取消息", new Object[0]);
        B();
        MsgProtocolProxy.INSTANCE.pullMsg(r5, new d(this, r4));
    }

    private final void s(final CIMProxy.n r3) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.appbase.service.o r1 = (com.yy.appbase.service.o) r0.U(com.yy.appbase.service.o.class);
        if (r1 == null) goto L7;
        final com.yy.appbase.data.j r2 = r1.Pk(ImMessageDBBean.class);
    L8:
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.appbase.data.MyBox<com.yy.appbase.data.ImMessageDBBean>");
        r2.F(new h(r3, r2, this));
        return;
    L7:
        r2 = null;
        goto L8
    }

    private static final void t(CIMProxy.n r3, com.yy.appbase.data.j r4, final MsgReceiveService r5, ArrayList r6) {
        Intrinsics.checkNotNullParameter(r3, "$message");
        Intrinsics.checkNotNullParameter(r4, "$msgBox");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "datas");
        Iterator r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L26;
        final ImMessageDBBean r0 = (ImMessageDBBean) r7.next();
        if (TextUtils.isEmpty(r0.getUuid()) == true) goto L4;
        if (Intrinsics.c(r0.getUuid(), r3.o()) == false) goto L4;
        r0.setMsgType(62);
        if (r3.q() == true) goto L12;
    L18:
        r4.U(r0, false);
        u.W(new i(r0, r5));
        return;
    L12:
        if (r3.h() != CIMProxy.RevokeType.UserRevoke) goto L16;
        int r8 = 1;
    L14:
        r0.setRevokeType(r8);
        goto L18
    L16:
        if (r3.h() != CIMProxy.RevokeType.ReportRevoke) goto L18;
        r8 = 2;
        goto L14
    }

    private static final void u(ImMessageDBBean r4, MsgReceiveService r5) {
        Intrinsics.checkNotNullParameter(r4, "$dbBean");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        z.i().l(y.b(com.yy.hiyo.im.q.r, r4));
        if (r4.isSendByMe() == true) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.CLOSE_WINDOW_PHOTO_WHEN_MSG_REVOKED;
        Bundle r1 = new Bundle();
        r1.putInt("from_entrance", 2);
        r1.putString(RemoteMessageConst.Notification.URL, r5.n(r4));
        r0.setData(r1);
        v.r().v(r0);
        return;
    }

    private final boolean v(com.yy.hiyo.im.base.o r6) {
        JSONObject r7 = r6.t();
        if (r7 != null) goto L5;
        return false;
    L5:
        JSONArray r1 = r7.optJSONArray("app_names");
        if (r1 == null) goto L12;
        if (r1.length() <= 0) goto L12;
        return !y(r1, "olaparty");
    L12:
        if (y(r7.optJSONArray("black_app_names"), "olaparty") == false) goto L14;
        return true;
    L14:
        return false;
    }

    private final boolean x(String r6) {
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
    L16:
        return false;
    L11:
        if (kotlin.text.h.P(r6, "http", false, 2, null) == false) goto L14;
        return true;
    L14:
        if (w1.j0(r6) == false) goto L16;
        return true;
    L5:
        if (r6.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private final boolean y(JSONArray r5, String r6) {
        if (r5 != null) goto L5;
    L14:
        return false;
    L5:
        if (r5.length() <= 0) goto L14;
        int r1 = r5.length();
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L14;
        if (Intrinsics.c(r5.optString(r2), r6) == true) goto L11;
        r2 = r2 + 1;
        goto L8
    L11:
        return true;
    }

    private final boolean z(ImMessageDBBean r3) {
        if (r3.getMsgType() != 42) goto L5;
    L11:
        return false;
    L5:
        if (r3.getMsgType() == 37) goto L11;
        if (r3.getMsgType() == 47) goto L11;
        if (r3.getMsgType() == 48) goto L11;
        return true;
    }

    @Override // com.yy.hiyo.im.k
    public void a(@NotNull ImMessageDBBean r3) {
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
        r3.setMsgType(62);
        r3.setRevokeType(3);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.appbase.service.o r1 = (com.yy.appbase.service.o) r0.U(com.yy.appbase.service.o.class);
        if (r1 == null) goto L7;
        com.yy.appbase.data.j r2 = r1.Pk(ImMessageDBBean.class);
    L8:
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.appbase.data.MyBox<com.yy.appbase.data.ImMessageDBBean>");
        r2.U(r3, false);
        z.i().l(y.b(com.yy.hiyo.im.q.r, r3));
        return;
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.hiyo.im.k
    public void b(int r2) {
        ((com.yy.appbase.service.j) ServiceManagerProxy.getService(com.yy.appbase.service.j.class)).f0();
        r(((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).M().getBlacklist(), r2);
    }

    @Override // com.yy.hiyo.im.k
    public void c() {
        MsgProtocolProxy.INSTANCE.registerCIMListener(new c(this));
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.a != com.yy.framework.core.e.e) goto L8;
        Object r4 = r3.b;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Boolean");
        A(((Boolean) r4).booleanValue());
        return;
    }

    @Override // com.yy.hiyo.im.k
    public void w() {
        this.c.clear();
    }
}
