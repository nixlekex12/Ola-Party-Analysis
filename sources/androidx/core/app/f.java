package androidx.core.app;

import android.app.ActivityOptions;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public class f {

    @RequiresApi
    private static class a extends f {
        private final ActivityOptions a;

        a(ActivityOptions r1) {
            this.a = r1;
        }

        @Override // androidx.core.app.f
        public Bundle b() {
            return this.a.toBundle();
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static ActivityOptions a(Context r0, int r1, int r2) {
            return ActivityOptions.makeCustomAnimation(r0, r1, r2);
        }

        @DoNotInline
        static ActivityOptions b(View r0, int r1, int r2, int r3, int r4) {
            return ActivityOptions.makeScaleUpAnimation(r0, r1, r2, r3, r4);
        }

        @DoNotInline
        static ActivityOptions c(View r0, Bitmap r1, int r2, int r3) {
            return ActivityOptions.makeThumbnailScaleUpAnimation(r0, r1, r2, r3);
        }
    }

    protected f() {
    }

    @NonNull
    public static f a(@NonNull Context r1, int r2, int r3) {
        return new a(b.a(r1, r2, r3));
    }

    @Nullable
    public Bundle b() {
        throw null;
    }
}
