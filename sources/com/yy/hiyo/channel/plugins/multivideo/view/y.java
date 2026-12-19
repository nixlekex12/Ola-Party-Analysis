package com.yy.hiyo.channel.plugins.multivideo.view;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class y {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final p a(int r2, @NotNull Context r3, long r4, @Nullable q r6) {
            Intrinsics.checkNotNullParameter(r3, "ctx");
            if (r2 != 0) goto L5;
            g0 r5 = new g0();
            r5.h(r4, r3, r6);
            return r5;
        L5:
            if (r2 == 1) goto L8;
            g0 r7 = new g0();
            r7.h(r4, r3, r6);
            return r7;
        L8:
            j0 r8 = new j0();
            r8.h(r4, r3, r6);
            return r8;
        }
    }

    static {
        a = new a(null);
    }
}
