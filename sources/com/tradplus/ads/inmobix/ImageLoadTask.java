package com.tradplus.ads.inmobix;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ImageLoadTask extends AsyncTask<Void, Void, Drawable> {
    private String url;

    public ImageLoadTask(String r1) {
        this.url = r1;
    }

    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    protected Drawable doInBackground2(Void... r7) {
        BitmapDrawable r8 = null;
        InputStream r0 = (InputStream) new URL(this.url).openConnection().getContent();     // Catch: IOException -> L14 MalformedURLException -> L16
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();     // Catch: IOException -> L14 MalformedURLException -> L16
        byte[] r2 = new byte[4096];     // Catch: IOException -> L14 MalformedURLException -> L16
    L4:
        int r3 = r0.read(r2);     // Catch: IOException -> L14 MalformedURLException -> L16
        if (r3 == (-1)) goto L7;
        r1.write(r2, 0, r3);     // Catch: IOException -> L14 MalformedURLException -> L16
        goto L4
    L7:
        byte[] r4 = r1.toByteArray();     // Catch: IOException -> L14 MalformedURLException -> L16
        BitmapDrawable r5 = new BitmapDrawable(BitmapFactory.decodeByteArray(r4, 0, r4.length));     // Catch: IOException -> L14 MalformedURLException -> L16
    L21:
        r0.close();     // Catch: IOException -> L10 Throwable -> L12
        r1.close();     // Catch: IOException -> L10 Throwable -> L12
        return r5;
    L12:
        e = e;
        r8 = r5;
    L17:
        e.printStackTrace();
        return r8;
    L16:
        e = e;
    L14:
        e = e;
        goto L17
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ Drawable doInBackground(Void[] r1) {
        return doInBackground2(r1);
    }

    /* JADX INFO: renamed from: onPostExecute, reason: avoid collision after fix types in other method */
    protected void onPostExecute2(Drawable r1) {
        super.onPostExecute(r1);
        onRecived(r1);
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(Drawable r1) {
        onPostExecute2(r1);
    }

    public abstract void onRecived(Drawable r1);
}
