package net.ihago.channel.srv.csearch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EFilterType extends Enum<EFilterType> implements WireEnum {
    private static final /* synthetic */ EFilterType[] $VALUES = null;
    public static final ProtoAdapter<EFilterType> ADAPTER = null;
    public static final EFilterType FILTER_TYPE_NONE = null;
    public static final EFilterType FT_BASE = null;
    public static final EFilterType FT_CHAT = null;
    public static final EFilterType FT_FAMILY = null;
    public static final EFilterType UNRECOGNIZED = null;
    private final int value;

    static {
        EFilterType r0 = new EFilterType("FILTER_TYPE_NONE", 0, 0);
        FILTER_TYPE_NONE = r0;
        EFilterType r1 = new EFilterType("FT_BASE", 1, 1);
        FT_BASE = r1;
        EFilterType r3 = new EFilterType("FT_CHAT", 2, 2);
        FT_CHAT = r3;
        EFilterType r5 = new EFilterType("FT_FAMILY", 3, 3);
        FT_FAMILY = r5;
        EFilterType r7 = new EFilterType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EFilterType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EFilterType.class);
    }

    private EFilterType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EFilterType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return FT_FAMILY;
    L14:
        return FT_CHAT;
    L16:
        return FT_BASE;
    L18:
        return FILTER_TYPE_NONE;
    }

    public static EFilterType valueOf(String r1) {
        return (EFilterType) Enum.valueOf(EFilterType.class, r1);
    }

    public static EFilterType[] values() {
        return (EFilterType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
