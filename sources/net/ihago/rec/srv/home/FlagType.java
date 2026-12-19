package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum FlagType extends Enum<FlagType> implements WireEnum {
    private static final /* synthetic */ FlagType[] $VALUES = null;
    public static final ProtoAdapter<FlagType> ADAPTER = null;
    public static final FlagType FlagTypeFix = null;
    public static final FlagType FlagTypeFull = null;
    public static final FlagType FlagTypeGray = null;
    public static final FlagType FlagTypeHot = null;
    public static final FlagType FlagTypeNew = null;
    public static final FlagType FlagTypeOffLine = null;
    public static final FlagType UNRECOGNIZED = null;
    private final int value;

    static {
        FlagType r0 = new FlagType("FlagTypeGray", 0, 0);
        FlagTypeGray = r0;
        FlagType r1 = new FlagType("FlagTypeFull", 1, 1);
        FlagTypeFull = r1;
        FlagType r3 = new FlagType("FlagTypeFix", 2, 2);
        FlagTypeFix = r3;
        FlagType r5 = new FlagType("FlagTypeNew", 3, 3);
        FlagTypeNew = r5;
        FlagType r7 = new FlagType("FlagTypeHot", 4, 4);
        FlagTypeHot = r7;
        FlagType r9 = new FlagType("FlagTypeOffLine", 5, 5);
        FlagTypeOffLine = r9;
        FlagType r11 = new FlagType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new FlagType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(FlagType.class);
    }

    private FlagType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static FlagType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return FlagTypeOffLine;
    L18:
        return FlagTypeHot;
    L20:
        return FlagTypeNew;
    L22:
        return FlagTypeFix;
    L24:
        return FlagTypeFull;
    L26:
        return FlagTypeGray;
    }

    public static FlagType valueOf(String r1) {
        return (FlagType) Enum.valueOf(FlagType.class, r1);
    }

    public static FlagType[] values() {
        return (FlagType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
