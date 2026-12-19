package com.yy.hiyo.pk.video.business.pkgift;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiyo.channel.base.callback.m;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.show.api.pk.GetAnchorEntranceReq;
import net.ihago.show.api.pk.GetAnchorEntranceRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    public static final class a extends com.yy.hiyo.proto.callback.d<GetAnchorEntranceRes> {
        final /* synthetic */ m<GetAnchorEntranceRes> d;

        a(m<GetAnchorEntranceRes> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetAnchorEntranceRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetAnchorEntranceRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            this.d.onSuccess(r2);
        }
    }

    public i() {
    }

    public final void a(@NotNull m<GetAnchorEntranceRes> r4) {
        Intrinsics.checkNotNullParameter(r4, "callBack");
        GetAnchorEntranceReq r0 = new GetAnchorEntranceReq.Builder().build();
        r.o().H(r0, new a(r4));
    }
}
