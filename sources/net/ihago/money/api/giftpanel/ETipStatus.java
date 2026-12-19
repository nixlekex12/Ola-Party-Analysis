package net.ihago.money.api.giftpanel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ETipStatus extends Enum<ETipStatus> implements WireEnum {
    private static final /* synthetic */ ETipStatus[] $VALUES = null;
    public static final ProtoAdapter<ETipStatus> ADAPTER = null;
    public static final ETipStatus TS_FIRST = null;
    public static final ETipStatus TS_SECOND = null;
    public static final ETipStatus TS_THIRD = null;
    public static final ETipStatus UNRECOGNIZED = null;
    private final int value;

    static {
        ETipStatus r0 = new ETipStatus("TS_FIRST", 0, 0);
        TS_FIRST = r0;
        ETipStatus r1 = new ETipStatus("TS_SECOND", 1, 1);
        TS_SECOND = r1;
        ETipStatus r3 = new ETipStatus("TS_THIRD", 2, 3);
        TS_THIRD = r3;
        ETipStatus r5 = new ETipStatus("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ETipStatus[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ETipStatus.class);
    }

    private ETipStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ETipStatus fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 3) goto L10;
        return UNRECOGNIZED;
    L10:
        return TS_THIRD;
    L12:
        return TS_SECOND;
    L14:
        return TS_FIRST;
    }

    public static ETipStatus valueOf(String r1) {
        return (ETipStatus) Enum.valueOf(ETipStatus.class, r1);
    }

    public static ETipStatus[] values() {
        return (ETipStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
