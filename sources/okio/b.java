package okio;

import java.nio.file.CopyOption;
import java.nio.file.Files;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ java.nio.file.Path a(java.nio.file.Path r0, java.nio.file.Path r1, CopyOption[] r2) {
        return Files.move(r0, r1, r2);
    }
}
