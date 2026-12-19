package com.yy.hiyo.channel.service.sign;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.v;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.IsTodaySignInReq;
import net.ihago.money.api.family.IsTodaySignInRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements v {

    @NotNull
    private static final C1772a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.sign.a$a, reason: collision with other inner class name */
    private static final class C1772a {
        private C1772a() {
        }

        public /* synthetic */ C1772a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends d<IsTodaySignInRes> {
        final /* synthetic */ com.yy.appbase.callback.b<IsTodaySignInRes> d;

        b(com.yy.appbase.callback.b<IsTodaySignInRes> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            m.d("SignService", "querySignStatus error, code:" + r6 + ", msg:" + r5, new Object[0]);
            com.yy.appbase.callback.b<IsTodaySignInRes> r7 = this.d;
            if (r7 == null) goto L5;
            r7.W8(r6, r5, new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            m.d("SignService", "querySignStatus timeout", new Object[0]);
            com.yy.appbase.callback.b<IsTodaySignInRes> r0 = this.d;
            if (r0 == null) goto L5;
            r0.W8(-1, "querySignStatus timeout", new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(IsTodaySignInRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull IsTodaySignInRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            if (r.u(r5) == false) goto L7;
            m.l("SignService", "querySignStatus respond success: " + r4, new Object[0]);
            com.yy.appbase.callback.b<IsTodaySignInRes> r6 = this.d;
            if (r6 == null) goto L11;
            r6.O1(r4, new Object[0]);
            return;
        L11:
            return;
        L7:
            m.d("SignService", "querySignStatus respond error. code:" + r5 + " msg:" + r7, new Object[0]);
            com.yy.appbase.callback.b<IsTodaySignInRes> r8 = this.d;
            if (r8 == null) goto L13;
            r8.W8(-1, "querySignStatus respond error.", new Object[0]);
            return;
        }
    }

    static {
        a = new C1772a(null);
    }

    public a() {
    }

    @Override // com.yy.hiyo.channel.base.v
    public void wb(@Nullable com.yy.appbase.callback.b<IsTodaySignInRes> r4) {
        IsTodaySignInReq.Builder r0 = new IsTodaySignInReq.Builder();
        r.o().M(r0.build(), new b(r4));
    }
}
