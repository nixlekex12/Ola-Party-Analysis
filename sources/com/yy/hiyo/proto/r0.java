package com.yy.hiyo.proto;

import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@JvmInline
public final class r0<RES> implements i0<RES> {

    @NotNull
    private final RES a;

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ r0(Object r1) {
        this.a = r1;
    }

    public static final /* synthetic */ r0 a(Object r1) {
        return new r0(r1);
    }

    @NotNull
    public static <RES> Object b(@NotNull RES r1) {
        Intrinsics.checkNotNullParameter(r1, "res");
        return r1;
    }

    public static boolean c(Object r2, Object r3) {
        if ((r3 instanceof r0) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(r2, ((r0) r3).f()) == true) goto L8;
        return false;
    L8:
        return true;
    }

    public static int d(Object r0) {
        return r0.hashCode();
    }

    public static String e(Object r2) {
        return "Success(res=" + r2 + ')';
    }

    public boolean equals(Object r2) {
        return c(this.a, r2);
    }

    public final /* synthetic */ Object f() {
        return this.a;
    }

    @Override // com.yy.hiyo.proto.i0
    @NotNull
    public RES getRes() {
        return this.a;
    }

    public int hashCode() {
        return d(this.a);
    }

    public String toString() {
        return e(this.a);
    }
}
