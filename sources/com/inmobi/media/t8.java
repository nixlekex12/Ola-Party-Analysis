package com.inmobi.media;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class t8 extends l9 {

    public static final class a extends l9.a {
        public a(int r21, int r22, int r23, int r24, int r25, int r26, int r27, int r28, @NotNull String r29, @NotNull String r30, @NotNull String r31, @NotNull String r32, int r33, @NotNull String r34, @NotNull List<String> r35, @NotNull m9 r36) {
            Intrinsics.checkNotNullParameter(r29, "borderStrokeStyle");
            Intrinsics.checkNotNullParameter(r30, "borderCornerStyle");
            Intrinsics.checkNotNullParameter(r31, "borderColor");
            Intrinsics.checkNotNullParameter(r32, "backgroundColor");
            Intrinsics.checkNotNullParameter(r34, "textColor");
            Intrinsics.checkNotNullParameter(r35, "textStyles");
            Intrinsics.checkNotNullParameter(r36, "nativeAnimationTimer");
            super(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, 0, (byte) 0, 0, null, null, r36, 126976);
            a(r33);
            int r2 = 0;
            if (r34.length() != 0) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == false) goto L8;
            String r3 = "#ff000000";
        L9:
            a(r3);
            int r4 = Math.min(r35.size(), 1);
            a(new ArrayList());
            if (r4 < 0) goto L15;
        L11:
            int r5 = r2 + 1;
            c().add(r35.get(r2));
            if (r2 == r4) goto L17;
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
    }

    public t8(@NotNull String r7, @NotNull String r8, @NotNull p8 r9, @Nullable String r10, @NotNull List<? extends p9> r11, byte r12, @Nullable JSONObject r13) {
        Intrinsics.checkNotNullParameter(r7, "assetId");
        Intrinsics.checkNotNullParameter(r8, "assetName");
        Intrinsics.checkNotNullParameter(r9, "assetStyle");
        Intrinsics.checkNotNullParameter(r11, "trackers");
        super(r7, r8, "CTA", r9, r10);
        a(r11);
        a(r12);
    }

    public /* synthetic */ t8(String r10, String r11, p8 r12, String r13, List r14, byte r15, JSONObject r16, int r17) {
        if ((r17 & 16) == 0) goto L5;
        ArrayList r0 = new ArrayList();
    L6:
        this(r10, r11, r12, r13, r0, r15, r16);
        return;
    L5:
        r0 = null;
        goto L6
    }
}
