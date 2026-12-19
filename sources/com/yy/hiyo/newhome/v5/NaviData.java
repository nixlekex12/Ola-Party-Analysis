package com.yy.hiyo.newhome.v5;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class NaviData {

    @NotNull
    public static final a e = null;

    @NotNull
    private static final List<Pair<HomeNaviType, String>> f = null;

    @NotNull
    private static final kotlin.j<List<NaviItemV5>> g = null;

    @NotNull
    private static final kotlin.j<Map<HomeNaviType, NaviItemV5>> h = null;

    @NotNull
    private final List<NaviItemV5> a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final Map<HomeNaviType, NaviItemV5> a() {
            return (Map) NaviData.a().getValue();
        }

        @NotNull
        public final List<NaviItemV5> b() {
            return (List) NaviData.b().getValue();
        }

        @NotNull
        public final List<Pair<HomeNaviType, String>> c() {
            return NaviData.c();
        }
    }

    static {
        e = new a(null);
        f = r.p(new Pair[]{new Pair(HomeNaviType.CHANNEL, "new_nav_channel.svga"), new Pair(HomeNaviType.GAME, "new_nav_game.svga"), new Pair(HomeNaviType.DISCOVER, "new_nav_square.svga"), new Pair(HomeNaviType.CHAT, "new_nav_chat.svga"), new Pair(HomeNaviType.ME, "new_nav_me.svga")});
        g = kotlin.k.b(NaviData$Companion$DEFAULT_NAVI$2.INSTANCE);
        h = kotlin.k.b(NaviData$Companion$DEFAULT_MAP$2.INSTANCE);
    }

    public NaviData() {
        this(null, null, null, null, 15, null);
    }

    public NaviData(@NotNull List<NaviItemV5> r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "items");
        Intrinsics.checkNotNullParameter(r3, "logoUrl");
        Intrinsics.checkNotNullParameter(r4, "createChannelIcon");
        Intrinsics.checkNotNullParameter(r5, "barBgUrl");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ NaviData(List r2, String r3, String r4, String r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = e.b();
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = "";
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = "";
    L12:
        if ((r6 & 8) == 0) goto L14;
        r5 = "";
    L14:
        this(r2, r3, r4, r5);
    }

    public static final /* synthetic */ kotlin.j a() {
        return h;
    }

    public static final /* synthetic */ kotlin.j b() {
        return g;
    }

    public static final /* synthetic */ List c() {
        return f;
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof NaviData) == true) goto L8;
        return false;
    L8:
        NaviData r6 = (NaviData) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final List<NaviItemV5> f() {
        return this.a;
    }

    @NotNull
    public final String g() {
        return this.b;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "NaviData(items=" + this.a + ", logoUrl=" + this.b + ", createChannelIcon=" + this.c + ", barBgUrl=" + this.d + ')';
    }
}
