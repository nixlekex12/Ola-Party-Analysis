package com.yy.hiyo.channel.module.recommend.v2.data;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.unifyconfig.config.r2;
import com.yy.hiyo.channel.module.recommend.base.bean.g1;
import com.yy.hiyo.channel.module.recommend.base.bean.x0;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.ECategory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class k extends TabDataRepository {
    public k(@NotNull com.yy.appbase.recommend.bean.p r2, @Nullable com.yy.hiyo.channel.module.recommend.videoguide.f r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.data.TabDataRepository
    @NotNull
    public List<com.yy.appbase.recommend.bean.c> B(@NotNull List<? extends com.yy.appbase.recommend.bean.c> r2, boolean r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "channels");
        List<com.yy.appbase.recommend.bean.c> r5 = super.B(r2, r3, r4);
        if (r3 == false) goto L28;
        if (r4 == false) goto L29;
        com.yy.appbase.unifyconfig.config.a r6 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r6 instanceof q2) == false) goto L8;
        q2 r7 = (q2) r6;
    L9:
        boolean r8 = false;
        if (r7 == null) goto L14;
        r2 r9 = r7.a();
        if (r9 == null) goto L14;
        boolean r10 = r9.h0;
    L15:
        if (r10 == true) goto L17;
        return r5;
    L17:
        if (w().d() == ECategory.ERadio.getValue()) goto L19;
        return r5;
    L19:
        if (Intrinsics.c(com.yy.appbase.abtest.newab.d.l.y().getTest(), com.yy.appbase.abtest.newab.a.d) == false) goto L32;
        int r11 = r5.size();
        if (8 <= r11) goto L23;
    L25:
        if (r8 == true) goto L27;
        return r5;
    L27:
        return r.A0(r5, r5);
    L23:
        if (r11 >= 17) goto L25;
        r8 = true;
        goto L25
    L32:
        return r5;
    L14:
        r10 = false;
        goto L15
    L8:
        r7 = null;
        goto L9
    L29:
        return r5;
    L28:
        return r5;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.data.TabDataRepository
    @NotNull
    public g1 D(@NotNull g1 r5) {
        Intrinsics.checkNotNullParameter(r5, "extraData");
        g1 r6 = super.D(r5);
        Iterator<T> r0 = r6.e().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if ((((com.yy.hiyo.channel.module.recommend.base.bean.n) r1) instanceof x0) == false) goto L4;
    L10:
        if (((com.yy.hiyo.channel.module.recommend.base.bean.n) r1) != null) goto L12;
        r6.m(null);
    L12:
        return r6;
    L8:
        r1 = null;
        goto L10
    }
}
