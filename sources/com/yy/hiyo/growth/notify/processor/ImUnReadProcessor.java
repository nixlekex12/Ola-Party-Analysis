package com.yy.hiyo.growth.notify.processor;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.utils.x0;
import com.yy.hiyo.growth.notify.dialog.d;
import com.yy.hiyo.im.base.o;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ImUnReadProcessor extends a {
    private final int b;

    public ImUnReadProcessor() {
        this.b = 2;
    }

    @Override // com.yy.hiyo.growth.notify.processor.c
    public int a() {
        return this.b;
    }

    @Override // com.yy.hiyo.growth.notify.processor.c
    @NotNull
    public d.b b(@NotNull final Context r8, @NotNull h5.d0 r9, @Nullable List<? extends o> r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "item");
        Map<String, String> r0 = r9.a();
        String r1 = Locale.ENGLISH.getLanguage();
        Intrinsics.checkNotNullExpressionValue(r1, "ENGLISH.language");
        Locale r2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r2, "getDefault()");
        String r3 = r1.toUpperCase(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).toUpperCase(locale)");
        String r4 = r0.get(r3);
        if (r4 != null) goto L5;
        r4 = x0.k(R.string.growth_notify_guide_im);
    L5:
        String r5 = r4;
        String r6 = d(r9, r10);
        Intrinsics.checkNotNullExpressionValue(r5, "alertText");
        d.b r7 = new d.b(0, r6, r5, "", new ImUnReadProcessor$processData$1(this, r8));
        r7.g(8);
        return r7;
    }

    @Override // com.yy.hiyo.growth.notify.processor.a
    public void e() {
        com.yy.hiyo.newhome.v5.d.a.c((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, 1, null);
    }
}
