package com.yy.im.module.room.post;

/* JADX INFO: loaded from: classes9.dex */
public final enum PostItemVersion extends Enum<PostItemVersion> {
    private static final /* synthetic */ PostItemVersion[] $VALUES = null;
    public static final PostItemVersion V1 = null;
    public static final PostItemVersion V2 = null;

    private static final /* synthetic */ PostItemVersion[] $values() {
        return new PostItemVersion[]{V1, V2};
    }

    static {
        V1 = new PostItemVersion("V1", 0);
        V2 = new PostItemVersion("V2", 1);
        $VALUES = $values();
    }

    private PostItemVersion(String r1, int r2) {
        super(r1, r2);
    }

    public static PostItemVersion valueOf(String r1) {
        return (PostItemVersion) Enum.valueOf(PostItemVersion.class, r1);
    }

    public static PostItemVersion[] values() {
        return (PostItemVersion[]) $VALUES.clone();
    }
}
