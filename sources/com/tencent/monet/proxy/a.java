package com.tencent.monet.proxy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.monet.api.IMonetProcessor;
import com.tencent.monet.api.MonetContext;
import com.tencent.monet.api.inputstream.IMonetSurfaceInputStream;
import com.tencent.monet.api.module.IMonetSingleInputModule;
import com.tencent.monet.api.outputstream.IMonetSurfaceOutputStream;
import com.tencent.monet.b.c;
import com.tencent.monet.d.i;
import com.tencent.monet.module.MonetModuleInner;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public a() {
    }

    @NonNull
    public static IMonetProcessor a() {
        return new i();
    }

    @Nullable
    public static IMonetSingleInputModule b(@NonNull MonetContext r1, String r2) {
        String r3 = MonetModuleInner.class.getPackage().getName();     // Catch: Exception -> L6
        StringBuilder r0 = new StringBuilder();     // Catch: Exception -> L6
        r0.append(r3);     // Catch: Exception -> L6
        r0.append(".");     // Catch: Exception -> L6
        r0.append(r2);     // Catch: Exception -> L6
        return (IMonetSingleInputModule) Class.forName(r0.toString()).getConstructor(new Class[0]).newInstance(new Object[0]);
    L6:
        e = move-exception;
        com.tencent.monet.e.b.c("MonetFactory", "createSingleInputModule failed, ex=" + e.toString());
        return null;
    }

    @NonNull
    public static IMonetSurfaceInputStream c(@NonNull MonetContext r1) {
        return new c(r1);
    }

    @Nullable
    public static IMonetSurfaceOutputStream d(@NonNull MonetContext r1) {
        com.tencent.monet.c.b r0 = new com.tencent.monet.c.b(r1);
        if (r0.c() == false) goto L5;
        return r0;
    L5:
        return null;
    }
}
