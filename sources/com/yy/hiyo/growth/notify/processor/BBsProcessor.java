package com.yy.hiyo.growth.notify.processor;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.growth.notify.dialog.d;
import com.yy.hiyo.im.base.o;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class BBsProcessor extends a {
    private final int b;

    public BBsProcessor() {
        this.b = 5;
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
        if (r10 == null) goto L7;
        o r0 = (o) r.j0(r10);
        if (r0 == null) goto L7;
        String r1 = r0.a();
    L8:
        if (r1 != null) goto L10;
        r1 = "";
    L10:
        String r5 = r1;
        Map<String, String> r2 = r9.a();
        String r3 = Locale.ENGLISH.getLanguage();
        Intrinsics.checkNotNullExpressionValue(r3, "ENGLISH.language");
        Locale r4 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r4, "getDefault()");
        String r6 = r3.toUpperCase(r4);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).toUpperCase(locale)");
        String r7 = r2.get(r6);
        if (r7 != null) goto L13;
        r7 = x0.k(R.string.growth_notify_guide_bbs);
    L13:
        String r11 = r7;
        String r12 = d(r9, r10);
        Intrinsics.checkNotNullExpressionValue(r11, "alertText");
        d.b r13 = new d.b(1, r12, r11, r5, new BBsProcessor$processData$1(this, r8));
        r13.g(11);
        return r13;
    L7:
        r1 = null;
        goto L8
    }

    @Override // com.yy.hiyo.growth.notify.processor.a
    public void e() {
        v.r().a(com.yy.framework.core.d.OPEN_WINDOW_BBS_NOTICE_LIST);
    }
}
