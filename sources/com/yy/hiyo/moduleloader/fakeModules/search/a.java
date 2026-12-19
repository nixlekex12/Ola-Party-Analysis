package com.yy.hiyo.moduleloader.fakeModules.search;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.search.base.data.HomeSearchModuleData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.CheckIsTagRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements com.yy.hiyo.search.base.a {
    public a() {
    }

    @Override // com.yy.hiyo.search.base.a
    public void PD(@NotNull String r2, @NotNull Function1<? super CheckIsTagRes, Unit> r3, @NotNull Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "tagName");
        Intrinsics.checkNotNullParameter(r3, "onSuccess");
        Intrinsics.checkNotNullParameter(r4, "onFail");
        r4.invoke();
    }

    @Override // com.yy.hiyo.search.base.a
    public void Ua() {
    }

    @Override // com.yy.hiyo.search.base.a
    public void Uz() {
    }

    @Override // com.yy.hiyo.search.base.a
    @NotNull
    public HomeSearchModuleData a() {
        return new HomeSearchModuleData();
    }

    @Override // com.yy.hiyo.search.base.a
    public void aa(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
    }

    @Override // com.yy.hiyo.search.base.a
    public void kd() {
    }

    @Override // com.yy.hiyo.search.base.a
    public void u5() {
    }

    @Override // com.yy.hiyo.search.base.a
    public void xD() {
    }
}
