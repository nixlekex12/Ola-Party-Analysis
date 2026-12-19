package ikxd.cproxy;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum YmicroRetCode extends Enum<YmicroRetCode> implements WireEnum {
    private static final /* synthetic */ YmicroRetCode[] $VALUES = null;
    public static final ProtoAdapter<YmicroRetCode> ADAPTER = null;
    public static final YmicroRetCode UNRECOGNIZED = null;
    public static final YmicroRetCode kRetCodeOk = null;
    public static final YmicroRetCode kRetInternalServerError = null;
    public static final YmicroRetCode kRetRoomEmpty = null;
    private final int value;

    static {
        YmicroRetCode r0 = new YmicroRetCode("kRetCodeOk", 0, 0);
        kRetCodeOk = r0;
        YmicroRetCode r1 = new YmicroRetCode("kRetRoomEmpty", 1, 1001);
        kRetRoomEmpty = r1;
        YmicroRetCode r3 = new YmicroRetCode("kRetInternalServerError", 2, 1200);
        kRetInternalServerError = r3;
        YmicroRetCode r5 = new YmicroRetCode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new YmicroRetCode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(YmicroRetCode.class);
    }

    private YmicroRetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static YmicroRetCode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1001) goto L12;
        if (r1 == 1200) goto L10;
        return UNRECOGNIZED;
    L10:
        return kRetInternalServerError;
    L12:
        return kRetRoomEmpty;
    L14:
        return kRetCodeOk;
    }

    public static YmicroRetCode valueOf(String r1) {
        return (YmicroRetCode) Enum.valueOf(YmicroRetCode.class, r1);
    }

    public static YmicroRetCode[] values() {
        return (YmicroRetCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
