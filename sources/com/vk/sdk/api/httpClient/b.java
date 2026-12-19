package com.vk.sdk.api.httpClient;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.vk.sdk.api.httpClient.a<Bitmap> {
    public float i;

    class a implements VKAbstractOperation.d {
        final /* synthetic */ AbstractC0672b a;
        final /* synthetic */ b b;

        /* JADX INFO: renamed from: com.vk.sdk.api.httpClient.b$a$a, reason: collision with other inner class name */
        class RunnableC0671a implements Runnable {
            final /* synthetic */ Bitmap a;
            final /* synthetic */ a b;

            RunnableC0671a(a r1, Bitmap r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.b;
                r0.a.a(r0.b, this.a);
            }
        }

        a(b r1, AbstractC0672b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.vk.sdk.api.httpClient.VKAbstractOperation.d
        public void onComplete() {
            if (this.b.h() != VKAbstractOperation.VKOperationState.Finished) goto L8;
            b r0 = this.b;
            if (r0.f != null) goto L8;
            Bitmap r1 = r0.p();
            new Handler(Looper.getMainLooper()).post(new RunnableC0671a(this, r1));
            return;
        L8:
            AbstractC0672b r2 = this.a;
            b r3 = this.b;
            r2.b(r3, r3.i(r3.f));
        }
    }

    /* JADX INFO: renamed from: com.vk.sdk.api.httpClient.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC0672b extends VKAbstractOperation.c<b, Bitmap> {
        public AbstractC0672b() {
        }
    }

    public b(String r2) {
        super(new VKHttpClient.c(r2));
    }

    @Override // com.vk.sdk.api.httpClient.a
    public /* bridge */ /* synthetic */ Bitmap l() {
        return p();
    }

    public Bitmap p() {
        byte[] r0 = j();
        Bitmap r1 = BitmapFactory.decodeByteArray(r0, 0, r0.length);
        if (this.i > 0.0f) goto L5;
        return r1;
    L5:
        return Bitmap.createScaledBitmap(r1, (int) (r1.getWidth() * this.i), (int) (r1.getHeight() * this.i), true);
    }

    public void q(AbstractC0672b r2) {
        e(new a(this, r2));
    }
}
