package net.ihago.money.api.matchpoint;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ENotifyType extends Enum<ENotifyType> implements WireEnum {
    private static final /* synthetic */ ENotifyType[] $VALUES = null;
    public static final ProtoAdapter<ENotifyType> ADAPTER = null;
    public static final ENotifyType NOTIFY_NONE = null;
    public static final ENotifyType NOTIFY_POINT_STATUS = null;
    public static final ENotifyType NOTIFY_RAIN = null;
    public static final ENotifyType UNRECOGNIZED = null;
    private final int value;

    static {
        ENotifyType r0 = new ENotifyType("NOTIFY_NONE", 0, 0);
        NOTIFY_NONE = r0;
        ENotifyType r1 = new ENotifyType("NOTIFY_RAIN", 1, 1);
        NOTIFY_RAIN = r1;
        ENotifyType r3 = new ENotifyType("NOTIFY_POINT_STATUS", 2, 2);
        NOTIFY_POINT_STATUS = r3;
        ENotifyType r5 = new ENotifyType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ENotifyType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ENotifyType.class);
    }

    private ENotifyType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ENotifyType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return NOTIFY_POINT_STATUS;
    L12:
        return NOTIFY_RAIN;
    L14:
        return NOTIFY_NONE;
    }

    public static ENotifyType valueOf(String r1) {
        return (ENotifyType) Enum.valueOf(ENotifyType.class, r1);
    }

    public static ENotifyType[] values() {
        return (ENotifyType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
