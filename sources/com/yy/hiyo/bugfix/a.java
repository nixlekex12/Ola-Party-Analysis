package com.yy.hiyo.bugfix;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.hiyo.MainActivity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: com.yy.hiyo.bugfix.a$a, reason: collision with other inner class name */
    public static final class LayoutInflaterFactory2C1179a implements LayoutInflater.Factory2 {
        final /* synthetic */ MainActivity a;

        LayoutInflaterFactory2C1179a(MainActivity r1) {
            this.a = r1;
        }

        private final View a(View r1, String r2, Context r3, AttributeSet r4) {
            if (Intrinsics.c(r2, "ImageView") == true) goto L5;
            return null;
        L5:
            return new FixImageView(r3, r4);
        }

        @Override // android.view.LayoutInflater.Factory2
        @Nullable
        public View onCreateView(@Nullable View r2, @NotNull String r3, @NotNull Context r4, @NotNull AttributeSet r5) {
            Intrinsics.checkNotNullParameter(r3, "name");
            Intrinsics.checkNotNullParameter(r4, "context");
            Intrinsics.checkNotNullParameter(r5, "attrs");
            View r6 = a(r2, r3, r4, r5);
            if (r6 == null) goto L5;
            return r6;
        L5:
            return this.a.onCreateView(r3, r4, r5);
        }

        @Override // android.view.LayoutInflater.Factory
        @Nullable
        public View onCreateView(@NotNull String r2, @NotNull Context r3, @NotNull AttributeSet r4) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, "attrs");
            View r0 = a(null, r2, r3, r4);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return this.a.onCreateView(r2, r3, r4);
        }
    }

    public static final void a(@NotNull MainActivity r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        r2.getLayoutInflater().setFactory2(new LayoutInflaterFactory2C1179a(r2));
    }
}
