package com.iab.omid.library.bytedance2.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends ContentObserver {
    private final Context a;
    private final AudioManager b;
    private final a c;
    private final c d;
    private float e;

    public d(Handler r1, Context r2, a r3, c r4) {
        super(r1);
        this.a = r2;
        this.b = (AudioManager) r2.getSystemService("audio");
        this.c = r3;
        this.d = r4;
    }

    private float a() {
        int r0 = this.b.getStreamVolume(3);
        int r1 = this.b.getStreamMaxVolume(3);
        return this.c.a(r0, r1);
    }

    private boolean a(float r2) {
        if (r2 == this.e) goto L6;
        return true;
    L6:
        return false;
    }

    private void b() {
        this.d.a(this.e);
    }

    public void c() {
        this.e = a();
        b();
        this.a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean r2) {
        super.onChange(r2);
        float r3 = a();
        if (a(r3) == false) goto L6;
        this.e = r3;
        b();
        return;
    }
}
