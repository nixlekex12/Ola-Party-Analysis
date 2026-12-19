package com.yy.hiyo.module.homepage.noactionuser.strategy.social;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.growth.o;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.module.homepage.noactionuser.NoActionUserActiveStatic;
import com.yy.hiyo.module.homepage.noactionuser.h;
import com.yy.hiyo.proto.callback.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.act.api.lowactive.ReportCloseEventRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements com.yy.hiyo.module.homepage.noactionuser.c {

    @NotNull
    public static final a c = null;

    @Nullable
    private static e d;

    @NotNull
    private final com.yy.hiyo.module.homepage.noactionuser.e a;

    @Nullable
    private h b;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final e a(@NotNull com.yy.hiyo.module.homepage.noactionuser.e r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            e r0 = e.c();
            if (r0 != null) goto L6;
            e r1 = new e(r2);
            e.d(r1);
            return r1;
        L6:
            return r0;
        }
    }

    public static final class b extends k<ReportCloseEventRsp> {
        b() {
        }
    }

    public static final class c extends k<ReportCloseEventRsp> {
        c() {
        }
    }

    static {
        c = new a(null);
    }

    public e(@NotNull com.yy.hiyo.module.homepage.noactionuser.e r2) {
        Intrinsics.checkNotNullParameter(r2, "manager");
        this.a = r2;
    }

    public static final /* synthetic */ e c() {
        return d;
    }

    public static final /* synthetic */ void d(e r0) {
        d = r0;
    }

    @Override // com.yy.hiyo.module.homepage.noactionuser.c
    public void a() {
        h r0 = this.b;
        if (r0 == null) goto L9;
        m.l("SocialStrategyHandler", "onClosedByOutSide", new Object[0]);
        o r1 = (o) ServiceManagerProxy.getService(o.class);
        if (r1 == null) goto L7;
        r1.eN(r0.c(), new c());
    L7:
        NoActionUserActiveStatic.a.c("", "", "", String.valueOf(r0.c()), NoActionUserActiveStatic.WindowType.SOCIAL);
        return;
    }

    @Override // com.yy.hiyo.module.homepage.noactionuser.c
    public void b() {
        com.yy.hiyo.module.homepage.noactionuser.e.a.a(this.a, false, 1, null);
        h r0 = this.b;
        if (r0 == null) goto L6;
        Message r1 = Message.obtain();
        Bundle r2 = new Bundle();
        r2.putLong("target_uid", r0.c());
        r1.setData(r2);
        r1.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        v.r().n(r1);
        NoActionUserActiveStatic.a.b("", "", "", String.valueOf(r0.c()), NoActionUserActiveStatic.WindowType.SOCIAL);
        return;
    }

    public void e(@NotNull h r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        this.b = r10;
        com.yy.hiyo.module.homepage.noactionuser.strategy.social.c r0 = new com.yy.hiyo.module.homepage.noactionuser.strategy.social.c(r10, this, this.a.getContext(), null, 0, 24, null);
        if (this.a.b(r0) == false) goto L6;
        NoActionUserActiveStatic.a.d("", "", "", String.valueOf(r10.c()), NoActionUserActiveStatic.WindowType.SOCIAL);
        return;
    }

    @Override // com.yy.hiyo.module.homepage.noactionuser.c
    public void u1() {
        com.yy.hiyo.module.homepage.noactionuser.e.a.a(this.a, false, 1, null);
        h r0 = this.b;
        if (r0 == null) goto L9;
        m.l("SocialStrategyHandler", "onBtnClicked", new Object[0]);
        o r1 = (o) ServiceManagerProxy.getService(o.class);
        if (r1 == null) goto L7;
        r1.eN(r0.c(), new b());
    L7:
        NoActionUserActiveStatic.a.c("", "", "", String.valueOf(r0.c()), NoActionUserActiveStatic.WindowType.SOCIAL);
        return;
    }
}
