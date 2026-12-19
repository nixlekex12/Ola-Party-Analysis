package net.ihago.room.api.bigemoji;

import com.inmobi.unification.sdk.InitializationStatus;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RetCode extends Enum<RetCode> implements WireEnum {
    private static final /* synthetic */ RetCode[] $VALUES = null;
    public static final ProtoAdapter<RetCode> ADAPTER = null;
    public static final RetCode Banned = null;
    public static final RetCode ClientErr = null;
    public static final RetCode DBErr = null;
    public static final RetCode DepSrvErr = null;
    public static final RetCode InvalidParam = null;
    public static final RetCode NoTemplate = null;
    public static final RetCode ServerError = null;
    public static final RetCode Success = null;
    public static final RetCode UNRECOGNIZED = null;
    public static final RetCode UnAuthorized = null;
    private final int value;

    static {
        RetCode r0 = new RetCode(InitializationStatus.SUCCESS, 0, 0);
        Success = r0;
        RetCode r1 = new RetCode("ServerError", 1, 1);
        ServerError = r1;
        RetCode r3 = new RetCode("DepSrvErr", 2, 2);
        DepSrvErr = r3;
        RetCode r5 = new RetCode("DBErr", 3, 3);
        DBErr = r5;
        RetCode r7 = new RetCode("ClientErr", 4, 4);
        ClientErr = r7;
        RetCode r9 = new RetCode("NoTemplate", 5, 5);
        NoTemplate = r9;
        RetCode r11 = new RetCode("UnAuthorized", 6, 1000);
        UnAuthorized = r11;
        RetCode r13 = new RetCode("InvalidParam", 7, 1001);
        InvalidParam = r13;
        RetCode r12 = new RetCode("Banned", 8, 1002);
        Banned = r12;
        RetCode r10 = new RetCode("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r10;
        $VALUES = new RetCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(RetCode.class);
    }

    private RetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RetCode fromValue(int r1) {
        if (r1 == 0) goto L33;
        if (r1 == 1) goto L31;
        if (r1 == 2) goto L29;
        if (r1 == 3) goto L27;
        if (r1 == 4) goto L25;
        if (r1 == 5) goto L23;
        switch(r1) {
            case 1000: goto L21;
            case 1001: goto L19;
            case 1002: goto L17;
            default: goto L15;
        };
    L15:
        return UNRECOGNIZED;
    L17:
        return Banned;
    L19:
        return InvalidParam;
    L21:
        return UnAuthorized;
    L23:
        return NoTemplate;
    L25:
        return ClientErr;
    L27:
        return DBErr;
    L29:
        return DepSrvErr;
    L31:
        return ServerError;
    L33:
        return Success;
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
