package com.yy.voice.debug;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    @NotNull
    private HashMap<MediaDebugInfoKey, String> a;
    private boolean b;

    public b(@NotNull HashMap<MediaDebugInfoKey, String> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "mediaDebugInfo");
        this.a = r2;
        this.b = r3;
    }

    public final boolean a() {
        return this.b;
    }

    @NotNull
    public final HashMap<MediaDebugInfoKey, String> b() {
        return this.a;
    }

    public final void c(boolean r1) {
        this.b = r1;
    }
}
