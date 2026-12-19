package com.joyy.hagorpc;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RPCPacketV2 {

    @JvmField
    @NotNull
    public final v a;

    @JvmField
    public final int b;

    @JvmField
    @NotNull
    public final byte[] c;

    @NotNull
    private Function0<byte[]> d;

    @NotNull
    private Function0<Long> e;

    public RPCPacketV2(@NotNull v r2, int r3, @NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r2, "header");
        Intrinsics.checkNotNullParameter(r4, "payload");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = new RPCPacketV2$toRawData$1(this);
        this.e = new RPCPacketV2$toRawSize$1(this);
    }

    @NotNull
    public final Function0<byte[]> a() {
        return this.d;
    }

    @NotNull
    public final Function0<Long> b() {
        return this.e;
    }

    public final void c(@NotNull Function0<byte[]> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L20:
        return false;
    L8:
        if (Intrinsics.c(kotlin.jvm.internal.z.b(RPCPacketV2.class), kotlin.jvm.internal.z.b(r5.getClass())) == false) goto L20;
        RPCPacketV2 r6 = (RPCPacketV2) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L14;
        return false;
    L14:
        if (this.b == r6.b) goto L17;
        return false;
    L17:
        if (com.hago.kmmbase.m.a(this.c, r6.c) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + com.hago.kmmbase.m.b(this.c);
    }

    @NotNull
    public String toString() {
        return "RPCPacket(header=" + this.a + ", uri=" + this.b + ')';
    }
}
