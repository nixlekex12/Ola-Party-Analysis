package net.ihago.money.api.broadcast;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ReplaceType extends Enum<ReplaceType> implements WireEnum {
    private static final /* synthetic */ ReplaceType[] $VALUES = null;
    public static final ProtoAdapter<ReplaceType> ADAPTER = null;
    public static final ReplaceType UNRECOGNIZED = null;
    public static final ReplaceType kTypeImgUrl = null;
    public static final ReplaceType kTypeNone = null;
    public static final ReplaceType kTypeTxt = null;
    private final int value;

    static {
        ReplaceType r0 = new ReplaceType("kTypeNone", 0, 0);
        kTypeNone = r0;
        ReplaceType r1 = new ReplaceType("kTypeTxt", 1, 1);
        kTypeTxt = r1;
        ReplaceType r3 = new ReplaceType("kTypeImgUrl", 2, 2);
        kTypeImgUrl = r3;
        ReplaceType r5 = new ReplaceType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ReplaceType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ReplaceType.class);
    }

    private ReplaceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ReplaceType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kTypeImgUrl;
    L12:
        return kTypeTxt;
    L14:
        return kTypeNone;
    }

    public static ReplaceType valueOf(String r1) {
        return (ReplaceType) Enum.valueOf(ReplaceType.class, r1);
    }

    public static ReplaceType[] values() {
        return (ReplaceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
