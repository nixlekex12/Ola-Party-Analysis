package com.yy.hiyo.gamelist.home.adapter.module.recommend;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.data.parse.j0;
import com.yy.hiyo.gamelist.home.data.t;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabContentType;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabUIType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d extends com.yy.hiyo.gamelist.home.data.parse.a {

    @Nullable
    private RecommendGameModuleData b;

    public d(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @NotNull
    public AModuleData b(@NotNull Map<Long, t> r12, @NotNull TabStatic r13, @NotNull Tab r14) {
        Intrinsics.checkNotNullParameter(r12, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r13, "tabStatic");
        Intrinsics.checkNotNullParameter(r14, "tab");
        StringBuilder r0 = new StringBuilder();
        r0.append("parse tid ");
        r0.append(r13.TID);
        r0.append(", ");
        r0.append(r13.TabType);
        r0.append(", ");
        r0.append(TabUIType.fromValue((int) r13.UIType.longValue()));
        r0.append(", ");
        Integer r1 = r13.content_type;
        Intrinsics.checkNotNullExpressionValue(r1, "tabStatic.content_type");
        r0.append(TabContentType.fromValue(r1.intValue()));
        r0.append(',');
        r0.append(r13.Name);
        r0.append(", size ");
        r0.append(r14.Items.size());
        m.l("FTHomePage.Data.RecommendGame", r0.toString(), new Object[0]);
        RecommendGameModuleData r10 = new RecommendGameModuleData();
        Boolean r2 = r13.use_algo;
        Intrinsics.checkNotNullExpressionValue(r2, "tabStatic.use_algo");
        r10.setUseAlgorithm(r2.booleanValue());
        r10.column = Math.max(3, (int) r13.MaxColumn.longValue());
        int r3 = r14.Items.size() / r10.column;
        r10.row = r3;
        long r4 = r3;
        Long r5 = r13.MaxRow;
        Intrinsics.checkNotNullExpressionValue(r5, "tabStatic.MaxRow");
        if (r4 <= r5.longValue()) goto L5;
        r10.row = (int) r13.MaxRow.longValue();
    L5:
        d().b(r10, r13, r14);
        j0.a.a(d(), r10, r12, r13, r14, r10.column, r10.row, null, 64, null);
        a r6 = ((b) ServiceManagerProxy.getService(b.class)).oo();
        r10.setPage(r6.b());
        RecommendGameModuleDataKt.c(r10, r6.a());
        this.b = r10;
        return r10;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        Integer r4 = r3.content_type;
        int r0 = TabContentType.TabContentTypeManualAndAlgo.getValue();
        if (r4 != null) goto L6;
    L8:
        return false;
    L6:
        if (r4.intValue() != r0) goto L8;
        RecommendGameData r5 = ((b) ServiceManagerProxy.getService(b.class)).M();
        Boolean r6 = r3.use_algo;
        Intrinsics.checkNotNullExpressionValue(r6, "tabStatic.use_algo");
        r5.setUseAlgorithm(r6.booleanValue());
        return true;
    }
}
