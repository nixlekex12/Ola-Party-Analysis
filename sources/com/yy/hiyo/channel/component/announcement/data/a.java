package com.yy.hiyo.channel.component.announcement.data;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.common.f;
import com.yy.hiyo.channel.base.bean.x0;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.GetBulletinPushInfoReq;
import net.ihago.channel.srv.mgr.GetBulletinPushInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.announcement.data.a$a, reason: collision with other inner class name */
    public static final class C1246a extends k<GetBulletinPushInfoRes> {
        final /* synthetic */ f<x0> g;

        C1246a(f<x0> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetBulletinPushInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            f<x0> r0 = this.g;
            long r1 = r5;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.a(r1, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetBulletinPushInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetBulletinPushInfoRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            if (q(r3) == false) goto L5;
            f<x0> r4 = this.g;
            Boolean r6 = r2.show;
            Intrinsics.checkNotNullExpressionValue(r6, "message.show");
            boolean r7 = r6.booleanValue();
            Integer r8 = r2.left_push_count;
            Intrinsics.checkNotNullExpressionValue(r8, "message.left_push_count");
            r4.onSuccess(new x0(r7, r8.intValue()));
            return;
        L5:
            f<x0> r9 = this.g;
            if (r5 != null) goto L8;
            r5 = "";
        L8:
            r9.a(r3, r5);
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@NotNull String r3, @NotNull f<x0> r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetBulletinPushInfoReq r5 = new GetBulletinPushInfoReq.Builder().cid(r3).build();
        r.o().M(r5, new C1246a(r4));
    }
}
