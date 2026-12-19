package com.yy.hiyo.game.framework.module.group.gamegroup.handlers;

import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.w0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.MsgResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends c {

    @NotNull
    public static final a h = null;

    @NotNull
    private final HashMap<String, com.yy.hiyo.game.framework.module.group.gamegroup.e> f;

    @NotNull
    private final b g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements v0.b {
        final /* synthetic */ k a;

        b(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void Hb(BaseImMsg r1, long r2, String r4) {
            w0.f(this, r1, r2, r4);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void He(BaseImMsg r1, BaseImMsg r2, int r3) {
            w0.e(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void S(boolean r1) {
            w0.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ boolean Ud(String r1, BaseImMsg r2) {
            return w0.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public void W(@Nullable BaseImMsg r5, int r6) {
            HashMap r0 = k.t(this.a);
            if (r5 == null) goto L6;
            String r1 = r5.getCseq();
            if (r1 == null) goto L6;
        L7:
            com.yy.hiyo.game.framework.module.group.gamegroup.e r2 = (com.yy.hiyo.game.framework.module.group.gamegroup.e) r0.remove(r1);
            StringBuilder r3 = new StringBuilder();
            r3.append("onMsgStatuChanged cseq:");
            if (r5 == null) goto L10;
            String r4 = r5.getCseq();
        L11:
            r3.append(r4);
            r3.append(", state:");
            r3.append(r6);
            String r7 = r3.toString();
            com.yy.base.logger.m.l("GGTAG_GroupMsgProcessor", r7, new Object[0]);
            if (r2 != null) goto L14;
        L20:
            com.yy.hiyo.channel.base.service.j r8 = this.a.f();
            if (r8 == null) goto L26;
            v0 r9 = r8.u3();
            if (r9 == null) goto L27;
            r9.Uf();
            return;
        L27:
            return;
        L26:
            return;
        L14:
            if (r6 != 1) goto L16;
            this.a.o(r2, r5);
            goto L20
        L16:
            if (r6 != 2) goto L20;
            this.a.l(r2, 10140, r7);
            goto L20
        L10:
            r4 = null;
        L6:
            r1 = "";
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void af(String r1, long r2) {
            w0.i(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void lg(String r1, String r2) {
            w0.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ boolean y(int r1) {
            return w0.b(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public void ye(@Nullable BaseImMsg r4) {
            if (r4 == null) goto L5;
            k r0 = this.a;
            ArrayList r1 = new ArrayList();
            r1.add(new BaseImMsg(r4));
            r0.m("onReceiveMsgs", new MsgResponse(r1));
            return;
        }
    }

    static {
        h = new a(null);
    }

    public k() {
        this.f = new HashMap();
        this.g = new b(this);
    }

    public static /* synthetic */ void s(k r0) {
        u(r0);
    }

    public static final /* synthetic */ HashMap t(k r0) {
        return r0.f;
    }

    private static final void u(k r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.base.service.j r0 = r1.f();
        if (r0 == null) goto L8;
        v0 r2 = r0.u3();
        if (r2 == null) goto L9;
        r2.n0(r1.g);
        return;
    L9:
        return;
    }

    private final void v(String r4, com.yy.hiyo.game.framework.module.group.gamegroup.e r5) {
        BaseImMsg r6 = (BaseImMsg) com.yy.base.utils.json.a.j(r4, BaseImMsg.class);
        String r0 = r6.getCseq();
        if (p1.E(r0) == false) goto L5;
        StringBuilder r1 = new StringBuilder();
        r1.append(com.yy.appbase.account.b.n());
        r1.append('_');
        r1.append(System.currentTimeMillis());
        r0 = r1.toString();
        r6.setCseq(r0);
    L5:
        HashMap<String, com.yy.hiyo.game.framework.module.group.gamegroup.e> r2 = this.f;
        Intrinsics.checkNotNullExpressionValue(r0, "cseq");
        r2.put(r0, r5);
        com.yy.hiyo.channel.base.service.j r7 = f();
        if (r7 == null) goto L11;
        v0 r8 = r7.u3();
        if (r8 == null) goto L12;
        r8.Sd(r6);
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c, com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.b
    public void deInit() {
        super.deInit();
        this.f.clear();
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void k(@NotNull HashSet<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "mHandlerUris");
        r2.add("sendMsg");
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void q() {
        super.q();
        String r0 = h();
        com.yy.base.logger.m.l("GGTAG_GroupMsgProcessor", "onInitInner gid:" + r0, new Object[0]);
        if (p1.G(r0) == false) goto L6;
        u.W(new j(this));
        return;
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void r(@Nullable String r2, @Nullable String r3, @NotNull com.yy.hiyo.game.framework.module.group.gamegroup.e r4) {
        Intrinsics.checkNotNullParameter(r4, "groupRequestHandler");
        if (Intrinsics.c(r2, "sendMsg") == false) goto L6;
        v(r3, r4);
        return;
    }
}
