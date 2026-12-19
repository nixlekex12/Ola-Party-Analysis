package com.yy.hiyo.bbs.base.service;

import androidx.lifecycle.LiveData;
import com.yy.hiyo.bbs.base.bean.d0;
import com.yy.hiyo.bbs.base.bean.k0;
import com.yy.hiyo.bbs.base.bean.m0;
import com.yy.hiyo.bbs.base.bean.n0;
import com.yy.hiyo.bbs.base.bean.o0;
import com.yy.hiyo.bbs.base.bean.p0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.callback.n;
import com.yy.hiyo.bbs.base.callback.o;
import com.yy.hiyo.bbs.base.callback.p;
import com.yy.hiyo.bbs.base.callback.r;
import com.yy.hiyo.bbs.base.callback.s;
import com.yy.hiyo.bbs.base.callback.t;
import com.yy.weight.YYPlaceHolderView;
import common.Page;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.bbs.srv.mgr.GetChannelDigestPostsRes;
import net.ihago.bbs.srv.mgr.GetChannelPostsRes;
import net.ihago.bbs.srv.mgr.GetUserPostInfoRes;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface g extends com.hgrouter.service.b {

    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(g r0, long r1, com.yy.appbase.callback.b r3, int r4, Object r5) {
            if (r5 != null) goto L9;
            if ((r4 & 2) == 0) goto L6;
            r3 = null;
        L6:
            r0.aF(r1, r3);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportDiscoverPeopleTabSelected");
        }
    }

    boolean CB();

    void Fj(@NotNull String r1, @Nullable m0 r2, @Nullable com.yy.hiyo.bbs.base.callback.b r3);

    void HB(long r1, @Nullable PostInfo r3, @NotNull Page r4, @NotNull com.yy.appbase.callback.b<GetUserPostInfoRes> r5);

    void IH(long r1, @Nullable com.yy.appbase.callback.b<PostInfo> r3);

    void Ie(@NotNull String r1, @Nullable n r2);

    void JN(@Nullable com.yy.hiyo.bbs.base.callback.e r1);

    void M8(@NotNull String r1, @Nullable n r2);

    void Ma(int r1, @Nullable String r2, @Nullable Long r3, @Nullable String r4, @Nullable String r5, @Nullable s r6);

    void Mv(@NotNull String r1, @NotNull String r2, @Nullable n r3);

    void OA(@NotNull Page r1, @NotNull String r2, @Nullable o r3);

    void OK(@NotNull String r1, @Nullable n r2);

    void Oy(@NotNull String r1, @NotNull String r2, @Nullable com.yy.appbase.callback.b<Boolean> r3);

    void Ru(int r1, @Nullable com.yy.hiyo.bbs.base.callback.c r2);

    void Sg(int r1);

    void TJ(@Nullable String r1, @Nullable Long r2, @Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable s r6);

    void Ty(@NotNull p0 r1, @Nullable r r2);

    void Vp(@NotNull Function1<? super com.yy.hiyo.bbs.base.bean.postinfo.a, Unit> r1);

    @NotNull
    LiveData<n0> Yr();

    int aA();

    void aF(long r1, @Nullable com.yy.appbase.callback.b<Boolean> r3);

    void aM(@NotNull String r1, int r2, @NotNull com.yy.hiyo.proto.r.d r3, @Nullable t r4);

    @NotNull
    com.yy.hiyo.bbs.base.l hF(@NotNull YYPlaceHolderView r1, int r2, int r3, boolean r4);

    void hu(@NotNull String r1, @Nullable n r2);

    void hz(@NotNull String r1, @Nullable com.yy.hiyo.bbs.base.callback.f r2);

    void in(long r1, @Nullable PostInfo r3, @NotNull Page r4, long r5, @NotNull com.yy.appbase.callback.b<GetUserPostInfoRes> r7);

    void jO(@NotNull o0 r1, @Nullable p r2);

    void kB(@NotNull String r1, @NotNull String r2, @Nullable n r3);

    void kJ(@NotNull String r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);

    void lN(@NotNull String r1, @NotNull String r2, @Nullable com.yy.appbase.callback.b<Boolean> r3);

    void lt(@NotNull String r1, @NotNull String r2, @Nullable com.yy.appbase.callback.b<Boolean> r3);

    void lu(@NotNull k0 r1, @Nullable p r2, @Nullable com.yy.hiyo.bbs.base.callback.k r3);

    void mb(@NotNull String r1, @NotNull String r2, boolean r3, @Nullable com.yy.appbase.callback.b<Boolean> r4);

    void mc(@Nullable com.yy.base.callback.a<com.yy.hiyo.bbs.base.bean.b> r1, boolean r2);

    void pe(@NotNull String r1, boolean r2, @Nullable m0 r3, @Nullable com.yy.hiyo.bbs.base.callback.l r4);

    void qO(@NotNull String r1, @NotNull String r2, @Nullable com.yy.hiyo.bbs.base.callback.b r3);

    void rn(@NotNull String r1, @Nullable com.yy.appbase.callback.b<String> r2);

    void u8(@NotNull String r1, @Nullable com.yy.appbase.callback.b<Boolean> r2);

    void uD(@Nullable String r1, @Nullable com.yy.hiyo.bbs.base.callback.d r2);

    @NotNull
    LiveData<com.yy.hiyo.bbs.base.bean.b> w1();

    void w3(@NotNull Page r1, @NotNull String r2, @NotNull com.yy.appbase.callback.b<GetChannelDigestPostsRes> r3);

    @Nullable
    BasePostInfo wh(@NotNull PostInfo r1);

    void xg(@NotNull Page r1, @NotNull String r2, @NotNull com.yy.appbase.callback.b<GetChannelPostsRes> r3);

    void xw(@NotNull String r1, @NotNull com.yy.hiyo.proto.r.d r2, @Nullable com.yy.appbase.common.f<d0> r3, boolean r4);
}
