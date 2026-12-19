package com.bumptech.glide.load.model;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class w<Data> implements n<Uri, Data> {
    private static final Set<String> b = null;
    private final c<Data> a;

    public static final class a implements o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {
        private final ContentResolver a;

        public a(ContentResolver r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.model.w.c
        public com.bumptech.glide.load.data.d<AssetFileDescriptor> a(Uri r3) {
            return new com.bumptech.glide.load.data.a(this.a, r3);
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        public n<Uri, AssetFileDescriptor> d(r r1) {
            return new w(this);
        }
    }

    public static class b implements o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {
        private final ContentResolver a;

        public b(ContentResolver r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.model.w.c
        public com.bumptech.glide.load.data.d<ParcelFileDescriptor> a(Uri r3) {
            return new com.bumptech.glide.load.data.i(this.a, r3);
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<Uri, ParcelFileDescriptor> d(r r1) {
            return new w(this);
        }
    }

    public interface c<Data> {
        com.bumptech.glide.load.data.d<Data> a(Uri r1);
    }

    public static class d implements o<Uri, InputStream>, c<InputStream> {
        private final ContentResolver a;

        public d(ContentResolver r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.model.w.c
        public com.bumptech.glide.load.data.d<InputStream> a(Uri r3) {
            return new com.bumptech.glide.load.data.n(this.a, r3);
        }

        @Override // com.bumptech.glide.load.model.o
        public void c() {
        }

        @Override // com.bumptech.glide.load.model.o
        @NonNull
        public n<Uri, InputStream> d(r r1) {
            return new w(this);
        }
    }

    static {
        b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"file", "android.resource", RemoteMessageConst.Notification.CONTENT})));
    }

    public w(c<Data> r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a a(@NonNull Uri r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return c(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@NonNull Uri r1) {
        return d(r1);
    }

    public n.a<Data> c(@NonNull Uri r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4) {
        return new n.a(new com.bumptech.glide.signature.d(r1), this.a.a(r1));
    }

    public boolean d(@NonNull Uri r2) {
        return b.contains(r2.getScheme());
    }
}
