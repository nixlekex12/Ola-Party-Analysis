package com.inmobi.media;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class z4 implements ef.c {
    public final /* synthetic */ y4 a;

    public z4(y4 r1) {
        this.a = r1;
    }

    @Override // com.inmobi.media.ef.c
    public void a(@NotNull List<? extends View> r4, @NotNull List<? extends View> r5) {
        Intrinsics.checkNotNullParameter(r4, "visibleViews");
        Intrinsics.checkNotNullParameter(r5, "invisibleViews");
        Iterator<? extends View> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        View r0 = r6.next();
        df r1 = this.a.i.get(r0);
        if (r1 == null) goto L4;
        r1.a(r0, true);
        goto L4
    L9:
        Iterator<? extends View> r7 = r5.iterator();
    L11:
        if (r7.hasNext() == false) goto L16;
        View r8 = r7.next();
        df r2 = this.a.i.get(r8);
        if (r2 == null) goto L11;
        r2.a(r8, false);
        goto L11
    }
}
