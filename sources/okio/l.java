package okio;

import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class l {
    public static /* bridge */ /* synthetic */ OutputStream a(java.nio.file.Path r0, OpenOption[] r1) {
        return Files.newOutputStream(r0, r1);
    }
}
