package com.yy.hiyo.channel.base.bean.fansgroup;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.fans_club.StarBadgeConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    @NotNull
    public static final a e = null;
    private final int a;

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
        public final d a(@NotNull StarBadgeConf r6) {
            Intrinsics.checkNotNullParameter(r6, "config");
            Integer r1 = r6.lv;
            Intrinsics.checkNotNullExpressionValue(r1, "config.lv");
            int r2 = r1.intValue();
            String r3 = r6.icon_url;
            Intrinsics.checkNotNullExpressionValue(r3, "config.icon_url");
            String r4 = r6.font_color;
            Intrinsics.checkNotNullExpressionValue(r4, "config.font_color");
            String r7 = r6.bg_img_url;
            Intrinsics.checkNotNullExpressionValue(r7, "config.bg_img_url");
            return new d(r2, r3, r4, r7);
        }
    }

    static {
        e = new a(null);
    }

    public d(int r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "iconImg");
        Intrinsics.checkNotNullParameter(r4, "fontColor");
        Intrinsics.checkNotNullParameter(r5, "bgImg");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof d) == true) goto L8;
        return false;
    L8:
        d r6 = (d) r5;
        if (this.a == r6.a) goto L12;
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

    public int hashCode() {
        return (((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "FansStarBadgeConfig(level=" + this.a + ", iconImg=" + this.b + ", fontColor=" + this.c + ", bgImg=" + this.d + ')';
    }
}
