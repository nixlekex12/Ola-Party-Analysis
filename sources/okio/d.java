package okio;

import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class d {
    public static /* bridge */ /* synthetic */ java.nio.file.Path a(java.nio.file.Path r0, java.nio.file.Path r1, FileAttribute[] r2) {
        return Files.createSymbolicLink(r0, r1, r2);
    }
}
