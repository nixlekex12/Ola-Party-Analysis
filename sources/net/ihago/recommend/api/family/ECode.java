package net.ihago.recommend.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode DB_READ_FAILURE = null;
    public static final ECode DB_WRITE_FAILURE = null;
    public static final ECode INVALID_INPUT = null;
    public static final ECode SUCCESS = null;
    public static final ECode UNAFFECTED_DELETION = null;
    public static final ECode UNKNOWN_FAMILY_SHORT_ID = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("SUCCESS", 0, 0);
        SUCCESS = r0;
        ECode r1 = new ECode("INVALID_INPUT", 1, 10001);
        INVALID_INPUT = r1;
        ECode r3 = new ECode("UNAFFECTED_DELETION", 2, 10002);
        UNAFFECTED_DELETION = r3;
        ECode r5 = new ECode("UNKNOWN_FAMILY_SHORT_ID", 3, 10003);
        UNKNOWN_FAMILY_SHORT_ID = r5;
        ECode r7 = new ECode("DB_WRITE_FAILURE", 4, 10004);
        DB_WRITE_FAILURE = r7;
        ECode r9 = new ECode("DB_READ_FAILURE", 5, 10005);
        DB_READ_FAILURE = r9;
        ECode r11 = new ECode("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L17;
        switch(r0) {
            case 10001: goto L15;
            case 10002: goto L13;
            case 10003: goto L11;
            case 10004: goto L9;
            case 10005: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return DB_READ_FAILURE;
    L9:
        return DB_WRITE_FAILURE;
    L11:
        return UNKNOWN_FAMILY_SHORT_ID;
    L13:
        return UNAFFECTED_DELETION;
    L15:
        return INVALID_INPUT;
    L17:
        return SUCCESS;
    }

    public static ECode valueOf(String r1) {
        return (ECode) Enum.valueOf(ECode.class, r1);
    }

    public static ECode[] values() {
        return (ECode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
