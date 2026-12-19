package com.yy.im.chatim;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.im.protocol.MsgProtocolProxy;
import ikxd.msg.IM;
import ikxd.msg.MsgTag;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    public static final class a implements MsgProtocolProxy.i {
        final /* synthetic */ com.yy.hiyo.im.base.d<com.yy.im.protocol.a> a;

        a(com.yy.hiyo.im.base.d<com.yy.im.protocol.a> r1) {
            this.a = r1;
        }

        @Override // com.yy.im.protocol.MsgProtocolProxy.i
        public void a(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            com.yy.hiyo.im.base.d<com.yy.im.protocol.a> r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r4);
            return;
        }

        @Override // com.yy.im.protocol.MsgProtocolProxy.i
        public void b(@Nullable com.yy.im.protocol.a r2) {
            com.yy.hiyo.im.base.d<com.yy.im.protocol.a> r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }
    }

    public e() {
    }

    public final void a(@NotNull IM r10, @NotNull com.yy.hiyo.im.base.m r11, @Nullable com.yy.hiyo.im.base.d<com.yy.im.protocol.a> r12) {
        Intrinsics.checkNotNullParameter(r10, "messageBytes");
        Intrinsics.checkNotNullParameter(r11, "msgParm");
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r1, "getService(\n            …nfo(AccountUtil.getUid())");
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r11.l());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(\n            …etUserInfo(msgParm.toUid)");
        if (com.yy.appbase.extensions.f.d(r0) == false) goto L5;
        ArrayList r2 = new ArrayList();
        r2.add(Integer.valueOf(MsgTag.kMsgTagToMT.getValue()));
        r11.p(r2);
    L5:
        String r4 = r1.avatar;
        com.yy.hiyo.im.base.m.b r3 = com.yy.hiyo.im.base.m.o();
        r3.z(r10.send_msg_req.session_id);
        r3.p(com.yy.appbase.account.b.n());
        Long r5 = r10.send_msg_req.msg_innertype;
        Intrinsics.checkNotNullExpressionValue(r5, "messageBytes.send_msg_req.msg_innertype");
        r3.q(r5.longValue());
        r3.r(r10.send_msg_req.msg);
        Long r6 = r10.send_msg_req.msg_type;
        Intrinsics.checkNotNullExpressionValue(r6, "messageBytes.send_msg_req.msg_type");
        r3.s(r6.longValue());
        Boolean r7 = r10.send_msg_req.nopush;
        Intrinsics.checkNotNullExpressionValue(r7, "messageBytes.send_msg_req.nopush");
        r3.t(r7.booleanValue());
        r3.u(r10.send_msg_req.push_content);
        r3.v(r10.send_msg_req.push_payload);
        r3.w(r10.send_msg_req.push_title);
        r3.A(r11.l());
        r3.y(r11.k());
        com.yy.hiyo.im.base.m r8 = r3.o();
        MsgProtocolProxy.INSTANCE.sendMsg(r4, r8.l(), r8, new a(r12));
    }
}
