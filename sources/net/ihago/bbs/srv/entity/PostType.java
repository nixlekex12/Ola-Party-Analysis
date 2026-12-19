package net.ihago.bbs.srv.entity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum PostType extends Enum<PostType> implements WireEnum {
    private static final /* synthetic */ PostType[] $VALUES = null;
    public static final ProtoAdapter<PostType> ADAPTER = null;
    public static final PostType POST_TYPE_COMMENT = null;
    public static final PostType POST_TYPE_NONE = null;
    public static final PostType POST_TYPE_REPLY = null;
    public static final PostType POST_TYPE_REPLY_REPLY = null;
    public static final PostType POST_TYPE_ROOT = null;
    public static final PostType UNRECOGNIZED = null;
    private final int value;

    static {
        PostType r0 = new PostType("POST_TYPE_NONE", 0, 0);
        POST_TYPE_NONE = r0;
        PostType r1 = new PostType("POST_TYPE_ROOT", 1, 1);
        POST_TYPE_ROOT = r1;
        PostType r3 = new PostType("POST_TYPE_COMMENT", 2, 2);
        POST_TYPE_COMMENT = r3;
        PostType r5 = new PostType("POST_TYPE_REPLY", 3, 3);
        POST_TYPE_REPLY = r5;
        PostType r7 = new PostType("POST_TYPE_REPLY_REPLY", 4, 4);
        POST_TYPE_REPLY_REPLY = r7;
        PostType r9 = new PostType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new PostType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(PostType.class);
    }

    private PostType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PostType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return POST_TYPE_REPLY_REPLY;
    L16:
        return POST_TYPE_REPLY;
    L18:
        return POST_TYPE_COMMENT;
    L20:
        return POST_TYPE_ROOT;
    L22:
        return POST_TYPE_NONE;
    }

    public static PostType valueOf(String r1) {
        return (PostType) Enum.valueOf(PostType.class, r1);
    }

    public static PostType[] values() {
        return (PostType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
