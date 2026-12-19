package com.inmobi.ads;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum AudioStatus extends Enum<AudioStatus> {
    private static final /* synthetic */ AudioStatus[] $VALUES = null;
    public static final AudioStatus COMPLETED = null;

    @NotNull
    public static final Companion Companion = null;
    public static final AudioStatus PAUSED = null;
    public static final AudioStatus PLAYING = null;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public AudioStatus from(int r2) {
            if (r2 == 0) goto L8;
            if (r2 == 1) goto L10;
            return AudioStatus.COMPLETED;
        L10:
            return AudioStatus.PAUSED;
        L8:
            return AudioStatus.PLAYING;
        }

        public /* bridge */ /* synthetic */ Object from(Object r1) {
            return from(((Number) r1).intValue());
        }

        @JvmStatic
        @NotNull
        public Integer to(@NotNull AudioStatus r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
            return Integer.valueOf(r2.ordinal());
        }

        public /* bridge */ /* synthetic */ Object to(Object r1) {
            return to((AudioStatus) r1);
        }
    }

    private static final /* synthetic */ AudioStatus[] $values() {
        return new AudioStatus[]{PLAYING, PAUSED, COMPLETED};
    }

    static {
        PLAYING = new AudioStatus("PLAYING", 0);
        PAUSED = new AudioStatus("PAUSED", 1);
        COMPLETED = new AudioStatus("COMPLETED", 2);
        $VALUES = $values();
        Companion = new Companion(null);
    }

    private AudioStatus(String r1, int r2) {
        super(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static AudioStatus from(int r1) {
        return Companion.from(r1);
    }

    @JvmStatic
    public static int to(@NotNull AudioStatus r1) {
        return Companion.to(r1).intValue();
    }

    public static AudioStatus valueOf(String r1) {
        return (AudioStatus) Enum.valueOf(AudioStatus.class, r1);
    }

    public static AudioStatus[] values() {
        return (AudioStatus[]) $VALUES.clone();
    }
}
