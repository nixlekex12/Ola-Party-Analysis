package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EFromSource extends Enum<EFromSource> implements WireEnum {
    private static final /* synthetic */ EFromSource[] $VALUES = null;
    public static final ProtoAdapter<EFromSource> ADAPTER = null;
    public static final EFromSource EDefault = null;
    public static final EFromSource ESearch = null;
    public static final EFromSource UNRECOGNIZED = null;
    private final int value;

    static {
        EFromSource r0 = new EFromSource("EDefault", 0, 0);
        EDefault = r0;
        EFromSource r1 = new EFromSource("ESearch", 1, 1);
        ESearch = r1;
        EFromSource r3 = new EFromSource("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EFromSource[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EFromSource.class);
    }

    private EFromSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EFromSource fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return ESearch;
    L10:
        return EDefault;
    }

    public static EFromSource valueOf(String r1) {
        return (EFromSource) Enum.valueOf(EFromSource.class, r1);
    }

    public static EFromSource[] values() {
        return (EFromSource[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
