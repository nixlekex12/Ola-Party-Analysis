package com.yy.hiyo.login.phone.views;

import android.view.View;
import android.widget.EditText;
import com.yy.base.utils.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f {
    public static /* synthetic */ void a(View.OnFocusChangeListener r0, View r1, boolean r2) {
        c(r0, r1, r2);
    }

    public static final void b(@NotNull EditText r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        final View.OnFocusChangeListener r0 = r2.getOnFocusChangeListener();
        r2.setOnFocusChangeListener(new e(r0));
    }

    private static final void c(View.OnFocusChangeListener r1, View r2, boolean r3) {
        if (r3 == true) goto L4;
        a0.b(r2.getContext(), r2);
    L4:
        if (r1 == null) goto L7;
        r1.onFocusChange(r2, r3);
        return;
    }
}
