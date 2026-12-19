package com.inmobi.media;

import android.media.MediaMetadataRetriever;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class m9 {

    @Nullable
    public final a a;

    @Nullable
    public final a b;

    public static final class a {
        public final long a;
        public final long b;

        @NotNull
        public final String c;

        @NotNull
        public final u8 d;

        public a(long r2, long r4, @NotNull String r6, @NotNull u8 r7) {
            Intrinsics.checkNotNullParameter(r6, "referencedAssetId");
            Intrinsics.checkNotNullParameter(r7, "nativeDataModel");
            this.a = r2;
            this.b = r4;
            this.c = r6;
            this.d = r7;
            Intrinsics.checkNotNullExpressionValue(m9.class.getSimpleName(), "NativeTimer::class.java.simpleName");
        }

        public final long a() {
            long r0 = this.a;
            o8 r2 = this.d.m(this.c);
            if ((r2 instanceof t9) == false) goto L17;
            ve r3 = ((t9) r2).b();     // Catch: Exception -> L18
            if (r3 != null) goto L8;
            String r4 = null;
        L9:
            if (r4 == null) goto L17;
            MediaMetadataRetriever r5 = new MediaMetadataRetriever();     // Catch: Exception -> L18
            r5.setDataSource(r4);     // Catch: Exception -> L18
            String r6 = r5.extractMetadata(9);     // Catch: Exception -> L18
            if (r6 != null) goto L14;
            long r7 = 0;
        L15:
            r0 = r0 + ((long) ((this.b / 100.0d) * (r7 / ((long) 1000))));     // Catch: Exception -> L18
            r5.release();     // Catch: Exception -> L18
            goto L17
        L14:
            r7 = Long.parseLong(r6);     // Catch: Exception -> L18
            goto L15
        L8:
            r4 = r3.a();     // Catch: Exception -> L18
        L17:
            return Math.max(r0, 0);
        }
    }

    public m9(@Nullable a r1, @Nullable a r2) {
        this.a = r1;
        this.b = r2;
    }
}
