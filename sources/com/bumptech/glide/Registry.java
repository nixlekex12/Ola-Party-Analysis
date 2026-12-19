package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Registry {
    private final p a;
    private final com.bumptech.glide.provider.a b;
    private final com.bumptech.glide.provider.e c;
    private final com.bumptech.glide.provider.f d;
    private final com.bumptech.glide.load.data.f e;
    private final com.bumptech.glide.load.resource.transcode.f f;
    private final com.bumptech.glide.provider.b g;
    private final com.bumptech.glide.provider.d h;
    private final com.bumptech.glide.provider.c i;
    private final androidx.core.util.e<List<Throwable>> j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String r1) {
            super(r1);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Class<?> r3, @NonNull Class<?> r4) {
            super("Failed to find any ModelLoaders for model: " + r3 + " and data: " + r4);
        }

        public NoModelLoaderAvailableException(@NonNull Object r3) {
            super("Failed to find any ModelLoaders registered for model class: " + r3.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M r3, @NonNull List<n<M, ?>> r4) {
            super("Found ModelLoaders for model class: " + r4 + ", but none that handle this specific model instance: " + r3);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> r3) {
            super("Failed to find result encoder for resource class: " + r3 + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> r3) {
            super("Failed to find source encoder for data class: " + r3);
        }
    }

    public Registry() {
        this.h = new com.bumptech.glide.provider.d();
        this.i = new com.bumptech.glide.provider.c();
        androidx.core.util.e<List<Throwable>> r0 = com.bumptech.glide.util.pool.a.e();
        this.j = r0;
        this.a = new p(r0);
        this.b = new com.bumptech.glide.provider.a();
        this.c = new com.bumptech.glide.provider.e();
        this.d = new com.bumptech.glide.provider.f();
        this.e = new com.bumptech.glide.load.data.f();
        this.f = new com.bumptech.glide.load.resource.transcode.f();
        this.g = new com.bumptech.glide.provider.b();
        v(Arrays.asList(new String[]{"Animation", "Bitmap", "BitmapDrawable"}));
    }

    @NonNull
    private <Data, TResource, Transcode> List<com.bumptech.glide.load.engine.g<Data, TResource, Transcode>> f(@NonNull Class<Data> r12, @NonNull Class<TResource> r13, @NonNull Class<Transcode> r14) {
        ArrayList r0 = new ArrayList();
        Iterator r15 = this.c.d(r12, r13).iterator();
    L4:
        if (r15.hasNext() == false) goto L9;
        Class r1 = (Class) r15.next();
        Iterator r9 = this.f.b(r1, r14).iterator();
    L7:
        if (r9.hasNext() == false) goto L4;
        Class r5 = (Class) r9.next();
        r0.add(new com.bumptech.glide.load.engine.g(r12, r1, r5, this.c.b(r12, r1), this.f.a(r1, r5), this.j));
        goto L7
    L9:
        return r0;
    }

    @NonNull
    public <Data> Registry a(@NonNull Class<Data> r2, @NonNull com.bumptech.glide.load.a<Data> r3) {
        this.b.a(r2, r3);
        return this;
    }

    @NonNull
    public <TResource> Registry b(@NonNull Class<TResource> r2, @NonNull com.bumptech.glide.load.h<TResource> r3) {
        this.d.a(r2, r3);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry c(@NonNull Class<Data> r2, @NonNull Class<TResource> r3, @NonNull com.bumptech.glide.load.g<Data, TResource> r4) {
        e("legacy_append", r2, r3, r4);
        return this;
    }

    @NonNull
    public <Model, Data> Registry d(@NonNull Class<Model> r2, @NonNull Class<Data> r3, @NonNull o<Model, Data> r4) {
        this.a.a(r2, r3, r4);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry e(@NonNull String r2, @NonNull Class<Data> r3, @NonNull Class<TResource> r4, @NonNull com.bumptech.glide.load.g<Data, TResource> r5) {
        this.c.a(r2, r5, r3, r4);
        return this;
    }

    @NonNull
    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> r0 = this.g.b();
        if (r0.isEmpty() == true) goto L6;
        return r0;
    L6:
        throw new NoImageHeaderParserException();
    }

    @Nullable
    public <Data, TResource, Transcode> q<Data, TResource, Transcode> h(@NonNull Class<Data> r10, @NonNull Class<TResource> r11, @NonNull Class<Transcode> r12) {
        q<Data, TResource, Transcode> r0 = this.i.a(r10, r11, r12);
        if (this.i.c(r0) == false) goto L5;
        return null;
    L5:
        if (r0 != null) goto L11;
        List<com.bumptech.glide.load.engine.g<Data, TResource, Transcode>> r7 = f(r10, r11, r12);
        if (r7.isEmpty() == false) goto L9;
        r0 = null;
    L10:
        this.i.d(r10, r11, r12, r0);
        goto L11
    L9:
        r0 = new q(r10, r11, r12, r7, this.j);
    L11:
        return r0;
    }

    @NonNull
    public <Model> List<n<Model, ?>> i(@NonNull Model r2) {
        return this.a.d(r2);
    }

    @NonNull
    public <Model, TResource, Transcode> List<Class<?>> j(@NonNull Class<Model> r6, @NonNull Class<TResource> r7, @NonNull Class<Transcode> r8) {
        List<Class<?>> r0 = this.h.a(r6, r7, r8);
        if (r0 != null) goto L16;
        r0 = new ArrayList();
        Iterator<Class<?>> r1 = this.a.c(r6).iterator();
    L6:
        if (r1.hasNext() == false) goto L15;
        Class<?> r2 = r1.next();
        Iterator r3 = this.c.d(r2, r7).iterator();
    L9:
        if (r3.hasNext() == false) goto L6;
        Class<?> r4 = (Class) r3.next();
        if (this.f.b(r4, r8).isEmpty() == true) goto L9;
        if (r0.contains(r4) == true) goto L9;
        r0.add(r4);
        goto L9
    L15:
        this.h.b(r6, r7, r8, Collections.unmodifiableList(r0));
    L16:
        return r0;
    }

    @NonNull
    public <X> com.bumptech.glide.load.h<X> k(@NonNull t<X> r3) throws NoResultEncoderAvailableException {
        com.bumptech.glide.load.h<X> r0 = this.d.b(r3.b());
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new NoResultEncoderAvailableException(r3.b());
    }

    @NonNull
    public <X> com.bumptech.glide.load.data.e<X> l(@NonNull X r2) {
        return this.e.a(r2);
    }

    @NonNull
    public <X> com.bumptech.glide.load.a<X> m(@NonNull X r3) throws NoSourceEncoderAvailableException {
        com.bumptech.glide.load.a<X> r0 = this.b.b(r3.getClass());
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new NoSourceEncoderAvailableException(r3.getClass());
    }

    public boolean n(@NonNull t<?> r2) {
        if (this.d.b(r2.b()) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @NonNull
    public <TResource> Registry o(@NonNull Class<TResource> r2, @NonNull com.bumptech.glide.load.h<TResource> r3) {
        this.d.c(r2, r3);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry p(@NonNull Class<Data> r2, @NonNull Class<TResource> r3, @NonNull com.bumptech.glide.load.g<Data, TResource> r4) {
        q("legacy_prepend_all", r2, r3, r4);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry q(@NonNull String r2, @NonNull Class<Data> r3, @NonNull Class<TResource> r4, @NonNull com.bumptech.glide.load.g<Data, TResource> r5) {
        this.c.e(r2, r5, r3, r4);
        return this;
    }

    @NonNull
    public Registry r(@NonNull ImageHeaderParser r2) {
        this.g.a(r2);
        return this;
    }

    @NonNull
    public Registry s(@NonNull com.bumptech.glide.load.data.e.a<?> r2) {
        this.e.b(r2);
        return this;
    }

    @NonNull
    public <TResource, Transcode> Registry t(@NonNull Class<TResource> r2, @NonNull Class<Transcode> r3, @NonNull com.bumptech.glide.load.resource.transcode.e<TResource, Transcode> r4) {
        this.f.c(r2, r3, r4);
        return this;
    }

    @NonNull
    public <Model, Data> Registry u(@NonNull Class<Model> r2, @NonNull Class<Data> r3, @NonNull o<? extends Model, ? extends Data> r4) {
        this.a.f(r2, r3, r4);
        return this;
    }

    @NonNull
    public final Registry v(@NonNull List<String> r3) {
        ArrayList r0 = new ArrayList(r3.size());
        r0.add("legacy_prepend_all");
        Iterator<String> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(r4.next());
        goto L4
    L6:
        r0.add("legacy_append");
        this.c.f(r0);
        return this;
    }
}
