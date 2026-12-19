package com.opensource.svgaplayer.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.Nullable;
import com.opensource.svgaplayer.recycle.RecyclableBufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface e {

    public static final class a implements e {
        private final byte[] a;

        public a(byte[] r1) {
            this.a = r1;
        }

        @Override // com.opensource.svgaplayer.bitmap.e
        @Nullable
        public Bitmap a(BitmapFactory.Options r2) {
            return h.c(this.a, r2);
        }
    }

    public static final class b implements e {
        private final File a;
        private final com.opensource.svgaplayer.recycle.b b;

        public b(File r1, com.opensource.svgaplayer.recycle.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.opensource.svgaplayer.bitmap.e
        @Nullable
        public Bitmap a(BitmapFactory.Options r5) throws FileNotFoundException {
            RecyclableBufferedInputStream r0 = null;
            RecyclableBufferedInputStream r1 = new RecyclableBufferedInputStream(new FileInputStream(this.a), this.b);     // Catch: Throwable -> L9
            Bitmap r6 = h.e(r1, r5);     // Catch: Throwable -> L7
            r1.close();     // Catch: IOException -> L13
        L6:
            return r6;
        L7:
            th = th;
            r0 = r1;
        L10:
            if (r0 != null) goto L21;
        L12:
            throw th;
        L21:
            r0.close();     // Catch: IOException -> L14
        L9:
            th = th;
            goto L10
        }
    }

    @Nullable
    Bitmap a(BitmapFactory.Options r1) throws IOException;
}
