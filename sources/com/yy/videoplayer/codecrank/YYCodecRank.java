package com.yy.videoplayer.codecrank;

import android.text.TextUtils;
import com.yy.videoplayer.utils.n;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class YYCodecRank {
    private static YYCodecRank c;
    public static final /* synthetic */ int d = 0;
    private c a;
    private int b;

    static {
    }

    private YYCodecRank() {
        a.e();
        this.b = -1;
        this.a = new c();
    }

    public static YYCodecRank Instance() {
        monitor-enter(YYCodecRank.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (c != null) goto L7;
        c = new YYCodecRank();     // Catch: Throwable -> L10
    L7:
        YYCodecRank r1 = c;     // Catch: Throwable -> L10
        monitor-exit(YYCodecRank.class);     // Catch: Throwable -> L10
        return r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public int executeAutoPreset() {
        int r0 = this.b;
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        n.e(this, "[YYCodecRank]", "VideoAutoPresetParam : " + this.a.toString());
        ArrayList<String> r1 = new ArrayList();
        r1.add("265");
        r1.add("hevc");
        r1.add("HEVC");
        ArrayList<String> r2 = this.a.b();
        ArrayList<String> r3 = this.a.c();
        String r4 = b.a().c(r1);
        boolean r5 = b.a().d(r4, r2, r3);
        boolean r7 = true;
        if (TextUtils.isEmpty(r4) == true) goto L9;
        if (r5 == true) goto L9;
        ?? r6 = 1;
    L10:
        n.e(this, "[YYCodecRank]", r4 + " support hard h265 encoder : " + r6);
        String r8 = b.a().b(r1);
        boolean r9 = b.a().d(r8, r2, r3);
        if (TextUtils.isEmpty(r8) == true) goto L14;
        if (r9 == true) goto L14;
        ?? r10 = 1;
    L15:
        n.e(this, "[YYCodecRank]", r8 + " support hard h265 decoder : " + r10);
        c r11 = this.a;
        int r12 = r11.f;
        float r13 = ((float) r11.g) / 100.0f;
        float r14 = a.b().a();
        if (r14 <= (r13 * r12)) goto L18;
        boolean r15 = true;
    L19:
        n.e(this, "[YYCodecRank]", "single support soft h265 : " + r15);
        c r16 = this.a;
        if (r14 > ((r16.e / 100.0f) * r16.d)) goto L23;
        r7 = false;
    L23:
        n.e(this, "[YYCodecRank]", "multi support soft h265 : " + r7);
        int r17 = (Math.round(r14) / 1000) | ((r6 << 24) | (r10 << 16));
        this.b = r17;
        return r17;
    L18:
        r15 = false;
    L14:
        r10 = 0;
    L9:
        r6 = 0;
        goto L10
    }

    public int getAutoPresetFlag() {
        c r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.c;
    }

    public int getDecoderType(int r3) {
        if (((executeAutoPreset() & 16711680) >> 16) != 1) goto L6;
        return 1;
    L6:
        if (isSupportSW265Decode(r3) == false) goto L9;
        return 3;
    L9:
        return 2;
    }

    public int getEncoderType() {
        boolean r1 = true;
        if (((executeAutoPreset() & (-16777216)) >> 24) != 1) goto L5;
        return 1;
    L5:
        ArrayList<String> r0 = new ArrayList();
        r0.add("264");
        r0.add("avc");
        r0.add("AVC");
        String r2 = b.a().c(r0);
        ArrayList<String> r3 = this.a.b();
        ArrayList<String> r4 = this.a.c();
        boolean r5 = b.a().d(r2, r3, r4);
        if (TextUtils.isEmpty(r2) == true) goto L9;
        if (r5 == true) goto L9;
    L10:
        if (r1 == false) goto L13;
        return 2;
    L13:
        return 3;
    L9:
        r1 = false;
        goto L10
    }

    public boolean isSupportHW264Decode() {
        ArrayList<String> r0 = new ArrayList();
        r0.add("264");
        r0.add("avc");
        r0.add("AVC");
        String r1 = b.a().b(r0);
        ArrayList<String> r2 = this.a.b();
        ArrayList<String> r3 = this.a.c();
        boolean r4 = b.a().d(r1, r2, r3);
        if (TextUtils.isEmpty(r1) == true) goto L6;
        if (r4 == true) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isSupportHW264Encode() {
        ArrayList<String> r0 = new ArrayList();
        r0.add("264");
        r0.add("avc");
        r0.add("AVC");
        String r1 = b.a().c(r0);
        ArrayList<String> r2 = this.a.b();
        ArrayList<String> r3 = this.a.c();
        boolean r4 = b.a().d(r1, r2, r3);
        if (TextUtils.isEmpty(r1) == true) goto L6;
        if (r4 == true) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isSupportHW265Decode() {
        if (((executeAutoPreset() & 16711680) >> 16) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean isSupportHW265Encode() {
        if (((executeAutoPreset() & (-16777216)) >> 24) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean isSupportSW265Decode(int r6) {
        float r0 = a.b().a();
        if (r6 != 1) goto L9;
        c r7 = this.a;
        if (r0 <= ((r7.g / 100.0f) * r7.f)) goto L14;
        return true;
    L14:
        return false;
    L9:
        if (r6 != 2) goto L15;
        c r8 = this.a;
        if (r0 <= ((r8.e / 100.0f) * r8.d)) goto L16;
        return true;
    L16:
        return false;
    L15:
        return false;
    }

    public void setAutoPresetParam(c r2) {
        if (this.a.equals(r2) == true) goto L6;
        this.a.a(r2);
        this.b = -1;
        return;
    }
}
