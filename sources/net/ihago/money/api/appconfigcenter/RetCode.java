package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RetCode extends Enum<RetCode> implements WireEnum {
    private static final /* synthetic */ RetCode[] $VALUES = null;
    public static final ProtoAdapter<RetCode> ADAPTER = null;
    public static final RetCode CommonError = null;
    public static final RetCode Ok = null;
    public static final RetCode UNRECOGNIZED = null;
    private final int value;

    static {
        RetCode r0 = new RetCode("Ok", 0, 0);
        Ok = r0;
        RetCode r1 = new RetCode("CommonError", 1, 1001);
        CommonError = r1;
        RetCode r3 = new RetCode("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new RetCode[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(RetCode.class);
    }

    private RetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RetCode fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1001) goto L8;
        return UNRECOGNIZED;
    L8:
        return CommonError;
    L10:
        return Ok;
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
