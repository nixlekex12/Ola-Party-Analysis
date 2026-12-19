package net.ihago.room.api.calculator;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EPlayType extends Enum<EPlayType> implements WireEnum {
    private static final /* synthetic */ EPlayType[] $VALUES = null;
    public static final ProtoAdapter<EPlayType> ADAPTER = null;
    public static final EPlayType PlayTypeCharm = null;
    public static final EPlayType PlayTypeNone = null;
    public static final EPlayType PlayTypeSendUsers = null;
    public static final EPlayType PlayTypeSpinAge = null;
    public static final EPlayType UNRECOGNIZED = null;
    private final int value;

    static {
        EPlayType r0 = new EPlayType("PlayTypeNone", 0, 0);
        PlayTypeNone = r0;
        EPlayType r1 = new EPlayType("PlayTypeCharm", 1, 1);
        PlayTypeCharm = r1;
        EPlayType r3 = new EPlayType("PlayTypeSendUsers", 2, 2);
        PlayTypeSendUsers = r3;
        EPlayType r5 = new EPlayType("PlayTypeSpinAge", 3, 3);
        PlayTypeSpinAge = r5;
        EPlayType r7 = new EPlayType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EPlayType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPlayType.class);
    }

    private EPlayType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPlayType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return PlayTypeSpinAge;
    L14:
        return PlayTypeSendUsers;
    L16:
        return PlayTypeCharm;
    L18:
        return PlayTypeNone;
    }

    public static EPlayType valueOf(String r1) {
        return (EPlayType) Enum.valueOf(EPlayType.class, r1);
    }

    public static EPlayType[] values() {
        return (EPlayType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
