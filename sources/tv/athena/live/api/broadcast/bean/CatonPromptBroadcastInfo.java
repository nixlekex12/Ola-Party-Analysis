package tv.athena.live.api.broadcast.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class CatonPromptBroadcastInfo {
    private int camera;
    private int frameRate;

    @NotNull
    private String qxd;

    public CatonPromptBroadcastInfo() {
        this.camera = -1;
        this.qxd = "";
    }

    public final int getCamera() {
        return this.camera;
    }

    public final int getFrameRate() {
        return this.frameRate;
    }

    @NotNull
    public final String getQxd() {
        return this.qxd;
    }

    public final void setCamera(int r1) {
        this.camera = r1;
    }

    public final void setFrameRate(int r1) {
        this.frameRate = r1;
    }

    public final void setQxd(@NotNull String r2) {
        Intrinsics.g(r2, "<set-?>");
        this.qxd = r2;
    }
}
