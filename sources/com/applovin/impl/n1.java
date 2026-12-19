package com.applovin.impl;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
final class n1 {
    private final AudioManager a;
    private final a b;
    private b c;
    private k1 d;
    private int e;
    private int f;
    private float g;
    private AudioFocusRequest h;
    private boolean i;

    private class a implements AudioManager.OnAudioFocusChangeListener {
        private final Handler a;
        final /* synthetic */ n1 b;

        public a(n1 r1, Handler r2) {
            this.b = r1;
            this.a = r2;
        }

        private /* synthetic */ void a(int r2) {
            n1.a(this.b, r2);
        }

        public static /* synthetic */ void a(a r0, int r1) {
            r0.a(r1);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int r3) {
            this.a.post(new i00(this, r3));
        }
    }

    public interface b {
        void b(float r1);

        void f(int r1);
    }

    public n1(Context r2, Handler r3, b r4) {
        this.g = 1.0f;
        this.a = (AudioManager) a1.a((AudioManager) r2.getApplicationContext().getSystemService("audio"));
        this.c = r4;
        this.b = new a(this, r3);
        this.e = 0;
    }

    private static int a(k1 r6) {
        if (r6 != null) goto L6;
        return 0;
    L6:
        switch(r6.c) {
            case 0: goto L21;
            case 1: goto L20;
            case 2: goto L19;
            case 3: goto L18;
            case 4: goto L19;
            case 5: goto L17;
            case 6: goto L17;
            case 7: goto L17;
            case 8: goto L17;
            case 9: goto L17;
            case 10: goto L17;
            case 11: goto L15;
            case 12: goto L17;
            case 13: goto L17;
            case 14: goto L20;
            case 15: goto L7;
            case 16: goto L10;
            default: goto L7;
        };
    L7:
        kc.d("AudioFocusManager", "Unidentified audio usage: " + r6.c);
        return 0;
    L17:
        return 3;
    L18:
        return 0;
    L19:
        return 2;
    L20:
        return 1;
    L21:
        kc.d("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
        return 1;
    L10:
        if (yp.a < 19) goto L13;
        return 4;
    L13:
        return 2;
    L15:
        if (r6.a != 1) goto L17;
        return 2;
    }

    private void a() {
        this.a.abandonAudioFocus(this.b);
    }

    private void a(int r2) {
        b r0 = this.c;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    static /* synthetic */ void a(n1 r0, int r1) {
        r0.b(r1);
    }

    private void b() {
        if (this.e != 0) goto L6;
        return;
    L6:
        if (yp.a < 26) goto L8;
        c();
    L9:
        c(0);
        return;
    L8:
        a();
        goto L9
    }

    private void b(int r3) {
        if (r3 == (-3)) goto L15;
        if (r3 == (-2)) goto L15;
        if (r3 != (-1)) goto L8;
        a(-1);
        b();
        return;
    L8:
        if (r3 == 1) goto L11;
        kc.d("AudioFocusManager", "Unknown focus change type: " + r3);
        return;
    L11:
        c(1);
        a(1);
        return;
    L15:
        if (r3 != (-2)) goto L17;
    L20:
        a(0);
        int r4 = 2;
    L21:
        c(r4);
        return;
    L17:
        if (i() == true) goto L20;
        r4 = 3;
        goto L21
    }

    private void c() {
        AudioFocusRequest r0 = this.h;
        if (r0 == null) goto L6;
        h00.a(this.a, r0);
        return;
    }

    private void c(int r2) {
        if (this.e != r2) goto L5;
        return;
    L5:
        this.e = r2;
        if (r2 != 3) goto L8;
        float r3 = 0.2f;
    L10:
        if (this.g != r3) goto L12;
        return;
    L12:
        this.g = r3;
        b r0 = this.c;
        if (r0 == null) goto L16;
        r0.b(r3);
        return;
    L16:
        return;
    L8:
        r3 = 1.0f;
        goto L10
    }

    private boolean d(int r2) {
        if (r2 != 1) goto L5;
        return true;
    L5:
        if (this.f != 1) goto L10;
        return false;
    L10:
        return true;
    }

    private int f() {
        if (this.e != 1) goto L6;
        return 1;
    L6:
        if (yp.a < 26) goto L8;
        int r0 = h();
    L9:
        if (r0 != 1) goto L12;
        c(1);
        return 1;
    L12:
        c(0);
        return -1;
    L8:
        r0 = g();
        goto L9
    }

    private int g() {
        return this.a.requestAudioFocus(this.b, yp.e(((k1) a1.a(this.d)).c), this.f);
    }

    private int h() {
        AudioFocusRequest r0 = this.h;
        if (r0 != null) goto L5;
    L6:
        if (r0 != null) goto L8;
        AudioFocusRequest.Builder r1 = new AudioFocusRequest.Builder(this.f);
    L9:
        boolean r2 = i();
        this.h = f00.a(e00.a(d00.a(c00.a(r1, ((k1) a1.a(this.d)).a()), r2), this.b));
        this.i = false;
    L11:
        return g00.a(this.a, this.h);
    L8:
        r1 = new AudioFocusRequest.Builder(this.h);
        goto L9
    L5:
        if (this.i == false) goto L11;
        goto L6
    }

    private boolean i() {
        k1 r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.a != 1) goto L7;
        return true;
    }

    public int a(boolean r2, int r3) {
        if (d(r3) == false) goto L8;
        b();
        if (r2 == false) goto L11;
        return 1;
    L11:
        return -1;
    L8:
        if (r2 == true) goto L10;
        return -1;
    L10:
        return f();
    }

    public void b(k1 r2) {
        if (yp.a(this.d, r2) == true) goto L11;
        this.d = r2;
        int r3 = a(r2);
        this.f = r3;
        boolean r0 = true;
        if (r3 == 1) goto L9;
        if (r3 == 0) goto L9;
        r0 = false;
    L9:
        a1.a(r0, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
        return;
    }

    public float d() {
        return this.g;
    }

    public void e() {
        this.c = null;
        b();
    }
}
