package okio.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class EocdRecord {
    private final long centralDirectoryOffset;
    private final int commentByteCount;
    private final long entryCount;

    public EocdRecord(long r1, long r3, int r5) {
        this.entryCount = r1;
        this.centralDirectoryOffset = r3;
        this.commentByteCount = r5;
    }

    public final long getCentralDirectoryOffset() {
        return this.centralDirectoryOffset;
    }

    public final int getCommentByteCount() {
        return this.commentByteCount;
    }

    public final long getEntryCount() {
        return this.entryCount;
    }
}
