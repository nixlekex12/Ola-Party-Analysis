package com.yy.hiyo.wallet.moneyreport;

import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.revenue.moneyreport.ViewType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.report.OpenViewEventReq;
import net.ihago.money.api.report.OpenViewEventRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class OpenViewReport {

    @NotNull
    private final j a;

    public static final class a extends k<OpenViewEventRes> {
        final /* synthetic */ ViewType g;
        final /* synthetic */ OpenViewReport h;

        a(ViewType r1, OpenViewReport r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((OpenViewEventRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((OpenViewEventRes) r1, r2, r4);
        }

        public void x(@NotNull OpenViewEventRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            OpenViewReport.a(this.h, this.g, r5.next_interval.longValue() * ((long) 1000));
        }
    }

    public OpenViewReport() {
        this.a = kotlin.k.b(OpenViewReport$strategyMap$2.INSTANCE);
    }

    public static final /* synthetic */ void a(OpenViewReport r0, ViewType r1, long r2) {
        r0.f(r1, r2);
    }

    private final ConcurrentHashMap<ViewType, com.yy.hiyo.wallet.moneyreport.a> b() {
        return (ConcurrentHashMap) this.a.getValue();
    }

    private final boolean c(ViewType r2) {
        com.yy.hiyo.wallet.moneyreport.a r3 = b().get(r2);
        if (r3 != null) goto L5;
    L8:
        return true;
    L5:
        if (r3.a() == true) goto L8;
        return false;
    }

    private final void e(ViewType r3, String r4, String r5, String r6) {
        OpenViewEventReq r7 = new OpenViewEventReq.Builder().view_type(Integer.valueOf(r3.getType())).game_id(r4).act_id(r5).build();
        r.o().N(r6, r7, new a(r3, this));
    }

    private final void f(ViewType r3, long r4) {
        com.yy.hiyo.wallet.moneyreport.a r0 = b().get(r3);
        if (r0 != null) goto L5;
        r0 = new com.yy.hiyo.wallet.moneyreport.a();
        b().put(r3, r0);
    L5:
        r0.b(r4);
        r0.c(System.currentTimeMillis());
    }

    public final void d(@NotNull ViewType r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "gameId");
        Intrinsics.checkNotNullParameter(r4, "actId");
        Intrinsics.checkNotNullParameter(r5, "roomId");
        if (c(r2) == false) goto L6;
        e(r2, r3, r4, r5);
        return;
    }
}
