package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        x();
    }

    public AutoTransition(Context r1, AttributeSet r2) {
        super(r1, r2);
        x();
    }

    private void x() {
        t(1);
        h(new Fade(2)).h(new ChangeBounds()).h(new Fade(1));
    }
}
