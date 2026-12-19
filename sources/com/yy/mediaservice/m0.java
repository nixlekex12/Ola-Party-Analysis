package com.yy.mediaservice;

import android.os.Bundle;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.voice.base.mediav1.bean.From;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class m0 {
    private final boolean a;

    @NotNull
    private final From b;
    private final int c;

    @NotNull
    private final Bundle d;

    public m0() {
        this(false, null, 0, null, 15, null);
    }

    public m0(boolean r2, @NotNull From r3, int r4, @NotNull Bundle r5) {
        Intrinsics.checkNotNullParameter(r3, UserInfoKS.kvo_scene);
        Intrinsics.checkNotNullParameter(r5, "extra");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ m0(boolean r2, From r3, int r4, Bundle r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = false;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = From.NORMAL;
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = 0;
    L12:
        if ((r6 & 8) == 0) goto L14;
        r5 = new Bundle();
    L14:
        this(r2, r3, r4, r5);
    }

    @NotNull
    public final Bundle a() {
        return this.d;
    }

    @NotNull
    public final From b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final boolean d() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof m0) == true) goto L8;
        return false;
    L8:
        m0 r6 = (m0) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (((((r1 * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlayerOptions(useTextureView=" + this.a + ", scene=" + this.b + ", sceneId=" + this.c + ", extra=" + this.d + ')';
    }
}
