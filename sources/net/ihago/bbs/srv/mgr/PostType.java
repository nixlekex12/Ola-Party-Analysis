package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum PostType extends Enum<PostType> implements WireEnum {
    private static final /* synthetic */ PostType[] $VALUES = null;
    public static final ProtoAdapter<PostType> ADAPTER = null;
    public static final PostType KTV = null;
    public static final PostType Normal = null;
    public static final PostType UNRECOGNIZED = null;
    private final int value;

    static {
        PostType r0 = new PostType("Normal", 0, 0);
        Normal = r0;
        PostType r1 = new PostType("KTV", 1, 1);
        KTV = r1;
        PostType r3 = new PostType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new PostType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(PostType.class);
    }

    private PostType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PostType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return KTV;
    L10:
        return Normal;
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
