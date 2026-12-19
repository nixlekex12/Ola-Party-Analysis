package com.duowan.hiyo.soloshow.data;

import com.duowan.hiyo.soloshow.base.ProfileSetData;
import com.duowan.hiyo.soloshow.base.SoloPageData;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public interface a extends com.hgrouter.service.b {
    @NotNull
    Map<String, SoloPageData> Lb();

    @NotNull
    Map<String, com.duowan.hiyo.soloshow.base.a> Nt();

    @NotNull
    ProfileSetData Y1(long r1);

    @NotNull
    Map<String, c> f8();

    @NotNull
    SoloPageData l1(@NotNull String r1);
}
