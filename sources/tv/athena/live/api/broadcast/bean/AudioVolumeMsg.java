package tv.athena.live.api.broadcast.bean;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
@Metadata
public final class AudioVolumeMsg {

    @NotNull
    private final String uid;
    private final int volume;

    public AudioVolumeMsg(@NotNull String r2, int r3) {
        Intrinsics.g(r2, "uid");
        this.uid = r2;
        this.volume = r3;
    }

    public static /* synthetic */ AudioVolumeMsg copy$default(AudioVolumeMsg r0, String r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.uid;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.volume;
    L9:
        return r0.copy(r1, r2);
    }

    @NotNull
    public final String component1() {
        return this.uid;
    }

    public final int component2() {
        return this.volume;
    }

    @NotNull
    public final AudioVolumeMsg copy(@NotNull String r2, int r3) {
        Intrinsics.g(r2, "uid");
        return new AudioVolumeMsg(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L15:
        return true;
    L5:
        if ((r5 instanceof AudioVolumeMsg) == false) goto L14;
        AudioVolumeMsg r6 = (AudioVolumeMsg) r5;
        if (Intrinsics.c(this.uid, r6.uid) == false) goto L14;
        if (this.volume != r6.volume) goto L11;
        boolean r7 = true;
    L12:
        if (r7 == false) goto L14;
    L11:
        r7 = false;
    L14:
        return false;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public final int getVolume() {
        return this.volume;
    }

    public int hashCode() {
        String r0 = this.uid;
        if (r0 == null) goto L5;
        int r1 = r0.hashCode();
    L7:
        return (r1 * 31) + this.volume;
    L5:
        r1 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "AudioVolumeMsg(uid=" + this.uid + ", volume=" + this.volume + ")";
    }
}
