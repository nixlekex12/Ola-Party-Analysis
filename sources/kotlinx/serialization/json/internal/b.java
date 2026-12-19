package kotlinx.serialization.json.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {
    public static final byte a(char r1) {
        if (r1 < '~') goto L7;
        return 0;
    L7:
        return i.c[r1];
    }

    public static final char b(int r1) {
        if (r1 < 117) goto L7;
        return 0;
    L7:
        return i.b[r1];
    }
}
