package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum BanReason extends Enum<BanReason> implements WireEnum {
    private static final /* synthetic */ BanReason[] $VALUES = null;
    public static final ProtoAdapter<BanReason> ADAPTER = null;
    public static final BanReason BAN_REASON_NONE = null;
    public static final BanReason BR_GAMBLING = null;
    public static final BanReason BR_OTHER = null;
    public static final BanReason BR_POLITICAL = null;
    public static final BanReason BR_PORN = null;
    public static final BanReason UNRECOGNIZED = null;
    private final int value;

    static {
        BanReason r0 = new BanReason("BAN_REASON_NONE", 0, 0);
        BAN_REASON_NONE = r0;
        BanReason r1 = new BanReason("BR_PORN", 1, 1);
        BR_PORN = r1;
        BanReason r3 = new BanReason("BR_GAMBLING", 2, 2);
        BR_GAMBLING = r3;
        BanReason r5 = new BanReason("BR_POLITICAL", 3, 3);
        BR_POLITICAL = r5;
        BanReason r7 = new BanReason("BR_OTHER", 4, 100);
        BR_OTHER = r7;
        BanReason r9 = new BanReason("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new BanReason[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(BanReason.class);
    }

    private BanReason(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BanReason fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 100) goto L14;
        return UNRECOGNIZED;
    L14:
        return BR_OTHER;
    L16:
        return BR_POLITICAL;
    L18:
        return BR_GAMBLING;
    L20:
        return BR_PORN;
    L22:
        return BAN_REASON_NONE;
    }

    public static BanReason valueOf(String r1) {
        return (BanReason) Enum.valueOf(BanReason.class, r1);
    }

    public static BanReason[] values() {
        return (BanReason[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
