package com.ycloud.mediaprocess;

import com.ycloud.mediarecord.MediaBase;
import com.ycloud.mediarecord.utils.MediaUtils;

/* JADX INFO: loaded from: classes4.dex */
public class c extends MediaBase {
    private double a;
    private double b;
    private String c;
    private String d;

    static {
    }

    public c() {
        this.a = -1.0d;
        this.b = -1.0d;
        setExcuteCmdId(6);
    }

    public boolean g() {
        com.ycloud.toolbox.file.a.g(this.c);
        if (com.ycloud.toolbox.file.a.d(this.d) == true) goto L5;
        return false;
    L5:
        if (com.ycloud.toolbox.file.a.b(this.c) == true) goto L8;
        return false;
    L8:
        if ((-1.0d) != this.a) goto L10;
    L12:
        StringBuilder r0 = new StringBuilder();
        r0.append("ffmpeg -y -i \"");
        r0.append(this.d);
        String r1 = "\" -ar 44100 -strict -2 \"";
    L13:
        r0.append(r1);
        r0.append(this.c);
        r0.append("\"");
        boolean r2 = executeCmd(r0.toString());
        com.ycloud.toolbox.log.c.j(this, "audioTranscode isSuccessed:" + r2);
        return r2;
    L10:
        if ((-1.0d) == this.b) goto L12;
        r0 = new StringBuilder();
        r0.append("ffmpeg -y -i \"");
        r0.append(this.d);
        r0.append("\" -ar 44100 -strict -2 -ss ");
        r0.append(this.a);
        r0.append(" -t ");
        r0.append(this.b);
        r1 = " \"";
        goto L13
    }

    public void h(double r4, double r6) {
        if (r4 >= 0.0d) goto L5;
        return;
    L5:
        if (r6 < 0.0d) goto L10;
        this.a = r4;
        this.b = r6;
        return;
    }

    public void setPath(String r2, String r3) {
        this.d = r2;
        this.c = r3;
        com.ycloud.api.process.d r4 = MediaUtils.getMediaInfo(r2);
        if (r4 == null) goto L5;
        setTotalFrame(r4.m);
        return;
    L5:
        com.ycloud.api.process.b r5 = this.mMediaListener;
        if (r5 == null) goto L10;
        r5.onError(1, "ffprobe error");
        return;
    }
}
