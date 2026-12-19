package net.ihago.abtest.srv.info;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum RetCode extends Enum<RetCode> implements WireEnum {
    private static final /* synthetic */ RetCode[] $VALUES = null;
    public static final ProtoAdapter<RetCode> ADAPTER = null;
    public static final RetCode UNRECOGNIZED = null;
    public static final RetCode kRetCodeOk = null;
    public static final RetCode kRetGetABTestError = null;
    public static final RetCode kRetInternalError = null;
    private final int value;

    static {
        RetCode r0 = new RetCode("kRetCodeOk", 0, 0);
        kRetCodeOk = r0;
        RetCode r1 = new RetCode("kRetInternalError", 1, 1001);
        kRetInternalError = r1;
        RetCode r3 = new RetCode("kRetGetABTestError", 2, 1002);
        kRetGetABTestError = r3;
        RetCode r5 = new RetCode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RetCode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RetCode.class);
    }

    private RetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RetCode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1001) goto L12;
        if (r1 == 1002) goto L10;
        return UNRECOGNIZED;
    L10:
        return kRetGetABTestError;
    L12:
        return kRetInternalError;
    L14:
        return kRetCodeOk;
    }

    public static RetCode valueOf(String r1) {
        return (RetCode) Enum.valueOf(RetCode.class, r1);
    }

    public static RetCode[] values() {
        return (RetCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
