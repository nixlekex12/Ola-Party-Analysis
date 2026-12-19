package com.yy.hiyo.wallet.module.recharge;

import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.noblerebate.GetGuideInfoReq;
import net.ihago.money.api.noblerebate.GetGuideInfoRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class k {

    @NotNull
    private static final a a = null;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetGuideInfoRsp> {
        final /* synthetic */ com.yy.appbase.common.e<GetGuideInfoRsp> g;

        b(com.yy.appbase.common.e<GetGuideInfoRsp> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetGuideInfoRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
            super.u(r1, r2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetGuideInfoRsp) r1, r2, r4);
        }

        public void x(@NotNull GetGuideInfoRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            com.yy.appbase.common.e<GetGuideInfoRsp> r4 = this.g;
            if (r4 == null) goto L6;
            r4.onResult(r2);
            return;
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<net.ihago.money.api.rechargepoint.GetGuideInfoRsp> {
        final /* synthetic */ com.yy.appbase.common.e<com.yy.hiyo.wallet.module.recharge.bean.a> g;

        c(com.yy.appbase.common.e<com.yy.hiyo.wallet.module.recharge.bean.a> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((net.ihago.money.api.rechargepoint.GetGuideInfoRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("WalletNobleRebateModel", "getTaskGuideInfo onError reason=" + r3 + ", code=" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((net.ihago.money.api.rechargepoint.GetGuideInfoRsp) r1, r2, r4);
        }

        public void x(@NotNull net.ihago.money.api.rechargepoint.GetGuideInfoRsp r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            com.yy.appbase.common.e<com.yy.hiyo.wallet.module.recharge.bean.a> r6 = this.g;
            if (r6 == null) goto L5;
            r6.onResult(com.yy.hiyo.wallet.module.recharge.bean.a.e.a(r2));
        L5:
            m.l("WalletNobleRebateModel", "getTaskGuideInfo onResponse reason=" + r2.visible + ",prompt  " + r2.prompt + " code=" + r3, new Object[0]);
        }
    }

    static {
        a = new a(null);
    }

    public k() {
    }

    public final void a(@Nullable com.yy.appbase.common.e<GetGuideInfoRsp> r4) {
        GetGuideInfoReq r0 = new GetGuideInfoReq.Builder().build();
        r.o().H(r0, new b(r4));
    }

    public final void b(@Nullable com.yy.appbase.common.e<com.yy.hiyo.wallet.module.recharge.bean.a> r4) {
        net.ihago.money.api.rechargepoint.GetGuideInfoReq r0 = new net.ihago.money.api.rechargepoint.GetGuideInfoReq.Builder().build();
        r.o().H(r0, new c(r4));
    }
}
