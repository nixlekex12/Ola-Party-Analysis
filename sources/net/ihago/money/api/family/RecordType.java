package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RecordType extends Enum<RecordType> implements WireEnum {
    private static final /* synthetic */ RecordType[] $VALUES = null;
    public static final ProtoAdapter<RecordType> ADAPTER = null;
    public static final RecordType RECORD_IN = null;
    public static final RecordType RECORD_NONE = null;
    public static final RecordType RECORD_OUT = null;
    public static final RecordType UNRECOGNIZED = null;
    private final int value;

    static {
        RecordType r0 = new RecordType("RECORD_NONE", 0, 0);
        RECORD_NONE = r0;
        RecordType r1 = new RecordType("RECORD_IN", 1, 1);
        RECORD_IN = r1;
        RecordType r3 = new RecordType("RECORD_OUT", 2, 2);
        RECORD_OUT = r3;
        RecordType r5 = new RecordType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RecordType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RecordType.class);
    }

    private RecordType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RecordType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return RECORD_OUT;
    L12:
        return RECORD_IN;
    L14:
        return RECORD_NONE;
    }

    public static RecordType valueOf(String r1) {
        return (RecordType) Enum.valueOf(RecordType.class, r1);
    }

    public static RecordType[] values() {
        return (RecordType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
