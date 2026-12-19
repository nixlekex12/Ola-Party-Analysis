package com.yy.appbase.analogai;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.r;
import java.util.Map;
import net.ihago.social.api.aiencourage.InvokeAiMsgReq;
import net.ihago.social.api.aiencourage.InvokeAiMsgRsp;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    class a extends d<InvokeAiMsgRsp> {
        final /* synthetic */ com.yy.appbase.analogai.a d;
        final /* synthetic */ b f;

        a(b r1, com.yy.appbase.analogai.a r2) {
            this.f = r1;
            this.d = r2;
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

        public void m(@Nullable InvokeAiMsgRsp r5) {
            if (r5 == null) goto L5;
            int r6 = r5.ret.intValue();
        L6:
            m.l("AnalogAiModel", "requestAiInvite onResponse code = %d", new Object[]{Integer.valueOf(r6)});
            if (r6 != 0) goto L11;
            com.yy.appbase.analogai.a r1 = this.d;
            if (r1 == null) goto L11;
            r1.onSuccess();
            return;
        L11:
            if (r6 != (-1)) goto L17;
            com.yy.appbase.analogai.a r7 = this.d;
            if (r7 == null) goto L18;
            r7.onError();
            return;
        L18:
            return;
        L17:
            return;
        L5:
            r6 = -1;
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.yy.appbase.analogai.b$b, reason: collision with other inner class name */
    private static class C0738b {
        static b a;

        static {
            a = new b();
        }
    }

    public b() {
    }

    public static b a() {
        return C0738b.a;
    }

    public void b(@NonNull int r2, long r3, Map<Integer, String> r5, com.yy.appbase.analogai.a r6) {
        if (r5 == null) goto L4;
        InvokeAiMsgReq.Builder r4 = new InvokeAiMsgReq.Builder().invoke_type(Integer.valueOf(r2)).extend_info(r5);
    L5:
        InvokeAiMsgReq r7 = r4.ai_uid(Long.valueOf(r3)).build();
        r.o().M(r7, new a(this, r6));
        return;
    L4:
        r4 = new InvokeAiMsgReq.Builder().invoke_type(Integer.valueOf(r2));
        goto L5
    }
}
