package net.ihago.room.srv.teamupmatch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum OCRStatus extends Enum<OCRStatus> implements WireEnum {
    private static final /* synthetic */ OCRStatus[] $VALUES = null;
    public static final ProtoAdapter<OCRStatus> ADAPTER = null;
    public static final OCRStatus OCRStatus_Failed = null;
    public static final OCRStatus OCRStatus_Invalid = null;
    public static final OCRStatus OCRStatus_Success = null;
    public static final OCRStatus OCRStatus_Waiting = null;
    public static final OCRStatus UNRECOGNIZED = null;
    private final int value;

    static {
        OCRStatus r0 = new OCRStatus("OCRStatus_Invalid", 0, 0);
        OCRStatus_Invalid = r0;
        OCRStatus r1 = new OCRStatus("OCRStatus_Waiting", 1, 1);
        OCRStatus_Waiting = r1;
        OCRStatus r3 = new OCRStatus("OCRStatus_Success", 2, 2);
        OCRStatus_Success = r3;
        OCRStatus r5 = new OCRStatus("OCRStatus_Failed", 3, 3);
        OCRStatus_Failed = r5;
        OCRStatus r7 = new OCRStatus("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new OCRStatus[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(OCRStatus.class);
    }

    private OCRStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static OCRStatus fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return OCRStatus_Failed;
    L14:
        return OCRStatus_Success;
    L16:
        return OCRStatus_Waiting;
    L18:
        return OCRStatus_Invalid;
    }

    public static OCRStatus valueOf(String r1) {
        return (OCRStatus) Enum.valueOf(OCRStatus.class, r1);
    }

    public static OCRStatus[] values() {
        return (OCRStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
