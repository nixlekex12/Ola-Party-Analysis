package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum PostOperRole extends Enum<PostOperRole> implements WireEnum {
    private static final /* synthetic */ PostOperRole[] $VALUES = null;
    public static final ProtoAdapter<PostOperRole> ADAPTER = null;
    public static final PostOperRole POR_MASTER = null;
    public static final PostOperRole POR_OWNER = null;
    public static final PostOperRole POST_OPER_ROLE_NONE = null;
    public static final PostOperRole UNRECOGNIZED = null;
    private final int value;

    static {
        PostOperRole r0 = new PostOperRole("POST_OPER_ROLE_NONE", 0, 0);
        POST_OPER_ROLE_NONE = r0;
        PostOperRole r1 = new PostOperRole("POR_MASTER", 1, 1);
        POR_MASTER = r1;
        PostOperRole r3 = new PostOperRole("POR_OWNER", 2, 2);
        POR_OWNER = r3;
        PostOperRole r5 = new PostOperRole("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PostOperRole[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PostOperRole.class);
    }

    private PostOperRole(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PostOperRole fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return POR_OWNER;
    L12:
        return POR_MASTER;
    L14:
        return POST_OPER_ROLE_NONE;
    }

    public static PostOperRole valueOf(String r1) {
        return (PostOperRole) Enum.valueOf(PostOperRole.class, r1);
    }

    public static PostOperRole[] values() {
        return (PostOperRole[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
