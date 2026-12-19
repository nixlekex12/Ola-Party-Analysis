package com.yy.hiyo.channel.utils;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    @NotNull
    public final String a(@NotNull View r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "view");
        Intrinsics.checkNotNullParameter(r7, "indent");
        if (r6.getVisibility() != 0) goto L5;
        String r0 = "Visible";
    L6:
        StringBuilder r1 = new StringBuilder();
        r1.append(r6.getWidth());
        r1.append('x');
        r1.append(r6.getHeight());
        String r2 = r1.toString();
        String r3 = r6.getResources().getResourceEntryName(r6.getId());     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "view.resources.getResourceEntryName(view.id)");     // Catch: Exception -> L9
    L10:
        String r4 = r7 + r6.getClass().getSimpleName() + ' ' + r3 + " (" + r2 + ", " + r0 + ")\n";
        if ((r6 instanceof ViewGroup) == false) goto L15;
        int r5 = 0;
        ViewGroup r8 = (ViewGroup) r6;
        int r9 = r8.getChildCount();
    L13:
        if (r5 >= r9) goto L15;
        View r10 = r8.getChildAt(r5);
        StringBuilder r11 = new StringBuilder();
        r11.append(r4);
        Intrinsics.checkNotNullExpressionValue(r10, "childView");
        r11.append(a(r10, r7 + r7));
        r4 = r11.toString();
        r5 = r5 + 1;
    L15:
        return r4;
    L9:
        r3 = "";
        goto L10
    L5:
        r0 = "Invisible";
        goto L6
    }
}
