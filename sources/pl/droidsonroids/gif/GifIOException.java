package pl.droidsonroids.gif;

import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public class GifIOException extends IOException {
    private static final long serialVersionUID = 13038402904505L;
    private final String mErrnoMessage;

    @NonNull
    public final GifError reason;

    GifIOException(int r1, String r2) {
        this.reason = GifError.fromCode(r1);
        this.mErrnoMessage = r2;
    }

    static GifIOException fromCode(int r2) {
        if (r2 != GifError.NO_ERROR.errorCode) goto L6;
        return null;
    L6:
        return new GifIOException(r2, null);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.mErrnoMessage != null) goto L7;
        return this.reason.getFormattedDescription();
    L7:
        return this.reason.getFormattedDescription() + ": " + this.mErrnoMessage;
    }
}
