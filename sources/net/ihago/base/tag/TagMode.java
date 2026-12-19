package net.ihago.base.tag;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum TagMode extends Enum<TagMode> implements WireEnum {
    private static final /* synthetic */ TagMode[] $VALUES = null;
    public static final ProtoAdapter<TagMode> ADAPTER = null;
    public static final TagMode TAG_MODE_BIG_GROUP = null;
    public static final TagMode TAG_MODE_CHANNEL_GROUP = null;
    public static final TagMode TAG_MODE_CREATE_GROUP = null;
    public static final TagMode TAG_MODE_GAME_BANNER = null;
    public static final TagMode TAG_MODE_NONE = null;
    public static final TagMode TAG_MODE_RECC = null;
    public static final TagMode TAG_MODE_SELFIE = null;
    public static final TagMode TAG_MODE_VIDEO = null;
    public static final TagMode UNRECOGNIZED = null;
    private final int value;

    static {
        TagMode r0 = new TagMode("TAG_MODE_NONE", 0, 0);
        TAG_MODE_NONE = r0;
        TagMode r1 = new TagMode("TAG_MODE_VIDEO", 1, 1);
        TAG_MODE_VIDEO = r1;
        TagMode r3 = new TagMode("TAG_MODE_BIG_GROUP", 2, 2);
        TAG_MODE_BIG_GROUP = r3;
        TagMode r5 = new TagMode("TAG_MODE_CHANNEL_GROUP", 3, 4);
        TAG_MODE_CHANNEL_GROUP = r5;
        TagMode r7 = new TagMode("TAG_MODE_RECC", 4, 8);
        TAG_MODE_RECC = r7;
        TagMode r10 = new TagMode("TAG_MODE_CREATE_GROUP", 5, 16);
        TAG_MODE_CREATE_GROUP = r10;
        TagMode r12 = new TagMode("TAG_MODE_SELFIE", 6, 32);
        TAG_MODE_SELFIE = r12;
        TagMode r13 = new TagMode("TAG_MODE_GAME_BANNER", 7, 64);
        TAG_MODE_GAME_BANNER = r13;
        TagMode r9 = new TagMode("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r9;
        $VALUES = new TagMode[]{r0, r1, r3, r5, r7, r10, r12, r13, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(TagMode.class);
    }

    private TagMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TagMode fromValue(int r1) {
        if (r1 == 0) goto L34;
        if (r1 == 1) goto L32;
        if (r1 == 2) goto L30;
        if (r1 == 4) goto L28;
        if (r1 == 8) goto L26;
        if (r1 == 16) goto L24;
        if (r1 == 32) goto L22;
        if (r1 == 64) goto L20;
        return UNRECOGNIZED;
    L20:
        return TAG_MODE_GAME_BANNER;
    L22:
        return TAG_MODE_SELFIE;
    L24:
        return TAG_MODE_CREATE_GROUP;
    L26:
        return TAG_MODE_RECC;
    L28:
        return TAG_MODE_CHANNEL_GROUP;
    L30:
        return TAG_MODE_BIG_GROUP;
    L32:
        return TAG_MODE_VIDEO;
    L34:
        return TAG_MODE_NONE;
    }

    public static TagMode valueOf(String r1) {
        return (TagMode) Enum.valueOf(TagMode.class, r1);
    }

    public static TagMode[] values() {
        return (TagMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
