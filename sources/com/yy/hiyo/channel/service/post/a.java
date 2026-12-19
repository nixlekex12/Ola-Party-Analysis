package com.yy.hiyo.channel.service.post;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.common.f;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.GetChannelUnreadPostsReq;
import net.ihago.bbs.srv.mgr.GetChannelUnreadPostsRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.post.a$a, reason: collision with other inner class name */
    public static final class C1715a extends k<GetChannelUnreadPostsRes> {
        final /* synthetic */ f<com.yy.hiyo.channel.service.post.bean.a> g;

        C1715a(f<com.yy.hiyo.channel.service.post.bean.a> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetChannelUnreadPostsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            f<com.yy.hiyo.channel.service.post.bean.a> r0 = this.g;
            if (r0 == null) goto L9;
            long r1 = r5;
            if (r4 != null) goto L7;
            r4 = "";
        L7:
            r0.a(r1, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetChannelUnreadPostsRes) r1, r2, r4);
        }

        public void x(@NotNull GetChannelUnreadPostsRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            if (q(r3) == false) goto L7;
            f<com.yy.hiyo.channel.service.post.bean.a> r4 = this.g;
            if (r4 == null) goto L13;
            Integer r6 = r2.count;
            Intrinsics.checkNotNullExpressionValue(r6, "message.count");
            r4.onSuccess(new com.yy.hiyo.channel.service.post.bean.a(r6.intValue()));
            return;
        L13:
            return;
        L7:
            f<com.yy.hiyo.channel.service.post.bean.a> r7 = this.g;
            if (r7 == null) goto L15;
            if (r5 != null) goto L11;
            r5 = "";
        L11:
            r7.a(r3, r5);
            return;
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@NotNull String r3, @Nullable f<com.yy.hiyo.channel.service.post.bean.a> r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        GetChannelUnreadPostsReq r5 = new GetChannelUnreadPostsReq.Builder().cid(r3).build();
        r.o().M(r5, new C1715a(r4));
    }
}
