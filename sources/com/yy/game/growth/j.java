package com.yy.game.growth;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.growth.AbsExperiment;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.lowactive.SendPKAIInviteMsgReq;
import net.ihago.act.api.lowactive.SendPKAIInviteMsgRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j implements y {

    @NotNull
    private AbsExperiment a;

    public static final class a extends com.yy.hiyo.proto.callback.d<SendPKAIInviteMsgRsp> {
        final /* synthetic */ Runnable d;

        a(Runnable r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            m((SendPKAIInviteMsgRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            com.yy.base.logger.m.d("GamePkInviteStrategy", "reportLogin failed,error:" + r3 + ",code:" + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.d("GamePkInviteStrategy", "reportLogin failed,timeout!!", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(SendPKAIInviteMsgRsp r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        public void m(@Nullable SendPKAIInviteMsgRsp r3) {
            super.e(r3);
            com.yy.base.logger.m.l("GamePkInviteStrategy", "result:" + r3, new Object[0]);
        }

        public void n(@NotNull SendPKAIInviteMsgRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            com.yy.base.logger.m.l("GamePkInviteStrategy", "reportLogin onResponse,code:" + r3 + ", msg:" + r5, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L6;
            this.d.run();
            return;
        }
    }

    public j(@NotNull AbsExperiment r2) {
        Intrinsics.checkNotNullParameter(r2, "experiment");
        this.a = r2;
    }

    @NotNull
    public final AbsExperiment b() {
        return this.a;
    }

    public final void c(@NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r4, "runnable");
        SendPKAIInviteMsgReq r0 = new SendPKAIInviteMsgReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r0, new a(r4));
    }
}
