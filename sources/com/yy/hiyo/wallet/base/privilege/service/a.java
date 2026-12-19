package com.yy.hiyo.wallet.base.privilege.service;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.chatbubble.ChatbubbleConf;
import net.ihago.money.api.chatbubble.ChatbubbleNotify;
import net.ihago.money.api.chatbubble.ChatbubbleUpdatedNotify;
import net.ihago.money.api.chatbubble.GetChatbubbleConfsReq;
import net.ihago.money.api.chatbubble.GetChatbubbleConfsRes;
import net.ihago.money.api.chatbubble.GetWearingChatbubbleReq;
import net.ihago.money.api.chatbubble.GetWearingChatbubbleRes;
import net.ihago.money.api.chatbubble.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a extends com.yy.hiyo.wallet.base.privilege.service.b<com.yy.hiyo.wallet.base.privilege.bean.a> implements com.yy.hiyo.proto.callback.f<ChatbubbleNotify> {

    @NotNull
    public static final C2459a d = null;

    @NotNull
    private final com.yy.hiyo.wallet.base.privilege.bean.a c;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.privilege.service.a$a, reason: collision with other inner class name */
    public static final class C2459a {
        private C2459a() {
        }

        public /* synthetic */ C2459a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends k<GetChatbubbleConfsRes> {
        final /* synthetic */ a g;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.privilege.c<List<com.yy.hiyo.wallet.base.privilege.bean.a>> h;

        b(a r1, com.yy.hiyo.wallet.base.revenue.privilege.c<List<com.yy.hiyo.wallet.base.privilege.bean.a>> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetChatbubbleConfsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            this.h.onFailed(r4, r3);
            if (r3 == null) goto L6;
            m.l("ChatBubbleService", "fetchConfigs error: %d,%s", new Object[]{Integer.valueOf(r4), r3});
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetChatbubbleConfsRes) r1, r2, r4);
        }

        public void x(@NotNull GetChatbubbleConfsRes r10, long r11, @NotNull String r13) {
            Intrinsics.checkNotNullParameter(r10, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.MessageBody.MSG);
            super.w(r10, r11, r13);
            if (q(r11) == false) goto L9;
            List<ChatbubbleConf> r12 = r10.confs;
            Intrinsics.checkNotNullExpressionValue(r12, "list");
            ArrayList r0 = new ArrayList(r.w(r12, 10));
            Iterator<T> r14 = r12.iterator();
        L6:
            if (r14.hasNext() == false) goto L8;
            ChatbubbleConf r5 = (ChatbubbleConf) r14.next();
            Integer r7 = r5.id;
            Intrinsics.checkNotNullExpressionValue(r7, "it.id");
            r0.add(new com.yy.hiyo.wallet.base.privilege.bean.a(r7.intValue(), r5.url, r5.new_url));
            goto L6
        L8:
            this.g.k(r0);
            this.h.b(r0);
            m.l("ChatBubbleService", "fetchConfigs success: %d,%s", new Object[]{Long.valueOf(r11), r13});
            return;
        L9:
            this.h.onFailed((int) r11, r13);
            m.l("ChatBubbleService", "fetchConfigs error: %d,%s", new Object[]{Long.valueOf(r11), r13});
        }
    }

    public static final class c extends k<GetWearingChatbubbleRes> {
        final /* synthetic */ a g;
        final /* synthetic */ long h;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.privilege.c<com.yy.hiyo.wallet.base.privilege.bean.a> i;

        c(a r1, long r2, com.yy.hiyo.wallet.base.revenue.privilege.c<com.yy.hiyo.wallet.base.privilege.bean.a> r4) {
            this.g = r1;
            this.h = r2;
            this.i = r4;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetWearingChatbubbleRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            this.i.onFailed(r4, r3);
            if (r3 == null) goto L6;
            m.l("ChatBubbleService", "fetchUserPrivilege error: %d,%s", new Object[]{Integer.valueOf(r4), r3});
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetWearingChatbubbleRes) r1, r2, r4);
        }

        public void x(@NotNull GetWearingChatbubbleRes r8, long r9, @NotNull String r11) {
            Intrinsics.checkNotNullParameter(r8, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
            super.w(r8, r9, r11);
            if (q(r9) == false) goto L9;
            com.yy.hiyo.wallet.base.privilege.bean.a r10 = this.g.g().get(r8.chatbubble_id);
            Map<Long, com.yy.hiyo.wallet.base.privilege.bean.a> r0 = this.g.e();
            Long r5 = Long.valueOf(this.h);
            if (r10 != null) goto L7;
            com.yy.hiyo.wallet.base.privilege.bean.a r6 = this.g.m();
        L8:
            r0.put(r5, r6);
            this.i.b(r10);
            m.l("ChatBubbleService", "fetchUserPrivilege success: %d,%s", new Object[]{Long.valueOf(r9), r11});
            return;
        L7:
            r6 = r10;
            goto L8
        L9:
            this.i.onFailed((int) r9, r11);
            m.l("ChatBubbleService", "fetchUserPrivilege error: %d,%s", new Object[]{Long.valueOf(r9), r11});
        }
    }

    static {
        d = new C2459a(null);
    }

    public a() {
        this.c = new com.yy.hiyo.wallet.base.privilege.bean.a(0, "", "");
        com.yy.hiyo.proto.r.o().B(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    @Override // com.yy.hiyo.wallet.base.p.c
    public void c(@NotNull com.yy.hiyo.wallet.base.revenue.privilege.c<List<com.yy.hiyo.wallet.base.privilege.bean.a>> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if ((!g().isEmpty()) == false) goto L10;
        Map<Integer, com.yy.hiyo.wallet.base.privilege.bean.a> r0 = g();
        ArrayList r1 = new ArrayList(r0.size());
        Iterator<Map.Entry<Integer, com.yy.hiyo.wallet.base.privilege.bean.a>> r2 = r0.entrySet().iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        r1.add(r2.next().getValue());
        goto L6
    L8:
        r4.b(r1);
        return;
    L10:
        com.yy.hiyo.proto.r.o().M(new GetChatbubbleConfsReq.Builder().build(), new b(this, r4));
    }

    @Override // com.yy.hiyo.wallet.base.p.b
    public void d(long r4, boolean r6, @NotNull com.yy.hiyo.wallet.base.revenue.privilege.c<com.yy.hiyo.wallet.base.privilege.bean.a> r7) {
        Intrinsics.checkNotNullParameter(r7, "callback");
        if (r4 != 0) goto L6;
        r7.onFailed(-1, "uid ==0");
        return;
    L6:
        if (r6 == true) goto L11;
        com.yy.hiyo.wallet.base.privilege.bean.a r8 = i(r4);
        if (r8 == null) goto L11;
        r7.b(r8);
        return;
    L11:
        GetWearingChatbubbleReq r9 = new GetWearingChatbubbleReq.Builder().uid(Long.valueOf(r4)).build();
        com.yy.hiyo.proto.r.o().M(r9, new c(this, r4, r7));
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return com.yy.hiyo.proto.callback.e.a(this);
    }

    @Override // com.yy.hiyo.wallet.base.privilege.service.b
    public /* bridge */ /* synthetic */ com.yy.hiyo.wallet.base.revenue.privilege.a h() {
        return m();
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.money.api.chatbubble";
    }

    @NotNull
    protected com.yy.hiyo.wallet.base.privilege.bean.a m() {
        return this.c;
    }

    public void n(@NotNull ChatbubbleNotify r6) {
        Intrinsics.checkNotNullParameter(r6, "notify");
        if (r6.uri != Uri.UriWearingUpdated) goto L13;
        ChatbubbleUpdatedNotify r7 = r6.updated_notify;
        if (r7 == null) goto L14;
        Long r0 = r7.uid;
        long r1 = com.yy.appbase.account.b.n();
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.longValue() != r1) goto L15;
        Long r2 = r7.uid;
        Intrinsics.checkNotNullExpressionValue(r2, "it.uid");
        l(r2.longValue(), g().get(r7.chatbubble_id));
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(Object r1) {
        n((ChatbubbleNotify) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
