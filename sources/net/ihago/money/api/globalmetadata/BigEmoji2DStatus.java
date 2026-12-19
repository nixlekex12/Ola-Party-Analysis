package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BigEmoji2DStatus extends Enum<BigEmoji2DStatus> implements WireEnum {
    private static final /* synthetic */ BigEmoji2DStatus[] $VALUES = null;
    public static final ProtoAdapter<BigEmoji2DStatus> ADAPTER = null;
    public static final BigEmoji2DStatus BigEmoji2DStatusNone = null;
    public static final BigEmoji2DStatus BigEmoji2DStatusOffline = null;
    public static final BigEmoji2DStatus BigEmoji2DStatusUsing = null;
    public static final BigEmoji2DStatus UNRECOGNIZED = null;
    private final int value;

    static {
        BigEmoji2DStatus r0 = new BigEmoji2DStatus("BigEmoji2DStatusNone", 0, 0);
        BigEmoji2DStatusNone = r0;
        BigEmoji2DStatus r1 = new BigEmoji2DStatus("BigEmoji2DStatusUsing", 1, 1);
        BigEmoji2DStatusUsing = r1;
        BigEmoji2DStatus r3 = new BigEmoji2DStatus("BigEmoji2DStatusOffline", 2, -1);
        BigEmoji2DStatusOffline = r3;
        BigEmoji2DStatus r5 = new BigEmoji2DStatus("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new BigEmoji2DStatus[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(BigEmoji2DStatus.class);
    }

    private BigEmoji2DStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BigEmoji2DStatus fromValue(int r1) {
        if (r1 == (-1)) goto L14;
        if (r1 == 0) goto L12;
        if (r1 == 1) goto L10;
        return UNRECOGNIZED;
    L10:
        return BigEmoji2DStatusUsing;
    L12:
        return BigEmoji2DStatusNone;
    L14:
        return BigEmoji2DStatusOffline;
    }

    public static BigEmoji2DStatus valueOf(String r1) {
        return (BigEmoji2DStatus) Enum.valueOf(BigEmoji2DStatus.class, r1);
    }

    public static BigEmoji2DStatus[] values() {
        return (BigEmoji2DStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
