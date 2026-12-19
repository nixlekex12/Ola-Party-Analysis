package androidx.transition;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class t {
    private ViewGroup a;
    private Runnable b;

    @Nullable
    public static t b(@NonNull ViewGroup r1) {
        return (t) r1.getTag(R.id.transition_current_scene);
    }

    static void c(@NonNull ViewGroup r1, @Nullable t r2) {
        r1.setTag(R.id.transition_current_scene, r2);
    }

    public void a() {
        if (b(this.a) != this) goto L8;
        Runnable r0 = this.b;
        if (r0 == null) goto L9;
        r0.run();
        return;
    L9:
        return;
    }
}
