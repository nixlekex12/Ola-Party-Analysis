package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements e<ParcelFileDescriptor> {
    private final InternalRewinder a;

    @RequiresApi
    private static final class InternalRewinder {
        private final ParcelFileDescriptor a;

        InternalRewinder(ParcelFileDescriptor r1) {
            this.a = r1;
        }

        ParcelFileDescriptor rewind() throws IOException {
            Os.lseek(this.a.getFileDescriptor(), 0, OsConstants.SEEK_SET);     // Catch: ErrnoException -> L5
            return this.a;
        L5:
            e = move-exception;
            throw new IOException(e);
        }
    }

    @RequiresApi
    public static final class a implements e.a<ParcelFileDescriptor> {
        public a() {
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public Class<ParcelFileDescriptor> a() {
            return ParcelFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.data.e.a
        @NonNull
        public /* bridge */ /* synthetic */ e<ParcelFileDescriptor> b(@NonNull ParcelFileDescriptor r1) {
            return c(r1);
        }

        @NonNull
        public e<ParcelFileDescriptor> c(@NonNull ParcelFileDescriptor r2) {
            return new ParcelFileDescriptorRewinder(r2);
        }
    }

    @RequiresApi
    public ParcelFileDescriptorRewinder(ParcelFileDescriptor r2) {
        this.a = new InternalRewinder(r2);
    }

    public static boolean c() {
        if ("robolectric".equals(Build.FINGERPRINT) == true) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.bumptech.glide.load.data.e
    @NonNull
    @RequiresApi
    public /* bridge */ /* synthetic */ ParcelFileDescriptor a() throws IOException {
        return d();
    }

    @Override // com.bumptech.glide.load.data.e
    public void b() {
    }

    @NonNull
    @RequiresApi
    public ParcelFileDescriptor d() throws IOException {
        return this.a.rewind();
    }
}
