package androidx.webkit.internal;

import android.os.Looper;
import android.webkit.TracingConfig$Builder;
import android.webkit.TracingController;
import android.webkit.WebView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.webkit.TracingConfig;
import java.io.OutputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public class n {
    @NonNull
    @DoNotInline
    public static TracingController a() {
        return m.a();
    }

    @NonNull
    @DoNotInline
    public static ClassLoader b() {
        return j.a();
    }

    @NonNull
    @DoNotInline
    public static Looper c(@NonNull WebView r0) {
        return h.a(r0);
    }

    @DoNotInline
    public static boolean d(@NonNull TracingController r0) {
        return i.a(r0);
    }

    @DoNotInline
    public static void e(@NonNull String r0) {
        l.a(r0);
    }

    @DoNotInline
    public static void f(@NonNull TracingController r0, @NonNull TracingConfig r1) {
        new TracingConfig$Builder();
        throw null;
    }

    @DoNotInline
    public static boolean g(@NonNull TracingController r0, @Nullable OutputStream r1, @NonNull Executor r2) {
        return k.a(r0, r1, r2);
    }
}
