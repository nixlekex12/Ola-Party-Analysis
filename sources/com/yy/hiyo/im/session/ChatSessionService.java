package com.yy.hiyo.im.session;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.im.SessionUnread;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.im.session.base.RedPoint;
import com.yy.hiyo.im.session.base.SessionModuleData;
import com.yy.hiyo.relation.base.friend.NewFansAndFriend;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ChatSessionService implements com.yy.hiyo.im.session.base.b, com.yy.framework.core.t {

    @NotNull
    public static final a d = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @Nullable
    private NewFansAndFriend c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public ChatSessionService() {
        this.a = kotlin.k.b(ChatSessionService$moduleData$2.INSTANCE);
        this.b = new com.yy.base.event.kvo.helper.a(this);
        d();
        c();
    }

    public static final /* synthetic */ void b(ChatSessionService r0) {
        r0.f();
    }

    private final void c() {
        com.yy.weight.extensions.k.w(this, new ChatSessionService$bindFriendRedPoint$1(this));
    }

    private final void d() {
        com.yy.weight.extensions.k.w(this, new ChatSessionService$bindImData$1(this));
    }

    private final void f() {
        com.yy.base.event.kvo.e r0 = com.yy.appbase.kvomodule.e.k(ImModule.class);
        if ((r0 instanceof ImModuleData) == false) goto L5;
        ImModuleData r1 = (ImModuleData) r0;
    L7:
        if (r1 == null) goto L9;
        this.b.f(r1.mNormalSessionUnread, 0);
        this.b.f(r1.mChatPanelUnRead, 1);
        return;
    L9:
        com.yy.base.logger.m.d("ChatSessionService", "imModuleData is null", new Object[0]);
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void h(boolean r6) {
        if (com.yy.appbase.kvomodule.e.o() == true) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.n() <= 0) goto L23;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        NewFansAndFriend r1 = null;
        if (r0 == null) goto L12;
        com.yy.hiyo.relation.base.friend.a r2 = (com.yy.hiyo.relation.base.friend.a) r0.U(com.yy.hiyo.relation.base.friend.a.class);
        if (r2 == null) goto L12;
        com.yy.hiyo.relation.base.friend.b r3 = r2.Sz(com.yy.appbase.account.b.n());
    L14:
        if (this.c != null) goto L18;
        if (r3 == null) goto L17;
        r1 = r3.b();
    L17:
        this.c = r1;
        Intrinsics.e(r1);
        com.yy.base.event.kvo.a.c(r1, this);
    L18:
        if (r3 == null) goto L22;
        r3.c(r6);
        return;
    L22:
        return;
    L12:
        r3 = null;
        goto L14
    }

    private final void i() {
        e().getTotalRedPoint().setRedCount(e().getFriendRedPoint().getRedCount() + e().getSessionRedPoint().getRedCount());
        RedPoint r0 = e().getTotalRedPoint();
        if (e().getFriendRedPoint().getShowRedPoint() == false) goto L5;
    L8:
        boolean r1 = true;
    L9:
        r0.setShowRedPoint(r1);
        return;
    L5:
        if (e().getSessionRedPoint().getShowRedPoint() == true) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return e();
    }

    @Override // com.yy.hiyo.im.session.base.b
    public void bn() {
        e().getFriendRedPoint().setShowRedPoint(!com.yy.base.utils.d1.g("key_follow_guide", false));
        i();
        h(false);
    }

    @NotNull
    public SessionModuleData e() {
        return (SessionModuleData) this.a.getValue();
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        int r4 = r3.a;
        if (r4 != com.yy.framework.core.e.q) goto L6;
    L4:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L12;
        h(true);
        return;
    L12:
        if (r4 != com.yy.framework.core.e.r) goto L19;
        NewFansAndFriend r5 = this.c;
        if (r5 == null) goto L16;
        com.yy.base.event.kvo.a.e(r5, this);
    L16:
        this.c = null;
        return;
    L19:
        return;
    L6:
        if (r4 == com.yy.hiyo.im.q.m) goto L4;
        r0 = false;
        goto L9
    }

    @KvoMethodAnnotation(flag = 0, name = "redPoints", sourceClass = SessionUnread.class, thread = 1)
    public final void onChatShowRedPoint(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(false)");
        boolean r5 = ((Boolean) r4).booleanValue();
        e().getSessionRedPoint().setShowRedPoint(r5);
        com.yy.base.logger.m.l("ChatSessionService", "onChatShowRedPoint %s", new Object[]{Boolean.valueOf(r5)});
        i();
    }

    @KvoMethodAnnotation(flag = 0, name = "count", sourceClass = SessionUnread.class, thread = 1)
    public final void onChatUnReadCount(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Object r4 = r3.n(0);
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(0)");
        int r5 = ((Number) r4).intValue();
        e().getSessionRedPoint().setRedCount(r5);
        com.yy.base.logger.m.l("ChatSessionService", "onChatUnReadCount %s", new Object[]{Integer.valueOf(r5)});
        i();
    }

    @KvoMethodAnnotation(name = "total", sourceClass = NewFansAndFriend.class)
    public final void onFriendRedPoint(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Integer r4 = (Integer) r3.o();
        if (r4 != null) goto L5;
        int r5 = 0;
    L6:
        e().getFriendRedPoint().setRedCount(r5);
        com.yy.base.logger.m.l("ChatSessionService", "onFriendRedPoint count = %s", new Object[]{Integer.valueOf(r5)});
        i();
        return;
    L5:
        r5 = r4.intValue();
        goto L6
    }

    @KvoMethodAnnotation(flag = 1, name = "count", sourceClass = SessionUnread.class, thread = 1)
    public final void onPanelReadCount(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Object r4 = r3.n(0);
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(0)");
        int r5 = ((Number) r4).intValue();
        e().getPanelRedPoint().setRedCount(r5);
        com.yy.base.logger.m.l("ChatSessionService", "onPanelReadCount %s", new Object[]{Integer.valueOf(r5)});
    }

    @KvoMethodAnnotation(flag = 1, name = "redPoints", sourceClass = SessionUnread.class, thread = 1)
    public final void onPanelReadPoint(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Object r4 = r3.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(false)");
        boolean r5 = ((Boolean) r4).booleanValue();
        e().getPanelRedPoint().setShowRedPoint(r5);
        com.yy.base.logger.m.l("ChatSessionService", "onPanelReadPoint %s", new Object[]{Boolean.valueOf(r5)});
    }
}
