package com.hiyo.webviewx.internal.report;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.hiyo.webviewx.internal.report.a$a, reason: collision with other inner class name */
    @Metadata
    private static final class C0526a implements com.hiyo.webviewx.b.f {

        @NotNull
        private final com.hiyo.webviewx.b.f a;

        @NotNull
        private final com.hiyo.webviewx.b.i b;

        public C0526a(@NotNull com.hiyo.webviewx.b.f r2, @NotNull com.hiyo.webviewx.b.i r3) {
            Intrinsics.checkNotNullParameter(r2, "proxy");
            Intrinsics.checkNotNullParameter(r3, "logger");
            this.a = r2;
            this.b = r3;
        }

        @Override // com.hiyo.webviewx.b.f
        public void a(@NotNull String r3, @NotNull Map<String, String> r4) {
            Intrinsics.checkNotNullParameter(r3, "act");
            Intrinsics.checkNotNullParameter(r4, "properties");
            Result.a r0 = Result.Companion;     // Catch: Throwable -> L5
            this.a.a(r3, r4);     // Catch: Throwable -> L5
            Object r5 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L5
        L8:
            if (Result.m832isFailureimpl(r5) == false) goto L17;
            com.hiyo.webviewx.b.i r6 = this.b;
            StringBuilder r1 = new StringBuilder();
            r1.append("report failed: ");
            Throwable r2 = Result.m829exceptionOrNullimpl(r5);
            if (r2 == null) goto L12;
            String r7 = r2.getMessage();
        L13:
            r1.append(r7);
            r6.a("WebViewX.SReporter", r1.toString(), Result.m829exceptionOrNullimpl(r5));
            return;
        L12:
            r7 = null;
            goto L13
        L17:
            return;
        L5:
            th = move-exception;
            Result.a r8 = Result.Companion;
            r5 = Result.m826constructorimpl(n.a(th));
            goto L8
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    @NotNull
    public final com.hiyo.webviewx.b.f a(@NotNull com.hiyo.webviewx.b.f r2, @NotNull com.hiyo.webviewx.b.i r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "logger");
        return new C0526a(r2, r3);
    }
}
