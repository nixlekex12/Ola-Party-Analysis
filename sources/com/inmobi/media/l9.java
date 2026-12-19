package com.inmobi.media;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class l9 extends o8 {

    public static class a extends p8 {
        public int l;
        public byte m;

        @NotNull
        public String n;

        @NotNull
        public List<String> o;

        public a(int r19, int r20, int r21, int r22, int r23, int r24, int r25, int r26, @NotNull String r27, @NotNull String r28, @NotNull String r29, @NotNull String r30, int r31, byte r32, int r33, @NotNull String r34, @NotNull List<String> r35, @Nullable m9 r36) {
            Intrinsics.checkNotNullParameter(r27, "borderStrokeStyle");
            Intrinsics.checkNotNullParameter(r28, "borderCornerStyle");
            Intrinsics.checkNotNullParameter(r29, "borderColor");
            Intrinsics.checkNotNullParameter(r30, "backgroundColor");
            Intrinsics.checkNotNullParameter(r34, "textColor");
            Intrinsics.checkNotNullParameter(r35, "textStyles");
            super(r19, r20, r21, r22, r23, r24, r25, r26, null, r27, r28, r29, r30, r36, 256);
            this.l = r31;
            this.m = r32;
            int r2 = 0;
            if (r34.length() != 0) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == false) goto L8;
            String r3 = "#ff000000";
        L9:
            this.n = r3;
            int r4 = Math.min(r35.size(), 4);
            this.o = new ArrayList();
            if (r4 <= 0) goto L15;
        L11:
            int r5 = r2 + 1;
            this.o.add(r35.get(r2));
            if (r5 >= r4) goto L17;
            r2 = r5;
            goto L11
        L17:
            return;
        L15:
            return;
        L8:
            r3 = r34;
            goto L9
        L5:
            r1 = false;
            goto L6
        }

        public /* synthetic */ a(int r22, int r23, int r24, int r25, int r26, int r27, int r28, int r29, String r30, String r31, String r32, String r33, int r34, byte r35, int r36, String r37, List r38, m9 r39, int r40) {
            if ((r40 & 4096) == 0) goto L5;
            int r15 = 12;
        L7:
            if ((r40 & Segment.SIZE) == 0) goto L9;
            byte r16 = 0;
        L11:
            if ((r40 & 16384) == 0) goto L13;
            int r17 = Integer.MAX_VALUE;
        L15:
            if ((32768 & r40) == 0) goto L17;
            String r18 = "#ff000000";
        L19:
            if ((r40 & 65536) == 0) goto L21;
            List r19 = kotlin.collections.r.r(new String[]{"none"});
        L22:
            this(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r15, r16, r17, r18, r19, r39);
            return;
        L21:
            r19 = null;
            goto L22
        L17:
            r18 = null;
            goto L19
        L13:
            r17 = r36;
            goto L15
        L9:
            r16 = r35;
            goto L11
        L5:
            r15 = r34;
            goto L7
        }

        @Override // com.inmobi.media.p8
        @Nullable
        public String a() {
            String r0 = this.j;
            Locale r1 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(r1, "US");
            if (r0 == null) goto L7;
            String r2 = r0.toLowerCase(r1);
            Intrinsics.checkNotNullExpressionValue(r2, "(this as java.lang.String).toLowerCase(locale)");
            return r2;
        L7:
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }

        public final void a(int r1) {
            this.l = r1;
        }

        public final void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.n = r2;
        }

        public final void a(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.o = r2;
        }

        @NotNull
        public final String b() {
            String r0 = this.n;
            Locale r1 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(r1, "US");
            if (r0 == null) goto L7;
            String r2 = r0.toLowerCase(r1);
            Intrinsics.checkNotNullExpressionValue(r2, "(this as java.lang.String).toLowerCase(locale)");
            return r2;
        L7:
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }

        @NotNull
        public final List<String> c() {
            return this.o;
        }
    }

    public l9(@NotNull String r9, @NotNull String r10, @NotNull String r11, @NotNull p8 r12, @Nullable String r13) {
        Intrinsics.checkNotNullParameter(r9, "assetId");
        Intrinsics.checkNotNullParameter(r10, "assetName");
        Intrinsics.checkNotNullParameter(r11, "assetType");
        Intrinsics.checkNotNullParameter(r12, "assetStyle");
        super(r9, r10, r11, r12, null, 16);
        a(r13);
    }

    public /* synthetic */ l9(String r8, String r9, String r10, p8 r11, String r12, int r13) {
        if ((r13 & 1) == 0) goto L5;
        String r2 = "";
    L7:
        if ((r13 & 4) == 0) goto L9;
        String r14 = "TEXT";
    L10:
        String r4 = r14;
        if ((r13 & 16) == 0) goto L13;
        String r6 = "";
    L14:
        this(r2, r9, r4, r11, r6);
        return;
    L13:
        r6 = r12;
        goto L14
    L9:
        r14 = null;
        goto L10
    L5:
        r2 = r8;
        goto L7
    }
}
