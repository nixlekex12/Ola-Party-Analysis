package com.yy.hiyo.channel.service.config;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.service.w;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.GetMemberConfigReq;
import net.ihago.channel.srv.mgr.GetMemberConfigRes;
import net.ihago.channel.srv.mgr.GetSetupConfigReq;
import net.ihago.channel.srv.mgr.GetSetupConfigRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ConfigService extends com.yy.hiyo.channel.service.a implements w {

    @NotNull
    public static final a h = null;
    private boolean d;

    @NotNull
    private final kotlin.j f;
    private boolean g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetSetupConfigRes> {
        final /* synthetic */ ConfigService g;
        final /* synthetic */ com.yy.base.callback.a<com.yy.hiyo.channel.base.bean.k> h;

        b(ConfigService r1, com.yy.base.callback.a<com.yy.hiyo.channel.base.bean.k> r2) {
            this.g = r1;
            this.h = r2;
            super("ConfigService getSetupConfig");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetSetupConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            m.l("ConfigService", "getSetupConfig onError reason: " + r3 + " code:" + r4, new Object[0]);
            com.yy.base.callback.a<com.yy.hiyo.channel.base.bean.k> r5 = this.h;
            if (r5 == null) goto L6;
            r5.onResponse(ConfigService.Wh(this.g));
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetSetupConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetSetupConfigRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            super.w(r3, r4, r6);
            m.l("ConfigService", "getSetupConfig message: " + r3 + " code:" + r4, new Object[0]);
            if (r.u(r4) == false) goto L8;
            com.yy.hiyo.channel.base.bean.k r5 = ConfigService.Wh(this.g);
            Boolean r7 = r3.enable_not_show_in_public;
            Intrinsics.checkNotNullExpressionValue(r7, "message.enable_not_show_in_public");
            r5.c(r7.booleanValue() ? 1 : 0);
            com.yy.base.callback.a<com.yy.hiyo.channel.base.bean.k> r8 = this.h;
            if (r8 == null) goto L9;
            r8.onResponse(ConfigService.Wh(this.g));
            return;
        L9:
            return;
        }
    }

    static {
        h = new a(null);
    }

    public ConfigService(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.f = kotlin.k.b(ConfigService$bean$2.INSTANCE);
    }

    public static /* synthetic */ void Nh(ConfigService r0, com.yy.base.callback.a r1, GetMemberConfigRes r2) {
        bi(r0, r1, r2);
    }

    public static /* synthetic */ void Th(Throwable r0) {
        ci(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.bean.k Wh(ConfigService r0) {
        return r0.Zh();
    }

    private final com.yy.hiyo.channel.base.bean.k Zh() {
        return (com.yy.hiyo.channel.base.bean.k) this.f.getValue();
    }

    private static final void bi(ConfigService r3, com.yy.base.callback.a r4, GetMemberConfigRes r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.d = true;
        com.yy.hiyo.channel.base.bean.k r0 = r3.Zh();
        Long r6 = r5.send_video_limit_day;
        Intrinsics.checkNotNullExpressionValue(r6, "it.send_video_limit_day");
        r0.d(r6.longValue());
        if (r4 == null) goto L5;
        r4.onResponse(r3.Zh());
    L5:
        m.l("ConfigService", "onSuccess", new Object[0]);
    }

    private static final void ci(Throwable r2) {
        m.l("ConfigService", "error = " + r2, new Object[0]);
    }

    @Override // com.yy.hiyo.channel.base.service.w
    public void K3(@Nullable com.yy.base.callback.a<com.yy.hiyo.channel.base.bean.k> r4) {
        if (Zh().a() == (-1)) goto L7;
        if (r4 == null) goto L9;
        r4.onResponse(Zh());
        return;
    L9:
        return;
    L7:
        GetSetupConfigReq r0 = new GetSetupConfigReq.Builder().cid(Eg()).build();
        r.o().M(r0, new b(this, r4));
    }

    @Override // com.yy.hiyo.channel.base.service.w
    public void a9(@Nullable final com.yy.base.callback.a<com.yy.hiyo.channel.base.bean.k> r4) {
        m.l("ConfigService", "GetMemberConfigReq groupId: " + Eg(), new Object[0]);
        if (this.d == false) goto L7;
        if (r4 == null) goto L9;
        r4.onResponse(Zh());
        return;
    L9:
        return;
    L7:
        com.yy.base.taskexecutor.job.a r0 = com.yy.base.taskexecutor.job.a.e(new GetMemberConfigReq.Builder().cid(Eg()).build());
        Intrinsics.checkNotNullExpressionValue(r0, "just(req)");
        com.yy.base.taskexecutor.job.d.c(r0, ConfigService$getConfigInChannel$task$1.INSTANCE).c(new c(this, r4)).b(new d()).g();
    }

    @Override // com.yy.hiyo.channel.base.service.w
    public void wl(boolean r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.channel.base.service.w
    public boolean yo() {
        return this.g;
    }
}
