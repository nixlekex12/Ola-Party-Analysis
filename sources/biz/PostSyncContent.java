package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum PostSyncContent extends Enum<PostSyncContent> implements WireEnum {
    private static final /* synthetic */ PostSyncContent[] $VALUES = null;
    public static final ProtoAdapter<PostSyncContent> ADAPTER = null;
    public static final PostSyncContent POST_SYNC_CONTENT_NONE = null;
    public static final PostSyncContent PSC_All = null;
    public static final PostSyncContent PSC_TAG = null;
    public static final PostSyncContent UNRECOGNIZED = null;
    private final int value;

    static {
        PostSyncContent r0 = new PostSyncContent("POST_SYNC_CONTENT_NONE", 0, 0);
        POST_SYNC_CONTENT_NONE = r0;
        PostSyncContent r1 = new PostSyncContent("PSC_All", 1, 1);
        PSC_All = r1;
        PostSyncContent r3 = new PostSyncContent("PSC_TAG", 2, 2);
        PSC_TAG = r3;
        PostSyncContent r5 = new PostSyncContent("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new PostSyncContent[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(PostSyncContent.class);
    }

    private PostSyncContent(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PostSyncContent fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return PSC_TAG;
    L12:
        return PSC_All;
    L14:
        return POST_SYNC_CONTENT_NONE;
    }

    public static PostSyncContent valueOf(String r1) {
        return (PostSyncContent) Enum.valueOf(PostSyncContent.class, r1);
    }

    public static PostSyncContent[] values() {
        return (PostSyncContent[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
