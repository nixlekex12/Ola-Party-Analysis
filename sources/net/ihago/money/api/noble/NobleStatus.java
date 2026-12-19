package net.ihago.money.api.noble;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum NobleStatus extends Enum<NobleStatus> implements WireEnum {
    private static final /* synthetic */ NobleStatus[] $VALUES = null;
    public static final ProtoAdapter<NobleStatus> ADAPTER = null;
    public static final NobleStatus NobleStatusDueSoon = null;
    public static final NobleStatus NobleStatusExpired = null;
    public static final NobleStatus NobleStatusNone = null;
    public static final NobleStatus NobleStatusNormal = null;
    public static final NobleStatus NobleStatusNotPurchased = null;
    public static final NobleStatus NobleStatusRenewPeriod = null;
    public static final NobleStatus UNRECOGNIZED = null;
    private final int value;

    static {
        NobleStatus r0 = new NobleStatus("NobleStatusNone", 0, 0);
        NobleStatusNone = r0;
        NobleStatus r1 = new NobleStatus("NobleStatusNotPurchased", 1, 1);
        NobleStatusNotPurchased = r1;
        NobleStatus r3 = new NobleStatus("NobleStatusNormal", 2, 2);
        NobleStatusNormal = r3;
        NobleStatus r5 = new NobleStatus("NobleStatusDueSoon", 3, 3);
        NobleStatusDueSoon = r5;
        NobleStatus r7 = new NobleStatus("NobleStatusRenewPeriod", 4, 4);
        NobleStatusRenewPeriod = r7;
        NobleStatus r9 = new NobleStatus("NobleStatusExpired", 5, 5);
        NobleStatusExpired = r9;
        NobleStatus r11 = new NobleStatus("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new NobleStatus[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(NobleStatus.class);
    }

    private NobleStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static NobleStatus fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return NobleStatusExpired;
    L18:
        return NobleStatusRenewPeriod;
    L20:
        return NobleStatusDueSoon;
    L22:
        return NobleStatusNormal;
    L24:
        return NobleStatusNotPurchased;
    L26:
        return NobleStatusNone;
    }

    public static NobleStatus valueOf(String r1) {
        return (NobleStatus) Enum.valueOf(NobleStatus.class, r1);
    }

    public static NobleStatus[] values() {
        return (NobleStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
