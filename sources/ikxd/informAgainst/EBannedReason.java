package ikxd.informAgainst;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EBannedReason extends Enum<EBannedReason> implements WireEnum {
    private static final /* synthetic */ EBannedReason[] $VALUES = null;
    public static final ProtoAdapter<EBannedReason> ADAPTER = null;
    public static final EBannedReason EBannedReasonAD = null;
    public static final EBannedReason EBannedReasonAbuse = null;
    public static final EBannedReason EBannedReasonCheat = null;
    public static final EBannedReason EBannedReasonNone = null;
    public static final EBannedReason EBannedReasonPornography = null;
    public static final EBannedReason UNRECOGNIZED = null;
    private final int value;

    static {
        EBannedReason r0 = new EBannedReason("EBannedReasonNone", 0, 0);
        EBannedReasonNone = r0;
        EBannedReason r1 = new EBannedReason("EBannedReasonPornography", 1, 1);
        EBannedReasonPornography = r1;
        EBannedReason r3 = new EBannedReason("EBannedReasonAD", 2, 2);
        EBannedReasonAD = r3;
        EBannedReason r5 = new EBannedReason("EBannedReasonCheat", 3, 3);
        EBannedReasonCheat = r5;
        EBannedReason r7 = new EBannedReason("EBannedReasonAbuse", 4, 4);
        EBannedReasonAbuse = r7;
        EBannedReason r9 = new EBannedReason("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new EBannedReason[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(EBannedReason.class);
    }

    private EBannedReason(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EBannedReason fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return EBannedReasonAbuse;
    L16:
        return EBannedReasonCheat;
    L18:
        return EBannedReasonAD;
    L20:
        return EBannedReasonPornography;
    L22:
        return EBannedReasonNone;
    }

    public static EBannedReason valueOf(String r1) {
        return (EBannedReason) Enum.valueOf(EBannedReason.class, r1);
    }

    public static EBannedReason[] values() {
        return (EBannedReason[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
