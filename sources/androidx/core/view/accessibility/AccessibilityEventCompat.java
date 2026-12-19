package androidx.core.view.accessibility;

import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityEventCompat {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ContentChangeType {
    }

    @RequiresApi
    static class a {
        @DoNotInline
        static int a(AccessibilityEvent r0) {
            return r0.getContentChangeTypes();
        }

        @DoNotInline
        static void b(AccessibilityEvent r0, int r1) {
            r0.setContentChangeTypes(r1);
        }
    }

    public static int a(@NonNull AccessibilityEvent r0) {
        return a.a(r0);
    }

    public static void b(@NonNull AccessibilityEvent r0, int r1) {
        a.b(r0, r1);
    }
}
