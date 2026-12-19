package com.yy.appbase.abtest.serverab;

import biz.UserInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.abtest.i;
import com.yy.appbase.abtest.j;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.base.logger.m;
import com.yy.base.utils.VersionUtils;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.r;
import com.yy.yylite.commonbase.hiido.l;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.abtest.srv.info.GetGroupInfoByUIDReq;
import net.ihago.abtest.srv.info.GetGroupInfoByUIDResp;
import net.ihago.abtest.srv.info.GroupInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements j<com.yy.appbase.abtest.serverab.a> {

    @NotNull
    public static final a d = null;

    @NotNull
    private final String a;

    @Nullable
    private com.yy.appbase.abtest.serverab.a b;

    @NotNull
    private final AtomicBoolean c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.appbase.abtest.serverab.b$b, reason: collision with other inner class name */
    public static final class C0736b extends d<GetGroupInfoByUIDResp> {
        final /* synthetic */ b d;

        C0736b(b r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetGroupInfoByUIDResp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetGroupInfoByUIDResp r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            StringBuilder r0 = new StringBuilder();
            r0.append("key=");
            r0.append(b.a(this.d));
            r0.append(", code=");
            r0.append(r5);
            r0.append(", msg=");
            r0.append(r7);
            r0.append(", groupId=");
            GroupInfo r8 = r4.groupinfo;
            String r1 = null;
            if (r8 == null) goto L5;
            String r9 = r8.groupid;
        L6:
            r0.append(r9);
            r0.append(", hiidoValue: ");
            GroupInfo r10 = r4.groupinfo;
            if (r10 == null) goto L9;
            String r11 = r10.testid;
        L10:
            r0.append(r11);
            r0.append(", layerId: ");
            GroupInfo r12 = r4.groupinfo;
            if (r12 == null) goto L13;
            r1 = r12.layerid;
        L13:
            r0.append(r1);
            m.l("ServerABConfig", r0.toString(), new Object[0]);
            b.b(this.d).set(false);
            if (r.u(r5) == false) goto L32;
            GroupInfo r6 = r4.groupinfo;
            if (r6 == null) goto L33;
            b r13 = this.d;     // Catch: Exception -> L27
            com.yy.appbase.abtest.serverab.a.C0735a r14 = com.yy.appbase.abtest.serverab.a.c;     // Catch: Exception -> L27
            String r15 = r6.groupid;     // Catch: Exception -> L27
            String r2 = "";
            if (r15 != null) goto L21;
            r15 = "";
        L21:
            String r16 = r6.testid;     // Catch: Exception -> L27
            if (r16 == null) goto L25;
            r2 = r16;
        L25:
            b.c(r13, r14.a(r15, r2));     // Catch: Exception -> L27
            return;
        L27:
            e = move-exception;
            m.c("ServerABConfig", "request server ab error", e, new Object[0]);
            return;
        L33:
            return;
        L32:
            return;
        L9:
            r11 = null;
            goto L10
        L5:
            r9 = null;
            goto L6
        }
    }

    static {
        d = new a(null);
    }

    public b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        this.a = r2;
        this.c = new AtomicBoolean(false);
        c.c.a(this);
    }

    public static final /* synthetic */ String a(b r0) {
        return r0.a;
    }

    public static final /* synthetic */ AtomicBoolean b(b r0) {
        return r0.c;
    }

    public static final /* synthetic */ void c(b r0, com.yy.appbase.abtest.serverab.a r1) {
        r0.h(r1);
    }

    private final synchronized com.yy.appbase.abtest.serverab.a d() {
        monitor-enter(this);
        com.yy.appbase.abtest.serverab.a r0 = this.b;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    private final boolean e(com.yy.appbase.abtest.serverab.a r2) {
        return Intrinsics.c(d(), r2);
    }

    private final synchronized void h(com.yy.appbase.abtest.serverab.a r1) {
        monitor-enter(this);
        this.b = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void f() {
        if (d() == null) goto L6;
        return;
    L6:
        if (this.c.get() == false) goto L8;
        return;
    L8:
        this.c.set(true);
        long r0 = com.yy.appbase.account.b.n();
        UserInfo r1 = new UserInfo.Builder().uid(Long.valueOf(r0)).device(l.a()).os_type(CommonHttpHeader.getOsType()).app_ver(VersionUtils.a.i()).build();
        GetGroupInfoByUIDReq r2 = new GetGroupInfoByUIDReq.Builder().appid("hago_server").layerid(this.a).user(r1).build();
        r.o().H(r2, new C0736b(this));
    }

    public void g(@NotNull com.yy.appbase.abtest.serverab.a r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
    }

    @Override // com.yy.appbase.abtest.j
    @NotNull
    public String getTestId() {
        return this.a;
    }

    @Override // com.yy.appbase.abtest.j
    public boolean isValid() {
        com.yy.appbase.abtest.serverab.a r0 = d();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isValid() == false) goto L7;
        return true;
    }

    @Override // com.yy.appbase.abtest.j
    public boolean matchA() {
        return e(com.yy.appbase.abtest.serverab.a.d);
    }

    @Override // com.yy.appbase.abtest.j
    public boolean matchB() {
        return e(com.yy.appbase.abtest.serverab.a.f);
    }

    @Override // com.yy.appbase.abtest.j
    public boolean matchC() {
        return e(com.yy.appbase.abtest.serverab.a.g);
    }

    @Override // com.yy.appbase.abtest.j
    public /* bridge */ /* synthetic */ void setTest(i r1) {
        g((com.yy.appbase.abtest.serverab.a) r1);
    }
}
