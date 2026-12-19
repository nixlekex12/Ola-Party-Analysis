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
public final class UserPageProcessor extends a {
    private final int b;

    @Nullable
    private Long c;

    public UserPageProcessor() {
        this.b = 4;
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
        Long r0 = null;
        if (r11 == null) goto L7;
        o r1 = (o) r.j0(r11);
        if (r1 == null) goto L7;
        String r2 = r1.a();
    L8:
        if (r2 != null) goto L10;
        r2 = "";
    L10:
        String r6 = r2;
        if (r11 == null) goto L15;
        o r3 = (o) r.j0(r11);
        if (r3 == null) goto L15;
        r0 = Long.valueOf(r3.b());
    L15:
        this.c = r0;
        if (r11 == null) goto L18;
        int r4 = r11.size();
    L19:
        Map<String, String> r5 = r10.a();
        String r7 = Locale.ENGLISH.getLanguage();
        Intrinsics.checkNotNullExpressionValue(r7, "ENGLISH.language");
        Locale r8 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r8, "getDefault()");
        String r12 = r7.toUpperCase(r8);
        Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String).toUpperCase(locale)");
        String r13 = r5.get(r12);
        if (r13 != null) goto L22;
        r13 = x0.k(R.string.growth_notify_guide_user_page_visit);
    L22:
        d0 r14 = d0.a;
        Intrinsics.checkNotNullExpressionValue(r13, "alertText");
        String r15 = String.format(r13, Arrays.copyOf(new Object[]{String.valueOf(r4)}, 1));
        Intrinsics.checkNotNullExpressionValue(r15, "format(format, *args)");
        String r16 = d(r10, r11);
        Intrinsics.checkNotNullExpressionValue(r15, "alertText");
        d.b r17 = new d.b(1, r16, r15, r6, new UserPageProcessor$processData$1(this, r9));
        r17.g(10);
        return r17;
    L18:
        r4 = 0;
    L7:
        r2 = null;
        goto L8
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
