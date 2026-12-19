package androidx.core.text;

import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    private static final Locale a = null;

    @RequiresApi
    static class a {
        @DoNotInline
        static int a(Locale r0) {
            return TextUtils.getLayoutDirectionFromLocale(r0);
        }
    }

    static {
        a = new Locale("", "");
    }

    public static int a(@Nullable Locale r0) {
        return a.a(r0);
    }
}
