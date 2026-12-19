package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Hat2DStatus extends Enum<Hat2DStatus> implements WireEnum {
    private static final /* synthetic */ Hat2DStatus[] $VALUES = null;
    public static final ProtoAdapter<Hat2DStatus> ADAPTER = null;
    public static final Hat2DStatus Hat2DStatusDeleted = null;
    public static final Hat2DStatus Hat2DStatusNone = null;
    public static final Hat2DStatus Hat2DStatusOffline = null;
    public static final Hat2DStatus Hat2DStatusUsing = null;
    public static final Hat2DStatus UNRECOGNIZED = null;
    private final int value;

    static {
        Hat2DStatus r0 = new Hat2DStatus("Hat2DStatusNone", 0, 0);
        Hat2DStatusNone = r0;
        Hat2DStatus r1 = new Hat2DStatus("Hat2DStatusUsing", 1, 1);
        Hat2DStatusUsing = r1;
        Hat2DStatus r3 = new Hat2DStatus("Hat2DStatusOffline", 2, -1);
        Hat2DStatusOffline = r3;
        Hat2DStatus r5 = new Hat2DStatus("Hat2DStatusDeleted", 3, -2);
        Hat2DStatusDeleted = r5;
        Hat2DStatus r8 = new Hat2DStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r8;
        $VALUES = new Hat2DStatus[]{r0, r1, r3, r5, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(Hat2DStatus.class);
    }

    private Hat2DStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Hat2DStatus fromValue(int r1) {
        if (r1 == (-2)) goto L18;
        if (r1 == (-1)) goto L16;
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        return UNRECOGNIZED;
    L12:
        return Hat2DStatusUsing;
    L14:
        return Hat2DStatusNone;
    L16:
        return Hat2DStatusOffline;
    L18:
        return Hat2DStatusDeleted;
    }

    public static Hat2DStatus valueOf(String r1) {
        return (Hat2DStatus) Enum.valueOf(Hat2DStatus.class, r1);
    }

    public static Hat2DStatus[] values() {
        return (Hat2DStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
