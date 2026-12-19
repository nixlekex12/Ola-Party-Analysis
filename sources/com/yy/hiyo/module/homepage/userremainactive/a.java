package com.yy.hiyo.module.homepage.userremainactive;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.api.redpoint.PullFollowMostActiveRoomReq;
import net.ihago.base.api.redpoint.PullFollowMostActiveRoomRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final C2119a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.module.homepage.userremainactive.a$a, reason: collision with other inner class name */
    public static final class C2119a {
        private C2119a() {
        }

        public /* synthetic */ C2119a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends d<PullFollowMostActiveRoomRsp> {
        final /* synthetic */ Function1<PullFollowMostActiveRoomRsp, Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super PullFollowMostActiveRoomRsp, Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.l("UserRemainActivePresenter", "retryWhenError code:" + r4 + ", reason:" + r3, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("UserRemainActivePresenter", "retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(PullFollowMostActiveRoomRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull PullFollowMostActiveRoomRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            m.l("UserRemainActivePresenter", "getFollowMostActiveRoom onResponse:" + r2.room_info.room_id, new Object[0]);
            this.d.invoke(r2);
        }
    }

    static {
        a = new C2119a(null);
    }

    public a() {
    }

    public final void a(@NotNull Function1<? super PullFollowMostActiveRoomRsp, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        PullFollowMostActiveRoomReq r0 = new PullFollowMostActiveRoomReq.Builder().build();
        r.o().M(r0, new b(r4));
    }
}
