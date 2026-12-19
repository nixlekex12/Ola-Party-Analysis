package net.ihago.money.api.familyparty;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ActType extends Enum<ActType> implements WireEnum {
    private static final /* synthetic */ ActType[] $VALUES = null;
    public static final ProtoAdapter<ActType> ADAPTER = null;
    public static final ActType ActTypeNone = null;
    public static final ActType ActTypeParty = null;
    public static final ActType UNRECOGNIZED = null;
    private final int value;

    static {
        ActType r0 = new ActType("ActTypeNone", 0, 0);
        ActTypeNone = r0;
        ActType r1 = new ActType("ActTypeParty", 1, 1);
        ActTypeParty = r1;
        ActType r3 = new ActType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ActType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ActType.class);
    }

    private ActType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ActType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return ActTypeParty;
    L10:
        return ActTypeNone;
    }

    public static ActType valueOf(String r1) {
        return (ActType) Enum.valueOf(ActType.class, r1);
    }

    public static ActType[] values() {
        return (ActType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
