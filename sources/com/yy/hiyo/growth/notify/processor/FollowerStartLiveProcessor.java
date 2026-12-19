package com.yy.hiyo.growth.notify.processor;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.growth.notify.dialog.d;
import com.yy.hiyo.im.base.o;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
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
public final class FollowerStartLiveProcessor extends a {
    private final int b;

    @Nullable
    private Long c;

    public FollowerStartLiveProcessor() {
        this.b = 6;
    }

    @Override // com.yy.hiyo.growth.notify.processor.c
    public int a() {
        return this.b;
    }

    @Override // com.yy.hiyo.growth.notify.processor.c
    @Nullable
    public d.b b(@NotNull final Context r11, @NotNull h5.d0 r12, @Nullable List<? extends o> r13) {
        Intrinsics.checkNotNullParameter(r11, "context");
        Intrinsics.checkNotNullParameter(r12, "item");
        Long r0 = null;
        if (r13 == null) goto L5;
        o r1 = (o) r.j0(r13);
    L6:
        if (r1 == null) goto L8;
        String r2 = r1.a();
    L9:
        String r3 = "";
        if (r2 != null) goto L12;
        String r8 = "";
    L13:
        if (r1 == null) goto L15;
        String r4 = r1.g();
    L16:
        if (r4 == null) goto L19;
        r3 = r4;
    L19:
        if (r1 != null) goto L30;
    L25:
        this.c = r0;
        Map<String, String> r5 = r12.a();
        String r6 = Locale.ENGLISH.getLanguage();
        Intrinsics.checkNotNullExpressionValue(r6, "ENGLISH.language");
        Locale r7 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r7, "getDefault()");
        String r9 = r6.toUpperCase(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toUpperCase(locale)");
        String r10 = r5.get(r9);
        if (r10 != null) goto L28;
        r10 = x0.k(R.string.growth_notify_guide_follower_start_live);
    L28:
        d0 r14 = d0.a;
        Intrinsics.checkNotNullExpressionValue(r10, "alertText");
        String r15 = String.format(r10, Arrays.copyOf(new Object[]{r3}, 1));
        Intrinsics.checkNotNullExpressionValue(r15, "format(format, *args)");
        String r16 = d(r12, r13);
        Intrinsics.checkNotNullExpressionValue(r15, "alertText");
        d.b r17 = new d.b(1, r16, r15, r8, new FollowerStartLiveProcessor$processData$1(this, r11));
        r17.g(12);
        return r17;
    L30:
        String r18 = r1.r();     // Catch: Exception -> L24
        if (r18 == null) goto L25;
        r0 = Long.valueOf(Long.parseLong(r18));     // Catch: Exception -> L24
        goto L25
    L15:
        r4 = null;
        goto L16
    L12:
        r8 = r2;
        goto L13
    L8:
        r2 = null;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.growth.notify.processor.a
    public void e() {
        if (this.c == null) goto L6;
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(this.c);
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.m()));
        r0.setSource(0);
        v.r().e(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, r0);
        return;
    }
}
