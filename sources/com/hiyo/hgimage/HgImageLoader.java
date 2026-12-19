package com.hiyo.hgimage;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.api.ImgTransformFormat;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import com.hiyo.hgimage.urlhandler.InnerImageUrlHandler;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.o1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class HgImageLoader {

    @NotNull
    public static final HgImageLoader a = null;

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements com.hiyo.hgimage.api.g<T> {
        final /* synthetic */ kotlinx.coroutines.l<Result<? extends T>> a;
        final /* synthetic */ com.hiyo.hgimage.api.g<T> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(kotlinx.coroutines.l<? super Result<? extends T>> r1, com.hiyo.hgimage.api.g<T> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            if (o1.i(this.a.getContext()) == false) goto L5;
            kotlinx.coroutines.l<Result<? extends T>> r0 = this.a;
            Result.a r1 = Result.Companion;
            r0.resumeWith(Result.m826constructorimpl(Result.m825boximpl(Result.m826constructorimpl(kotlin.n.a(r3)))));
        L5:
            com.hiyo.hgimage.api.g<T> r2 = this.b;
            if (r2 == null) goto L9;
            r2.onLoadFailed(r3);
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onResourceReady(@Nullable T r4, boolean r5, @Nullable DataSource r6) {
            if (r4 != null) goto L4;
        L6:
            kotlinx.coroutines.l<Result<? extends T>> r0 = this.a;
            Result.a r1 = Result.Companion;
            Object r2 = Result.m826constructorimpl(kotlin.n.a(new GlideException("resource is null")));
        L7:
            r0.resumeWith(Result.m826constructorimpl(Result.m825boximpl(r2)));
            com.hiyo.hgimage.api.g<T> r3 = this.b;
            if (r3 == null) goto L11;
            r3.onResourceReady(r4, r5, r6);
            return;
        L11:
            return;
        L4:
            if (o1.i(this.a.getContext()) == false) goto L6;
            r0 = this.a;
            r2 = Result.m826constructorimpl(r4);
            goto L7
        }
    }

    static {
        a = new HgImageLoader();
    }

    private HgImageLoader() {
    }

    public static final /* synthetic */ com.hiyo.hgimage.api.d a(HgImageLoader r0) {
        return r0.g();
    }

    @JvmStatic
    public static final boolean b(@NotNull HGImageModuleDef r1) {
        Intrinsics.checkNotNullParameter(r1, "moduleDef");
        return d.a.a(r1);
    }

    private final boolean c(ImageData<?> r2) {
        if (r2.G() > 0) goto L5;
    L7:
        return false;
    L5:
        if (r2.o() <= 0) goto L7;
        return true;
    }

    @JvmStatic
    public static final void d(@NotNull Context r1, @Nullable com.bumptech.glide.load.c r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
        a.g().b(r1, r2);
    }

    @JvmStatic
    public static final void e(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "context");
        a.g().g(r1);
    }

    @JvmStatic
    public static final void f(@NotNull Context r1, @Nullable Object r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
        a.g().a(r1, r2);
    }

    private final com.hiyo.hgimage.api.d g() {
        return ImageCore.a;
    }

    @JvmStatic
    @Nullable
    public static final File h(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "context");
        return a.g().j(r1);
    }

    @JvmStatic
    public static final void j(@NotNull com.hiyo.hgimage.a r1) {
        Intrinsics.checkNotNullParameter(r1, "envContext");
        b.b(r1);
        RuntimeContextKt.h(r1);
    }

    @JvmStatic
    public static final <T> void k(@NotNull ImageData<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "imageData");
        HgImageLoader r0 = a;
        r0.i(r1);
        r0.g().k(r1);
    }

    @JvmStatic
    @Nullable
    public static final <T> T l(@NotNull ImageData<T> r1) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.DATA);
        HgImageLoader r0 = a;
        r0.i(r1);
        return (T) r0.g().f(r1);
    }

    @JvmStatic
    public static final void m(@NotNull Context r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
        a.g().d(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final <T> com.hiyo.hgimage.preload.b<T> n(@NotNull ImageData<T> r1) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.DATA);
        HgImageLoader r0 = a;
        r0.i(r1);
        return r0.g().e(r1);
    }

    @JvmStatic
    public static final void o(@NotNull Context r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
        a.g().c(r1, r2);
    }

    @JvmStatic
    public static final void q(@NotNull Context r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
        a.g().i(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final ImageData.c r(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new ImageData.c(r2, null);
    }

    @JvmStatic
    @NotNull
    public static final ImageData.c s(@NotNull Context r1, @Nullable String r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
        return new ImageData.c(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final ImageData.c t(@Nullable ImageView r3) {
        if (r3 == null) goto L5;
        Context r2 = r3.getContext();
    L6:
        if (r2 != null) goto L8;
        com.hiyo.hgimage.a r4 = b.a();
        Intrinsics.e(r4);
        r2 = r4.getContext();
        Intrinsics.e(r2);
    L8:
        ImageData.c r0 = new ImageData.c(r2, null);
        r0.z(r3);
        return r0;
    L5:
        r2 = null;
        goto L6
    }

    public final <T> void i(@NotNull ImageData<T> r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        ImgTransformFormat r0 = r5.n();
        if (r0 != null) goto L13;
        com.hiyo.hgimage.a r1 = b.a();
        if (r1 == null) goto L9;
        q r2 = r1.l();
        if (r2 == null) goto L9;
        r0 = r2.b(r5);
    L10:
        if (r0 != null) goto L13;
        r0 = ImgTransformFormat.RESIZE_ONLY;
    L9:
        r0 = null;
    L13:
        if (r0 != ImgTransformFormat.ORIGIN) goto L16;
        return;
    L16:
        if (r0 == ImgTransformFormat.HEIF) goto L18;
    L20:
        Object r3 = r5.s();
        if (r5.k() == false) goto L31;
        InnerImageUrlHandler r4 = InnerImageUrlHandler.a;
        r4.c().a(r5);
        if ((r3 instanceof String) == true) goto L25;
    L29:
        com.hiyo.hgimage.resize.c.a.b(r5);
        goto L31
    L25:
        if (c(r5) == true) goto L29;
        Pair<Integer, Integer> r6 = r4.d().a((String) r3);
        if (r6 == null) goto L29;
        r5.o0(r6.getFirst().intValue());
        r5.V(r6.getSecond().intValue());
    L31:
        if ((r3 instanceof String) == false) goto L34;
        String r7 = InnerImageUrlHandler.a.d().b(r5, r0);
        r5.O((String) r3);
        r5.Y(r7);
        return;
    L34:
        return;
    L18:
        if (p.a.a() == true) goto L20;
        r0 = ImgTransformFormat.WEBP;
        goto L20
    }

    @Nullable
    public final <T> Object p(@NotNull ImageData<T> r6, @NotNull kotlin.coroutines.c<? super Result<? extends T>> r7) {
        if ((r7 instanceof HgImageLoader$suspendLoadImage$1) == false) goto L7;
        HgImageLoader$suspendLoadImage$1 r0 = (HgImageLoader$suspendLoadImage$1) r7;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        ImageData r9 = (ImageData) r0.L$0;
        kotlin.n.b(r8);
    L20:
        return ((Result) r8).m835unboximpl();
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r8);
        r0.L$0 = r6;
        r0.label = 1;
        kotlinx.coroutines.m r10 = new kotlinx.coroutines.m(kotlin.coroutines.intrinsics.a.c(r0), 1);
        r10.B();
        r6.X(new a(r10, r6.r()));
        HgImageLoader r4 = a;
        r4.i(r6);
        final Ref$ObjectRef r5 = new Ref$ObjectRef();
        a(r4).h(r6, new HgImageLoader$suspendLoadImage$2$2(r5));
        r10.y(new HgImageLoader$suspendLoadImage$2$3(r5));
        r8 = r10.v();
        if (r8 != kotlin.coroutines.intrinsics.a.d()) goto L17;
        kotlin.coroutines.jvm.internal.e.c(r0);
    L17:
        if (r8 != r2) goto L20;
        return r2;
    L7:
        r0 = new HgImageLoader$suspendLoadImage$1(this, r7);
        goto L8
    }
}
