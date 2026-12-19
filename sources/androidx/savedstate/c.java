package androidx.savedstate;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static void a(@NonNull View r1, @Nullable b r2) {
        r1.setTag(R.id.view_tree_saved_state_registry_owner, r2);
    }
}
