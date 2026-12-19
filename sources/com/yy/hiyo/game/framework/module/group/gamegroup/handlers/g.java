package com.yy.hiyo.game.framework.module.group.gamegroup.handlers;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.s0;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.GroupApplyList;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.GroupApproveList;
import com.yy.hiyo.im.base.ChannelNoticeMessage;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends c {

    @NotNull
    private final t f;

    @NotNull
    private final a g;

    public static final class a implements com.yy.hiyo.channel.base.l.c {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void Ej() {
            com.yy.hiyo.channel.base.m.b(this);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void WH(String r1, s0 r2) {
            com.yy.hiyo.channel.base.m.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void j8(String r1, int r2) {
            com.yy.hiyo.channel.base.m.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void x6() {
            this.a.m("onMyJoinedGroupChangeNotify", "{}");
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public /* synthetic */ void zC(HashMap r1) {
            com.yy.hiyo.channel.base.m.e(this, r1);
        }
    }

    public g() {
        this.f = new f(this);
        this.g = new a(this);
    }

    public static /* synthetic */ void s(g r0, y r1) {
        t(r0, r1);
    }

    private static final void t(g r6, y r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r7.a != com.yy.appbase.notify.a.f879J) goto L38;
        Object r0 = r7.b;
        NotifyDataDefine.JoinApprove r2 = null;
        if ((r0 instanceof ChannelNoticeMessage) == false) goto L7;
        ChannelNoticeMessage r1 = (ChannelNoticeMessage) r0;
    L8:
        boolean r3 = true;
        if (r1 != null) goto L11;
    L13:
        boolean r4 = false;
    L15:
        if (r4 == false) goto L22;
        Object r8 = r7.b;
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.im.base.ChannelNoticeMessage");
        Object r9 = ((ChannelNoticeMessage) r8).getExtObj();
        if ((r9 instanceof NotifyDataDefine.JoinApply) == false) goto L19;
        NotifyDataDefine.JoinApply r10 = (NotifyDataDefine.JoinApply) r9;
    L20:
        if (r10 == null) goto L39;
        r6.m("onApplyInfoReceive", new GroupApplyList(r.e(r10), null, 2, null));
        return;
    L39:
        return;
    L19:
        r10 = null;
        goto L20
    L22:
        Object r5 = r7.b;
        if ((r5 instanceof ChannelNoticeMessage) == false) goto L25;
        ChannelNoticeMessage r11 = (ChannelNoticeMessage) r5;
    L26:
        if (r11 != null) goto L28;
    L30:
        r3 = false;
    L31:
        if (r3 == false) goto L41;
        Object r12 = r7.b;
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.hiyo.im.base.ChannelNoticeMessage");
        Object r13 = ((ChannelNoticeMessage) r12).getExtObj();
        if ((r13 instanceof NotifyDataDefine.JoinApprove) == false) goto L35;
        r2 = (NotifyDataDefine.JoinApprove) r13;
    L35:
        if (r2 == null) goto L42;
        r6.m("onApproveInfoReceive", new GroupApproveList(r.e(r2)));
        return;
    L42:
        return;
    L41:
        return;
    L28:
        if (r11.getType() != 3) goto L30;
    L25:
        r11 = null;
        goto L26
    L11:
        if (r1.getType() != 2) goto L13;
        r4 = true;
        goto L15
    L7:
        r1 = null;
        goto L8
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c, com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.b
    public void deInit() {
        super.deInit();
        z.i().t(com.yy.appbase.notify.a.f879J, this.f);
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void k(@NotNull HashSet<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "mHandlerUris");
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void q() {
        super.q();
        z.i().p(com.yy.appbase.notify.a.f879J, this.f);
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).dH(this.g);
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void r(@Nullable String r1, @Nullable String r2, @NotNull com.yy.hiyo.game.framework.module.group.gamegroup.e r3) {
        Intrinsics.checkNotNullParameter(r3, "groupRequestHandler");
    }
}
