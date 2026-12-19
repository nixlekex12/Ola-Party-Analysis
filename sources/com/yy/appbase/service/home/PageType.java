package com.yy.appbase.service.home;

import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final enum PageType extends Enum<PageType> {
    private static final /* synthetic */ PageType[] $VALUES = null;
    public static final PageType CHAT = null;

    @NotNull
    public static final a Companion = null;
    public static final PageType DISCOVERY = null;
    public static final PageType MINE = null;
    public static final PageType NONE = null;
    public static final PageType PLAY = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final /* synthetic */ PageType[] $values() {
        return new PageType[]{NONE, PLAY, DISCOVERY, CHAT, MINE};
    }

    static {
        NONE = new PageType("NONE", 0);
        PLAY = new PageType("PLAY", 1);
        DISCOVERY = new PageType("DISCOVERY", 2);
        CHAT = new PageType("CHAT", 3);
        MINE = new PageType("MINE", 4);
        $VALUES = $values();
        Companion = new a(null);
    }

    private PageType(String r1, int r2) {
        super(r1, r2);
    }

    public static PageType valueOf(String r1) {
        return (PageType) Enum.valueOf(PageType.class, r1);
    }

    public static PageType[] values() {
        return (PageType[]) $VALUES.clone();
    }
}
