package com.yy.hiyo.bbs.base;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final enum PostDefine$PublishType extends Enum<PostDefine$PublishType> {
    private static final /* synthetic */ PostDefine$PublishType[] $VALUES = null;
    public static final PostDefine$PublishType ALL = null;

    @NotNull
    public static final a Companion = null;
    public static final PostDefine$PublishType IMG = null;
    public static final PostDefine$PublishType TEXT = null;
    public static final PostDefine$PublishType VIDEO = null;

    @NotNull
    private final String type;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final PostDefine$PublishType a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "type");
            PostDefine$PublishType r0 = PostDefine$PublishType.TEXT;
            if (Intrinsics.c(r3, r0.getType()) == true) goto L13;
            PostDefine$PublishType r1 = PostDefine$PublishType.IMG;
            if (Intrinsics.c(r3, r1.getType()) == true) goto L14;
            PostDefine$PublishType r2 = PostDefine$PublishType.VIDEO;
            if (Intrinsics.c(r3, r2.getType()) == false) goto L12;
            return r2;
        L12:
            return PostDefine$PublishType.ALL;
        L14:
            return r1;
        L13:
            return r0;
        }
    }

    private static final /* synthetic */ PostDefine$PublishType[] $values() {
        return new PostDefine$PublishType[]{TEXT, IMG, VIDEO, ALL};
    }

    static {
        TEXT = new PostDefine$PublishType("TEXT", 0, "text");
        IMG = new PostDefine$PublishType("IMG", 1, "img");
        VIDEO = new PostDefine$PublishType("VIDEO", 2, "video");
        ALL = new PostDefine$PublishType("ALL", 3, "all");
        $VALUES = $values();
        Companion = new a(null);
    }

    private PostDefine$PublishType(String r1, int r2, String r3) {
        super(r1, r2);
        this.type = r3;
    }

    public static PostDefine$PublishType valueOf(String r1) {
        return (PostDefine$PublishType) Enum.valueOf(PostDefine$PublishType.class, r1);
    }

    public static PostDefine$PublishType[] values() {
        return (PostDefine$PublishType[]) $VALUES.clone();
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
