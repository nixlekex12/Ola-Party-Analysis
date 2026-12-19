package com.yy.videoplayer.codecrank;

import android.text.TextUtils;
import com.yy.videoplayer.utils.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    public String a;
    public String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    private ArrayList<String> h;
    private ArrayList<String> i;

    public c() {
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.c = 0;
        this.d = 775000;
        this.e = 285;
        this.f = 640000;
        this.g = 285;
        this.a = "OMX.IMG.TOPAZ.VIDEO.Encoder,OMX.sprd.h264.encoder,OMX.k3.ffmpeg.decoder,OMX.ffmpeg.video.decoder";
        List r0 = Arrays.asList("OMX.IMG.TOPAZ.VIDEO.Encoder,OMX.sprd.h264.encoder,OMX.k3.ffmpeg.decoder,OMX.ffmpeg.video.decoder".split(","));
        this.h.clear();
        this.h.addAll(r0);
        this.b = "OMX.google,OMX.SEC,c2.android,OMX.sprd";
        List r1 = Arrays.asList("OMX.google,OMX.SEC,c2.android,OMX.sprd".split(","));
        this.i.clear();
        this.i.addAll(r1);
    }

    public void a(c r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.c = r3.c;
        this.f = r3.f;
        this.g = r3.g;
        this.d = r3.d;
        this.e = r3.e;
        String r0 = r3.a;
        this.a = r0;
        this.b = r3.b;
        if (TextUtils.isEmpty(r0) == false) goto L7;
        this.h.clear();
    L11:
        if (TextUtils.isEmpty(this.b) == false) goto L13;
        this.i.clear();
    L16:
        n.e(this, "[RankTask]", "VideoAutoPresetParam assign : " + toString());
        return;
    L13:
        String[] r4 = this.b.split(",");
        if (r4.length == 0) goto L16;
        List r5 = Arrays.asList(r4);
        this.i.clear();
        this.i.addAll(r5);
        goto L16
    L7:
        String[] r6 = this.a.split(",");
        if (r6.length == 0) goto L11;
        List r7 = Arrays.asList(r6);
        this.h.clear();
        this.h.addAll(r7);
        goto L11
    }

    public ArrayList<String> b() {
        return this.h;
    }

    public ArrayList<String> c() {
        return this.i;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L27:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L27;
        c r6 = (c) r5;
        if (this.c == r6.c) goto L13;
    L25:
        return false;
    L13:
        if (this.d != r6.d) goto L25;
        if (this.e != r6.e) goto L25;
        if (this.f != r6.f) goto L25;
        if (this.g != r6.g) goto L25;
        if (this.a.equalsIgnoreCase(r6.a) == false) goto L25;
        if (this.b.equalsIgnoreCase(r6.b) == false) goto L25;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g)});
    }

    public String toString() {
        return "VideoAutoPresetParam{, autoPreset=" + this.c + ", lianmaiMinFreq=" + this.d + ", lianmaiThreshold=" + this.e + ", singleMinFreq=" + this.f + ", singleThreshold=" + this.g + ", errCodecStr='" + this.a + "', softPrefixesStr='" + this.b + "', errCodecList=" + this.h + ", softPrefixesList=" + this.i + '}';
    }
}
