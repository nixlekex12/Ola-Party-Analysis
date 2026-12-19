package com.facebook.appevents.codeless;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.appevents.codeless.internal.EventBinding;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class h {

    @NotNull
    public static final h a = null;

    @Metadata
    public static final class a implements View.OnTouchListener {

        @NotNull
        private final EventBinding a;

        @NotNull
        private final WeakReference<View> b;

        @NotNull
        private final WeakReference<View> c;

        @Nullable
        private final View.OnTouchListener d;
        private boolean f;

        public a(@NotNull EventBinding r2, @NotNull View r3, @NotNull View r4) {
            Intrinsics.checkNotNullParameter(r2, "mapping");
            Intrinsics.checkNotNullParameter(r3, "rootView");
            Intrinsics.checkNotNullParameter(r4, "hostView");
            this.a = r2;
            this.b = new WeakReference(r4);
            this.c = new WeakReference(r3);
            this.d = com.facebook.appevents.codeless.internal.d.h(r4);
            this.f = true;
        }

        public final boolean a() {
            return this.f;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(@NotNull View r5, @NotNull MotionEvent r6) {
            Intrinsics.checkNotNullParameter(r5, "view");
            Intrinsics.checkNotNullParameter(r6, "motionEvent");
            View r0 = this.c.get();
            View r1 = this.b.get();
            if (r0 == null) goto L8;
            if (r1 == null) goto L8;
            if (r6.getAction() != 1) goto L8;
            b r3 = b.a;
            b.d(this.a, r0, r1);
        L8:
            View.OnTouchListener r2 = this.d;
            if (r2 != null) goto L11;
        L13:
            return false;
        L11:
            if (r2.onTouch(r5, r6) == false) goto L13;
            return true;
        }
    }

    static {
        a = new h();
    }

    private h() {
    }

    @JvmStatic
    @NotNull
    public static final a a(@NotNull EventBinding r3, @NotNull View r4, @NotNull View r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(h.class) == false) goto L10;
        return null;
    L10:
        Intrinsics.checkNotNullParameter(r3, "mapping");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r4, "rootView");     // Catch: Throwable -> L7
        Intrinsics.checkNotNullParameter(r5, "hostView");     // Catch: Throwable -> L7
        return new a(r3, r4, r5);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, h.class);
        return null;
    }
}
