package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class a<Data> implements n<Uri, Data> {
    private static final int c = 22;
    private final AssetManager a;
    private final InterfaceC0164a<Data> b;

    /* JADX INFO: renamed from: com.bumptech.glide.load.model.a$a, reason: collision with other inner class name */
    public interface InterfaceC0164a<Data> {
        com.bumptech.glide.load.data.d<Data> a(AssetManager r1, String r2);
    }

    public static class b implements o<Uri, AssetFileDescriptor>, InterfaceC0164a<AssetFileDescriptor> {
        private final AssetManager a;

        public b(AssetManager r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.model.a.InterfaceC0164a
        public com.bumptech.glide.load.data.d<AssetFileDescriptor> a(AssetManager r2, String r3) {
            return new com.bumptech.glide.load.data.h(r2, r3);
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<Uri, AssetFileDescriptor> d(r r2) {
            return new a(this.a, this);
        }
    }

    public static class c implements o<Uri, InputStream>, InterfaceC0164a<InputStream> {
        private final AssetManager a;

        public c(AssetManager r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.model.a.InterfaceC0164a
        public com.bumptech.glide.load.data.d<InputStream> a(AssetManager r2, String r3) {
            return new com.bumptech.glide.load.data.m(r2, r3);
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<Uri, InputStream> d(r r2) {
            return new a(this.a, this);
        }
    }

    static {
    }

    public a(AssetManager r1, InterfaceC0164a<Data> r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a a(@NonNull Uri r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return c(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@NonNull Uri r1) {
        return d(r1);
    }

    public n.a<Data> c(@NonNull Uri r2, int r3, int r4, @NonNull com.bumptech.glide.load.f r5) {
        String r6 = r2.toString().substring(c);
        return new n.a(new com.bumptech.glide.signature.d(r2), this.b.a(this.a, r6));
    }

    public boolean d(@NonNull Uri r3) {
        if ("file".equals(r3.getScheme()) == true) goto L5;
        return false;
    L5:
        if (r3.getPathSegments().isEmpty() == false) goto L7;
        return false;
    L7:
        if ("android_asset".equals(r3.getPathSegments().get(0)) == false) goto L12;
        return true;
    L12:
        return false;
    }
}
