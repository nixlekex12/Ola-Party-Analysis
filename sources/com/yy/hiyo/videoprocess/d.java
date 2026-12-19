package com.yy.hiyo.videoprocess;

import android.graphics.RectF;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements b {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public d() {
    }

    @Override // com.yy.hiyo.videoprocess.b
    public void yA(@NotNull String r9, @NotNull RectF r10, int r11, int r12, @Nullable String r13, @NotNull com.yy.hiyo.videoprocess.a r14) {
        Intrinsics.checkNotNullParameter(r9, "inputPath");
        Intrinsics.checkNotNullParameter(r10, "cropRect");
        Intrinsics.checkNotNullParameter(r14, "callback");
        new MediaProcessor().h(r9, r10, r11, r12, r13, r14);
    }
}
