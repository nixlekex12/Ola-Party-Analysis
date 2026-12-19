package com.joyy.hagorpc.impl;

import com.joyy.hagorpc.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class g implements com.joyy.hagorpc.h {
    private long a;

    public g() {
    }

    @Override // com.joyy.hagorpc.h
    public int a(@NotNull String r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "sname");
        return -1;
    }

    @Override // com.joyy.hagorpc.h
    public boolean b(@NotNull String r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "sname");
        return false;
    }

    @Override // com.joyy.hagorpc.h
    @NotNull
    public com.joyy.hagorpc.d c(long r2) {
        return new com.joyy.hagorpc.internal.e(r2);
    }

    @Override // com.joyy.hagorpc.h
    public boolean d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sname");
        return false;
    }

    @Override // com.joyy.hagorpc.h
    public void e(@NotNull String r1, @NotNull List<Integer> r2, long r3, long r5, long r7) {
        Intrinsics.checkNotNullParameter(r1, "sname");
        Intrinsics.checkNotNullParameter(r2, "uriList");
    }

    @Override // com.joyy.hagorpc.h
    @NotNull
    public List<z> f(@NotNull List<z> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        return r2;
    }

    @Override // com.joyy.hagorpc.h
    public boolean g(@NotNull String r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "sname");
        return false;
    }

    @Override // com.joyy.hagorpc.h
    public long h(@NotNull String r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "sname");
        return this.a;
    }
}
