package com.yy.hiyo.moduleloader.fakeModules.search;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.search.base.NSearchType;
import com.yy.hiyo.search.base.data.NSearchModuleData;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.SearchGamesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements com.yy.hiyo.search.base.b {
    public b() {
    }

    @Override // com.yy.hiyo.search.base.b
    public void De(@NotNull String r2, @Nullable k<SearchGamesRes> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        if (r3 == null) goto L6;
        r3.u("empty implement", -1);
        return;
    }

    @Override // com.yy.hiyo.search.base.b
    public void P5(@NotNull NSearchType r2, @Nullable k<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "searchType");
        if (r3 == null) goto L6;
        r3.u("empty implement", -1);
        return;
    }

    @Override // com.yy.hiyo.search.base.b
    public void QE(@Nullable k<SearchGamesRes> r3) {
        if (r3 == null) goto L5;
        r3.u("empty implement", -1);
        return;
    }

    @Override // com.yy.hiyo.search.base.b
    @NotNull
    public NSearchModuleData a() {
        return new NSearchModuleData();
    }

    @Override // com.yy.hiyo.search.base.b
    public void jC(@NotNull NSearchType r2, @NotNull String r3, @Nullable k<?> r4) {
        Intrinsics.checkNotNullParameter(r2, "searchType");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
        if (r4 == null) goto L6;
        r4.u("empty implement", -1);
        return;
    }

    @Override // com.yy.hiyo.search.base.b
    public void resetData() {
    }

    @Override // com.yy.hiyo.search.base.b
    public void rg(@NotNull NSearchType r2, @Nullable k<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "searchType");
        if (r3 == null) goto L6;
        r3.u("empty implement", -1);
        return;
    }
}
