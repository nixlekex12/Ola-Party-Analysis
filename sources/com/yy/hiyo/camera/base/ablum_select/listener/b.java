package com.yy.hiyo.camera.base.ablum_select.listener;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.callback.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class b implements a {
    public b() {
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
    public void E7(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
    }

    @Override // com.yy.appbase.service.callback.m
    public void L5(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
    public void V5() {
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
    public void W9(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1) {
        a.C1193a.a(this, r1);
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
    public void d8(int r1) {
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
    public void i9(@NotNull List<com.yy.base.image.compress.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "infos");
    }

    @Override // com.yy.appbase.service.callback.m
    public /* synthetic */ void j8() {
        l.b(this);
    }

    @Override // com.yy.appbase.service.callback.m
    public void onBackPress() {
    }

    @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
    public void p4(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "paths");
    }
}
