package androidx.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class e {
    public e() {
    }

    @NonNull
    public List<e> a() {
        return Collections.emptyList();
    }

    public abstract ViewDataBinding b(f r1, View r2, int r3);

    public abstract ViewDataBinding c(f r1, View[] r2, int r3);
}
