package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ClassifyValueType extends Enum<ClassifyValueType> implements WireEnum {
    private static final /* synthetic */ ClassifyValueType[] $VALUES = null;
    public static final ProtoAdapter<ClassifyValueType> ADAPTER = null;
    public static final ClassifyValueType ClassifyValueTYpeNone = null;
    public static final ClassifyValueType ClassifyValueTypeCount = null;
    public static final ClassifyValueType ClassifyValueTypeDuration = null;
    public static final ClassifyValueType ClassifyValueTypeDurationAndCount = null;
    public static final ClassifyValueType UNRECOGNIZED = null;
    private final int value;

    static {
        ClassifyValueType r0 = new ClassifyValueType("ClassifyValueTYpeNone", 0, 0);
        ClassifyValueTYpeNone = r0;
        ClassifyValueType r1 = new ClassifyValueType("ClassifyValueTypeCount", 1, 1);
        ClassifyValueTypeCount = r1;
        ClassifyValueType r3 = new ClassifyValueType("ClassifyValueTypeDuration", 2, 2);
        ClassifyValueTypeDuration = r3;
        ClassifyValueType r5 = new ClassifyValueType("ClassifyValueTypeDurationAndCount", 3, 3);
        ClassifyValueTypeDurationAndCount = r5;
        ClassifyValueType r7 = new ClassifyValueType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ClassifyValueType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ClassifyValueType.class);
    }

    private ClassifyValueType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ClassifyValueType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ClassifyValueTypeDurationAndCount;
    L14:
        return ClassifyValueTypeDuration;
    L16:
        return ClassifyValueTypeCount;
    L18:
        return ClassifyValueTYpeNone;
    }

    public static ClassifyValueType valueOf(String r1) {
        return (ClassifyValueType) Enum.valueOf(ClassifyValueType.class, r1);
    }

    public static ClassifyValueType[] values() {
        return (ClassifyValueType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
