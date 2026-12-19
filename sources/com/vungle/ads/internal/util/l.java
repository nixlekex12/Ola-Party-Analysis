package com.vungle.ads.internal.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.LruCache;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class l {

    @NotNull
    public static final b Companion = null;
    private static final String TAG = null;

    @NotNull
    private static final l instance = null;

    @Nullable
    private Executor ioExecutor;

    @NotNull
    private final LruCache<String, Bitmap> lruCache;

    @Metadata
    public static final class a extends LruCache<String, Bitmap> {
        a(int r1) {
            super(r1);
        }

        @Override // android.util.LruCache
        public /* bridge */ /* synthetic */ int sizeOf(String r1, Bitmap r2) {
            return sizeOf2(r1, r2);
        }

        /* JADX INFO: renamed from: sizeOf, reason: avoid collision after fix types in other method */
        protected int sizeOf2(@Nullable String r1, @NotNull Bitmap r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            return r2.getByteCount() / Segment.SHARE_MINIMUM;
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final l getInstance() {
            return l.access$getInstance$cp();
        }
    }

    static {
        Companion = new b(null);
        TAG = l.class.getSimpleName();
        instance = new l();
    }

    private l() {
        this.lruCache = new a(((int) (Runtime.getRuntime().maxMemory() / ((long) Segment.SHARE_MINIMUM))) / 8);
    }

    public static /* synthetic */ void a(String r0, l r1, Function1 r2) {
        m156displayImage$lambda0(r0, r1, r2);
    }

    public static final /* synthetic */ l access$getInstance$cp() {
        return instance;
    }

    /* JADX INFO: renamed from: displayImage$lambda-0, reason: not valid java name */
    private static final void m156displayImage$lambda0(String r4, l r5, Function1 r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$onImageLoaded");
        if (kotlin.text.h.P(r4, "file://", false, 2, null) == true) goto L5;
        return;
    L5:
        Bitmap r0 = r5.lruCache.get(r4);
        if (r0 != null) goto L8;
    L11:
        String r1 = r4.substring(7);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).substring(startIndex)");
        Bitmap r2 = BitmapFactory.decodeFile(r1);
        if (r2 == null) goto L14;
        r5.lruCache.put(r4, r2);
        r6.invoke(r2);
        return;
    L14:
        o.a r7 = o.Companion;
        String r8 = TAG;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r7.w(r8, "decode bitmap failed.");
        return;
    L8:
        if (r0.isRecycled() == true) goto L11;
        r6.invoke(r0);
    }

    public final void displayImage(@Nullable final String r3, @NotNull final Function1<? super Bitmap, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "onImageLoaded");
        if (this.ioExecutor != null) goto L7;
        o.a r5 = o.Companion;
        String r6 = TAG;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        String r0 = "ImageLoader not initialized.";
    L5:
        r5.w(r6, r0);
        return;
    L7:
        if (r3 != null) goto L9;
    L12:
        boolean r1 = true;
    L13:
        if (r1 == false) goto L15;
        r5 = o.Companion;
        r6 = TAG;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r0 = "the uri is required.";
        goto L5
    L15:
        Executor r2 = this.ioExecutor;
        if (r2 == null) goto L19;
        r2.execute(new k(r3, this, r4));
        return;
    L19:
        return;
    L9:
        if (r3.length() == 0) goto L12;
        r1 = false;
        goto L13
    }

    public final void init(@NotNull Executor r2) {
        Intrinsics.checkNotNullParameter(r2, "ioExecutor");
        this.ioExecutor = r2;
    }
}
