package com.opensource.svgaplayer.entities;

import com.opensource.svgaplayer.proto.AudioEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    @Nullable
    private final String a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;

    @Nullable
    private Integer f;

    @Nullable
    private Integer g;

    public a(@NotNull AudioEntity r3) {
        Intrinsics.checkNotNullParameter(r3, "audioItem");
        this.a = r3.audioKey;
        Integer r0 = r3.startFrame;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        this.b = r2;
        Integer r4 = r3.endFrame;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        this.c = r5;
        Integer r6 = r3.startTime;
        if (r6 != null) goto L13;
        int r7 = 0;
    L14:
        this.d = r7;
        Integer r8 = r3.totalTime;
        if (r8 == null) goto L18;
        r1 = r8.intValue();
    L18:
        this.e = r1;
        return;
    L13:
        r7 = r6.intValue();
        goto L14
    L9:
        r5 = r4.intValue();
        goto L10
    L5:
        r2 = r0.intValue();
        goto L6
    }

    public final int a() {
        return this.c;
    }

    @Nullable
    public final Integer b() {
        return this.g;
    }

    @Nullable
    public final Integer c() {
        return this.f;
    }

    public final int d() {
        return this.b;
    }

    public final void e(@Nullable Integer r1) {
        this.g = r1;
    }

    public final void f(@Nullable Integer r1) {
        this.f = r1;
    }
}
