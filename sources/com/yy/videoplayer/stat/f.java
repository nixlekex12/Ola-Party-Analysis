package com.yy.videoplayer.stat;

import com.yy.videoplayer.utils.n;

/* JADX INFO: loaded from: classes10.dex */
public class f {
    private static f c;
    private String a;
    public b b;

    public f() {
        this.a = "YMFPlay";
    }

    public static f a() {
        if (c != null) goto L6;
        c = new f();
    L6:
        return c;
    }

    public void b() {
        n.e(this, "[PlayView]", "upload usrBehavior notifyFirstFrameDecode");
        if (this.b == null) goto L6;
        this.b.onBehaviorEvent(this.a, "firstFrameDecode", "systemTime:" + System.currentTimeMillis(), 1);
        return;
    }

    public void c(int r5) {
        n.e(this, "[PlayView]", "upload usrBehavior notifyFirstFrameRendered, type:" + r5);
        if (this.b == null) goto L6;
        this.b.onBehaviorEvent(this.a, "firstFrameRendered", "type:" + r5 + ",systemTime:" + System.currentTimeMillis(), 1);
        return;
    }

    public void d(int r3, boolean r4) {
        n.e(this, "[Procedur]", "upload usrBehavior notifyGlManagerState, viewType:" + r3 + " state:" + r4);
    }

    public void e(String r5) {
        n.e(this, "[PlayView]", "upload usrBehavior notifyPlayerException, exceptionType:" + r5);
        b r0 = this.b;
        if (r0 == null) goto L6;
        r0.onBehaviorEvent(this.a, "playerException", r5, 1);
        return;
    }

    public void f(int r3, long r4, boolean r6) {
        n.e(this, "[PlayView]", "upload usrBehavior notifyPlayerViewLinkStream, viewType:" + r3 + " streamId" + r4 + " state:" + r6);
        if (this.b == null) goto L10;
        StringBuilder r0 = new StringBuilder();
        r0.append("viewType:");
        r0.append(r3);
        r0.append(",streamId:");
        r0.append(r4);
        r0.append(",state:");
        if (r6 == false) goto L7;
        String r5 = "1";
    L8:
        r0.append(r5);
        this.b.onBehaviorEvent(this.a, "viewLinkState", r0.toString(), 1);
        return;
    L7:
        r5 = "0";
        goto L8
    }

    public void g(int r4, boolean r5) {
        n.e(this, "[PlayView]", "upload usrBehavior notifyPlayerViewOnSurface, viewType:" + r4 + " state:" + r5);
        if (this.b == null) goto L10;
        StringBuilder r0 = new StringBuilder();
        r0.append("viewType:");
        r0.append(r4);
        r0.append(",state:");
        if (r5 == false) goto L7;
        String r6 = "1";
    L8:
        r0.append(r6);
        this.b.onBehaviorEvent(this.a, "viewDisplayState", r0.toString(), 1);
        return;
    L7:
        r6 = "0";
        goto L8
    }

    public void h(long r3, int r5, boolean r6) {
        n.e(this, "[Decoder ]", "upload usrBehavior notifyVideoDecoderIdState, streamId:" + r3 + " decoderType:" + r5 + " state:" + r6);
        if (this.b == null) goto L10;
        StringBuilder r0 = new StringBuilder();
        r0.append("decoderType:");
        r0.append(r5);
        r0.append(",streamId:");
        r0.append(r3);
        r0.append(",state:");
        if (r6 == false) goto L7;
        String r4 = "1";
    L8:
        r0.append(r4);
        this.b.onBehaviorEvent(this.a, "decoderState", r0.toString(), 1);
        return;
    L7:
        r4 = "0";
        goto L8
    }

    public void i(int r4, boolean r5) {
        n.e(this, "[PlayView]", "upload usrBehavior notifyVideoPlayerViewState, viewType:" + r4 + " state:" + r5);
        if (this.b == null) goto L10;
        StringBuilder r0 = new StringBuilder();
        r0.append("viewType:");
        r0.append(r4);
        r0.append(",state:");
        if (r5 == false) goto L7;
        String r6 = "1";
    L8:
        r0.append(r6);
        this.b.onBehaviorEvent(this.a, "viewState", r0.toString(), 1);
        return;
    L7:
        r6 = "0";
        goto L8
    }

    public void j(b r1) {
        this.b = r1;
    }
}
