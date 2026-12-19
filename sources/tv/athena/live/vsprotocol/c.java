package tv.athena.live.vsprotocol;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface c {
    void consumeByteArrayFrame(@Nullable byte[] r1, int r2, int r3, int r4, int r5, long r6);

    void consumeTextureFrame(int r1, int r2, int r3, int r4, int r5, long r6, @Nullable float[] r8);
}
