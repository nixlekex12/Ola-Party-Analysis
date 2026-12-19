package com.joyy.hagorpc;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class z {

    @NotNull
    private final RPCPacketV2 a;

    @NotNull
    private final byte[] b;

    public z(@NotNull RPCPacketV2 r2, @NotNull byte[] r3) {
        Intrinsics.checkNotNullParameter(r2, "protocol");
        Intrinsics.checkNotNullParameter(r3, "payload");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final RPCPacketV2 a() {
        return this.a;
    }

    @NotNull
    public final byte[] b() {
        return this.b;
    }

    @NotNull
    public final RPCPacketV2 c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (Intrinsics.c(kotlin.jvm.internal.z.b(z.class), kotlin.jvm.internal.z.b(r5.getClass())) == false) goto L17;
        z r6 = (z) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L14;
        return false;
    L14:
        if (com.hago.kmmbase.m.a(this.b, r6.b) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + com.hago.kmmbase.m.b(this.b);
    }

    @NotNull
    public String toString() {
        return "RPCNotifyBundle(protocol=" + this.a + ", payload=" + Arrays.toString(this.b) + ')';
    }
}
