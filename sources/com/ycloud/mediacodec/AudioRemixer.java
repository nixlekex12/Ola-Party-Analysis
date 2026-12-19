package com.ycloud.mediacodec;

import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface AudioRemixer {
    public static final AudioRemixer DOWNMIX = null;
    public static final AudioRemixer PASSTHROUGH = null;
    public static final AudioRemixer UPMIX = null;

    static {
        DOWNMIX = new AnonymousClass1();
        UPMIX = new AnonymousClass2();
        PASSTHROUGH = new AnonymousClass3();
    }

    void remix(ShortBuffer r1, ShortBuffer r2);
}
