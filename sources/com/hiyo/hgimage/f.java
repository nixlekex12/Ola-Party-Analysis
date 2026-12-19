package com.hiyo.hgimage;

import android.widget.ImageView;
import com.hiyo.hgimage.api.ImageData;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    @Nullable
    public static final ImageData<?> a(@NotNull ImageView r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Object r5 = r4.getTag(R.id.hg_image_data_id);     // Catch: Throwable -> L7
        if ((r5 instanceof ImageData) == false) goto L16;
        return (ImageData) r5;
    L16:
        return null;
    L7:
        th = move-exception;
        a r0 = b.a();
        if (r0 == null) goto L18;
        com.hiyo.hgimage.glide.j r1 = r0.logger();
        if (r1 == null) goto L19;
        r1.error("HGImageLoader", "getImageData Failure", th);
        return null;
    L19:
        return null;
    L18:
        return null;
    }
}
