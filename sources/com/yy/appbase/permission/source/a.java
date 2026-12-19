package com.yy.appbase.permission.source;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.c;

/* JADX INFO: loaded from: classes5.dex */
public class a extends b {
    private static int c = 1;
    private Activity a;
    private InterfaceC0756a b;

    /* JADX INFO: renamed from: com.yy.appbase.permission.source.a$a, reason: collision with other inner class name */
    public interface InterfaceC0756a {
        void a(int r1, b.a r2);
    }

    static {
    }

    public a(Activity r1, InterfaceC0756a r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.yy.appbase.permission.source.b
    public Context a() {
        return this.a;
    }

    @Override // com.yy.appbase.permission.source.b
    public void c(String[] r3, b.a r4) {
        if (Build.VERSION.SDK_INT < 23) goto L10;
        if (r4 == null) goto L8;
        InterfaceC0756a r0 = this.b;
        if (r0 == null) goto L8;
        r0.a(c, r4);
    L8:
        c.a(this.a, r3, c);
        c++;
        return;
    }

    @Override // com.yy.appbase.permission.source.b
    public void d(Intent r2) {
        this.a.startActivity(r2);
    }
}
