package com.hiyo.grace.bridge;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class g {

    @NotNull
    private final String a;

    @NotNull
    private final File b;

    public g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "path");
        this.a = r2;
        this.b = new File(r2);
    }

    public final boolean a() {
        return this.b.createNewFile();
    }

    public final boolean b() {
        return this.b.delete();
    }

    public final boolean c() {
        return this.b.exists();
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    public final boolean e() {
        return this.b.mkdirs();
    }

    @Nullable
    public final String f() {
        File r0 = this.b.getParentFile();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getAbsolutePath();
    }

    @NotNull
    public final Source g() {
        return Okio.source(this.b);
    }
}
