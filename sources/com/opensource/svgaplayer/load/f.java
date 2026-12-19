package com.opensource.svgaplayer.load;

import androidx.annotation.NonNull;
import com.opensource.svgaplayer.z;

/* JADX INFO: loaded from: classes4.dex */
public class f implements com.opensource.svgaplayer.cache.f<z> {
    private final z a;

    f(z r1) {
        this.a = r1;
    }

    @Override // com.opensource.svgaplayer.cache.f
    public void a() {
        this.a.b();
    }

    @NonNull
    public z b() {
        return this.a;
    }

    @Override // com.opensource.svgaplayer.cache.f
    public int getSize() {
        return this.a.r();
    }

    @NonNull
    public String toString() {
        return "SVGAVideoEntityResource{resource=" + this.a + '}';
    }
}
