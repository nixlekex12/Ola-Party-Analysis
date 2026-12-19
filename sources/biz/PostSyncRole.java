package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum PostSyncRole extends Enum<PostSyncRole> implements WireEnum {
    private static final /* synthetic */ PostSyncRole[] $VALUES = null;
    public static final ProtoAdapter<PostSyncRole> ADAPTER = null;
    public static final PostSyncRole POST_SYNC_ROLE_NONE = null;
    public static final PostSyncRole PSR_All = null;
    public static final PostSyncRole PSR_MASTER = null;
    public static final PostSyncRole PSR_OWNER = null;
    public static final PostSyncRole UNRECOGNIZED = null;
    private final int value;

    static {
        PostSyncRole r0 = new PostSyncRole("POST_SYNC_ROLE_NONE", 0, 0);
        POST_SYNC_ROLE_NONE = r0;
        PostSyncRole r1 = new PostSyncRole("PSR_All", 1, 1);
        PSR_All = r1;
        PostSyncRole r3 = new PostSyncRole("PSR_MASTER", 2, 2);
        PSR_MASTER = r3;
        PostSyncRole r5 = new PostSyncRole("PSR_OWNER", 3, 3);
        PSR_OWNER = r5;
        PostSyncRole r7 = new PostSyncRole("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new PostSyncRole[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(PostSyncRole.class);
    }

    private PostSyncRole(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PostSyncRole fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return PSR_OWNER;
    L14:
        return PSR_MASTER;
    L16:
        return PSR_All;
    L18:
        return POST_SYNC_ROLE_NONE;
    }

    public static PostSyncRole valueOf(String r1) {
        return (PostSyncRole) Enum.valueOf(PostSyncRole.class, r1);
    }

    public static PostSyncRole[] values() {
        return (PostSyncRole[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
