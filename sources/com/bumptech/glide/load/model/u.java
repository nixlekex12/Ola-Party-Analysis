package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class u<Data> implements n<String, Data> {
    private final n<Uri, Data> a;

    public static final class a implements o<String, AssetFileDescriptor> {
        public a() {
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        public n<String, AssetFileDescriptor> d(@NonNull r r4) {
            return new u(r4.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements o<String, ParcelFileDescriptor> {
        public b() {
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<String, ParcelFileDescriptor> d(@NonNull r r4) {
            return new u(r4.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements o<String, InputStream> {
        public c() {
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<String, InputStream> d(@NonNull r r4) {
            return new u(r4.d(Uri.class, InputStream.class));
        }
    }

    public u(n<Uri, Data> r1) {
        this.a = r1;
    }

    @Nullable
    private static Uri e(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return null;
    L7:
        if (r2.charAt(0) == '/') goto L14;
        Uri r0 = Uri.parse(r2);
        if (r0.getScheme() == null) goto L14;
        return r0;
    L14:
        return f(r2);
    }

    private static Uri f(String r1) {
        return Uri.fromFile(new File(r1));
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a a(@NonNull String r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return c(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@NonNull String r1) {
        return d(r1);
    }

    public n.a<Data> c(@NonNull String r2, int r3, int r4, @NonNull com.bumptech.glide.load.f r5) {
        Uri r6 = e(r2);
        if (r6 != null) goto L5;
        return null;
    L5:
        if (this.a.b(r6) == true) goto L8;
        return null;
    L8:
        return this.a.a(r6, r3, r4, r5);
    }

    public boolean d(@NonNull String r1) {
        return true;
    }
}
