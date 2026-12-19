package net.ihago.money.api.dressup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ELogType extends Enum<ELogType> implements WireEnum {
    private static final /* synthetic */ ELogType[] $VALUES = null;
    public static final ProtoAdapter<ELogType> ADAPTER = null;
    public static final ELogType LOG_ACTIVITY = null;
    public static final ELogType LOG_BUY = null;
    public static final ELogType LOG_EXPIRE = null;
    public static final ELogType LOG_NONE = null;
    public static final ELogType LOG_RECV = null;
    public static final ELogType LOG_SEND = null;
    public static final ELogType UNRECOGNIZED = null;
    private final int value;

    static {
        ELogType r0 = new ELogType("LOG_NONE", 0, 0);
        LOG_NONE = r0;
        ELogType r1 = new ELogType("LOG_BUY", 1, 1);
        LOG_BUY = r1;
        ELogType r3 = new ELogType("LOG_SEND", 2, 2);
        LOG_SEND = r3;
        ELogType r5 = new ELogType("LOG_RECV", 3, 3);
        LOG_RECV = r5;
        ELogType r7 = new ELogType("LOG_EXPIRE", 4, 4);
        LOG_EXPIRE = r7;
        ELogType r9 = new ELogType("LOG_ACTIVITY", 5, 5);
        LOG_ACTIVITY = r9;
        ELogType r11 = new ELogType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ELogType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ELogType.class);
    }

    private ELogType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ELogType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return LOG_ACTIVITY;
    L18:
        return LOG_EXPIRE;
    L20:
        return LOG_RECV;
    L22:
        return LOG_SEND;
    L24:
        return LOG_BUY;
    L26:
        return LOG_NONE;
    }

    public static ELogType valueOf(String r1) {
        return (ELogType) Enum.valueOf(ELogType.class, r1);
    }

    public static ELogType[] values() {
        return (ELogType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
