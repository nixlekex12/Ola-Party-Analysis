package com.hiyo.grace.components;

import android.content.Context;
import com.hago.kmmbase.g;
import com.hiyo.grace.Grace;
import com.hiyo.grace.components.config.f;
import com.hiyo.grace.components.converter.gson.GsonBodyConverterFactory;
import com.hiyo.grace.j;
import com.hiyo.grace.k;
import com.hiyo.netlibbase.NetLibDef;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    @NotNull
    public final Grace a(@NotNull Context r2, boolean r3, @Nullable g r4, @Nullable f r5, @Nullable DefaultNetworkDispatcher.b r6, @NotNull Function1<? super Grace.a, Unit> r7) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r7, "builder");
        Grace.a r8 = new Grace.a().e(r2).k(r3).o(r4).l(NetLibDef.CRONET.getNetLibName()).g(new k()).j(r.g(new j.a[]{new com.hiyo.grace.f(), new com.hiyo.grace.components.converter.file.b(), new GsonBodyConverterFactory()})).b(new a(r5));
        if (r6 == null) goto L5;
        r8.q(new DefaultNetworkDispatcher(r6));
    L5:
        r7.invoke(r8);
        return r8.f();
    }
}
