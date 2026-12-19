package com.inmobi.media;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class i3 {

    @NotNull
    public static final a d = null;

    @Nullable
    public androidx.browser.customtabs.d a;

    @Nullable
    public androidx.browser.customtabs.i b;

    @Nullable
    public b c;

    public static final class a {
        public a() {
        }
    }

    public interface b {
        void a();

        void a(int r1, @Nullable Bundle r2);

        void b();
    }

    static {
        d = new a();
    }

    public i3() {
    }

    public final void a(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "connectionCallback");
        this.c = r2;
    }
}
