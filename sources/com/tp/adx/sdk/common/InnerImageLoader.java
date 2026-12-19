package com.tp.adx.sdk.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tp.adx.sdk.util.ImageLoader;
import com.tp.adx.sdk.util.ResourceEntry;

/* JADX INFO: loaded from: classes4.dex */
public class InnerImageLoader {
    public static InnerImageLoader c;
    public Context a;
    public ImageLoader b;

    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ ImageView b;
        public final /* synthetic */ InnerImageLoader c;

        /* JADX INFO: renamed from: com.tp.adx.sdk.common.InnerImageLoader$a$a, reason: collision with other inner class name */
        public class C0640a implements ImageLoader.ImageLoaderListener {
            public final /* synthetic */ a a;

            public C0640a(a r1) {
                this.a = r1;
            }

            @Override // com.tp.adx.sdk.util.ImageLoader.ImageLoaderListener
            public void onFail(String r1, String r2) {
            }

            @Override // com.tp.adx.sdk.util.ImageLoader.ImageLoaderListener
            public void onSuccess(String r1, Bitmap r2) {
                ImageView r3 = this.a.b;
                if (r3 == null) goto L7;
                if (r2 == null) goto L8;
                r3.setImageBitmap(r2);
                return;
            L8:
                return;
            }
        }

        public a(InnerImageLoader r1, String r2, ImageView r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.length() <= 0) goto L10;
            C0640a r1 = new C0640a(this);
            this.c.b.load(new ResourceEntry(1, this.a), 0, 0, r1);
            return;
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ ImageLoader.ImageLoaderListener b;
        public final /* synthetic */ InnerImageLoader c;

        public b(InnerImageLoader r1, String r2, ImageLoader.ImageLoaderListener r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.length() <= 0) goto L10;
            this.c.b.load(new ResourceEntry(1, this.a), 0, 0, this.b);
            return;
        }
    }

    public InnerImageLoader() {
        a();
    }

    public static InnerImageLoader getInstance() {
        if (c != null) goto L15;
        monitor-enter(InnerImageLoader.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new InnerImageLoader();     // Catch: Throwable -> L11
    L9:
        monitor-exit(InnerImageLoader.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    public final void a() {
        Context r0 = GlobalInner.getInstance().getContext();
        this.a = r0;
        this.b = ImageLoader.getInstance(r0);
    }

    public void loadAllImage(ImageView r4, String r5, ImageLoader.ImageLoaderListener r6) {
        if (r4 != null) goto L5;
        new ImageView(this.a);
    L5:
        if (r5 != null) goto L7;
    L13:
        r6.onFail(r5, "");
        return;
    L7:
        if (r5.length() <= 0) goto L13;
        this.b.load(new ResourceEntry(1, r5), 0, 0, r6);     // Catch: Exception -> L11
        return;
    L11:
        r6.onFail(r5, "");
    }

    public void loadImage(ImageView r3, String r4) {
        InnerTaskManager.getInstance().runOnMainThread(new a(this, r4, r3));
    }

    public void loadImage(String r3, ImageLoader.ImageLoaderListener r4) {
        InnerTaskManager.getInstance().runOnMainThread(new b(this, r3, r4));
    }
}
