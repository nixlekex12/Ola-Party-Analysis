package net.ihago.channel.srv.themeroom;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TagType extends Enum<TagType> implements WireEnum {
    private static final /* synthetic */ TagType[] $VALUES = null;
    public static final ProtoAdapter<TagType> ADAPTER = null;
    public static final TagType TAG_TYPE_HOT = null;
    public static final TagType TAG_TYPE_NEW = null;
    public static final TagType TAG_TYPE_NONE = null;
    public static final TagType UNRECOGNIZED = null;
    private final int value;

    static {
        TagType r0 = new TagType("TAG_TYPE_NONE", 0, 0);
        TAG_TYPE_NONE = r0;
        TagType r1 = new TagType("TAG_TYPE_HOT", 1, 1);
        TAG_TYPE_HOT = r1;
        TagType r3 = new TagType("TAG_TYPE_NEW", 2, 2);
        TAG_TYPE_NEW = r3;
        TagType r5 = new TagType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new TagType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(TagType.class);
    }

    private TagType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TagType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return TAG_TYPE_NEW;
    L12:
        return TAG_TYPE_HOT;
    L14:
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
