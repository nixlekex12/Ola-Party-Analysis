package com.hiyo.grace.components.converter.gson;

import com.google.gson.e;
import com.google.gson.r;
import com.hiyo.grace.Grace;
import com.hiyo.grace.d;
import com.hiyo.grace.g;
import com.hiyo.grace.h;
import com.hiyo.grace.j;
import com.hiyo.grace.k0;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a<T> implements j<T, d> {

    @NotNull
    private final e a;

    @NotNull
    private final r<T> b;

    @NotNull
    private final k0 c;
    private final Charset d;

    public a(@NotNull e r2, @NotNull r<T> r3) {
        Intrinsics.checkNotNullParameter(r2, "gson");
        Intrinsics.checkNotNullParameter(r3, "adapter");
        this.a = r2;
        this.b = r3;
        this.c = k0.e.a("application/json; charset=UTF-8");
        this.d = Charset.forName("UTF-8");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hiyo.grace.j
    public /* bridge */ /* synthetic */ d a(Grace r1, Object r2, g<d> r3, h<d> r4, com.hiyo.grace.a r5) {
        return b(r1, r2, r3, r4, r5);
    }

    @Nullable
    public d b(@NotNull Grace r1, T r2, @Nullable g<d> r3, @Nullable h<d> r4, @Nullable com.hiyo.grace.a r5) {
        Intrinsics.checkNotNullParameter(r1, "grace");
        Buffer r6 = new Buffer();
        OutputStreamWriter r7 = new OutputStreamWriter(r6.outputStream(), this.d);
        com.google.gson.stream.b r8 = this.a.s(r7);
        this.b.write(r8, r2);
        r8.close();
        return d.a.g(r6.readByteString(), this.c);
    }
}
