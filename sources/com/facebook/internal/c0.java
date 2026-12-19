package com.facebook.internal;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c0 {

    @Nullable
    private Fragment a;

    @Nullable
    private android.app.Fragment b;

    public c0(@NotNull android.app.Fragment r2) {
        Intrinsics.checkNotNullParameter(r2, "fragment");
        this.b = r2;
    }

    public c0(@NotNull Fragment r2) {
        Intrinsics.checkNotNullParameter(r2, "fragment");
        this.a = r2;
    }

    @Nullable
    public final Activity a() {
        Fragment r0 = this.a;
        if (r0 == null) goto L7;
        if (r0 != null) goto L12;
        return null;
    L12:
        return r0.getActivity();
    L7:
        android.app.Fragment r1 = this.b;
        if (r1 != null) goto L11;
        return null;
    L11:
        return r1.getActivity();
    }

    @Nullable
    public final android.app.Fragment b() {
        return this.b;
    }

    @Nullable
    public final Fragment c() {
        return this.a;
    }

    public final void d(@Nullable Intent r2, int r3) {
        Fragment r0 = this.a;
        if (r0 == null) goto L7;
        if (r0 == null) goto L13;
        r0.startActivityForResult(r2, r3);
        return;
    L13:
        return;
    L7:
        android.app.Fragment r1 = this.b;
        if (r1 == null) goto L14;
        r1.startActivityForResult(r2, r3);
        return;
    }
}
