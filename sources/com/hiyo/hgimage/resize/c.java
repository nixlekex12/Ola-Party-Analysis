package com.hiyo.hgimage.resize;

import com.hiyo.hgimage.ImageResizeConfig;
import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static ArrayList<b> b;
    private static boolean c;

    static {
        c r0 = new c();
        a = r0;
        b = new ArrayList();
        c = true;
        com.hiyo.hgimage.a r2 = com.hiyo.hgimage.b.a();
        if (r2 == null) goto L7;
        q r3 = r2.l();
        if (r3 == null) goto L7;
        ImageResizeConfig r4 = r3.a();
    L8:
        if (r4 == null) goto L10;
        boolean r5 = r4.getEnable();
    L11:
        c = r5;
        if (r4 == null) goto L15;
        List<Integer> r6 = r4.getLevelList();
        if (r6 == null) goto L15;
    L16:
        r0.a(r6);
        return;
    L15:
        r6 = r.g(new Integer[]{75, 150, 225, 300, 450, 600, 750, 900, 1050});
        goto L16
    L10:
        r5 = true;
    L7:
        r4 = null;
        goto L8
    }

    private c() {
    }

    private final void a(List<Integer> r5) {
        r.I0(r5);
        ArrayList<b> r0 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
        int r1 = 0;
    L4:
        if (r6.hasNext() == false) goto L6;
        int r2 = ((Number) r6.next()).intValue();
        r0.add(new a(r2, r1, r2));
        r1 = r2;
        goto L4
    L6:
        b = r0;
    }

    private final boolean c() {
        return c;
    }

    public final void b(@NotNull ImageData<?> r4) {
        Intrinsics.checkNotNullParameter(r4, "imageData");
        if (c() == true) goto L5;
        return;
    L5:
        if (r4.G() == r4.o()) goto L7;
        return;
    L7:
        if (r4.G() <= 0) goto L21;
        Iterator<T> r0 = b.iterator();
    L11:
        if (r0.hasNext() == false) goto L22;
        b r1 = (b) r0.next();
        if (r1.a(r4) == false) goto L11;
        r1.b(r4);
        return;
    L22:
        return;
    }
}
