package com.yy.hiyo.mvp.base;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class v implements k {

    @NotNull
    private final com.yy.hiyo.mvp.base.callback.a a;
    private final com.yy.hiyo.proto.r b;

    /* JADX INFO: Add missing generic type declarations: [RES] */
    public static final class a<RES> extends com.yy.hiyo.proto.callback.k<RES> {
        final /* synthetic */ kotlin.jvm.functions.n<RES, Long, String, Unit> g;
        final /* synthetic */ Function2<Long, String, Unit> h;

        /* JADX WARN: Multi-variable type inference failed */
        a(kotlin.jvm.functions.n<? super RES, ? super Long, ? super String, Unit> r1, Function2<? super Long, ? super String, Unit> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            w((AndroidMessage) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            Function2<Long, String, Unit> r0 = this.h;
            if (r0 == null) goto L9;
            Long r6 = Long.valueOf(r5);
            if (r4 != null) goto L7;
            r4 = "";
        L7:
            r0.invoke(r6, r4);
            return;
        }

        /* JADX WARN: Incorrect types in method signature: (TRES;JLjava/lang/String;)V */
        @Override // com.yy.hiyo.proto.callback.k
        public void w(@NotNull AndroidMessage r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (q(r4) == false) goto L10;
            kotlin.jvm.functions.n<RES, Long, String, Unit> r0 = this.g;
            if (r0 == null) goto L17;
            Long r5 = Long.valueOf(r4);
            if (r6 != null) goto L9;
            r6 = "";
        L9:
            r0.invoke(r3, r5, r6);
            return;
        L17:
            return;
        L10:
            Function2<Long, String, Unit> r7 = this.h;
            if (r7 == null) goto L19;
            Long r8 = Long.valueOf(r4);
            if (r6 != null) goto L15;
            r6 = "";
        L15:
            r7.invoke(r8, r6);
            return;
        }
    }

    public v(@NotNull com.yy.hiyo.mvp.base.callback.a r2) {
        Intrinsics.checkNotNullParameter(r2, "destroyable");
        this.a = r2;
        this.b = com.yy.hiyo.proto.r.o();
    }

    @Override // com.yy.hiyo.mvp.base.k
    public <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void a(@NotNull REQ r1, @NotNull String r2, @Nullable Function2<? super REQ, ? super REQ, Boolean> r3, @NotNull String r4, @Nullable kotlin.jvm.functions.n<? super RES, ? super Long, ? super String, Unit> r5, @Nullable Function2<? super Long, ? super String, Unit> r6) {
        Intrinsics.checkNotNullParameter(r1, "proto");
        Intrinsics.checkNotNullParameter(r2, "roomId");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        com.yy.hiyo.mvp.base.callback.k r7 = com.yy.hiyo.mvp.base.callback.k.r(this.a, new a(r5, r6));
        this.b.I(r2, r1, r7);
    }
}
