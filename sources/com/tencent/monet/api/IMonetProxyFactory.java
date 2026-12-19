package com.tencent.monet.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.monet.api.inputstream.IMonetSurfaceInputStream;
import com.tencent.monet.api.module.IMonetSingleInputModule;
import com.tencent.monet.api.outputstream.IMonetSurfaceOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public interface IMonetProxyFactory {
    @NonNull
    IMonetProcessor createMonetProcessor();

    @Nullable
    IMonetSingleInputModule createSingleInputModule(@NonNull MonetContext r1, String r2);

    @NonNull
    IMonetSurfaceInputStream createSurfaceInputStream(@NonNull MonetContext r1);

    @Nullable
    IMonetSurfaceOutputStream createSurfaceOutputStream(@NonNull MonetContext r1);
}
