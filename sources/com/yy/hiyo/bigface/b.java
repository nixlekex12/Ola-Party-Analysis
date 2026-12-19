package com.yy.hiyo.bigface;

import com.yy.appbase.data.FaceDbBean;
import com.yy.hiyo.bigface.base.data.BigFaceModuleData;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabTipBean;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface b extends com.hgrouter.service.b {
    void H8(@NotNull String r1, long r2, int r4);

    void Hl(@NotNull String r1);

    void L8(@NotNull String r1, boolean r2, @Nullable com.yy.appbase.callback.b<List<FaceDbBean>> r3);

    void PE(@NotNull String r1, int r2, boolean r3);

    @NotNull
    BigFaceTabTipBean R8(long r1);

    @Nullable
    FaceDbBean Su(@Nullable String r1);

    @NotNull
    BigFaceModuleData a();

    void hb(long r1);

    void kx(int r1, int r2, @NotNull String r3, @NotNull String r4, long r5, @NotNull com.yy.appbase.callback.b<Long> r7);

    @Nullable
    BigFaceTabInfoBean uG(long r1);
}
