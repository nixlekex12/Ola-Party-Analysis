package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERoomType extends Enum<ERoomType> implements WireEnum {
    private static final /* synthetic */ ERoomType[] $VALUES = null;
    public static final ProtoAdapter<ERoomType> ADAPTER = null;
    public static final ERoomType ERTGroup = null;
    public static final ERoomType ERTRoom = null;
    public static final ERoomType UNRECOGNIZED = null;
    private final int value;

    static {
        ERoomType r0 = new ERoomType("ERTRoom", 0, 0);
        ERTRoom = r0;
        ERoomType r1 = new ERoomType("ERTGroup", 1, 1);
        ERTGroup = r1;
        ERoomType r3 = new ERoomType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ERoomType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERoomType.class);
    }

    private ERoomType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERoomType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return ERTGroup;
    L10:
        return ERTRoom;
    }

    public static ERoomType valueOf(String r1) {
        return (ERoomType) Enum.valueOf(ERoomType.class, r1);
    }

    public static ERoomType[] values() {
        return (ERoomType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
