package com.yy.hiyo.wallet.recharge.internal.common;

import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.cevent.PublishReq;
import net.ihago.money.api.cevent.PublishRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final C2542a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.recharge.internal.common.a$a, reason: collision with other inner class name */
    public static final class C2542a {
        private C2542a() {
        }

        public /* synthetic */ C2542a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<PublishRes> {
        b() {
            super("GpFailIMViewModel");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((PublishRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("GpFailIMViewModel", "onError " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((PublishRes) r1, r2, r4);
        }

        public void x(@NotNull PublishRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            m.l("GpFailIMViewModel", "onResponse " + r3 + ", " + r5, new Object[0]);
        }
    }

    static {
        a = new C2542a(null);
    }

    public a() {
    }

    public final void a(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "orderId");
        String r6 = com.yy.base.utils.json.a.e().put("order_id", r5).put("ts", System.currentTimeMillis() / ((long) 1000)).put("app", "olaparty").put("uid", com.yy.appbase.account.b.n()).toString();
        Intrinsics.checkNotNullExpressionValue(r6, "obtainJSONObject()\n     …)\n            .toString()");
        m.l("GpFailIMViewModel", "onGpPayFail " + r6, new Object[0]);
        r.o().H(new PublishReq.Builder().name("gp_charge_failed").data(r6).build(), new b());
    }
}
