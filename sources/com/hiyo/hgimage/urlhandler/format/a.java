package com.hiyo.hgimage.urlhandler.format;

import android.net.Uri;
import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.api.ImgTransformFormat;
import com.hiyo.hgimage.urlhandler.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    @NotNull
    public static final C0503a a = null;

    /* JADX INFO: renamed from: com.hiyo.hgimage.urlhandler.format.a$a, reason: collision with other inner class name */
    public static final class C0503a {
        private C0503a() {
        }

        public /* synthetic */ C0503a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C0503a(null);
    }

    public a() {
    }

    @Override // com.hiyo.hgimage.urlhandler.format.b
    public boolean a(@NotNull ImgTransformFormat r2) {
        Intrinsics.checkNotNullParameter(r2, "format");
        if (r2 != ImgTransformFormat.HEIF) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.hiyo.hgimage.urlhandler.format.b
    @NotNull
    public Uri.Builder b(@NotNull d r2, @NotNull ImageData<?> r3, @NotNull Uri.Builder r4) {
        Intrinsics.checkNotNullParameter(r2, "formatInfo");
        Intrinsics.checkNotNullParameter(r3, "imageData");
        Intrinsics.checkNotNullParameter(r4, "uriBuilder");
        r4.appendQueryParameter("h_format", "heif");
        return r4;
    }
}
