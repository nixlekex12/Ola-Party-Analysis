package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class k5 extends t1 {

    @NotNull
    public static final k5 c = null;

    @NotNull
    public static AtomicBoolean d;

    static {
        c = new k5();
        d = new AtomicBoolean(true);
    }

    public k5() {
    }

    @NotNull
    public JSONObject b() {
        JSONObject r0 = new JSONObject();
        r0.put("a-audioBannerEnabled", String.valueOf(d.get()));
        if ((!d.get()) == false) goto L6;
        return r0;
    L6:
        if (a() == 0) goto L8;
        r0.put("a-lastAudioBannerPlayedTs", String.valueOf(a()));
    L8:
        int r1 = this.b;
        if (r1 <= 0) goto L11;
        r0.put("a-audioBannerFreq", String.valueOf(r1));
    L11:
        Context r2 = vc.d();
        if (r2 == null) goto L16;
        int r3 = t6.b.a(r2, "banner_audio_pref_file").a("user_mute_count", -1);
        if (r3 <= 0) goto L16;
        r0.put("a-b-umc", String.valueOf(r3));
    L16:
        return r0;
    }
}
