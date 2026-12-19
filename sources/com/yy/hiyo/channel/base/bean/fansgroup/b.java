package com.yy.hiyo.channel.base.bean.fansgroup;

import com.yy.base.utils.i;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.fans_club.BadgeConfigRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final a e = null;
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final int[] c;

    @NotNull
    private final String d;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b a(@NotNull BadgeConfigRsp.BadgeConf r6) {
            Intrinsics.checkNotNullParameter(r6, "config");
            int[] r0 = new int[2];
            List<String> r1 = r6.bg_color;
            Intrinsics.checkNotNullExpressionValue(r1, "config.bg_color");
            Iterator<T> r2 = r1.iterator();
            int r3 = 0;
        L4:
            if (r2.hasNext() == false) goto L9;
            Object r4 = r2.next();
            int r5 = r3 + 1;
            if (r3 >= 0) goto L8;
            r.v();
        L8:
            r0[r3] = i.e((String) r4);
            r3 = r5;
            goto L4
        L9:
            Integer r7 = r6.lv;
            Intrinsics.checkNotNullExpressionValue(r7, "config.lv");
            int r8 = r7.intValue();
            String r9 = r6.icon_url;
            Intrinsics.checkNotNullExpressionValue(r9, "config.icon_url");
            String r10 = r6.font_color;
            Intrinsics.checkNotNullExpressionValue(r10, "config.font_color");
            return new b(r8, r9, r0, r10);
        }
    }

    static {
        e = new a(null);
    }

    public b(int r2, @NotNull String r3, @NotNull int[] r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "iconImg");
        Intrinsics.checkNotNullParameter(r4, "gradientColor");
        Intrinsics.checkNotNullParameter(r5, "levelColor");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final int[] a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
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
        return (((((this.a * 31) + this.b.hashCode()) * 31) + Arrays.hashCode(this.c)) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "FansBadgeConfig(level=" + this.a + ", iconImg=" + this.b + ", gradientColor=" + Arrays.toString(this.c) + ", levelColor=" + this.d + ')';
    }
}
