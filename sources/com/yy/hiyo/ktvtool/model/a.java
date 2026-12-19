package com.yy.hiyo.ktvtool.model;

import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ktv.api.search.ABTestBucket;
import net.ihago.ktv.api.search.GetBucketReq;
import net.ihago.ktv.api.search.GetBucketRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final String b = null;

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.model.a$a, reason: collision with other inner class name */
    public static final class C2000a extends k<GetBucketRsp> {
        final /* synthetic */ Function1<ABTestBucket, Unit> g;
        final /* synthetic */ String h;

        /* JADX WARN: Multi-variable type inference failed */
        C2000a(Function1<? super ABTestBucket, Unit> r1, String r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(Object r1) {
            x((GetBucketRsp) r1);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            m.l(a.a(), "fetchABTestConfig onError, reason: " + r4 + ", code: " + r5, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void v(AndroidMessage r1) {
            x((GetBucketRsp) r1);
        }

        public void x(@Nullable GetBucketRsp r6) {
            if (r6 == null) goto L15;
            Long r0 = r6.err_code;
            if (r0 != null) goto L7;
            return;
        L7:
            if (r0.longValue() != 0) goto L16;
            Function1<ABTestBucket, Unit> r1 = this.g;
            Map<String, ABTestBucket> r7 = r6.bucket;
            if (r7 == null) goto L12;
            ABTestBucket r8 = r7.get(this.h);
            if (r8 == null) goto L12;
        L13:
            r1.invoke(r8);
            return;
        L12:
            r8 = ABTestBucket.kABTestBucketUninitialized;
            goto L13
        L16:
            return;
        }
    }

    static {
        a = new a();
        b = "ABTestPresenter";
    }

    private a() {
    }

    public static final /* synthetic */ String a() {
        return b;
    }

    public final void b(@NotNull String r4, @NotNull String r5, @NotNull Function1<? super ABTestBucket, Unit> r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "key");
        Intrinsics.checkNotNullParameter(r6, "callback");
        GetBucketReq r0 = new GetBucketReq.Builder().build();
        r.o().N(r4, r0, new C2000a(r6, r5));
    }
}
