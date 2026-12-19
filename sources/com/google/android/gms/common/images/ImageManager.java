package com.google.android.gms.common.images;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.internal.base.zam;
import com.google.android.gms.internal.base.zat;
import com.google.android.gms.internal.base.zau;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageManager {
    private static final Object zaa = null;
    private static final HashSet zab = null;
    private static ImageManager zac;
    private final Context zad;
    private final Handler zae;
    private final ExecutorService zaf;
    private final zam zag;
    private final Map zah;
    private final Map zai;
    private final Map zaj;

    @KeepName
    private final class ImageReceiver extends ResultReceiver {
        final /* synthetic */ ImageManager zaa;
        private final Uri zab;
        private final ArrayList zac;

        ImageReceiver(ImageManager r2, Uri r3) {
            this.zaa = r2;
            super(new zau(Looper.getMainLooper()));
            this.zab = r3;
            this.zac = new ArrayList();
        }

        static /* bridge */ /* synthetic */ ArrayList zaa(ImageReceiver r0) {
            return r0.zac;
        }

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int r4, Bundle r5) {
            ParcelFileDescriptor r6 = (ParcelFileDescriptor) r5.getParcelable("com.google.android.gms.extra.fileDescriptor");
            ImageManager r7 = this.zaa;
            ImageManager.zai(r7).execute(new zaa(r7, this.zab, r6));
        }

        public final void zab(zag r2) {
            Asserts.checkMainThread("ImageReceiver.addImageRequest() must be called in the main thread");
            this.zac.add(r2);
        }

        public final void zac(zag r2) {
            Asserts.checkMainThread("ImageReceiver.removeImageRequest() must be called in the main thread");
            this.zac.remove(r2);
        }

        public final void zad() {
            Intent r0 = new Intent("com.google.android.gms.common.images.LOAD_IMAGE");
            r0.setPackage("com.google.android.gms");
            r0.putExtra("com.google.android.gms.extras.uri", this.zab);
            r0.putExtra("com.google.android.gms.extras.resultReceiver", this);
            r0.putExtra("com.google.android.gms.extras.priority", 3);
            ImageManager.zaa(this.zaa).sendBroadcast(r0);
        }
    }

    public interface OnImageLoadedListener {
        void onImageLoaded(@NonNull Uri r1, @Nullable Drawable r2, boolean r3);
    }

    static {
        zaa = new Object();
        zab = new HashSet();
    }

    private ImageManager(Context r2, boolean r3) {
        this.zad = r2.getApplicationContext();
        this.zae = new zau(Looper.getMainLooper());
        this.zaf = zat.zaa().zab(4, 2);
        this.zag = new zam();
        this.zah = new HashMap();
        this.zai = new HashMap();
        this.zaj = new HashMap();
    }

    @NonNull
    public static ImageManager create(@NonNull Context r2) {
        if (zac != null) goto L6;
        zac = new ImageManager(r2, false);
    L6:
        return zac;
    }

    static /* bridge */ /* synthetic */ Context zaa(ImageManager r0) {
        return r0.zad;
    }

    static /* bridge */ /* synthetic */ Handler zab(ImageManager r0) {
        return r0.zae;
    }

    static /* bridge */ /* synthetic */ zam zac(ImageManager r0) {
        return r0.zag;
    }

    static /* bridge */ /* synthetic */ Object zad() {
        return zaa;
    }

    static /* bridge */ /* synthetic */ HashSet zae() {
        return zab;
    }

    static /* bridge */ /* synthetic */ Map zaf(ImageManager r0) {
        return r0.zaj;
    }

    static /* bridge */ /* synthetic */ Map zag(ImageManager r0) {
        return r0.zah;
    }

    static /* bridge */ /* synthetic */ Map zah(ImageManager r0) {
        return r0.zai;
    }

    static /* bridge */ /* synthetic */ ExecutorService zai(ImageManager r0) {
        return r0.zaf;
    }

    public void loadImage(@NonNull ImageView r2, int r3) {
        zaj(new zae(r2, r3));
    }

    public void loadImage(@NonNull ImageView r2, @NonNull Uri r3) {
        zaj(new zae(r2, r3));
    }

    public void loadImage(@NonNull ImageView r2, @NonNull Uri r3, int r4) {
        zae r0 = new zae(r2, r3);
        r0.zab = r4;
        zaj(r0);
    }

    public void loadImage(@NonNull OnImageLoadedListener r2, @NonNull Uri r3) {
        zaj(new zaf(r2, r3));
    }

    public void loadImage(@NonNull OnImageLoadedListener r2, @NonNull Uri r3, int r4) {
        zaf r0 = new zaf(r2, r3);
        r0.zab = r4;
        zaj(r0);
    }

    public final void zaj(zag r2) {
        Asserts.checkMainThread("ImageManager.loadImage() must be called in the main thread");
        new zab(this, r2).run();
    }
}
