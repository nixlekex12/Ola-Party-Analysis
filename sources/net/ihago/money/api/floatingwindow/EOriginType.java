package net.ihago.money.api.floatingwindow;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EOriginType extends Enum<EOriginType> implements WireEnum {
    private static final /* synthetic */ EOriginType[] $VALUES = null;
    public static final ProtoAdapter<EOriginType> ADAPTER = null;
    public static final EOriginType EOriginTypeAct = null;
    public static final EOriginType EOriginTypeGame = null;
    public static final EOriginType EOriginTypeH5 = null;
    public static final EOriginType UNRECOGNIZED = null;
    private final int value;

    static {
        EOriginType r0 = new EOriginType("EOriginTypeAct", 0, 0);
        EOriginTypeAct = r0;
        EOriginType r1 = new EOriginType("EOriginTypeGame", 1, 1);
        EOriginTypeGame = r1;
        EOriginType r3 = new EOriginType("EOriginTypeH5", 2, 2);
        EOriginTypeH5 = r3;
        EOriginType r5 = new EOriginType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new EOriginType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(EOriginType.class);
    }

    private EOriginType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EOriginType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EOriginTypeH5;
    L12:
        return EOriginTypeGame;
    L14:
        return EOriginTypeAct;
    }

    public static EOriginType valueOf(String r1) {
        return (EOriginType) Enum.valueOf(EOriginType.class, r1);
    }

    public static EOriginType[] values() {
        return (EOriginType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
