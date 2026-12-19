package com.yy.hiyo.channel.service.role;

import android.os.SystemClock;
import com.squareup.wire.AndroidMessage;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelJoinStatus;
import com.yy.hiyo.channel.base.service.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetJoinApplyStatusReq;
import net.ihago.channel.srv.mgr.GetJoinApplyStatusRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelJoinStatusService implements m {

    @NotNull
    private final j a;
    private long b;

    public static final class a implements t {
        final /* synthetic */ ChannelJoinStatusService a;

        a(ChannelJoinStatusService r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.t
        public void notify(@Nullable y r3) {
            ChannelJoinStatusService.c(this.a, 0);
            ChannelJoinStatusService.b(this.a).clear();
        }
    }

    @SourceDebugExtension
    public static final class b extends k<GetJoinApplyStatusRes> {
        final /* synthetic */ ChannelJoinStatusService g;

        b(ChannelJoinStatusService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetJoinApplyStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetJoinApplyStatusRes) r1, r2, r4);
        }

        public void x(@NotNull GetJoinApplyStatusRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L8;
            com.yy.base.logger.m.l("ChannelJoinStatusService", "applying cids:" + r2.apply_cids.size(), new Object[0]);
            List<String> r4 = r2.apply_cids;
            Intrinsics.checkNotNullExpressionValue(r4, "res.apply_cids");
            ChannelJoinStatusService r6 = this.g;
            Iterator<T> r7 = r4.iterator();
        L6:
            if (r7.hasNext() == false) goto L10;
            String r8 = (String) r7.next();
            ConcurrentHashMap r9 = ChannelJoinStatusService.b(r6);
            Intrinsics.checkNotNullExpressionValue(r8, "it");
            r9.put(r8, ChannelJoinStatus.VERIFYING);
            goto L6
        L10:
            return;
        }
    }

    @SourceDebugExtension
    public static final class c extends k<GetJoinApplyStatusRes> {
        final /* synthetic */ ChannelJoinStatusService g;

        c(ChannelJoinStatusService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetJoinApplyStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetJoinApplyStatusRes) r1, r2, r4);
        }

        public void x(@NotNull GetJoinApplyStatusRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            if (r.u(r3) == false) goto L8;
            com.yy.base.logger.m.l("ChannelJoinStatusService", "applying family cids:" + r2.apply_cids.size(), new Object[0]);
            List<String> r4 = r2.apply_cids;
            Intrinsics.checkNotNullExpressionValue(r4, "res.apply_cids");
            ChannelJoinStatusService r6 = this.g;
            Iterator<T> r7 = r4.iterator();
        L6:
            if (r7.hasNext() == false) goto L10;
            String r8 = (String) r7.next();
            ConcurrentHashMap r9 = ChannelJoinStatusService.b(r6);
            Intrinsics.checkNotNullExpressionValue(r8, "it");
            r9.put(r8, ChannelJoinStatus.VERIFYING);
            goto L6
        L10:
            return;
        }
    }

    public ChannelJoinStatusService() {
        this.a = kotlin.k.b(ChannelJoinStatusService$joinStatusCache$2.INSTANCE);
        z.i().p(com.yy.framework.core.e.s, new a(this));
    }

    public static final /* synthetic */ ConcurrentHashMap b(ChannelJoinStatusService r0) {
        return r0.d();
    }

    public static final /* synthetic */ void c(ChannelJoinStatusService r0, long r1) {
        r0.b = r1;
    }

    private final ConcurrentHashMap<String, ChannelJoinStatus> d() {
        return (ConcurrentHashMap) this.a.getValue();
    }

    private final void e() {
        this.b = SystemClock.elapsedRealtime();
        GetJoinApplyStatusReq r0 = new GetJoinApplyStatusReq.Builder().return_base(Boolean.TRUE).build();
        r.o().M(r0, new b(this));
        GetJoinApplyStatusReq r1 = new GetJoinApplyStatusReq.Builder().return_base(Boolean.FALSE).build();
        r.o().M(r1, new c(this));
    }

    @Override // com.yy.hiyo.channel.base.service.m
    @NotNull
    public ChannelJoinStatus fg(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        if ((SystemClock.elapsedRealtime() - this.b) <= 10800000) goto L5;
        e();
    L5:
        ChannelJoinStatus r7 = d().get(r6);
        if (r7 == null) goto L8;
        return r7;
    L8:
        return ChannelJoinStatus.UNKNOWN;
    }

    @Override // com.yy.hiyo.channel.base.service.m
    public void vh(@NotNull String r2, @NotNull ChannelJoinStatus r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "joinStatus");
        d().put(r2, r3);
    }
}
