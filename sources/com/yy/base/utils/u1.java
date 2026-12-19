package com.yy.base.utils;

import android.text.TextUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class u1 {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final boolean a(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "version");
            if (kotlin.text.h.U(r5, ".", false, 2, null) == false) goto L5;
            int r6 = new VersionUtils.Ver(r5).g();
        L6:
            String r0 = com.yy.base.env.l.t();
            if (TextUtils.isEmpty(r0) == true) goto L13;
            int r1 = p1.W(r0, -1);
            if (r1 == (-1)) goto L14;
            if (r1 >= r6) goto L15;
            return true;
        L15:
            return false;
        L14:
            return false;
        L13:
            return false;
        L5:
            r6 = p1.N(r5);
            goto L6
        }
    }

    static {
        a = new a(null);
    }
}
