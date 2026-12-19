package kotlin.io.path;

import java.nio.file.LinkOption;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.attribute.FileAttributeView;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class j0 {
    public static /* bridge */ /* synthetic */ FileAttributeView a(SecureDirectoryStream r0, Object r1, Class r2, LinkOption[] r3) {
        return r0.getFileAttributeView(r1, r2, r3);
    }
}
