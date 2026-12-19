package com.hiyo.kmm.feedback;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class l implements f {

    @Nullable
    private final f a;

    @NotNull
    private final Function1<String, Unit> b;

    /* JADX WARN: Multi-variable type inference failed */
    public l(@Nullable f r2, @NotNull Function1<? super String, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "logger");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.hiyo.kmm.feedback.f
    public void a(boolean r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "zipFilePath");
        f r0 = this.a;     // Catch: Exception -> L7
        if (r0 == null) goto L12;
        r0.a(r3, r4);     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        this.b.invoke("onFinishCompressFileList exception: " + e);
    }

    @Override // com.hiyo.kmm.feedback.f
    public void b(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "uploadFilePath");
        f r0 = this.a;     // Catch: Exception -> L7
        if (r0 == null) goto L12;
        r0.b(r4);     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        this.b.invoke("onStartPost exception: " + e);
    }

    @Override // com.hiyo.kmm.feedback.f
    public void c(@NotNull List<String> r4) {
        Intrinsics.checkNotNullParameter(r4, "fileList");
        f r0 = this.a;     // Catch: Exception -> L7
        if (r0 == null) goto L12;
        r0.c(r4);     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        this.b.invoke("onStartCompressFileList exception: " + e);
    }

    @Override // com.hiyo.kmm.feedback.f
    public void d(boolean r2, int r3, @Nullable Throwable r4) {
        f r0 = this.a;     // Catch: Exception -> L6
        if (r0 == null) goto L11;
        r0.d(r2, r3, r4);     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        this.b.invoke("onUploadFileFinish exception: " + e);
    }

    @Override // com.hiyo.kmm.feedback.f
    public void e(@NotNull List<String> r4) {
        Intrinsics.checkNotNullParameter(r4, "fileList");
        f r0 = this.a;     // Catch: Exception -> L7
        if (r0 == null) goto L12;
        r0.e(r4);     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        this.b.invoke("onCollectUserLogFileList exception: " + e);
    }

    @Override // com.hiyo.kmm.feedback.f
    public void f(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "uploadFilePath");
        f r0 = this.a;     // Catch: Exception -> L7
        if (r0 == null) goto L12;
        r0.f(r4);     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        this.b.invoke("onStartUploadFile exception: " + e);
    }

    @Override // com.hiyo.kmm.feedback.f
    public void g(boolean r2, int r3, @Nullable Throwable r4) {
        f r0 = this.a;     // Catch: Exception -> L6
        if (r0 == null) goto L11;
        r0.g(r2, r3, r4);     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        this.b.invoke("onPostFinish exception: " + e);
    }

    @Override // com.hiyo.kmm.feedback.f
    public void h(@NotNull List<String> r4) {
        Intrinsics.checkNotNullParameter(r4, "fileList");
        f r0 = this.a;     // Catch: Exception -> L7
        if (r0 == null) goto L12;
        r0.h(r4);     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        this.b.invoke("onCollectNecessaryFileList exception: " + e);
    }

    @Override // com.hiyo.kmm.feedback.f
    public void onStart() {
        f r0 = this.a;     // Catch: Exception -> L6
        if (r0 == null) goto L11;
        r0.onStart();     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        this.b.invoke("onStart exception: " + e);
    }
}
