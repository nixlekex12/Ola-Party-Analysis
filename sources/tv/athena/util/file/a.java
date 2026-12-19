package tv.athena.util.file;

import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
@Metadata
public class a {

    @NotNull
    private static final String a = ".zip";

    @NotNull
    private static final String b = ".jpg";

    @NotNull
    private static final String c = ".aud";
    private static final HashMap<String, String> d = null;
    private static final int e = 1048576;
    private static final int f = 4096;
    public static final C2885a g = null;

    /* JADX INFO: renamed from: tv.athena.util.file.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2885a {
        private C2885a() {
        }

        public /* synthetic */ C2885a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new C2885a(null);
        a = ".zip";
        b = ".jpg";
        c = ".aud";
        HashMap<String, String> r3 = new HashMap();
        d = r3;
        r3.put(".zip", "application/zip");
        r3.put(".bmp", "image/bmp");
        r3.put(".gif", "image/gif");
        r3.put(".jpe", "image/jpeg");
        r3.put(".jpeg", "image/jpeg");
        r3.put(".jpg", "image/jpeg");
        r3.put(".png", "image/png");
        r3.put(".speex", "audio/speex");
        r3.put(".spx", "audio/speex");
        r3.put(".aud", "audio/speex");
        e = 1048576;
        f = 4096;
    }
}
