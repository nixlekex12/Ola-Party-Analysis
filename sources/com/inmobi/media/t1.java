package com.inmobi.media;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public abstract class t1 {
    public long a;
    public int b;

    public t1() {
    }

    public final long a() {
        return this.a / 1000;
    }

    public final void a(boolean r5) {
        Context r0 = vc.d();
        if (r0 != null) goto L5;
        return;
    L5:
        t6 r1 = t6.b.a(r0, "banner_audio_pref_file");
        int r3 = r1.a("user_mute_count", 0);
        if (r5 == false) goto L8;
        int r6 = Math.max(0, r3 - 1);
    L9:
        r1.b("user_mute_count", r6);
        return;
    L8:
        r6 = r3 + 1;
        goto L9
    }
}
