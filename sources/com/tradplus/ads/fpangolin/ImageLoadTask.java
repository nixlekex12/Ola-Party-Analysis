package com.tradplus.ads.fpangolin;

import android.annotation.SuppressLint;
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
@SuppressLint({"NewApi"})
public abstract class ImageLoadTask extends AsyncTask<Void, Void, Drawable> {
    private String url;

    public ImageLoadTask(String r1) {
        this.url = r1;
    }

    /* JADX INFO: renamed from: doInBackground, reason: avoid collision after fix types in other method */
    protected Drawable doInBackground2(Void... r8) {
        InputStream r0 = (InputStream) new URL(this.url).openConnection().getContent();     // Catch: Throwable -> L24 IOException -> L26 MalformedURLException -> L36
    L76:
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();     // Catch: Throwable -> L18 IOException -> L20 MalformedURLException -> L22
    L74:
        byte[] r2 = new byte[4096];     // Catch: IOException -> L14 MalformedURLException -> L16 Throwable -> L46
    L7:
        int r3 = r0.read(r2);     // Catch: IOException -> L14 MalformedURLException -> L16 Throwable -> L46
        if (r3 == (-1)) goto L10;
        r1.write(r2, 0, r3);     // Catch: IOException -> L14 MalformedURLException -> L16 Throwable -> L46
        goto L7
    L10:
        byte[] r4 = r1.toByteArray();     // Catch: IOException -> L14 MalformedURLException -> L16 Throwable -> L46
        BitmapDrawable r5 = new BitmapDrawable(BitmapFactory.decodeByteArray(r4, 0, r4.length));     // Catch: IOException -> L14 MalformedURLException -> L16 Throwable -> L46
        r0.close();     // Catch: Throwable -> L54
    L67:
        r1.close();     // Catch: Throwable -> L55
    L45:
        return r5;
    L16:
        e = e;
    L38:
        e.printStackTrace();     // Catch: Throwable -> L46
        if (r0 != null) goto L60;
    L43:
        if (r1 == null) goto L80;
    L62:
        r1.close();     // Catch: Throwable -> L56
        return null;
    L82:
        return null;
    L80:
        return null;
    L60:
        r0.close();     // Catch: Throwable -> L42
    L14:
        e = e;
    L28:
        e.printStackTrace();     // Catch: Throwable -> L46
        if (r0 != null) goto L71;
    L33:
        if (r1 != null) goto L62;
        return null;
    L71:
        r0.close();     // Catch: Throwable -> L32
    L22:
        e = e;
        r1 = null;
    L20:
        e = e;
        r1 = null;
    L18:
        th = move-exception;
        ByteArrayOutputStream r6 = null;
        Throwable th = th;
    L47:
        if (r0 != null) goto L69;
    L51:
        if (r6 == null) goto L83;
        r6.close();     // Catch: Throwable -> L57
        throw th;
    L84:
        throw th;
    L83:
        throw th;
    L69:
        r0.close();     // Catch: Throwable -> L50
    L46:
        th = th;
    L36:
        e = e;
        r0 = null;
        r1 = null;
    L26:
        e = e;
        r0 = null;
        r1 = null;
    L24:
        th = move-exception;
        r6 = null;
        th = th;
        r0 = null;
        goto L47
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
