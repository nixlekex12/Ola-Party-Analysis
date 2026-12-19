package tv.athena.util.file;

import java.io.File;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
@Metadata
public final class b extends tv.athena.util.file.a {

    @NotNull
    private static final String h = "temp";
    private static final String i = "/image";
    private static final String j = "temp_act_recomm.txt";
    private static final String k = ".aac";
    private static final String l = ".wav";
    private static final String m = ".m4a";
    private static final int n = 131072;
    private static final int o = 8192;

    @NotNull
    private static final String[] p = null;
    private static final String q = ".png";
    private static final String r = "YYBarcode";
    private static final String s = "YYFileUtils";
    private static final int t = 24;
    private static final Pattern u = null;
    private static final int v = 1048576;
    private static final int w = 4096;
    public static final a x = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        private final boolean b(String r2) {
            File r0 = new File(r2);
            if (r0.exists() == false) goto L7;
            return true;
        L7:
            return r0.mkdirs();
        }

        @JvmStatic
        public final boolean a(@NotNull String r2) {
            Intrinsics.g(r2, "strFolder");
            if (b(r2) == true) goto L6;
            return false;
        L6:
            return new File(r2).canWrite();
        }
    }

    static {
        x = new a(null);
        h = "temp";
        i = "/image";
        j = "temp_act_recomm.txt";
        k = ".aac";
        l = ".wav";
        m = ".m4a";
        n = 131072;
        o = Segment.SIZE;
        p = new String[]{".aac", ".wav", ".m4a", ".rec", ".mp4", ".rec2"};
        q = ".png";
        r = "YYBarcode";
        s = "YYFileUtils";
        t = 24;
        u = Pattern.compile("[^A-Za-z0-9]");
        v = 1048576;
        w = 4096;
    }
}
