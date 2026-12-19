package net.ihago.money.api.medal;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode AlreadyAdded = null;
    public static final ErrCode AlredyWearLimit = null;
    public static final ErrCode NotExist = null;
    public static final ErrCode SUCCESS = null;
    public static final ErrCode SvrErr = null;
    public static final ErrCode UNRECOGNIZED = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode("SUCCESS", 0, 0);
        SUCCESS = r0;
        ErrCode r1 = new ErrCode("NotExist", 1, 404);
        NotExist = r1;
        ErrCode r3 = new ErrCode("AlredyWearLimit", 2, 1000);
        AlredyWearLimit = r3;
        ErrCode r5 = new ErrCode("AlreadyAdded", 3, 1062);
        AlreadyAdded = r5;
        ErrCode r7 = new ErrCode("SvrErr", 4, 500);
        SvrErr = r7;
        ErrCode r9 = new ErrCode("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ErrCode[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 404) goto L20;
        if (r1 == 500) goto L18;
        if (r1 == 1000) goto L16;
        if (r1 == 1062) goto L14;
        return UNRECOGNIZED;
    L14:
        return AlreadyAdded;
    L16:
        return AlredyWearLimit;
    L18:
        return SvrErr;
    L20:
        return NotExist;
    L22:
        return SUCCESS;
    }

    public static ErrCode valueOf(String r1) {
        return (ErrCode) Enum.valueOf(ErrCode.class, r1);
    }

    public static ErrCode[] values() {
        return (ErrCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
