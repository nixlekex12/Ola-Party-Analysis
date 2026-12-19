package com.yy.hiyo.game.utils;

import android.text.TextUtils;
import com.yy.base.utils.p1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final String b = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final b b(String r12) {
            if (r12 != null) goto L4;
            return null;
        L4:
            if (new Regex("\\d{1,}.\\d{1,}.\\d{1,}\\D*").matches(r12) == false) goto L9;
            b r0 = new b();
            int r1 = h.h0(r12, d.a(), 0, false, 6, null);
            String r2 = r12.substring(0, r1);
            Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String…ing(startIndex, endIndex)");
            Integer r3 = Integer.valueOf(r2);
            Intrinsics.checkNotNullExpressionValue(r3, "valueOf(version.substring(prevPos, dotPos))");
            r0.b(r3.intValue());
            int r4 = r1 + 1;
            int r5 = h.h0(r12, d.a(), r4, false, 4, null);
            String r6 = r12.substring(r4, r5);
            Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String…ing(startIndex, endIndex)");
            Integer r7 = Integer.valueOf(r6);
            Intrinsics.checkNotNullExpressionValue(r7, "valueOf(version.substring(prevPos, dotPos))");
            r0.c(r7.intValue());
            String r13 = r12.substring(r5 + 1);
            Intrinsics.checkNotNullExpressionValue(r13, "this as java.lang.String).substring(startIndex)");
            Integer r14 = Integer.valueOf(new Regex("\\D*").replace(r13, ""));
            Intrinsics.checkNotNullExpressionValue(r14, "valueOf(version.substrin…ce(\"\\\\D*\".toRegex(), \"\"))");
            r0.a(r14.intValue());
            return r0;
        L9:
            return null;
        }

        public final int a(@Nullable String r10) {
            b r11 = b(r10);
            if (r11 == null) goto L25;
            int[] r12 = r11.d();
            if (r12 != null) goto L8;
            return 0;
        L8:
            if (r12.length != 3) goto L26;
            int r1 = r12[0];
            String r2 = "%d";
            if (r1 <= 9) goto L12;
            String r5 = "%d";
        L13:
            String r3 = p1.p(r5, new Object[]{Integer.valueOf(r1)});
            int r6 = r12[1];
            if (r6 <= 9) goto L16;
            String r7 = "%d";
        L17:
            String r8 = p1.p(r7, new Object[]{Integer.valueOf(r6)});
            int r13 = r12[2];
            if (r13 > 9) goto L21;
            r2 = "0%d";
        L21:
            String r14 = r3 + r8 + p1.p(r2, new Object[]{Integer.valueOf(r13)});
            if (TextUtils.isEmpty(r14) == false) goto L24;
            return 0;
        L24:
            return p1.N(r14);
        L16:
            r7 = "0%d";
            goto L17
        L12:
            r5 = "0%d";
            goto L13
        L26:
            return 0;
        L25:
            return 0;
        }
    }

    public static final class b {
        private int a;
        private int b;
        private int c;

        public b() {
        }

        public final void a(int r1) {
            this.c = r1;
        }

        public final void b(int r1) {
            this.a = r1;
        }

        public final void c(int r1) {
            this.b = r1;
        }

        @NotNull
        public final int[] d() {
            return new int[]{this.a, this.b, this.c};
        }

        public boolean equals(@Nullable Object r4) {
            if (r4 != null) goto L5;
            return false;
        L5:
            b r5 = (b) r4;
            if (this.a == r5.a) goto L8;
            return false;
        L8:
            if (this.b == r5.b) goto L10;
            return false;
        L10:
            if (this.c != r5.c) goto L15;
            return true;
        L15:
            return false;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.c;
        }

        @NotNull
        public String toString() {
            String r0 = p1.p("%d.%d.%d", new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c)});
            Intrinsics.checkNotNullExpressionValue(r0, "formatWitUSLocal(\"%d.%d.…, mMajor, mMinor, mBuild)");
            return r0;
        }
    }

    static {
        a = new a(null);
        b = ".";
    }

    public static final /* synthetic */ String a() {
        return b;
    }
}
