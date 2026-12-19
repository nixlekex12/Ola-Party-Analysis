package tv.athena.util;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
@Metadata
public final class d {
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    @Deprecated
    @JvmStatic
    public static final void a(@NotNull Activity r1, @Nullable View r2) {
        Intrinsics.g(r1, "activity");
        if (r2 != null) goto L7;
        r2 = r1.getCurrentFocus();
        if (r2 != null) goto L7;
        return;
    L7:
        Object r3 = r1.getSystemService("input_method");
        if (r3 == null) goto L12;
        ((InputMethodManager) r3).showSoftInput(r2, 2);
        return;
    L12:
        throw new TypeCastException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
    }
}
