package net.ihago.room.api.relationchainrrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERoomSourceType extends Enum<ERoomSourceType> implements WireEnum {
    private static final /* synthetic */ ERoomSourceType[] $VALUES = null;
    public static final ProtoAdapter<ERoomSourceType> ADAPTER = null;
    public static final ERoomSourceType ERST_HOMELAND = null;
    public static final ERoomSourceType ERST_NONE = null;
    public static final ERoomSourceType UNRECOGNIZED = null;
    private final int value;

    static {
        ERoomSourceType r0 = new ERoomSourceType("ERST_NONE", 0, 0);
        ERST_NONE = r0;
        ERoomSourceType r1 = new ERoomSourceType("ERST_HOMELAND", 1, 1);
        ERST_HOMELAND = r1;
        ERoomSourceType r3 = new ERoomSourceType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ERoomSourceType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERoomSourceType.class);
    }

    private ERoomSourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERoomSourceType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return ERST_HOMELAND;
    L10:
        return ERST_NONE;
    }

    public static ERoomSourceType valueOf(String r1) {
        return (ERoomSourceType) Enum.valueOf(ERoomSourceType.class, r1);
    }

    public static ERoomSourceType[] values() {
        return (ERoomSourceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
