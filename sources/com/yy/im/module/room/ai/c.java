package com.yy.im.module.room.ai;

import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.m;
import com.yy.hiyo.proto.r;
import com.yy.im.chatim.ui.MsgWindow;
import net.ihago.social.api.aiencourage.InvokeAiMsgReq;
import net.ihago.social.api.aiencourage.InvokeAiMsgRsp;
import net.ihago.social.api.aiencourage.InvokeType;

/* JADX INFO: loaded from: classes9.dex */
public class c {

    class a extends com.yy.hiyo.proto.callback.d<InvokeAiMsgRsp> {
        a() {
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((InvokeAiMsgRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        public void m(@Nullable InvokeAiMsgRsp r1) {
        }
    }

    public static /* synthetic */ void a(m r0, long r1) {
        e(r0, r1);
    }

    private static void b(int r1, final long r2, final m r4) {
        u.X(new b(r4, r2), r1 * 1000);
    }

    public static void c(com.yy.im.chatim.data.a r3, m r4) {
        if (r3 == null) goto L9;
        if (r4 != null) goto L6;
        return;
    L6:
        if (r3.b() == false) goto L10;
        b(r3.a(), r3.f(), r4);
        return;
    L10:
        return;
    }

    private static void d(m r0, long r1) {
        if ((r0.k2().f() instanceof MsgWindow) == false) goto L6;
        f(r1);
        return;
    }

    private static /* synthetic */ void e(m r0, long r1) {
        d(r0, r1);
    }

    private static void f(long r2) {
        InvokeAiMsgReq r3 = new InvokeAiMsgReq.Builder().invoke_type(Integer.valueOf(InvokeType.AiInviteGame.getValue())).ai_uid(Long.valueOf(r2)).build();
        r.o().M(r3, new a());
    }
}
