package com.yy.hiyo.newchannellist.v5.listui.eventtab;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.cactivity.base.param.ActItemSource;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import common.Page;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.ActStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class j {
    private static final Page a = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ActStatus.values().length];
            r0[ActStatus.ACT_STATUS_PROCESSING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    static {
        a = new Page.Builder().limit(20L).offset(0L).total(0L).build();
    }

    public static final /* synthetic */ boolean a(Page r0) {
        return e(r0);
    }

    public static final /* synthetic */ String b(Page r0) {
        return f(r0);
    }

    public static final /* synthetic */ Page c() {
        return a;
    }

    public static final /* synthetic */ void d(String r0) {
        g(r0);
    }

    private static final boolean e(Page r4) {
        Long r0 = r4.offset;
        Intrinsics.checkNotNullExpressionValue(r0, "offset");
        long r1 = r0.longValue();
        Long r5 = r4.total;
        Intrinsics.checkNotNullExpressionValue(r5, "total");
        if (r1 >= r5.longValue()) goto L5;
        return true;
    L5:
        return false;
    }

    private static final String f(Page r2) {
        return "Page(offset=" + r2.offset + ", limit=" + r2.limit + ", total=" + r2.total + ')';
    }

    private static final void g(String r2) {
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG().b(r2, ActItemSource.PartyEventTabList.getValue());
    }

    @NotNull
    public static final CharSequence h(@NotNull ActInfo r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Integer r0 = r5.status;
        Intrinsics.checkNotNullExpressionValue(r0, "status");
        ActStatus r1 = ActStatus.fromValue(r0.intValue());
        if (r1 != null) goto L5;
        int r2 = -1;
    L7:
        if (r2 != 1) goto L10;
        String r7 = x0.k(R.string.title_discover_activity_processing);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(com.yy.hiyo.ca…over_activity_processing)");
        return r7;
    L10:
        if (r6 == false) goto L12;
        float r3 = 12;
        IChainSpan r8 = ChainSpan.b.c(ChainSpan.h, null, 1, null).q(R.drawable.discover_activity_time_icon, com.yy.weight.span.d.a(w0.d(r3), w0.d(r3)), com.yy.weight.span.c.f()).d();
        com.yy.base.utils.d r4 = com.yy.base.utils.d.a;
        Long r9 = r5.start_at;
        Intrinsics.checkNotNullExpressionValue(r9, "start_at");
        return r8.append(r4.e(r9.longValue(), "yyyyMMdd HHmm")).l();
    L12:
        com.yy.base.utils.d r10 = com.yy.base.utils.d.a;
        Long r11 = r5.start_at;
        Intrinsics.checkNotNullExpressionValue(r11, "start_at");
        return r10.e(r11.longValue(), "yyyyMMdd HHmm");
    L5:
        r2 = a.a[r1.ordinal()];
        goto L7
    }
}
