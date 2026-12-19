package com.inmobi.media;

import android.util.Base64;
import java.util.BitSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class a2 {

    @Nullable
    public BitSet a;

    public a2() {
    }

    public final void a(@NotNull String r12) {
        Intrinsics.checkNotNullParameter(r12, "b64String");
        byte[] r13 = Base64.decode(r12, 0);     // Catch: Exception -> L5
    L7:
        if (r13 == null) goto L30;
        Intrinsics.checkNotNullParameter(r13, "value");
        if (u3.a.x() == false) goto L12;
        BitSet r14 = BitSet.valueOf(r13);
    L24:
        this.a = r14;
        return;
    L12:
        Intrinsics.checkNotNullParameter(r13, "<this>");
        BitSet r1 = new BitSet(r13.length * 8);
        int r2 = r13.length;
        int r4 = 0;
        int r5 = 0;
    L13:
        if (r4 >= r2) goto L23;
        byte r6 = r13[r4];
        r4 = r4 + 1;
        int r7 = 0;
    L15:
        int r8 = r7 + 1;
        boolean r9 = true;
        int r10 = r5 + 1;
        if (((r6 >> ((byte) r7)) & 1) == 1) goto L19;
        r9 = false;
    L19:
        r1.set(r5, r9);
        if (r8 >= 8) goto L21;
        r7 = r8;
        r5 = r10;
        goto L15
    L21:
        r5 = r10;
        goto L13
    L23:
        r14 = r1;
        goto L24
    L30:
        return;
    L5:
        e = move-exception;
        String r3 = b2.a;
        String r11 = b2.a;
        w5.a.a(new g2(e));
        r13 = null;
        goto L7
    }

    public final boolean a(int r2, boolean r3) {
        BitSet r0 = this.a;
        if (r0 != null) goto L6;
        return r3;
    L6:
        return r0.get(r2);
    }
}
