package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g<DataType, ResourceType, Transcode> {
    private final Class<DataType> a;
    private final List<? extends com.bumptech.glide.load.g<DataType, ResourceType>> b;
    private final com.bumptech.glide.load.resource.transcode.e<ResourceType, Transcode> c;
    private final androidx.core.util.e<List<Throwable>> d;
    private final String e;

    interface a<ResourceType> {
        @NonNull
        t<ResourceType> a(@NonNull t<ResourceType> r1);
    }

    public interface b {
        void a(ImageHeaderParser.ImageType r1);
    }

    public g(Class<DataType> r1, Class<ResourceType> r2, Class<Transcode> r3, List<? extends com.bumptech.glide.load.g<DataType, ResourceType>> r4, com.bumptech.glide.load.resource.transcode.e<ResourceType, Transcode> r5, androidx.core.util.e<List<Throwable>> r6) {
        this.a = r1;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = "Failed DecodePath{" + r1.getSimpleName() + "->" + r2.getSimpleName() + "->" + r3.getSimpleName() + "}";
    }

    @NonNull
    private t<ResourceType> b(com.bumptech.glide.load.data.e<DataType> r9, int r10, int r11, @NonNull com.bumptech.glide.load.f r12, b r13) throws GlideException {
        List<Throwable> r0 = (List) com.bumptech.glide.util.l.d(this.d.a());
        t<ResourceType> r14 = c(r9, r10, r11, r12, r0, r13);     // Catch: Throwable -> L6
        this.d.b(r0);
        return r14;
    L6:
        th = move-exception;
        this.d.b(r0);
        throw th;
    }

    @NonNull
    private t<ResourceType> c(com.bumptech.glide.load.data.e<DataType> r14, int r15, int r16, @NonNull com.bumptech.glide.load.f r17, List<Throwable> r18, b r19) throws GlideException {
        int r3 = this.b.size();
        t<ResourceType> r4 = null;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L27;
        com.bumptech.glide.load.g<DataType, ResourceType> r6 = this.b.get(r5);
    L15:
        e = e;
    L23:
        com.bumptech.glide.util.m.u("DecodePath", 2);
        r18.add(e);
    L24:
        if (r4 != null) goto L27;
        r5 = r5 + 1;
    L11:
        e = e;
    L13:
        e = e;
        goto L23
    L8:
        if (r6.a(r14.a(), r17) == false) goto L24;
        r4 = r6.b(r14.a(), r15, r16, r17, r19);     // Catch: OutOfMemoryError -> L11 RuntimeException -> L13 IOException -> L15
    L19:
        e = e;
    L27:
        if (r4 == null) goto L30;
        return r4;
    L30:
        throw new GlideException(this.e, new ArrayList(r18));
    }

    public t<Transcode> a(com.bumptech.glide.load.data.e<DataType> r7, int r8, int r9, @NonNull com.bumptech.glide.load.f r10, a<ResourceType> r11, b r12) throws GlideException {
        t<ResourceType> r13 = r11.a(b(r7, r8, r9, r10, r12));
        return this.c.a(r13, r10);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}
