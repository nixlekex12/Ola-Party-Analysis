package com.bytedance.sdk.openadsdk.core.yiw;

import android.view.View;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;

/* JADX INFO: loaded from: classes2.dex */
public class Mxy extends yiw {

    @NonNull
    private final MediaEvents NB;
    private boolean sUS;

    public Mxy(@NonNull AdSession r1, @NonNull AdEvents r2, @NonNull View r3, @NonNull MediaEvents r4) {
        super(r1, r2, r3);
        this.NB = r4;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yiw.yiw
    public void icD(int r2) {
        if (pvs() == true) goto L5;
        return;
    L5:
        switch(r2) {
            case 0: goto L34;
            case 1: goto L32;
            case 2: goto L30;
            case 3: goto L37;
            case 4: goto L28;
            case 5: goto L26;
            case 6: goto L24;
            case 7: goto L22;
            case 8: goto L20;
            case 9: goto L18;
            case 10: goto L16;
            case 11: goto L14;
            case 12: goto L9;
            case 13: goto L7;
            case 14: goto L30;
            default: goto L37;
        };
    L7:
        this.NB.adUserInteraction(InteractionType.CLICK);
        return;
    L9:
        MediaEvents r3 = this.NB;
        if (this.sUS == false) goto L12;
        float r0 = 0.0f;
    L13:
        r3.volumeChange(r0);
        return;
    L12:
        r0 = 1.0f;
        goto L13
    L14:
        this.NB.playerStateChange(PlayerState.NORMAL);
        return;
    L16:
        this.NB.playerStateChange(PlayerState.FULLSCREEN);
        return;
    L18:
        this.NB.complete();
        return;
    L20:
        this.NB.thirdQuartile();
        return;
    L22:
        this.NB.midpoint();
        return;
    L24:
        this.NB.firstQuartile();
        return;
    L26:
        this.NB.bufferFinish();
        return;
    L28:
        this.NB.bufferStart();
        return;
    L30:
        this.NB.skipped();
        return;
    L32:
        this.NB.resume();
        return;
    L34:
        this.NB.pause();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yiw.yiw
    public void pvs(float r2, boolean r3) {
        if (pvs() == true) goto L5;
        return;
    L5:
        MediaEvents r0 = this.NB;
        if (r3 == false) goto L8;
        float r4 = 0.0f;
    L9:
        r0.start(r2, r4);
        return;
    L8:
        r4 = 1.0f;
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.core.yiw.yiw
    public void pvs(boolean r1) {
        this.sUS = r1;
        icD(12);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yiw.yiw
    public void pvs(boolean r2, float r3) {
        if (r2 == false) goto L5;
        VastProperties r4 = VastProperties.createVastPropertiesForSkippableMedia(r3, true, Position.STANDALONE);
    L6:
        this.Jd = r4;
        pvs(2);
        return;
    L5:
        r4 = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        goto L6
    }
}
