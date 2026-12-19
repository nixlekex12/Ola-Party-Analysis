package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum TagType extends Enum<TagType> implements WireEnum {
    private static final /* synthetic */ TagType[] $VALUES = null;
    public static final ProtoAdapter<TagType> ADAPTER = null;
    public static final TagType TAG_TYPE_GAME = null;
    public static final TagType TAG_TYPE_KTV = null;
    public static final TagType TAG_TYPE_NEWCOMER = null;
    public static final TagType TAG_TYPE_NONE = null;
    public static final TagType TAG_TYPE_OFFICIAL = null;
    public static final TagType TAG_TYPE_UGC = null;
    public static final TagType UNRECOGNIZED = null;
    private final int value;

    static {
        TagType r0 = new TagType("TAG_TYPE_NONE", 0, 0);
        TAG_TYPE_NONE = r0;
        TagType r1 = new TagType("TAG_TYPE_OFFICIAL", 1, 1);
        TAG_TYPE_OFFICIAL = r1;
        TagType r3 = new TagType("TAG_TYPE_UGC", 2, 2);
        TAG_TYPE_UGC = r3;
        TagType r5 = new TagType("TAG_TYPE_KTV", 3, 3);
        TAG_TYPE_KTV = r5;
        TagType r7 = new TagType("TAG_TYPE_NEWCOMER", 4, 4);
        TAG_TYPE_NEWCOMER = r7;
        TagType r9 = new TagType("TAG_TYPE_GAME", 5, 5);
        TAG_TYPE_GAME = r9;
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
        return TAG_TYPE_GAME;
    L18:
        return TAG_TYPE_NEWCOMER;
    L20:
        return TAG_TYPE_KTV;
    L22:
        return TAG_TYPE_UGC;
    L24:
        return TAG_TYPE_OFFICIAL;
    L26:
        return TAG_TYPE_NONE;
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
