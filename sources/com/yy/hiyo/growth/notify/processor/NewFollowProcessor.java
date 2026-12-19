package com.yy.hiyo.growth.notify.processor;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.growth.notify.dialog.d;
import com.yy.hiyo.im.base.o;
import com.yy.hiyo.im.m;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class NewFollowProcessor extends a {
    private final int b;

    public NewFollowProcessor() {
        this.b = 3;
    }

    @Override // com.yy.hiyo.growth.notify.processor.c
    public int a() {
        return this.b;
    }

    @Override // com.yy.hiyo.growth.notify.processor.c
    @NotNull
    public d.b b(@NotNull final Context r9, @NotNull h5.d0 r10, @Nullable List<? extends o> r11) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "item");
        if (r11 == null) goto L7;
        o r0 = (o) r.j0(r11);
        if (r0 == null) goto L7;
        String r1 = r0.a();
    L8:
        String r2 = "";
        if (r1 != null) goto L11;
        String r6 = "";
    L12:
        if (r11 == null) goto L20;
        o r3 = (o) r.j0(r11);
        if (r3 == null) goto L20;
        String r4 = r3.g();
        if (r4 == null) goto L20;
        String r5 = r4 + ',';
        if (r5 == null) goto L20;
        r2 = r5;
    L20:
        Map<String, String> r7 = r10.a();
        String r8 = Locale.ENGLISH.getLanguage();
        Intrinsics.checkNotNullExpressionValue(r8, "ENGLISH.language");
        Locale r12 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r12, "getDefault()");
        String r13 = r8.toUpperCase(r12);
        Intrinsics.checkNotNullExpressionValue(r13, "this as java.lang.String).toUpperCase(locale)");
        String r14 = r7.get(r13);
        if (r14 != null) goto L23;
        r14 = x0.k(R.string.growth_notify_guide_new_follower);
    L23:
        d0 r15 = d0.a;
        Intrinsics.checkNotNullExpressionValue(r14, "alertText");
        String r16 = String.format(r14, Arrays.copyOf(new Object[]{r2}, 1));
        Intrinsics.checkNotNullExpressionValue(r16, "format(format, *args)");
        String r17 = d(r10, r11);
        Intrinsics.checkNotNullExpressionValue(r16, "alertText");
        d.b r18 = new d.b(1, r17, r16, r6, new NewFollowProcessor$processData$1(this, r9));
        r18.g(9);
        return r18;
    L11:
        r6 = r1;
    L7:
        r1 = null;
        goto L8
    }

    @Override // com.yy.hiyo.growth.notify.processor.a
    public void e() {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putInt("tab_type", 2);
        r0.obj = r1;
        r0.what = m.h;
        v.r().v(r0);
    }
}
