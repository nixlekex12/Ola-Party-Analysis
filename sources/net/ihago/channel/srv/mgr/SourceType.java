package net.ihago.channel.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SourceType extends Enum<SourceType> implements WireEnum {
    private static final /* synthetic */ SourceType[] $VALUES = null;
    public static final ProtoAdapter<SourceType> ADAPTER = null;
    public static final SourceType DynamicTypeMp4 = null;
    public static final SourceType DynamicTypeStatic = null;
    public static final SourceType DynamicTypeSvga = null;
    public static final SourceType UNRECOGNIZED = null;
    private final int value;

    static {
        SourceType r0 = new SourceType("DynamicTypeStatic", 0, 0);
        DynamicTypeStatic = r0;
        SourceType r1 = new SourceType("DynamicTypeSvga", 1, 1);
        DynamicTypeSvga = r1;
        SourceType r3 = new SourceType("DynamicTypeMp4", 2, 2);
        DynamicTypeMp4 = r3;
        SourceType r5 = new SourceType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new SourceType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(SourceType.class);
    }

    private SourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SourceType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return DynamicTypeMp4;
    L12:
        return DynamicTypeSvga;
    L14:
        return DynamicTypeStatic;
    }

    public static SourceType valueOf(String r1) {
        return (SourceType) Enum.valueOf(SourceType.class, r1);
    }

    public static SourceType[] values() {
        return (SourceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
