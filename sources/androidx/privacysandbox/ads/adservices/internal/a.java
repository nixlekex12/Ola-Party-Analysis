package androidx.privacysandbox.ads.adservices.internal;

import android.os.Build;
import android.os.ext.SdkExtensions;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.internal.a$a, reason: collision with other inner class name */
    @RequiresApi
    private static final class C0077a {

        @NotNull
        public static final C0077a a = null;

        static {
            a = new C0077a();
        }

        private C0077a() {
        }

        @DoNotInline
        public final int a() {
            return SdkExtensions.getExtensionVersion(1000000);
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    public final int a() {
        if (Build.VERSION.SDK_INT >= 30) goto L7;
        return 0;
    L7:
        return C0077a.a.a();
    }
}
