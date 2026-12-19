package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class q<Data, ResourceType, Transcode> {
    private final Class<Data> a;
    private final androidx.core.util.e<List<Throwable>> b;
    private final List<? extends g<Data, ResourceType, Transcode>> c;
    private final String d;

    public q(Class<Data> r1, Class<ResourceType> r2, Class<Transcode> r3, List<g<Data, ResourceType, Transcode>> r4, androidx.core.util.e<List<Throwable>> r5) {
        this.a = r1;
        this.b = r5;
        this.c = (List) com.bumptech.glide.util.l.c(r4);
        this.d = "Failed LoadPath{" + r1.getSimpleName() + "->" + r2.getSimpleName() + "->" + r3.getSimpleName() + "}";
    }

    private t<Transcode> b(com.bumptech.glide.load.data.e<Data> r14, @NonNull com.bumptech.glide.load.f r15, int r16, int r17, g.a<ResourceType> r18, g.b r19, List<Throwable> r20) throws GlideException {
        int r3 = this.c.size();
        t<Transcode> r4 = null;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L12;
        r4 = this.c.get(r5).a(r14, r16, r17, r15, r18, r19);     // Catch: GlideException -> L7
    L9:
        if (r4 != null) goto L12;
        r5 = r5 + 1;
    L7:
        e = move-exception;
        r20.add(e);
    L12:
        if (r4 == null) goto L15;
        return r4;
    L15:
        throw new GlideException(this.d, new ArrayList(r20));
    }

    public t<Transcode> a(com.bumptech.glide.load.data.e<Data> r10, @NonNull com.bumptech.glide.load.f r11, int r12, int r13, g.a<ResourceType> r14, g.b r15) throws GlideException {
        List<Throwable> r0 = (List) com.bumptech.glide.util.l.d(this.b.a());
        t<Transcode> r16 = b(r10, r11, r12, r13, r14, r15, r0);     // Catch: Throwable -> L6
        this.b.b(r0);
        return r16;
    L6:
        th = move-exception;
        this.b.b(r0);
        throw th;
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.c.toArray()) + '}';
    }
}
