package com.tencent.monet.api;

import android.opengl.EGLContext;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.monet.api.inputstream.IMonetInputStream;
import com.tencent.monet.api.module.IMonetModule;
import com.tencent.monet.api.module.IMonetSingleInputModule;
import com.tencent.monet.api.outputstream.IMonetOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public interface IMonetProcessor {
    void destroy();

    @Nullable
    MonetContext initialize();

    @Nullable
    MonetContext initialize(@Nullable EGLContext r1);

    void loadModule(@Nullable IMonetSingleInputModule r1, @NonNull IMonetInputStream r2, @NonNull IMonetOutputStream r3);

    void run();

    void updateModule(@Nullable IMonetModule r1);
}
