package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class s<Data> implements n<Integer, Data> {
    private final n<Uri, Data> a;
    private final Resources b;

    public static final class a implements o<Integer, AssetFileDescriptor> {
        private final Resources a;

        public a(Resources r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        public n<Integer, AssetFileDescriptor> d(r r5) {
            return new s(this.a, r5.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements o<Integer, ParcelFileDescriptor> {
        private final Resources a;

        public b(Resources r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<Integer, ParcelFileDescriptor> d(r r5) {
            return new s(this.a, r5.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements o<Integer, InputStream> {
        private final Resources a;

        public c(Resources r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<Integer, InputStream> d(r r5) {
            return new s(this.a, r5.d(Uri.class, InputStream.class));
        }
    }

    public static class d implements o<Integer, Uri> {
        private final Resources a;

        public d(Resources r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<Integer, Uri> d(r r3) {
            return new s(this.a, v.c());
        }
    }

    public s(Resources r1, n<Uri, Data> r2) {
        this.b = r1;
        this.a = r2;
    }

    @Nullable
    private Uri d(Integer r5) {
        return Uri.parse("android.resource://" + this.b.getResourcePackageName(r5.intValue()) + '/' + this.b.getResourceTypeName(r5.intValue()) + '/' + this.b.getResourceEntryName(r5.intValue()));
    L4:
        e = move-exception;
        if (com.bumptech.glide.util.m.u("ResourceLoader", 5) == false) goto L12;
        Log.w("ResourceLoader", "Received invalid resource id: " + r5, e);
        return null;
    L12:
        return null;
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a a(@NonNull Integer r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return c(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@NonNull Integer r1) {
        return e(r1);
    }

    public n.a<Data> c(@NonNull Integer r2, int r3, int r4, @NonNull com.bumptech.glide.load.f r5) {
        Uri r6 = d(r2);
        if (r6 != null) goto L6;
        return null;
    L6:
        return this.a.a(r6, r3, r4, r5);
    }

    public boolean e(@NonNull Integer r1) {
        return true;
    }
}
