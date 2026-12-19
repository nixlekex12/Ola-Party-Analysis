package com.yy.appbase.db;

import android.os.Build;
import com.yy.base.g;
import io.objectbox.BoxStore;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final void a(@Nullable BoxStore r3) {
            if (g.f == false) goto L9;
            if (r3 != null) goto L6;
            return;
        L6:
            if (Build.VERSION.SDK_INT > 30) goto L11;
            new io.objectbox.android.b(r3).a(g.b);
            return;
        L11:
            return;
        }
    }

    static {
        a = new a(null);
    }

    @JvmStatic
    public static final void a(@Nullable BoxStore r1) {
        a.a(r1);
    }
}
