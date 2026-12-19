package kmm.com.hummer.im._internals.log;

import android.os.Process;
import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Locale;
import kmm.com.hummer.im.f;

/* JADX INFO: loaded from: classes10.dex */
public final class HummerLog {
    private static Logger a;

    public interface Logger {

        @Retention(RetentionPolicy.SOURCE)
        public @interface Level {
        }

        void a(int r1, String r2);
    }

    public static void a(String r1, Object r2) {
        i(3, r1, r2.toString());
    }

    public static void b(String r1, Object r2) {
        i(6, r1, r2.toString());
    }

    public static void c(String r1, @NonNull f r2, Object r3) {
        i(6, r1, r3.toString() + " >> " + r2);
    }

    public static Logger d() {
        return a;
    }

    public static void e(String r1, Object r2) {
        i(4, r1, r2.toString());
    }

    public static void f(@NonNull Logger r0) {
        a = r0;
    }

    private static String g(String r8, String r9) {
        String r0 = Thread.currentThread().getName();
        int r1 = Process.myPid();
        if (r8 != null) goto L7;
        return String.format(Locale.US, "(%d-%-12s)%s", new Object[]{Integer.valueOf(r1), r0, r9});
    L7:
        return String.format(Locale.US, "(%d-%-12s)[%s] %s", new Object[]{Integer.valueOf(r1), r0, r8, r9});
    }

    public static void h(String r1, Object r2) {
        i(5, r1, r2.toString());
    }

    private static void i(int r1, String r2, String r3) {
        Logger r0 = a;
        if (r0 == null) goto L6;
        r0.a(r1, g(r2, r3));
        return;
    }
}
