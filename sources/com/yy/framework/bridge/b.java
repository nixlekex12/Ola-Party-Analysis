package com.yy.framework.bridge;

import android.app.Activity;
import android.content.Context;
import com.yy.base.bridge.c;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.t;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final b a = null;

    @JvmField
    @Nullable
    public static com.yy.framework.bridge.a b;

    public static final class a implements c {
        a() {
        }

        @Override // com.yy.base.bridge.c
        public void a() {
        }
    }

    static {
        a = new b();
    }

    private b() {
    }

    @JvmStatic
    public static final void a(@NotNull Activity r1, @NotNull t r2, @NotNull AbstractWindow r3) {
        Intrinsics.checkNotNullParameter(r1, "activity");
        Intrinsics.checkNotNullParameter(r2, "deviceManager");
        Intrinsics.checkNotNullParameter(r3, "window");
        com.yy.framework.bridge.a r0 = b;
        if (r0 == null) goto L6;
        r0.b(r1, r2, r3);
        return;
    }

    @JvmStatic
    public static final boolean b() {
        com.yy.framework.bridge.a r0 = b;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.c();
    }

    @JvmStatic
    @NotNull
    public static final c c(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "context");
        com.yy.framework.bridge.a r0 = b;
        if (r0 == null) goto L7;
        c r2 = r0.a(r1);
        if (r2 == null) goto L7;
        return r2;
    L7:
        return new a();
    }

    @JvmStatic
    public static final void d(@NotNull com.yy.framework.bridge.a r1) {
        Intrinsics.checkNotNullParameter(r1, "bridge");
        b = r1;
    }
}
