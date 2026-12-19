package com.iab.omid.library.bytedance2.adsession.media;

import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.a;
import com.iab.omid.library.bytedance2.internal.h;
import com.iab.omid.library.bytedance2.utils.c;
import com.iab.omid.library.bytedance2.utils.g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class MediaEvents {
    private final a adSession;

    private MediaEvents(a r1) {
        this.adSession = r1;
    }

    private void confirmValidDuration(float r2) {
        if (r2 <= 0.0f) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Invalid Media duration");
    }

    private void confirmValidVolume(float r2) {
        if (r2 < 0.0f) goto L8;
        if (r2 > 1.0f) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("Invalid Media volume");
    }

    public static MediaEvents createMediaEvents(AdSession r2) {
        a r0 = (a) r2;
        g.a(r2, "AdSession is null");
        g.f(r0);
        g.c(r0);
        g.b(r0);
        g.h(r0);
        MediaEvents r3 = new MediaEvents(r0);
        r0.getAdSessionStatePublisher().a(r3);
        return r3;
    }

    public void adUserInteraction(InteractionType r3) {
        g.a(r3, "InteractionType is null");
        g.a(this.adSession);
        JSONObject r0 = new JSONObject();
        c.a(r0, "interactionType", r3);
        this.adSession.getAdSessionStatePublisher().a("adUserInteraction", r0);
    }

    public void bufferFinish() {
        g.a(this.adSession);
        this.adSession.getAdSessionStatePublisher().a("bufferFinish");
    }

    public void bufferStart() {
        g.a(this.adSession);
        this.adSession.getAdSessionStatePublisher().a("bufferStart");
    }

    public void complete() {
        g.a(this.adSession);
        this.adSession.getAdSessionStatePublisher().a("complete");
    }

    public void firstQuartile() {
        g.a(this.adSession);
        this.adSession.getAdSessionStatePublisher().a("firstQuartile");
    }

    public void midpoint() {
        g.a(this.adSession);
        this.adSession.getAdSessionStatePublisher().a("midpoint");
    }

    public void pause() {
        g.a(this.adSession);
        this.adSession.getAdSessionStatePublisher().a("pause");
    }

    public void playerStateChange(PlayerState r3) {
        g.a(r3, "PlayerState is null");
        g.a(this.adSession);
        JSONObject r0 = new JSONObject();
        c.a(r0, "state", r3);
        this.adSession.getAdSessionStatePublisher().a("playerStateChange", r0);
    }

    public void resume() {
        g.a(this.adSession);
        this.adSession.getAdSessionStatePublisher().a("resume");
    }

    public void skipped() {
        g.a(this.adSession);
        this.adSession.getAdSessionStatePublisher().a("skipped");
    }

    public void start(float r3, float r4) {
        confirmValidDuration(r3);
        confirmValidVolume(r4);
        g.a(this.adSession);
        JSONObject r0 = new JSONObject();
        c.a(r0, "duration", Float.valueOf(r3));
        c.a(r0, "mediaPlayerVolume", Float.valueOf(r4));
        c.a(r0, "deviceVolume", Float.valueOf(h.c().b()));
        this.adSession.getAdSessionStatePublisher().a("start", r0);
    }

    public void thirdQuartile() {
        g.a(this.adSession);
        this.adSession.getAdSessionStatePublisher().a("thirdQuartile");
    }

    public void volumeChange(float r3) {
        confirmValidVolume(r3);
        g.a(this.adSession);
        JSONObject r0 = new JSONObject();
        c.a(r0, "mediaPlayerVolume", Float.valueOf(r3));
        c.a(r0, "deviceVolume", Float.valueOf(h.c().b()));
        this.adSession.getAdSessionStatePublisher().a("volumeChange", r0);
    }
}
