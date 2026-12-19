package androidx.core.view.accessibility;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public interface m {

    public static abstract class a {
        Bundle a;

        public a() {
        }

        @RestrictTo
        public void a(@Nullable Bundle r1) {
            this.a = r1;
        }
    }

    public static final class b extends a {
        public b() {
        }
    }

    public static final class c extends a {
        public c() {
        }
    }

    public static final class d extends a {
        public d() {
        }
    }

    public static final class e extends a {
        public e() {
        }
    }

    public static final class f extends a {
        public f() {
        }
    }

    public static final class g extends a {
        public g() {
        }
    }

    public static final class h extends a {
        public h() {
        }
    }

    boolean perform(@NonNull View r1, @Nullable a r2);
}
