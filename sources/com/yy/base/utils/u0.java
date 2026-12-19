package com.yy.base.utils;

import android.os.Build;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class u0 {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final int a(int r3) {
            if (Build.VERSION.SDK_INT > 30) goto L6;
            return r3;
        L6:
            return r3 | 67108864;
        }
    }

    static {
        a = new a(null);
    }

    @JvmStatic
    public static final int a(int r1) {
        return a.a(r1);
    }
}
