package com.tencent.monet.proxy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.monet.api.IMonetProcessor;
import com.tencent.monet.api.IMonetProxyFactory;
import com.tencent.monet.api.MonetContext;
import com.tencent.monet.api.inputstream.IMonetSurfaceInputStream;
import com.tencent.monet.api.module.IMonetSingleInputModule;
import com.tencent.monet.api.outputstream.IMonetSurfaceOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class b implements IMonetProxyFactory {
    private com.tencent.monet.proxy.a a;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.tencent.monet.proxy.b$b, reason: collision with other inner class name */
    private static class C0619b {
        private static b a;

        static {
            a = new b(null);
        }

        static /* synthetic */ b a() {
            return a;
        }
    }

    private b() {
        this.a = null;
        this.a = new com.tencent.monet.proxy.a();
    }

    /* synthetic */ b(a r1) {
        this();
    }

    public static b a() {
        return C0619b.a();
    }

    @Override // com.tencent.monet.api.IMonetProxyFactory
    @NonNull
    public IMonetProcessor createMonetProcessor() {
        return com.tencent.monet.proxy.a.a();
    }

    @Override // com.tencent.monet.api.IMonetProxyFactory
    @Nullable
    public IMonetSingleInputModule createSingleInputModule(@NonNull MonetContext r1, String r2) {
        return com.tencent.monet.proxy.a.b(r1, r2);
    }

    @Override // com.tencent.monet.api.IMonetProxyFactory
    @NonNull
    public IMonetSurfaceInputStream createSurfaceInputStream(@NonNull MonetContext r1) {
        return com.tencent.monet.proxy.a.c(r1);
    }

    @Override // com.tencent.monet.api.IMonetProxyFactory
    @Nullable
    public IMonetSurfaceOutputStream createSurfaceOutputStream(@NonNull MonetContext r1) {
        return com.tencent.monet.proxy.a.d(r1);
    }
}
