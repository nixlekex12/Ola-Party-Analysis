package net.ihago.bbs.srv.entity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum PostSecType extends Enum<PostSecType> implements WireEnum {
    private static final /* synthetic */ PostSecType[] $VALUES = null;
    public static final ProtoAdapter<PostSecType> ADAPTER = null;
    public static final PostSecType POST_SEC_CHANNEL_ACT = null;
    public static final PostSecType POST_SEC_FAMILY_PARTY = null;
    public static final PostSecType POST_SEC_TYPE_BANNER = null;
    public static final PostSecType POST_SEC_TYPE_IMAGES = null;
    public static final PostSecType POST_SEC_TYPE_NONE = null;
    public static final PostSecType POST_SEC_TYPE_SHARE = null;
    public static final PostSecType POST_SEC_TYPE_TEXT = null;
    public static final PostSecType POST_SEC_TYPE_VEDIO = null;
    public static final PostSecType POST_SEC_TYPE_VOICE = null;
    public static final PostSecType UNRECOGNIZED = null;
    private final int value;

    static {
        PostSecType r0 = new PostSecType("POST_SEC_TYPE_NONE", 0, 0);
        POST_SEC_TYPE_NONE = r0;
        PostSecType r1 = new PostSecType("POST_SEC_TYPE_TEXT", 1, 1);
        POST_SEC_TYPE_TEXT = r1;
        PostSecType r3 = new PostSecType("POST_SEC_TYPE_IMAGES", 2, 2);
        POST_SEC_TYPE_IMAGES = r3;
        PostSecType r5 = new PostSecType("POST_SEC_TYPE_VEDIO", 3, 3);
        POST_SEC_TYPE_VEDIO = r5;
        PostSecType r7 = new PostSecType("POST_SEC_TYPE_VOICE", 4, 4);
        POST_SEC_TYPE_VOICE = r7;
        PostSecType r9 = new PostSecType("POST_SEC_TYPE_SHARE", 5, 5);
        POST_SEC_TYPE_SHARE = r9;
        PostSecType r11 = new PostSecType("POST_SEC_TYPE_BANNER", 6, 7);
        POST_SEC_TYPE_BANNER = r11;
        PostSecType r13 = new PostSecType("POST_SEC_FAMILY_PARTY", 7, 10);
        POST_SEC_FAMILY_PARTY = r13;
        PostSecType r14 = new PostSecType("POST_SEC_CHANNEL_ACT", 8, 11);
        POST_SEC_CHANNEL_ACT = r14;
        PostSecType r8 = new PostSecType("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r8;
        $VALUES = new PostSecType[]{r0, r1, r3, r5, r7, r9, r11, r13, r14, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(PostSecType.class);
    }

    private PostSecType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PostSecType fromValue(int r1) {
        if (r1 == 0) goto L38;
        if (r1 == 1) goto L36;
        if (r1 == 2) goto L34;
        if (r1 == 3) goto L32;
        if (r1 == 4) goto L30;
        if (r1 == 5) goto L28;
        if (r1 == 7) goto L26;
        if (r1 == 10) goto L24;
        if (r1 == 11) goto L22;
        return UNRECOGNIZED;
    L22:
        return POST_SEC_CHANNEL_ACT;
    L24:
        return POST_SEC_FAMILY_PARTY;
    L26:
        return POST_SEC_TYPE_BANNER;
    L28:
        return POST_SEC_TYPE_SHARE;
    L30:
        return POST_SEC_TYPE_VOICE;
    L32:
        return POST_SEC_TYPE_VEDIO;
    L34:
        return POST_SEC_TYPE_IMAGES;
    L36:
        return POST_SEC_TYPE_TEXT;
    L38:
        return POST_SEC_TYPE_NONE;
    }

    public static PostSecType valueOf(String r1) {
        return (PostSecType) Enum.valueOf(PostSecType.class, r1);
    }

    public static PostSecType[] values() {
        return (PostSecType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
