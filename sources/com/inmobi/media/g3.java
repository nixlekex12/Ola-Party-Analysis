package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class g3 extends s3 {

    @Nullable
    public final Thread.UncaughtExceptionHandler b;

    @NotNull
    public final a c;

    public final class a implements Thread.UncaughtExceptionHandler {
        public final /* synthetic */ g3 a;

        public a(g3 r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.a = r2;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(@NotNull Thread r3, @NotNull Throwable r4) {
            Intrinsics.checkNotNullParameter(r3, "thread");
            Intrinsics.checkNotNullParameter(r4, "error");
            this.a.a.a(new h3(r3, r4));
            Thread.UncaughtExceptionHandler r0 = this.a.b;
            if (r0 == null) goto L7;
            r0.uncaughtException(r3, r4);
            return;
        }
    }

    public g3(@Nullable Thread.UncaughtExceptionHandler r2, @NotNull s3.a r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r3);
        this.b = r2;
        this.c = new a(this);
    }

    @Override // com.inmobi.media.s3
    public void a() {
        Thread.setDefaultUncaughtExceptionHandler(this.c);
    }

    @Override // com.inmobi.media.s3
    public void b() {
        Thread.setDefaultUncaughtExceptionHandler(this.b);
    }
}
