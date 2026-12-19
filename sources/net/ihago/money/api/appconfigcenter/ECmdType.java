package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECmdType extends Enum<ECmdType> implements WireEnum {
    private static final /* synthetic */ ECmdType[] $VALUES = null;
    public static final ProtoAdapter<ECmdType> ADAPTER = null;
    public static final ECmdType CMD_NONE = null;
    public static final ECmdType CMD_SET_CHANNEL = null;
    public static final ECmdType UNRECOGNIZED = null;
    private final int value;

    static {
        ECmdType r0 = new ECmdType("CMD_NONE", 0, 0);
        CMD_NONE = r0;
        ECmdType r1 = new ECmdType("CMD_SET_CHANNEL", 1, 1);
        CMD_SET_CHANNEL = r1;
        ECmdType r3 = new ECmdType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ECmdType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECmdType.class);
    }

    private ECmdType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECmdType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return CMD_SET_CHANNEL;
    L10:
        return CMD_NONE;
    }

    public static ECmdType valueOf(String r1) {
        return (ECmdType) Enum.valueOf(ECmdType.class, r1);
    }

    public static ECmdType[] values() {
        return (ECmdType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
