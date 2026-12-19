package net.ihago.money.api.hitbymouth;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode RET_CONFLICT = null;
    public static final ECode RET_NOT_AUTH = null;
    public static final ECode RET_OK = null;
    public static final ECode RET_PEOPLE_NOT_ENOUGH = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("RET_OK", 0, 0);
        RET_OK = r0;
        ECode r1 = new ECode("RET_NOT_AUTH", 1, 10001);
        RET_NOT_AUTH = r1;
        ECode r3 = new ECode("RET_CONFLICT", 2, 10002);
        RET_CONFLICT = r3;
        ECode r5 = new ECode("RET_PEOPLE_NOT_ENOUGH", 3, 10003);
        RET_PEOPLE_NOT_ENOUGH = r5;
        ECode r7 = new ECode("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L13;
        switch(r0) {
            case 10001: goto L11;
            case 10002: goto L9;
            case 10003: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return RET_PEOPLE_NOT_ENOUGH;
    L9:
        return RET_CONFLICT;
    L11:
        return RET_NOT_AUTH;
    L13:
        return RET_OK;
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
