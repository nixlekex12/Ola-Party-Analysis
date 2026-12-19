package com.yy.weight;

import android.view.View;
import androidx.annotation.Size;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.framework.core.ui.StatusBarManager;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    public final void a(@Nullable View r6, boolean r7, @Size @Nullable int[] r8) {
        if (r8 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == false) goto L19;
        r8[0] = 0;
        r8[1] = 0;
        if (r6 == null) goto L20;
        r6.getLocationInWindow(r8);
        int r4 = r6.getWidth();
        int r9 = r6.getHeight();
        b(r8);
        if (e0.i() == false) goto L15;
        if (r7 == true) goto L15;
        r8[0] = (-(a1.f().m() - r8[0])) + (r4 / 2);
    L16:
        r8[1] = r8[1] + (r9 / 2);
        return;
    L15:
        r8[0] = r8[0] + (r4 / 2);
        goto L16
    L20:
        return;
    L19:
        throw new IllegalArgumentException("outLocation must be an array of two integers".toString());
    L5:
        if (r8.length < 2) goto L7;
        r3 = true;
        goto L8
    }

    public final void b(@Nullable int[] r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.length == 2) goto L6;
        return;
    L6:
        if (StatusBarManager.INSTANCE.isTranslucent() == true) goto L15;
        int r1 = r4[1];
        if (r1 != 0) goto L10;
        int r2 = 0;
    L11:
        r4[1] = r2;
        return;
    L10:
        r2 = r1 - SystemUtils.m(com.yy.base.g.b);
        goto L11
    }

    public final void c(@Nullable int[] r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.length == 2) goto L6;
        return;
    L6:
        if (StatusBarManager.INSTANCE.isTranslucent() == false) goto L15;
        int r1 = r4[1];
        if (r1 != 0) goto L10;
        int r2 = 0;
    L11:
        r4[1] = r2;
        return;
    L10:
        r2 = r1 + SystemUtils.m(com.yy.base.g.b);
        goto L11
    }
}
