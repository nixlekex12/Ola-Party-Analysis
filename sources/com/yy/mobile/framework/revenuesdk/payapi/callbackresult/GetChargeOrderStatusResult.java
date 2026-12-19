package com.yy.mobile.framework.revenuesdk.payapi.callbackresult;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.inmobi.media.cg;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class GetChargeOrderStatusResult {

    @NotNull
    private final String a;
    private final boolean b;
    private final double c;
    private final int d;
    private final double e;
    private final long f;

    @NotNull
    private final String g;

    @NotNull
    private final String h;

    @NotNull
    private final String i;
    private final int j;

    @NotNull
    private final String k;

    @Metadata
    public static final enum OrderStatus extends Enum<OrderStatus> {
        private static final /* synthetic */ OrderStatus[] $VALUES = null;
        public static final OrderStatus DELIVERED = null;
        public static final OrderStatus ORDERED = null;
        public static final OrderStatus ORDER_FAILED = null;
        public static final OrderStatus PAY_CANCEL = null;
        public static final OrderStatus PAY_FAILED = null;
        public static final OrderStatus PAY_PENDING = null;
        public static final OrderStatus RISK_INTERCEPTION = null;
        public static final OrderStatus UNKNOWN = null;

        private static final /* synthetic */ OrderStatus[] $values() {
            return new OrderStatus[]{ORDERED, DELIVERED, ORDER_FAILED, PAY_FAILED, RISK_INTERCEPTION, PAY_PENDING, PAY_CANCEL, UNKNOWN};
        }

        static {
            ORDERED = new OrderStatus("ORDERED", 0);
            DELIVERED = new OrderStatus("DELIVERED", 1);
            ORDER_FAILED = new OrderStatus("ORDER_FAILED", 2);
            PAY_FAILED = new OrderStatus("PAY_FAILED", 3);
            RISK_INTERCEPTION = new OrderStatus("RISK_INTERCEPTION", 4);
            PAY_PENDING = new OrderStatus("PAY_PENDING", 5);
            PAY_CANCEL = new OrderStatus("PAY_CANCEL", 6);
            UNKNOWN = new OrderStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 7);
            $VALUES = $values();
        }

        private OrderStatus(String r1, int r2) {
            super(r1, r2);
        }

        public static OrderStatus valueOf(String r1) {
            return (OrderStatus) Enum.valueOf(OrderStatus.class, r1);
        }

        public static OrderStatus[] values() {
            return (OrderStatus[]) $VALUES.clone();
        }
    }

    public GetChargeOrderStatusResult(@NotNull String r2, boolean r3, double r4, int r6, double r7, long r9, @NotNull String r11, @NotNull String r12, @NotNull String r13, int r14, @NotNull String r15) {
        Intrinsics.checkNotNullParameter(r2, "statusSource");
        Intrinsics.checkNotNullParameter(r11, "orderId");
        Intrinsics.checkNotNullParameter(r12, "externOrderId");
        Intrinsics.checkNotNullParameter(r13, "chOrderId");
        Intrinsics.checkNotNullParameter(r15, "expand");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r7;
        this.f = r9;
        this.g = r11;
        this.h = r12;
        this.i = r13;
        this.j = r14;
        this.k = r15;
    }

    @NotNull
    public final OrderStatus a() {
        String r0 = this.a;
        int r1 = r0.hashCode();
        if (r1 == 57) goto L35;
        if (r1 == 1574) goto L31;
        if (r1 == 1575) goto L27;
        switch(r1) {
            case 49: goto L23;
            case 50: goto L19;
            case 51: goto L15;
            case 52: goto L11;
            default: goto L45;
        };
    L11:
        if (r0.equals("4") == false) goto L45;
        return OrderStatus.PAY_FAILED;
    L15:
        if (r0.equals("3") == false) goto L45;
        return OrderStatus.ORDERED;
    L19:
        if (r0.equals("2") == false) goto L45;
        return OrderStatus.ORDER_FAILED;
    L23:
        if (r0.equals("1") == false) goto L45;
        return OrderStatus.DELIVERED;
    L45:
        return OrderStatus.UNKNOWN;
    L27:
        if (r0.equals("18") == false) goto L45;
        return OrderStatus.PAY_CANCEL;
    L31:
        if (r0.equals("17") == false) goto L45;
        return OrderStatus.PAY_PENDING;
    L35:
        if (r0.equals("9") == false) goto L45;
        return OrderStatus.RISK_INTERCEPTION;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof GetChargeOrderStatusResult) == true) goto L8;
        return false;
    L8:
        GetChargeOrderStatusResult r9 = (GetChargeOrderStatusResult) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(Double.valueOf(this.c), Double.valueOf(r9.c)) == true) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(Double.valueOf(this.e), Double.valueOf(r9.e)) == true) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r9.h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r9.i) == true) goto L36;
        return false;
    L36:
        if (this.j == r9.j) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.k, r9.k) == true) goto L41;
        return false;
    L41:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        boolean r1 = this.b;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return ((((((((((((((((((r0 + r2) * 31) + cg.a(this.c)) * 31) + this.d) * 31) + cg.a(this.e)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j) * 31) + this.k.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetChargeOrderStatusResult(statusSource=" + this.a + ", finish=" + this.b + ", amount=" + this.c + ", currencyType=" + this.d + ", currencyAmount=" + this.e + ", createTime=" + this.f + ", orderId=" + this.g + ", externOrderId=" + this.h + ", chOrderId=" + this.i + ", hasGotSalePromotion=" + this.j + ", expand=" + this.k + ')';
    }
}
