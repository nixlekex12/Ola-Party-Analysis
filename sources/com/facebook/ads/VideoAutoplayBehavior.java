package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
@Deprecated
public final enum VideoAutoplayBehavior extends Enum<VideoAutoplayBehavior> {
    private static final /* synthetic */ VideoAutoplayBehavior[] $VALUES = null;
    public static final VideoAutoplayBehavior DEFAULT = null;
    public static final VideoAutoplayBehavior OFF = null;
    public static final VideoAutoplayBehavior ON = null;

    static {
        VideoAutoplayBehavior r0 = new VideoAutoplayBehavior("DEFAULT", 0);
        DEFAULT = r0;
        VideoAutoplayBehavior r1 = new VideoAutoplayBehavior("ON", 1);
        ON = r1;
        VideoAutoplayBehavior r3 = new VideoAutoplayBehavior("OFF", 2);
        OFF = r3;
        $VALUES = new VideoAutoplayBehavior[]{r0, r1, r3};
    }

    private VideoAutoplayBehavior(String r1, int r2) {
        super(r1, r2);
    }

    public static VideoAutoplayBehavior valueOf(String r1) {
        return (VideoAutoplayBehavior) Enum.valueOf(VideoAutoplayBehavior.class, r1);
    }

    public static VideoAutoplayBehavior[] values() {
        return (VideoAutoplayBehavior[]) $VALUES.clone();
    }
}
