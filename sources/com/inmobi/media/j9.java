package com.inmobi.media;

import android.content.Context;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j9 extends FrameLayout {
    public final byte a;

    public interface a {
        int onPageSelected(int r1);
    }

    public j9(@NotNull Context r2, byte r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = r3;
    }

    public abstract void a(@NotNull r8 r1, @NotNull k9 r2, int r3, int r4, @Nullable a r5);

    public final byte getType() {
        return this.a;
    }
}
