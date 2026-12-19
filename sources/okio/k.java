package okio;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class k {
    public static /* bridge */ /* synthetic */ InputStream a(java.nio.file.Path r0, OpenOption[] r1) {
        return Files.newInputStream(r0, r1);
    }
}
