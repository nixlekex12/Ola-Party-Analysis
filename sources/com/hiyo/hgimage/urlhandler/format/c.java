package com.hiyo.hgimage.urlhandler.format;

import android.net.Uri;
import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.api.ImgTransformFormat;
import com.hiyo.hgimage.urlhandler.d;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class c implements b {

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

    public c() {
    }

    @Override // com.hiyo.hgimage.urlhandler.format.b
    public boolean a(@NotNull ImgTransformFormat r2) {
        Intrinsics.checkNotNullParameter(r2, "format");
        if (r2 == ImgTransformFormat.ORIGIN) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.hiyo.hgimage.urlhandler.format.b
    @NotNull
    public Uri.Builder b(@NotNull d r4, @NotNull ImageData<?> r5, @NotNull Uri.Builder r6) {
        Intrinsics.checkNotNullParameter(r4, "formatInfo");
        Intrinsics.checkNotNullParameter(r5, "imageData");
        Intrinsics.checkNotNullParameter(r6, "uriBuilder");
        StringBuilder r0 = new StringBuilder("image");
        com.hiyo.hgimage.oss.a r1 = r4.d().remove(com.hiyo.hgimage.oss.b.class.getName());
        Set<Map.Entry<String, com.hiyo.hgimage.oss.a>> r7 = r4.d().entrySet();
        Intrinsics.checkNotNullExpressionValue(r7, "formatInfo.getOssParams().entries");
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        ((com.hiyo.hgimage.oss.a) ((Map.Entry) r8.next()).getValue()).a(r0);
        goto L4
    L6:
        r0.append(r5.H().getOssParams());
        if (r1 == null) goto L9;
        r1.a(r0);
    L9:
        r6.appendQueryParameter("x-oss-process", r0.toString());
        return r6;
    }
}
