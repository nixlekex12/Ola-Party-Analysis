package com.ycloud.api.config;

import android.os.Build;
import android.text.TextUtils;
import com.ycloud.mediacodec.VideoEncoderType;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class i {
    private static final String i = "i";
    private static i j;
    private String a;
    private String b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;

    static {
    }

    private i() {
        if (Build.MODEL.compareToIgnoreCase("HUAWEI NXT-AL10") != 0) goto L5;
        boolean r0 = true;
    L6:
        this.c = r0;
        this.b = "";
        return;
    L5:
        r0 = false;
        goto L6
    }

    public static synchronized i d() {
        monitor-enter(i.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (j != null) goto L7;
        j = new i();     // Catch: Throwable -> L10
    L7:
        i r1 = j;     // Catch: Throwable -> L10
        monitor-exit(i.class);
        return r1;
    }

    public void a() {
        if (TextUtils.isEmpty(this.a) == false) goto L68;
        com.ycloud.toolbox.log.c.l(i, "apply dynamic params to global config return for invalid param");
        return;
    L68:
        JSONObject r2 = new JSONObject(this.a);     // Catch: JSONException -> L66
        if (r2.isNull("crf") == true) goto L10;
        h r3 = com.ycloud.common.d.d().e();     // Catch: JSONException -> L66
        r3.o = r2.optInt("crf");     // Catch: JSONException -> L66
    L10:
        if (r2.isNull("preset") == true) goto L13;
        h r1 = com.ycloud.common.d.d().e();     // Catch: JSONException -> L66
        r1.z = r2.optString("preset");     // Catch: JSONException -> L66
    L13:
        if (r2.isNull("first-bitrate") == true) goto L16;
        h r4 = com.ycloud.common.d.d().e();     // Catch: JSONException -> L66
        r4.i = r2.optInt("first-bitrate");     // Catch: JSONException -> L66
    L16:
        if (r2.isNull("second-maxbirate") == true) goto L19;
        h r5 = com.ycloud.common.d.d().e();     // Catch: JSONException -> L66
        r5.p = r2.optInt("second-maxbirate");     // Catch: JSONException -> L66
    L19:
        if (r2.isNull("profile") == true) goto L22;
        h r6 = com.ycloud.common.d.d().e();     // Catch: JSONException -> L66
        r6.r = r2.optString("profile");     // Catch: JSONException -> L66
    L22:
        if (r2.isNull("savelocal-crf") == true) goto L25;
        com.ycloud.common.d.d().e();     // Catch: JSONException -> L66
        h.F = r2.optInt("savelocal-crf");     // Catch: JSONException -> L66
    L25:
        if (r2.isNull("savelocal-maxbirate") == true) goto L28;
        com.ycloud.common.d.d().e();     // Catch: JSONException -> L66
        h.E = r2.optInt("savelocal-maxbirate");     // Catch: JSONException -> L66
    L28:
        if (r2.isNull("upload-texture-type") == true) goto L31;
        com.ycloud.common.d.d().e();     // Catch: JSONException -> L66
        h.f863J = r2.optInt("upload-texture-type");     // Catch: JSONException -> L66
    L31:
        if (r2.isNull("use-nativewindow") == true) goto L34;
        com.ycloud.common.d.d().e();     // Catch: JSONException -> L66
        h.K = r2.optBoolean("use-nativewindow");     // Catch: JSONException -> L66
    L34:
        if (r2.isNull("transition_support") == true) goto L37;
        com.ycloud.common.d.d().e();     // Catch: JSONException -> L66
        h.L = r2.optBoolean("transition_support");     // Catch: JSONException -> L66
    L37:
        if (r2.isNull("hard-encode-param") == true) goto L40;
        j(r2.optString("hard-encode-param"));     // Catch: JSONException -> L66
    L40:
        if (r2.isNull("soft-encode") == true) goto L45;
        if (r2.optInt("soft-encode") != 1) goto L45;
        h r7 = com.ycloud.common.d.d().e();     // Catch: JSONException -> L66
        r7.n = VideoEncoderType.SOFT_ENCODER_X264;     // Catch: JSONException -> L66
    L45:
        if (r2.isNull("ijkplayer") == true) goto L50;
        if (r2.optInt("ijkplayer") != 1) goto L50;
        m(true);     // Catch: JSONException -> L66
    L50:
        if (r2.isNull("forbid-setVideoStabilization") == true) goto L55;
        if (r2.optInt("forbid-setVideoStabilization") != 1) goto L55;
        this.c = true;     // Catch: JSONException -> L66
    L55:
        if (r2.isNull("player-ffmpeg-dec") == true) goto L60;
        if (r2.optInt("player-ffmpeg-dec") != 1) goto L60;
        k(true);     // Catch: JSONException -> L66
    L60:
        if (r2.isNull("use-ffmpeg-mediacodec-dec") == false) goto L62;
        return;
    L62:
        if (r2.optInt("use-ffmpeg-mediacodec-dec") != 0) goto L64;
        l(false);     // Catch: JSONException -> L66
        return;
    L64:
        l(true);     // Catch: JSONException -> L66
        return;
    L66:
        com.ycloud.toolbox.log.c.e(i, "parse json record params error");
    }

    public boolean b() {
        return this.f;
    }

    public String c() {
        return this.b;
    }

    public boolean e() {
        return this.g;
    }

    public boolean f() {
        return this.e;
    }

    public boolean g() {
        return this.h;
    }

    public boolean h() {
        return this.c;
    }

    public void i(boolean r1) {
        this.f = r1;
    }

    public void j(String r4) {
        com.ycloud.toolbox.log.c.l(i, "parse hardEncodeParameters from server:" + r4);
        this.b = r4;
    }

    public void k(boolean r1) {
        this.g = r1;
    }

    public void l(boolean r1) {
        this.e = r1;
    }

    public void m(boolean r1) {
        this.h = r1;
    }

    public synchronized boolean n(String r1) {
        monitor-enter(this);
        boolean r2 = this.d;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r2;
    L6:
        th = move-exception;
        throw th;
    }
}
