package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public final enum VideoStartReason extends Enum<VideoStartReason> {
    private static final /* synthetic */ VideoStartReason[] $VALUES = null;
    public static final VideoStartReason AUTO_STARTED = null;
    public static final VideoStartReason NOT_STARTED = null;
    public static final VideoStartReason USER_STARTED = null;

    static {
        VideoStartReason r0 = new VideoStartReason("NOT_STARTED", 0);
        NOT_STARTED = r0;
        VideoStartReason r1 = new VideoStartReason("USER_STARTED", 1);
        USER_STARTED = r1;
        VideoStartReason r3 = new VideoStartReason("AUTO_STARTED", 2);
        AUTO_STARTED = r3;
        $VALUES = new VideoStartReason[]{r0, r1, r3};
    }

    private VideoStartReason(String r1, int r2) {
        super(r1, r2);
    }

    public static VideoStartReason valueOf(String r1) {
        return (VideoStartReason) Enum.valueOf(VideoStartReason.class, r1);
    }

    public static VideoStartReason[] values() {
        return (VideoStartReason[]) $VALUES.clone();
    }
}
