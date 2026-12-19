package com.duowan.hiyo.dress.innner.business.page.moremenu.widget;

import com.duowan.hiyo.dress.innner.business.page.moremenu.DressMenuItemData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    @NotNull
    private final DressMenuItemData a;

    public a(@NotNull DressMenuItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a = r2;
    }

    @NotNull
    public final DressMenuItemData a() {
        return this.a;
    }

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }
}
