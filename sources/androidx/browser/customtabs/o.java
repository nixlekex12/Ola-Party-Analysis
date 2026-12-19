package androidx.browser.customtabs;

import android.os.Bundle;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface o {
    void onGreatestScrollPercentageIncreased(@IntRange int r1, @NonNull Bundle r2);

    void onSessionEnded(boolean r1, @NonNull Bundle r2);

    void onVerticalScrollEvent(boolean r1, @NonNull Bundle r2);
}
