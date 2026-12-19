package androidx.core.view;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    private final a a;

    interface a {
        boolean onTouchEvent(MotionEvent r1);
    }

    static class b implements a {
        private final GestureDetector a;

        b(Context r2, GestureDetector.OnGestureListener r3, Handler r4) {
            this.a = new GestureDetector(r2, r3, r4);
        }

        @Override // androidx.core.view.q.a
        public boolean onTouchEvent(MotionEvent r2) {
            return this.a.onTouchEvent(r2);
        }
    }

    public q(@NonNull Context r2, @NonNull GestureDetector.OnGestureListener r3) {
        this(r2, r3, null);
    }

    public q(@NonNull Context r2, @NonNull GestureDetector.OnGestureListener r3, @Nullable Handler r4) {
        this.a = new b(r2, r3, r4);
    }

    public boolean a(@NonNull MotionEvent r2) {
        return this.a.onTouchEvent(r2);
    }
}
