package androidx.appcompat.resources;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public class a {
    @DoNotInline
    public static void a(@NonNull Resources r0, int r1, int r2, @NonNull TypedValue r3, boolean r4) {
        r0.getValueForDensity(r1, r2, r3, r4);
    }
}
