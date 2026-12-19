package com.facebook;

import android.content.Intent;
import com.facebook.internal.CallbackManagerImpl;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public interface i {

    @Metadata
    public static final class a {
        private final int a;
        private final int b;

        @Nullable
        private final Intent c;

        public a(int r1, int r2, @Nullable Intent r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            int r0 = ((this.a * 31) + this.b) * 31;
            Intent r1 = this.c;
            if (r1 != null) goto L5;
            int r2 = 0;
        L7:
            return r0 + r2;
        L5:
            r2 = r1.hashCode();
            goto L7
        }

        @NotNull
        public String toString() {
            return "ActivityResultParameters(requestCode=" + this.a + ", resultCode=" + this.b + ", data=" + this.c + ')';
        }
    }

    @Metadata
    public static final class b {

        @NotNull
        public static final b a = null;

        static {
            a = new b();
        }

        private b() {
        }

        @JvmStatic
        @NotNull
        public static final i a() {
            return new CallbackManagerImpl();
        }
    }

    boolean onActivityResult(int r1, int r2, @Nullable Intent r3);
}
