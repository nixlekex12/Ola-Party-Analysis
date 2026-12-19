package com.yy.hiyo.wallet.moneyreport;

import com.yy.hiyo.wallet.base.revenue.moneyreport.ViewType;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class MoneyReportService implements com.yy.hiyo.wallet.base.revenue.moneyreport.a {

    @NotNull
    private final j a;

    public MoneyReportService() {
        this.a = k.b(MoneyReportService$openViewReport$2.INSTANCE);
    }

    private final OpenViewReport b() {
        return (OpenViewReport) this.a.getValue();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.moneyreport.a
    public void Ne(@NotNull ViewType r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "gameId");
        Intrinsics.checkNotNullParameter(r4, "actId");
        Intrinsics.checkNotNullParameter(r5, "roomId");
        b().d(r2, r3, r4, r5);
    }
}
