package com.yy.hiyo.growth.notify.processor;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.utils.x0;
import com.yy.hiyo.growth.notify.dialog.d;
import com.yy.hiyo.im.base.o;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class WebNotifyProcessor extends a {
    private final int b;

    public WebNotifyProcessor() {
        this.b = 100;
    }

    @Override // com.yy.hiyo.growth.notify.processor.c
    public int a() {
        return this.b;
    }

    @Override // com.yy.hiyo.growth.notify.processor.c
    @Nullable
    public d.b b(@NotNull final Context r7, @NotNull h5.d0 r8, @Nullable List<? extends o> r9) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "item");
        String r2 = x0.k(R.string.growth_notify_guide_title);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.growth_notify_guide_title)");
        String r3 = x0.k(R.string.growth_notify_guide_im);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.growth_notify_guide_im)");
        d.b r10 = new d.b(0, r2, r3, "", new WebNotifyProcessor$processData$1(r7));
        r10.g(13);
        return r10;
    }

    @Override // com.yy.hiyo.growth.notify.processor.a
    public void e() {
    }
}
