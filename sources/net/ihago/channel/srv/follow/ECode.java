package net.ihago.channel.srv.follow;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode CHANNEL_FOLLOWED = null;
    public static final ECode CHANNEL_NOT_FOLLOW = null;
    public static final ECode CHANNEL_NOT_FOUND = null;
    public static final ECode FOLLOW_EXCEEDED_LIMIT = null;
    public static final ECode GLOBALGW_CALL_ERROR = null;
    public static final ECode OK = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("CHANNEL_NOT_FOUND", 1, 1000);
        CHANNEL_NOT_FOUND = r1;
        ECode r3 = new ECode("CHANNEL_FOLLOWED", 2, 1001);
        CHANNEL_FOLLOWED = r3;
        ECode r5 = new ECode("FOLLOW_EXCEEDED_LIMIT", 3, 1002);
        FOLLOW_EXCEEDED_LIMIT = r5;
        ECode r7 = new ECode("CHANNEL_NOT_FOLLOW", 4, 1003);
        CHANNEL_NOT_FOLLOW = r7;
        ECode r9 = new ECode("GLOBALGW_CALL_ERROR", 5, AdError.INTERNAL_ERROR_CODE);
        GLOBALGW_CALL_ERROR = r9;
        ECode r11 = new ECode("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L19;
        if (r1 == 2001) goto L17;
        switch(r1) {
            case 1000: goto L15;
            case 1001: goto L13;
            case 1002: goto L11;
            case 1003: goto L9;
            default: goto L7;
        };
    L7:
        return UNRECOGNIZED;
    L9:
        return CHANNEL_NOT_FOLLOW;
    L11:
        return FOLLOW_EXCEEDED_LIMIT;
    L13:
        return CHANNEL_FOLLOWED;
    L15:
        return CHANNEL_NOT_FOUND;
    L17:
        return GLOBALGW_CALL_ERROR;
    L19:
        return OK;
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
