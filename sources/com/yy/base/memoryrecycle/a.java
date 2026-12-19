package com.yy.base.memoryrecycle;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @Nullable
    private static InterfaceC0811a b;

    /* JADX INFO: renamed from: com.yy.base.memoryrecycle.a$a, reason: collision with other inner class name */
    public interface InterfaceC0811a {

        /* JADX INFO: renamed from: com.yy.base.memoryrecycle.a$a$a, reason: collision with other inner class name */
        public static final class C0812a {
            @Nullable
            public static Bitmap a(@NotNull InterfaceC0811a r0, @Nullable Drawable r1) {
                return null;
            }

            public static boolean b(@NotNull InterfaceC0811a r0) {
                return false;
            }

            public static boolean c(@NotNull InterfaceC0811a r0) {
                return false;
            }

            public static boolean d(@NotNull InterfaceC0811a r0) {
                return false;
            }

            public static void e(@NotNull InterfaceC0811a r0, @NotNull YYTextView r1, int r2) {
                Intrinsics.checkNotNullParameter(r1, "textView");
            }
        }

        boolean a();

        boolean b();

        boolean c();

        void d(@NotNull YYTextView r1, int r2);

        @Nullable
        Bitmap e(@Nullable Drawable r1);
    }

    public static final class b implements InterfaceC0811a {
        b() {
        }

        @Override // com.yy.base.memoryrecycle.a.InterfaceC0811a
        public boolean a() {
            return InterfaceC0811a.C0812a.c(this);
        }

        @Override // com.yy.base.memoryrecycle.a.InterfaceC0811a
        public boolean b() {
            return InterfaceC0811a.C0812a.b(this);
        }

        @Override // com.yy.base.memoryrecycle.a.InterfaceC0811a
        public boolean c() {
            return InterfaceC0811a.C0812a.d(this);
        }

        @Override // com.yy.base.memoryrecycle.a.InterfaceC0811a
        public void d(@NotNull YYTextView r1, int r2) {
            InterfaceC0811a.C0812a.e(this, r1, r2);
        }

        @Override // com.yy.base.memoryrecycle.a.InterfaceC0811a
        @Nullable
        public Bitmap e(@Nullable Drawable r1) {
            return InterfaceC0811a.C0812a.a(this, r1);
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    @Nullable
    public static final InterfaceC0811a a() {
        InterfaceC0811a r0 = b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new b();
    }

    public static final void b(@Nullable InterfaceC0811a r0) {
        b = r0;
    }
}
