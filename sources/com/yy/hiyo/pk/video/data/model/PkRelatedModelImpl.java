package com.yy.hiyo.pk.video.data.model;

import androidx.lifecycle.t;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.pk.video.data.PkDataManager;
import com.yy.hiyo.pk.video.data.entity.o;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.show.api.pk.AcceptPkReq;
import net.ihago.show.api.pk.AcceptPkRes;
import net.ihago.show.api.pk.RejectPkReq;
import net.ihago.show.api.pk.RejectPkRes;
import net.ihago.show.api.pk.RetCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class PkRelatedModelImpl implements j {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    public static final class a extends k<AcceptPkRes> {
        final /* synthetic */ PkRelatedModelImpl g;
        final /* synthetic */ f h;
        final /* synthetic */ long i;

        a(PkRelatedModelImpl r1, f r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((AcceptPkRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r9, int r10) {
            super.u(r9, r10);
            long r6 = r10;
            this.h.a(r6, r9);
            m.l("FTPK_PkData", "accept Pk error code=" + r10 + ", reason=" + r9, new Object[0]);
            com.yy.appbase.h.a.a("showpk/acceptPk", System.currentTimeMillis() - this.i, false, r6);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((AcceptPkRes) r1, r2, r4);
        }

        public void x(@NotNull AcceptPkRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
            super.w(r9, r10, r12);
            PkRelatedModelImpl.c(this.g).n(new o(r10, r12));
            this.h.a(r10, r12);
            if (((int) r10) == RetCode.ERR_Ok.getValue()) goto L5;
            m.l("FTPK_PkData", "accept Pk error code=" + r10 + ", reason=" + r12, new Object[0]);
        L5:
            com.yy.appbase.h.a.a("showpk/acceptPk", System.currentTimeMillis() - this.i, q(r10), r10);
        }
    }

    public static final class b extends k<RejectPkRes> {
        final /* synthetic */ PkRelatedModelImpl g;
        final /* synthetic */ f h;
        final /* synthetic */ String i;
        final /* synthetic */ long j;

        b(PkRelatedModelImpl r1, f r2, String r3, long r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((RejectPkRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r9, int r10) {
            super.u(r9, r10);
            long r6 = r10;
            this.h.a(r6, r9);
            m.l("FTPK_PkData", "reject Pk error code=" + r10 + ", reason=" + r9, new Object[0]);
            com.yy.appbase.h.a.a("showpk/rejectPk", System.currentTimeMillis() - this.j, false, r6);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((RejectPkRes) r1, r2, r4);
        }

        public void x(@NotNull RejectPkRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
            super.w(r9, r10, r12);
            PkRelatedModelImpl.f(this.g).n(new o(r10, r12));
            this.h.a(r10, r12);
            if (((int) r10) == RetCode.ERR_Ok.getValue()) goto L5;
            m.l("FTPK_PkData", "reject Pk id: " + this.i + " error code=" + r10 + ", reason=" + r12, new Object[0]);
        L5:
            com.yy.appbase.h.a.a("showpk/rejectPk", System.currentTimeMillis() - this.j, q(r10), r10);
        }
    }

    public PkRelatedModelImpl() {
        this.a = kotlin.k.b(PkRelatedModelImpl$mAcceptData$2.INSTANCE);
        this.b = kotlin.k.b(PkRelatedModelImpl$mRejectData$2.INSTANCE);
        this.c = kotlin.k.b(PkRelatedModelImpl$mInviteNotifyData$2.INSTANCE);
    }

    public static final /* synthetic */ t c(PkRelatedModelImpl r0) {
        return r0.h();
    }

    public static final /* synthetic */ t f(PkRelatedModelImpl r0) {
        return r0.o();
    }

    private final t<o> h() {
        return (t) this.a.getValue();
    }

    private final t<com.yy.hiyo.pk.video.data.entity.c> i() {
        return (t) this.c.getValue();
    }

    private final t<o> o() {
        return (t) this.b.getValue();
    }

    @Override // com.yy.hiyo.pk.video.data.model.j
    public void V(@NotNull String r5, @NotNull String r6, @NotNull f r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "pkId");
        Intrinsics.checkNotNullParameter(r7, "callback");
        AcceptPkReq r8 = new AcceptPkReq.Builder().pk_id(r6).build();
        long r0 = System.currentTimeMillis();
        r.o().N(r5, r8, new a(this, r7, r0));
    }

    @Override // com.yy.hiyo.pk.video.data.model.j
    public void Y(@NotNull String r10, @NotNull f r11) {
        Intrinsics.checkNotNullParameter(r10, "pkId");
        Intrinsics.checkNotNullParameter(r11, "callback");
        RejectPkReq r0 = new RejectPkReq.Builder().pk_id(r10).build();
        long r5 = System.currentTimeMillis();
        r.o().M(r0, new b(this, r11, r10, r5));
    }

    @Override // com.yy.hiyo.pk.video.data.model.a
    public void a() {
        t<o> r0 = h();
        PkDataManager.a r1 = PkDataManager.f;
        r0.p(r1.c());
        o().p(r1.c());
        i().p(r1.c());
    }

    @Override // com.yy.hiyo.pk.video.data.model.j
    public void d(@NotNull com.yy.hiyo.pk.video.data.entity.c r2) {
        Intrinsics.checkNotNullParameter(r2, "entity");
        i().n(r2);
    }
}
