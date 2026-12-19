package net.ihago.ymicro.srv.fmgrowup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum OfficialExamineType extends Enum<OfficialExamineType> implements WireEnum {
    private static final /* synthetic */ OfficialExamineType[] $VALUES = null;
    public static final ProtoAdapter<OfficialExamineType> ADAPTER = null;
    public static final OfficialExamineType EXAMINE_NONE = null;
    public static final OfficialExamineType EXAMINE_PASS = null;
    public static final OfficialExamineType EXAMINE_RUFUSE = null;
    public static final OfficialExamineType UNRECOGNIZED = null;
    private final int value;

    static {
        OfficialExamineType r0 = new OfficialExamineType("EXAMINE_NONE", 0, 0);
        EXAMINE_NONE = r0;
        OfficialExamineType r1 = new OfficialExamineType("EXAMINE_PASS", 1, 1);
        EXAMINE_PASS = r1;
        OfficialExamineType r3 = new OfficialExamineType("EXAMINE_RUFUSE", 2, 2);
        EXAMINE_RUFUSE = r3;
        OfficialExamineType r5 = new OfficialExamineType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new OfficialExamineType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(OfficialExamineType.class);
    }

    private OfficialExamineType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static OfficialExamineType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return EXAMINE_RUFUSE;
    L12:
        return EXAMINE_PASS;
    L14:
        return EXAMINE_NONE;
    }

    public static OfficialExamineType valueOf(String r1) {
        return (OfficialExamineType) Enum.valueOf(OfficialExamineType.class, r1);
    }

    public static OfficialExamineType[] values() {
        return (OfficialExamineType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
