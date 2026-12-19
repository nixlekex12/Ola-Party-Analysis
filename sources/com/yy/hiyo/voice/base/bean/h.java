package com.yy.hiyo.voice.base.bean;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class h {
    private final int a;

    @Nullable
    private final String[] b;

    @Nullable
    private final Boolean c;

    public h(int r1, @Nullable String[] r2, @Nullable Boolean r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public final int a() {
        return this.a;
    }

    @Nullable
    public final String[] b() {
        return this.b;
    }

    @Nullable
    public final Boolean c() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof h) == true) goto L8;
        return false;
    L8:
        h r6 = (h) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r0 = this.a * 31;
        String[] r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        Boolean r5 = this.c;
        if (r5 == null) goto L11;
        r2 = r5.hashCode();
    L11:
        return r4 + r2;
    L5:
        r3 = Arrays.hashCode(r1);
        goto L6
    }

    @NotNull
    public String toString() {
        return "VideoEffectConfig(phonePerformanceLevel=" + this.a + ", setFaceModelArray=" + Arrays.toString(this.b) + ", setFaceRecognitionEnable=" + this.c + ')';
    }
}
