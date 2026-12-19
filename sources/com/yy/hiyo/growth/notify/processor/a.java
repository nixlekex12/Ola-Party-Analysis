package com.yy.hiyo.growth.notify.processor;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.utils.r0;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.base.o;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements c {
    private boolean a;

    public a() {
    }

    @Override // com.yy.hiyo.growth.notify.processor.c
    public void c() {
        if (this.a == false) goto L6;
        e();
        return;
    }

    @NotNull
    public String d(@NotNull h5.d0 r3, @Nullable List<? extends o> r4) {
        Intrinsics.checkNotNullParameter(r3, "item");
        Map<String, String> r5 = r3.d();
        String r6 = Locale.ENGLISH.getLanguage();
        Intrinsics.checkNotNullExpressionValue(r6, "ENGLISH.language");
        Locale r0 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r0, "getDefault()");
        String r7 = r6.toUpperCase(r0);
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toUpperCase(locale)");
        String r8 = r5.get(r7);
        if (r8 != null) goto L6;
        String r9 = x0.k(R.string.growth_notify_guide_title);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.growth_notify_guide_title)");
        return r9;
    L6:
        return r8;
    }

    public abstract void e();

    public void f(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        r0.b(r2);
        this.a = true;
    }
}
