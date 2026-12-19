package com.facebook.appevents.internal;

import android.os.AsyncTask;
import androidx.annotation.VisibleForTesting;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class j extends AsyncTask<String, Void, Boolean> {

    @NotNull
    private final String a;

    @NotNull
    private final File b;

    @NotNull
    private final a c;

    @Metadata
    public interface a {
        void a(@NotNull File r1);
    }

    public j(@NotNull String r2, @NotNull File r3, @NotNull a r4) {
        Intrinsics.checkNotNullParameter(r2, "uriStr");
        Intrinsics.checkNotNullParameter(r3, "destFile");
        Intrinsics.checkNotNullParameter(r4, "onSuccess");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @VisibleForTesting
    @NotNull
    public Boolean a(@NotNull String... r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L21;
        return null;
    L21:
    L16:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    L6:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L22;
        return null;
    L22:
        Intrinsics.checkNotNullParameter(r5, "args");     // Catch: Throwable -> L13
        URL r6 = new URL(this.a);     // Catch: Exception -> L11 Throwable -> L13
        int r0 = r6.openConnection().getContentLength();     // Catch: Exception -> L11 Throwable -> L13
        DataInputStream r2 = new DataInputStream(r6.openStream());     // Catch: Exception -> L11 Throwable -> L13
        byte[] r7 = new byte[r0];     // Catch: Exception -> L11 Throwable -> L13
        r2.readFully(r7);     // Catch: Exception -> L11 Throwable -> L13
        r2.close();     // Catch: Exception -> L11 Throwable -> L13
        DataOutputStream r1 = new DataOutputStream(new FileOutputStream(this.b));     // Catch: Exception -> L11 Throwable -> L13
        r1.write(r7);     // Catch: Exception -> L11 Throwable -> L13
        r1.flush();     // Catch: Exception -> L11 Throwable -> L13
        r1.close();     // Catch: Exception -> L11 Throwable -> L13
        return Boolean.TRUE;
    L11:
        return Boolean.FALSE;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L16
        return null;
    }

    protected void b(boolean r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L19;
        return;
    L19:
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L8;
        return;
    L8:
        if (r2 == false) goto L21;
        this.c.a(this.b);     // Catch: Throwable -> L11
    L22:
        return;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L14
        return;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Boolean doInBackground(String[] r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return null;
    L18:
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    L6:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return null;
    L16:
        return a(r3);
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L13
        return null;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Boolean r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return;
    L18:
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return;
    L16:
        b(r2.booleanValue());     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L13
    }
}
