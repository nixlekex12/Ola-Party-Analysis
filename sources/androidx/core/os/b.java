package androidx.core.os;

import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    @RequiresApi
    static class a {
        @DoNotInline
        static LocaleList a(Configuration r0) {
            return androidx.appcompat.app.d.a(r0);
        }
    }

    @NonNull
    public static f a(@NonNull Configuration r2) {
        if (Build.VERSION.SDK_INT < 24) goto L7;
        return f.d(a.a(r2));
    L7:
        return f.a(new Locale[]{r2.locale});
    }
}
