package com.yy.game.gamemodule.pkgame.tools;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final enum AvatarAlign extends Enum<AvatarAlign> {
    private static final /* synthetic */ AvatarAlign[] $VALUES = null;
    public static final AvatarAlign Center = null;

    @NotNull
    public static final a Companion = null;
    public static final AvatarAlign ContainerBottom = null;
    public static final AvatarAlign ContainerLeft = null;
    public static final AvatarAlign ContainerRight = null;
    public static final AvatarAlign ContainerTop = null;
    public static final AvatarAlign ContentBottom = null;
    public static final AvatarAlign ContentLeft = null;
    public static final AvatarAlign ContentRight = null;
    public static final AvatarAlign ContentTop = null;
    public static final AvatarAlign NONE = null;

    @NotNull
    private final String value;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final AvatarAlign a(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "value");
            AvatarAlign[] r0 = AvatarAlign.values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L8;
            AvatarAlign r3 = r0[r2];
            if (Intrinsics.c(r3.getValue(), r6) == true) goto L9;
            r2 = r2 + 1;
        L9:
            if (r3 == null) goto L11;
            return r3;
        L11:
            return AvatarAlign.NONE;
        L8:
            r3 = null;
            goto L9
        }
    }

    private static final /* synthetic */ AvatarAlign[] $values() {
        return new AvatarAlign[]{NONE, ContentTop, ContentBottom, ContainerTop, ContainerBottom, Center, ContentLeft, ContentRight, ContainerLeft, ContainerRight};
    }

    static {
        NONE = new AvatarAlign("NONE", 0, "none");
        ContentTop = new AvatarAlign("ContentTop", 1, "content_top");
        ContentBottom = new AvatarAlign("ContentBottom", 2, "content_bottom");
        ContainerTop = new AvatarAlign("ContainerTop", 3, "container_top");
        ContainerBottom = new AvatarAlign("ContainerBottom", 4, "container_bottom");
        Center = new AvatarAlign("Center", 5, "center");
        ContentLeft = new AvatarAlign("ContentLeft", 6, "content_left");
        ContentRight = new AvatarAlign("ContentRight", 7, "content_right");
        ContainerLeft = new AvatarAlign("ContainerLeft", 8, "container_left");
        ContainerRight = new AvatarAlign("ContainerRight", 9, "container_right");
        $VALUES = $values();
        Companion = new a(null);
    }

    private AvatarAlign(String r1, int r2, String r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AvatarAlign valueOf(String r1) {
        return (AvatarAlign) Enum.valueOf(AvatarAlign.class, r1);
    }

    public static AvatarAlign[] values() {
        return (AvatarAlign[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public final boolean isContentAlign() {
        if (this != ContentTop) goto L5;
    L14:
        return true;
    L5:
        if (this == ContentBottom) goto L14;
        if (this == ContentLeft) goto L14;
        if (this == ContentRight) goto L14;
        if (this == Center) goto L14;
        return false;
    }
}
