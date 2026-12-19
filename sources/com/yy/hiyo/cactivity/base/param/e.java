package com.yy.hiyo.cactivity.base.param;

import android.net.Uri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    public static final a c = null;

    @NotNull
    private String a;
    private int b;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final e a(@NotNull Uri r5) {
            Intrinsics.checkNotNullParameter(r5, "uri");
            e r0 = new e();
            String r1 = r5.getQueryParameter("source");
            String r2 = "";
            if (r1 != null) goto L6;
            r1 = "";
        L6:
            if (r1.length() != 0) goto L8;
            boolean r3 = true;
        L9:
            if (r3 == false) goto L11;
            r1 = "0";
        L11:
            r0.c(r1);
            String r6 = r5.getQueryParameter("tab_name");
            if (r6 == null) goto L15;
            r2 = r6;
        L15:
            r0.d(f.a(r2));
            return r0;
        L8:
            r3 = false;
            goto L9
        }
    }

    static {
        c = new a(null);
    }

    public e() {
        this.a = "0";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void d(int r1) {
        this.b = r1;
    }
}
