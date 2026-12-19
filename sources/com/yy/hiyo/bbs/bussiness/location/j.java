package com.yy.hiyo.bbs.bussiness.location;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.hiyo.bbs.bussiness.tag.bean.v;
import com.yy.hiyo.proto.r;
import common.Page;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.GetCityPostsReq;
import net.ihago.bbs.srv.mgr.GetCityPostsRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<GetCityPostsRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetCityPostsRes> d;

        b(com.yy.appbase.callback.b<GetCityPostsRes> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, @Nullable String r4, int r5) {
            this.d.W8(r5, r4, new Object[0]);
            m.l("LocationDetailPageService", "sendRequest fail, code:%s, msg:%s", new Object[]{Integer.valueOf(r5), r4});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            this.d.W8(-1, "retryWhenTimeout", new Object[0]);
            m.l("LocationDetailPageService", "sendRequest fail, code:%s, msg:%s", new Object[]{-1, "timeout"});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetCityPostsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetCityPostsRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            if (r.u(r4) == false) goto L5;
            m.l("LocationDetailPageService", "sendRequest success", new Object[0]);
            this.d.O1(r3, new Object[0]);
            return;
        L5:
            this.d.W8((int) r4, r6, new Object[0]);
        }
    }

    static {
        a = new a(null);
    }

    public j() {
    }

    private final void b(String r7, v r8, com.yy.appbase.callback.b<GetCityPostsRes> r9) {
        Page r0 = new Page.Builder().offset(Long.valueOf(r8.b())).limit(20L).snap(Long.valueOf(r8.c())).build();
        com.yy.location.e r2 = com.yy.location.d.f(false);
        GetCityPostsReq.Builder r1 = new GetCityPostsReq.Builder().page(r0);
        float r3 = 0.0f;
        if (r2 == null) goto L5;
        float r4 = (float) r2.e();
    L6:
        GetCityPostsReq.Builder r5 = r1.lat(Float.valueOf(r4));
        if (r2 == null) goto L9;
        r3 = (float) r2.f();
    L9:
        GetCityPostsReq.Builder r6 = r5.lng(Float.valueOf(r3)).city(r7);
        m.l("LocationDetailPageService", "sendRequest, page:%s, city:%s", new Object[]{r8, r7});
        r.o().M(r6.build(), new b(r9));
        return;
    L5:
        r4 = 0.0f;
        goto L6
    }

    public final void a(@NotNull String r2, @NotNull v r3, @NotNull com.yy.appbase.callback.b<GetCityPostsRes> r4) {
        Intrinsics.checkNotNullParameter(r2, "city");
        Intrinsics.checkNotNullParameter(r3, "pagingInfo");
        Intrinsics.checkNotNullParameter(r4, "callback");
        b(r2, r3, r4);
    }
}
