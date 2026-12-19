package com.facebook.soloader;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.StrictMode;
import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class c extends p {
    private Context a;
    private int b;
    private e c;

    public c(Context r3, int r4) {
        Context r0 = r3.getApplicationContext();
        this.a = r0;
        if (r0 != null) goto L5;
        Log.w("SoLoader", "context.getApplicationContext returned null, holding reference to original context.ApplicationSoSource fallbacks to: " + r3.getApplicationInfo().nativeLibraryDir);
        this.a = r3;
    L5:
        this.b = r4;
        this.c = new e(new File(this.a.getApplicationInfo().nativeLibraryDir), r4);
    }

    public static File d(Context r1) {
        return new File(r1.getApplicationInfo().nativeLibraryDir);
    }

    @Override // com.facebook.soloader.p
    public int a(String r2, int r3, StrictMode.ThreadPolicy r4) throws IOException {
        return this.c.a(r2, r3, r4);
    }

    @Override // com.facebook.soloader.p
    protected void b(int r2) throws IOException {
        this.c.b(r2);
    }

    public boolean c() throws IOException {
        File r0 = this.c.a;
        Context r1 = e();
        File r2 = d(r1);
        if (r0.equals(r2) == true) goto L6;
        int r3 = this.b | 1;
        this.b = r3;
        e r4 = new e(r2, r3);
        this.c = r4;
        r4.b(this.b);
        this.a = r1;
        return true;
    L6:
        return false;
    }

    public Context e() {
        Context r0 = this.a;     // Catch: PackageManager.NameNotFoundException -> L4
        return r0.createPackageContext(r0.getPackageName(), 0);
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // com.facebook.soloader.p
    public String toString() {
        return this.c.toString();
    }
}
