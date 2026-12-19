package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum CollectedGameOperEnum extends Enum<CollectedGameOperEnum> implements WireEnum {
    private static final /* synthetic */ CollectedGameOperEnum[] $VALUES = null;
    public static final ProtoAdapter<CollectedGameOperEnum> ADAPTER = null;
    public static final CollectedGameOperEnum OPER_ADD = null;
    public static final CollectedGameOperEnum OPER_DEL = null;
    public static final CollectedGameOperEnum OPER_NONE = null;
    public static final CollectedGameOperEnum UNRECOGNIZED = null;
    private final int value;

    static {
        CollectedGameOperEnum r0 = new CollectedGameOperEnum("OPER_NONE", 0, 0);
        OPER_NONE = r0;
        CollectedGameOperEnum r1 = new CollectedGameOperEnum("OPER_ADD", 1, 1);
        OPER_ADD = r1;
        CollectedGameOperEnum r3 = new CollectedGameOperEnum("OPER_DEL", 2, 2);
        OPER_DEL = r3;
        CollectedGameOperEnum r5 = new CollectedGameOperEnum("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new CollectedGameOperEnum[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(CollectedGameOperEnum.class);
    }

    private CollectedGameOperEnum(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CollectedGameOperEnum fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return OPER_DEL;
    L12:
        return OPER_ADD;
    L14:
        return OPER_NONE;
    }

    public static CollectedGameOperEnum valueOf(String r1) {
        return (CollectedGameOperEnum) Enum.valueOf(CollectedGameOperEnum.class, r1);
    }

    public static CollectedGameOperEnum[] values() {
        return (CollectedGameOperEnum[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
