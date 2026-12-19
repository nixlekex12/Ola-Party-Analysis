package com.duowan.hiyo.dress.base.dresspage;

import com.duowan.hiyo.dress.base.bean.DressCustomizationOperationInfo;
import com.duowan.hiyo.dress.base.bean.DressUpInfo;
import com.duowan.hiyo.dress.base.bean.DressUpItem;
import com.duowan.hiyo.dress.base.bean.DressUpListInfo;
import com.yy.appbase.kvo.UserInfoKS;
import kotlin.Unit;
import kotlin.jvm.functions.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface b {
    void b();

    void c(int r1);

    void e(boolean r1);

    void f(int r1, int r2);

    void g(@NotNull DressUpInfo r1, @Nullable n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r2);

    void h(@NotNull DressUpListInfo r1, @Nullable n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r2);

    void i(@NotNull DressUpItem r1, @Nullable n<? super Integer, ? super String, ? super DressUpItem, Unit> r2);

    void j(@NotNull DressUpListInfo r1, @Nullable n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r2);

    void k(@NotNull DressCustomizationOperationInfo r1, @Nullable n<? super Integer, ? super String, ? super DressCustomizationOperationInfo, Unit> r2);

    void l(@Nullable com.yy.appbase.callback.b<UserInfoKS> r1);

    void m();

    void n(int r1, @Nullable n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r2);

    void o(@NotNull DressUpInfo r1, @Nullable n<? super Integer, ? super String, ? super DressUpListInfo, Unit> r2);

    void p(@NotNull DressUpItem r1, @Nullable n<? super Integer, ? super String, ? super DressUpItem, Unit> r2);

    void q(@Nullable n<? super Integer, ? super String, ? super DressCustomizationOperationInfo, Unit> r1);
}
