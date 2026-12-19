package com.yy.hiyo.bbs.bussiness.post.postdetail;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.c1;
import com.yy.hiyo.bbs.base.bean.d0;
import com.yy.hiyo.bbs.base.bean.p0;
import com.yy.hiyo.bbs.base.bean.postinfo.BackFlowInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.common.a0;
import com.yy.hiyo.bbs.bussiness.common.y;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface b {
    void C2(@Nullable BasePostInfo r1);

    void C6(@Nullable BasePostInfo r1, @NotNull List<? extends BasePostInfo> r2, @Nullable com.yy.hiyo.bbs.bussiness.post.postdetail.v2.interfaces.d r3, @Nullable c1 r4);

    void Da();

    void Ib(@NotNull d0 r1);

    void K0(@Nullable UserInfoKS r1, @Nullable p0 r2, @Nullable BasePostInfo r3);

    void K7(@Nullable String r1, @Nullable com.yy.hiyo.proto.r.d r2, @Nullable List<? extends BasePostInfo> r3);

    void P(@NotNull com.yy.hiyo.share.base.bean.c r1, boolean r2);

    void P8(@Nullable BasePostInfo r1);

    void T8(long r1, @NotNull String r3, int r4, @Nullable CharSequence r5);

    void U0(@Nullable y r1);

    void Y7(@NotNull com.yy.framework.core.ui.t r1);

    void Zb(@Nullable BasePostInfo r1, @Nullable BasePostInfo r2, @Nullable BasePostInfo r3);

    void a4(int r1);

    void c2(long r1, @Nullable String r3, int r4, @Nullable BasePostInfo r5, @Nullable CharSequence r6);

    void d(@Nullable String r1);

    void da(@Nullable BasePostInfo r1, boolean r2, @Nullable BackFlowInfo r3);

    void e6(@Nullable a0 r1);

    void f();

    void f5(@NotNull String r1);

    @Nullable
    BasePostInfo getCurPostInfo();

    int getDetailFrom();

    void onBack();

    void onHidden();

    void onShown();

    void q7(boolean r1);

    void s1();

    void sb();

    void setBehavior(int r1);

    void setChannelPostInfo(@NotNull ChannelPostInfo r1);

    void setDefaultTab(int r1);

    void setEnterDetailFromPage(int r1);

    void setFromHagoTv(boolean r1);

    void setImageDefaultIndex(int r1);

    void showError();

    void w6(@Nullable String r1, long r2);
}
