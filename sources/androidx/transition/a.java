package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
class a {
    static void a(@NonNull Animator r0, @NonNull AnimatorListenerAdapter r1) {
        r0.addPauseListener(r1);
    }

    static void b(@NonNull Animator r0) {
        r0.pause();
    }

    static void c(@NonNull Animator r0) {
        r0.resume();
    }
}
