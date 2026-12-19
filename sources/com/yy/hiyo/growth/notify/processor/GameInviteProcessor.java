package com.yy.hiyo.growth.notify.processor;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.utils.x0;
import com.yy.hiyo.growth.notify.dialog.d;
import com.yy.hiyo.im.base.o;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameInviteProcessor extends a {
    private final int b;

    public GameInviteProcessor() {
        this.b = 1;
    }

    @Override // com.yy.hiyo.growth.notify.processor.c
    public int a() {
        return this.b;
    }

    @Override // com.yy.hiyo.growth.notify.processor.c
    @NotNull
    public d.b b(@NotNull final Context r10, @NotNull h5.d0 r11, @Nullable List<? extends o> r12) {
        Intrinsics.checkNotNullParameter(r10, "context");
        Intrinsics.checkNotNullParameter(r11, "item");
        if (r12 == null) goto L5;
        int r1 = r12.size();
    L6:
        Map<String, String> r2 = r11.a();
        String r3 = Locale.ENGLISH.getLanguage();
        Intrinsics.checkNotNullExpressionValue(r3, "ENGLISH.language");
        Locale r4 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r4, "getDefault()");
        String r5 = r3.toUpperCase(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).toUpperCase(locale)");
        String r6 = r2.get(r5);
        if (r6 != null) goto L9;
        r6 = x0.k(R.string.growth_notify_guide_game);
    L9:
        d0 r7 = d0.a;
        Intrinsics.checkNotNullExpressionValue(r6, "alertText");
        String r8 = String.format(r6, Arrays.copyOf(new Object[]{String.valueOf(r1)}, 1));
        Intrinsics.checkNotNullExpressionValue(r8, "format(format, *args)");
        d.b r0 = new d.b(0, d(r11, r12), r8, "", new GameInviteProcessor$processData$1(this, r10));
        r0.g(7);
        return r0;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.growth.notify.processor.a
    public void e() {
        com.yy.hiyo.newhome.v5.d.a.c((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, 1, null);
    }
}
