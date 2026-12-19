package com.yy.hiyo.channel.component.base.util;

import android.graphics.Bitmap;
import androidx.collection.f;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    private f<String, Bitmap> a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.base.util.a$a, reason: collision with other inner class name */
    public static final class C1252a extends f<String, Bitmap> {
        C1252a(int r1) {
            super(r1);
        }

        protected int a(@NotNull String r2, @NotNull Bitmap r3) {
            Intrinsics.checkNotNullParameter(r2, "key");
            Intrinsics.checkNotNullParameter(r3, "bitmap");
            return r3.getByteCount() / Segment.SHARE_MINIMUM;
        }

        @Override // androidx.collection.f
        public /* bridge */ /* synthetic */ int sizeOf(String r1, Bitmap r2) {
            return a(r1, r2);
        }
    }

    public a() {
    }

    public final void a(@NotNull String r2, @NotNull Bitmap r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "bitmap");
        if (b(r2) != null) goto L9;
        f<String, Bitmap> r0 = this.a;
        if (r0 != null) goto L7;
        Intrinsics.x("memoryCache");
        r0 = null;
    L7:
        r0.put(r2, r3);
        return;
    }

    @Nullable
    public final Bitmap b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        f<String, Bitmap> r0 = this.a;
        if (r0 != null) goto L6;
        Intrinsics.x("memoryCache");
        r0 = null;
    L6:
        return r0.get(r2);
    }

    public final void c() {
        this.a = new C1252a(((int) (Runtime.getRuntime().maxMemory() / ((long) Segment.SHARE_MINIMUM))) / 32);
    }
}
