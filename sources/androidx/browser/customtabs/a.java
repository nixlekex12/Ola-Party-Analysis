package androidx.browser.customtabs;

import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class a {
    @DoNotInline
    static <T> T a(@NonNull Bundle r0, @Nullable String r1, @NonNull Class<T> r2) {
        return (T) r0.getParcelable(r1, r2);
    }
}
