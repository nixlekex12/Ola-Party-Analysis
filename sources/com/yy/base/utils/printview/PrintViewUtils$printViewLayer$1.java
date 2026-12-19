package com.yy.base.utils.printview;

import android.view.View;
import kotlin.Result;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class PrintViewUtils$printViewLayer$1 extends Lambda implements Function2<View, Integer, Boolean> {
    final /* synthetic */ int $maxDepth;
    final /* synthetic */ StringBuilder $output;

    PrintViewUtils$printViewLayer$1(int r1, StringBuilder r2) {
        this.$maxDepth = r1;
        this.$output = r2;
        super(2);
    }

    @NotNull
    public final Boolean invoke(@NotNull View r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "view");
        if (r5 > this.$maxDepth) goto L5;
        StringBuilder r0 = this.$output;
        int r1 = 0;
    L7:
        if (r1 >= r5) goto L9;
        r0.append("  ");
        r1 = r1 + 1;
        goto L7
    L9:
        r0.append("- ");
        r0.append(r4.getClass().getSimpleName());
        r0.append(" - hashCode:");
        r0.append(r4.hashCode());
        r0.append(" - id: ");
        Result.a r6 = Result.Companion;     // Catch: Throwable -> L12
        Object r7 = Result.m826constructorimpl(r4.getResources().getResourceEntryName(r4.getId()));     // Catch: Throwable -> L12
    L15:
        if (Result.m832isFailureimpl(r7) == false) goto L17;
        r7 = null;
    L17:
        r0.append((String) r7);
        r0.append(" - layoutLeft:");
        r0.append(r4.getLeft());
        r0.append(" - layoutTop:");
        r0.append(r4.getTop());
        r0.append(" - layoutRight:");
        r0.append(r4.getRight());
        r0.append(" - layoutBottom:");
        r0.append(r4.getBottom());
        r0.append(" - width:");
        r0.append(r4.getWidth());
        r0.append(" - height:");
        r0.append(r4.getHeight());
        r0.append(" - visible:");
        r0.append(r4.getVisibility());
        r0.append(" - alpha:");
        r0.append(r4.getAlpha());
        r0.append('\n');
        return Boolean.TRUE;
    L12:
        th = move-exception;
        Result.a r2 = Result.Companion;
        r7 = Result.m826constructorimpl(n.a(th));
        goto L15
    L5:
        return Boolean.FALSE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(View r1, Integer r2) {
        return invoke(r1, r2.intValue());
    }
}
