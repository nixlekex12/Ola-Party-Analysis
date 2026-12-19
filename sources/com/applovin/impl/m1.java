package com.applovin.impl;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.provider.Settings;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class m1 {
    public static final m1 c = null;
    private static final m1 d = null;
    private static final int[] e = null;
    private final int[] a;
    private final int b;

    private static final class a {
        public static int[] a() {
            ab.a r0 = ab.f();
            int[] r1 = m1.a();
            int r2 = r1.length;
            int r4 = 0;
        L3:
            if (r4 >= r2) goto L8;
            int r5 = r1[r4];
            if (tz.a(new AudioFormat.Builder().setChannelMask(12).setEncoding(r5).setSampleRate(48000).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build()) == false) goto L7;
            r0.b(Integer.valueOf(r5));
        L7:
            r4 = r4 + 1;
            goto L3
        L8:
            r0.b(2);
            return pb.a(r0.a());
        }
    }

    static {
        c = new m1(new int[]{2}, 8);
        d = new m1(new int[]{2, 5, 6}, 8);
        e = new int[]{5, 6, 18, 17, 14, 7, 8};
    }

    public m1(int[] r2, int r3) {
        if (r2 == null) goto L5;
        int[] r4 = Arrays.copyOf(r2, r2.length);
        this.a = r4;
        Arrays.sort(r4);
    L6:
        this.b = r3;
        return;
    L5:
        this.a = new int[0];
        goto L6
    }

    public static m1 a(Context r2) {
        return a(r2, r2.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    static m1 a(Context r4, Intent r5) {
        if (b() == false) goto L9;
        if (Settings.Global.getInt(r4.getContentResolver(), "external_surround_sound_enabled", 0) != 1) goto L9;
        return d;
    L9:
        if (yp.a >= 29) goto L11;
    L14:
        if (r5 == null) goto L21;
        if (r5.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) goto L21;
        return new m1(r5.getIntArrayExtra("android.media.extra.ENCODINGS"), r5.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8));
    L21:
        return c;
    L11:
        if (yp.d(r4) == false) goto L14;
        return new m1(a.a(), 8);
    }

    static /* synthetic */ int[] a() {
        return e;
    }

    private static boolean b() {
        if (yp.a < 17) goto L9;
        String r0 = yp.c;
        if ("Amazon".equals(r0) == false) goto L7;
    L8:
        return true;
    L7:
        if ("Xiaomi".equals(r0) == true) goto L8;
    L9:
        return false;
    }

    public boolean a(int r2) {
        if (Arrays.binarySearch(this.a, r2) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    public int c() {
        return this.b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof m1) == true) goto L8;
        return false;
    L8:
        m1 r6 = (m1) r5;
        if (Arrays.equals(this.a, r6.a) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.b != r6.b) goto L13;
        return true;
    }

    public int hashCode() {
        return this.b + (Arrays.hashCode(this.a) * 31);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", supportedEncodings=" + Arrays.toString(this.a) + "]";
    }
}
