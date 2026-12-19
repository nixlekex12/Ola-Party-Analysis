package com.duowan.hiyo.dress.innner.business.face;

import com.duowan.hiyo.dress.base.bean.DressCustomizationOperationInfo;
import com.duowan.hiyo.dress.innner.business.page.DressPage;
import com.duowan.hiyo.dress.innner.business.page.bean.DressPageData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface g {
    @NotNull
    DressPageData a();

    void b(@NotNull DressCustomizationOperationInfo r1);

    @Nullable
    DressPage getPage();
}
