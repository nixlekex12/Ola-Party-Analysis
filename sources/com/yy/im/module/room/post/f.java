package com.yy.im.module.room.post;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.api.accessrecords.GetPkGameInfoReq;
import net.ihago.base.api.accessrecords.GetPkGameInfoRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f {

    @NotNull
    public static final f a = null;

    public static final class a extends com.yy.hiyo.proto.callback.d<GetPkGameInfoRsp> {
        final /* synthetic */ com.yy.appbase.callback.b<String> d;

        a(com.yy.appbase.callback.b<String> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.d("RecommendGameModel", "getRecommendGame error.reason:" + r3, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.d("RecommendGameModel", "getRecommendGame timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetPkGameInfoRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetPkGameInfoRsp r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, CrashHianalyticsData.MESSAGE);
            if (r.u(r2) == false) goto L6;
            this.d.O1(r1.game_id, new Object[0]);
            return;
        }
    }

    static {
        a = new f();
    }

    private f() {
    }

    public final void a(long r2, @NotNull com.yy.appbase.callback.b<String> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetPkGameInfoReq r3 = new GetPkGameInfoReq.Builder().pk_uid(Long.valueOf(r2)).build();
        r.o().M(r3, new a(r4));
    }
}
