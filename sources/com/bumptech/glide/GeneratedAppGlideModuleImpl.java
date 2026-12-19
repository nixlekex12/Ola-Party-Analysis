package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.manager.q;
import com.hiyo.hgimage.gif.GifModuleRegistry;
import com.yy.base.env.YYGlideModule;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {
    private final YYGlideModule a;

    public GeneratedAppGlideModuleImpl(Context r2) {
        this.a = new YYGlideModule();
        Log.isLoggable("Glide", 3);
    }

    @Override // com.bumptech.glide.module.a
    public void a(@NonNull Context r2, @NonNull d r3) {
        this.a.a(r2, r3);
    }

    @Override // com.bumptech.glide.module.a
    public boolean b() {
        return this.a.b();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    public Set<Class<?>> c() {
        return Collections.emptySet();
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    @NonNull
    /* bridge */ /* synthetic */ q.b d() {
        return e();
    }

    @NonNull
    a e() {
        return new a();
    }

    @Override // com.bumptech.glide.module.c
    public void registerComponents(@NonNull Context r2, @NonNull c r3, @NonNull Registry r4) {
        new GifModuleRegistry().registerComponents(r2, r3, r4);
        new com.hiyo.hgimage.grace.a().registerComponents(r2, r3, r4);
        new com.hiyo.hgimage.webpanim.webpanim.a().registerComponents(r2, r3, r4);
        this.a.registerComponents(r2, r3, r4);
    }
}
