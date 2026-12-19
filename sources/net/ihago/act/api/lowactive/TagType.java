package net.ihago.act.api.lowactive;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum TagType extends Enum<TagType> implements WireEnum {
    private static final /* synthetic */ TagType[] $VALUES = null;
    public static final ProtoAdapter<TagType> ADAPTER = null;
    public static final TagType TT_Address = null;
    public static final TagType TT_BirthDay = null;
    public static final TagType TT_Game = null;
    public static final TagType TT_IceBreak = null;
    public static final TagType TT_Star = null;
    public static final TagType TT_UInfo = null;
    public static final TagType UNRECOGNIZED = null;
    private final int value;

    static {
        TagType r0 = new TagType("TT_IceBreak", 0, 0);
        TT_IceBreak = r0;
        TagType r1 = new TagType("TT_UInfo", 1, 1);
        TT_UInfo = r1;
        TagType r3 = new TagType("TT_BirthDay", 2, 2);
        TT_BirthDay = r3;
        TagType r5 = new TagType("TT_Star", 3, 3);
        TT_Star = r5;
        TagType r7 = new TagType("TT_Address", 4, 4);
        TT_Address = r7;
        TagType r9 = new TagType("TT_Game", 5, 5);
        TT_Game = r9;
        TagType r11 = new TagType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new TagType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(TagType.class);
    }

    private TagType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TagType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return TT_Game;
    L18:
        return TT_Address;
    L20:
        return TT_Star;
    L22:
        return TT_BirthDay;
    L24:
        return TT_UInfo;
    L26:
        return TT_IceBreak;
    }

    public static TagType valueOf(String r1) {
        return (TagType) Enum.valueOf(TagType.class, r1);
    }

    public static TagType[] values() {
        return (TagType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
