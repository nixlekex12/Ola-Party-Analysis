package net.ihago.uinfo.api.uinfo;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ReasonType extends Enum<ReasonType> implements WireEnum {
    private static final /* synthetic */ ReasonType[] $VALUES = null;
    public static final ProtoAdapter<ReasonType> ADAPTER = null;
    public static final ReasonType UNRECOGNIZED = null;
    public static final ReasonType kReasonTypeHome = null;
    public static final ReasonType kReasonTypeJob = null;
    public static final ReasonType kReasonTypeNick = null;
    public static final ReasonType kReasonTypeSign = null;
    public static final ReasonType kReasonTypeUnknown = null;
    private final int value;

    static {
        ReasonType r0 = new ReasonType("kReasonTypeUnknown", 0, 0);
        kReasonTypeUnknown = r0;
        ReasonType r1 = new ReasonType("kReasonTypeNick", 1, 1);
        kReasonTypeNick = r1;
        ReasonType r3 = new ReasonType("kReasonTypeSign", 2, 2);
        kReasonTypeSign = r3;
        ReasonType r5 = new ReasonType("kReasonTypeHome", 3, 3);
        kReasonTypeHome = r5;
        ReasonType r7 = new ReasonType("kReasonTypeJob", 4, 4);
        kReasonTypeJob = r7;
        ReasonType r9 = new ReasonType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ReasonType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ReasonType.class);
    }

    private ReasonType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ReasonType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kReasonTypeJob;
    L16:
        return kReasonTypeHome;
    L18:
        return kReasonTypeSign;
    L20:
        return kReasonTypeNick;
    L22:
        return kReasonTypeUnknown;
    }

    public static ReasonType valueOf(String r1) {
        return (ReasonType) Enum.valueOf(ReasonType.class, r1);
    }

    public static ReasonType[] values() {
        return (ReasonType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
