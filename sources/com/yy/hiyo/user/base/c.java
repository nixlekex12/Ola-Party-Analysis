package com.yy.hiyo.user.base;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.api.accessrecords.AccessUserHomePageReq;
import net.ihago.base.api.accessrecords.AccessUserHomePageRsp;
import net.ihago.base.api.accessrecords.EPage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @NotNull
    public static final c a = null;

    public static final class a extends com.yy.hiyo.proto.callback.d<AccessUserHomePageRsp> {
        a() {
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.d("OpenProfileStatisticProxy", "internalReport error.reason:" + r3 + ",code:" + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.d("OpenProfileStatisticProxy", "internalReport timeout.", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(AccessUserHomePageRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull AccessUserHomePageRsp r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, CrashHianalyticsData.MESSAGE);
        }
    }

    static {
        a = new c();
    }

    private c() {
    }

    private final void a(EPage r2, long r3) {
        AccessUserHomePageReq r4 = new AccessUserHomePageReq.Builder().page(r2).visit_uid(Long.valueOf(r3)).build();
        r.o().M(r4, new a());
    }

    private final EPage b(int r4) {
        if (r4 == 17) goto L28;
        boolean r1 = false;
        if (18 <= r4) goto L8;
    L10:
        boolean r0 = false;
    L11:
        if (r0 == true) goto L29;
        if (r4 != 1) goto L16;
    L14:
        r1 = true;
    L18:
        if (r1 == false) goto L21;
        return EPage.kEPageSearch;
    L21:
        if (r4 != 4) goto L24;
        return EPage.kEPageDiscover;
    L24:
        if (r4 != 5) goto L27;
        return EPage.kEPageAddress;
    L27:
        return EPage.kEPageOther;
    L16:
        if (r4 != 2) goto L18;
    L29:
        return EPage.kEPageChannel;
    L8:
        if (r4 >= 23) goto L10;
        r0 = true;
        goto L11
    L28:
        return EPage.kEPageSocial;
    }

    public final void c(int r1, long r2) {
        a(b(r1), r2);
    }

    public final void d(@NotNull EPage r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        a(r2, r3);
    }
}
