package com.yy.hiyo.user.profile.adapter.photoview;

import android.view.View;
import com.yy.hiyo.user.profile.soloshow.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    private final c a;

    @Nullable
    private View b;

    public b(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        this.a = r2;
    }

    @Nullable
    public final View a() {
        return this.b;
    }

    @NotNull
    public final c b() {
        return this.a;
    }

    public final void c(@Nullable View r1) {
        this.b = r1;
    }
}
