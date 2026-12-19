package com.inmobi.ads.banner;

import android.view.View;
import android.view.ViewGroup;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.media.k5;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InMobiBannerAudioManager {

    @NotNull
    public static final InMobiBannerAudioManager INSTANCE = null;

    static {
        INSTANCE = new InMobiBannerAudioManager();
    }

    public InMobiBannerAudioManager() {
    }

    @JvmStatic
    public static final void setAudioEnabled(boolean r1) {
        k5.d.set(r1);
    }

    @JvmStatic
    public static final <T extends ViewGroup> void setAudioListener(@NotNull T r1, @NotNull AudioListener r2) {
        Intrinsics.checkNotNullParameter(r1, "t");
        Intrinsics.checkNotNullParameter(r2, "audioListener");
        InMobiBanner r3 = INSTANCE.a(r1);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isAudioAd() == false) goto L9;
        r3.setAudioListener(r2);
        return;
    }

    public final InMobiBanner a(ViewGroup r5) {
        int r1 = 0;
        if ((r5 instanceof InMobiBanner) == true) goto L5;
        int r0 = r5.getChildCount();
        if (r0 <= 0) goto L26;
    L14:
        int r2 = r1 + 1;
        View r3 = r5.getChildAt(r1);
        if ((r3 instanceof ViewGroup) == false) goto L19;
        InMobiBanner r4 = a((ViewGroup) r3);
        if (r4 == null) goto L19;
        return r4;
    L19:
        if (r2 >= r0) goto L27;
        r1 = r2;
        goto L14
    L27:
        return null;
    L26:
        return null;
    L5:
        if (r5.getVisibility() == 0) goto L7;
    L9:
        if (r1 != 0) goto L11;
        return null;
    L11:
        return (InMobiBanner) r5;
    L7:
        if (r5.isShown() == false) goto L9;
        r1 = 1;
        goto L9
    }
}
