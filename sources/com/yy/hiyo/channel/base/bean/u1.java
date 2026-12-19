package com.yy.hiyo.channel.base.bean;

import biz.SimpleCardInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class u1 {

    @NotNull
    public static final a f = null;
    private final int a;
    private final int b;

    @Nullable
    private final String c;

    @Nullable
    private final String d;

    @Nullable
    private final String e;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final u1 a(@NotNull SimpleCardInfo r8) {
            Intrinsics.checkNotNullParameter(r8, "info");
            Integer r1 = r8.card_type;
            Intrinsics.checkNotNullExpressionValue(r1, "info.card_type");
            int r2 = r1.intValue();
            Integer r3 = r8.level;
            Intrinsics.checkNotNullExpressionValue(r3, "info.level");
            return new u1(r2, r3.intValue(), r8.name, r8.fid, r8.sub_type);
        }

        @JvmStatic
        @Nullable
        public final u1 b(@NotNull String r11) {
            Intrinsics.checkNotNullParameter(r11, "jsonStr");
            JSONObject r2 = new JSONObject(r11);     // Catch: Exception -> L5
            return new u1(r2.optInt("card_type", 0), r2.optInt("level", 0), r2.optString("name", ""), r2.optString("fid", ""), r2.optString("sub_type"));
        L5:
            e = move-exception;
            com.yy.base.logger.m.c("SimpleCardInfo", "from json %s", e, new Object[]{r11});
            return null;
        }

        @JvmStatic
        @NotNull
        public final u1 c(@NotNull net.ihago.money.api.nobleprize.SimpleCardInfo r8) {
            Intrinsics.checkNotNullParameter(r8, "info");
            Integer r1 = r8.card_type;
            Intrinsics.checkNotNullExpressionValue(r1, "info.card_type");
            int r2 = r1.intValue();
            Integer r3 = r8.level;
            Intrinsics.checkNotNullExpressionValue(r3, "info.level");
            return new u1(r2, r3.intValue(), r8.name, r8.fid, r8.sub_type);
        }

        @JvmStatic
        @NotNull
        public final List<u1> d(@Nullable List<SimpleCardInfo> r4) {
            if (r4 != null) goto L4;
            r4 = kotlin.collections.r.m();
        L4:
            ArrayList r0 = new ArrayList(kotlin.collections.r.w(r4, 10));
            Iterator<T> r5 = r4.iterator();
        L6:
            if (r5.hasNext() == false) goto L8;
            SimpleCardInfo r1 = (SimpleCardInfo) r5.next();
            r0.add(u1.f.a(r1));
            goto L6
        L8:
            return r0;
        }
    }

    static {
        f = new a(null);
    }

    public u1(int r1, int r2, @Nullable String r3, @Nullable String r4, @Nullable String r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    @JvmStatic
    @NotNull
    public static final List<u1> a(@Nullable List<SimpleCardInfo> r1) {
        return f.d(r1);
    }

    public final int b() {
        return this.a;
    }

    @Nullable
    public final String c() {
        return this.d;
    }

    public final int d() {
        return this.b;
    }

    @Nullable
    public final String e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof u1) == true) goto L8;
        return false;
    L8:
        u1 r6 = (u1) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @Nullable
    public final String f() {
        return this.e;
    }

    public int hashCode() {
        int r0 = ((this.a * 31) + this.b) * 31;
        String r1 = this.c;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        String r5 = this.d;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r4 + r6) * 31;
        String r8 = this.e;
        if (r8 == null) goto L15;
        r2 = r8.hashCode();
    L15:
        return r7 + r2;
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "SimpleCardInfo(cardType=" + this.a + ", level=" + this.b + ", name=" + this.c + ", fid=" + this.d + ", subType=" + this.e + ')';
    }
}
