package com.yy.appbase.service;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import biz.UserInfo;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvo.UserInfoKS;
import ikxd.pkgame.TeammateInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.ihago.base.api.accessrecords.GetUserHomePageAccessRecordsRsp;
import net.ihago.base.srv.iplocation.GetClientIPRes;
import net.ihago.base.srv.iplocation.IPInfo;
import net.ihago.base.srv.strategy.GetUserStatusRes;
import net.ihago.bbs.srv.mgr.DiscoverUser;
import net.ihago.bbs.srv.mgr.LikeItem;
import net.ihago.uinfo.api.uinfo.SetLabelRes;

/* JADX INFO: loaded from: classes5.dex */
public interface g0 extends com.hgrouter.service.b {
    @NonNull
    List<UserInfoKS> AC();

    void AF(ArrayList<String> r1, com.yy.appbase.service.callback.i r2);

    void BD(String r1, @NonNull String r2, int r3, int r4, @NonNull String r5, int r6, int r7, @Nullable com.yy.appbase.callback.b<UserInfoKS> r8);

    @NonNull
    List<UserInfoKS> Dz(@NonNull List<DiscoverUser> r1);

    void EB(long r1, @Nullable com.yy.appbase.service.callback.t r3);

    void Ec(long r1, com.yy.appbase.service.callback.o r3);

    void Hm(List<Long> r1, com.yy.hiyo.proto.callback.k<GetUserStatusRes> r2);

    @NonNull
    List<UserInfoKS> K8(@NonNull List<LikeItem> r1);

    void Kl(String r1, com.yy.appbase.service.callback.c0 r2);

    void Ks(long r1, com.yy.appbase.service.callback.s r3);

    void Lc(Object r1, INetRespCallback r2);

    void Lk(@Nullable com.yy.hiyo.proto.callback.k<GetClientIPRes> r1);

    void M5(String r1, String r2, int r3, com.yy.appbase.service.callback.c0 r4);

    void O6(@NonNull List<Long> r1, @Nullable com.yy.appbase.service.callback.t r2);

    void PM(long r1, com.yy.appbase.service.callback.x r3);

    void QB(@NonNull List<Long> r1, @Nullable com.yy.appbase.service.callback.t r2);

    @NonNull
    UserInfoKS QD(@NonNull DiscoverUser r1);

    void Qf(long r1, com.yy.appbase.service.callback.r r3);

    void Qt(long r1, @Nullable com.yy.appbase.service.callback.d r3);

    void RE(long r1, com.yy.hiyo.proto.callback.k<GetUserStatusRes> r3);

    void Sn(long r1, @Nullable com.yy.appbase.service.callback.t r3);

    void TM(long r1, long r3, @Nullable com.yy.appbase.service.callback.t r5);

    void Tm(long r1, com.yy.appbase.service.callback.p r3);

    void Un(@NonNull List<Integer> r1, @Nullable com.yy.hiyo.proto.callback.k<SetLabelRes> r2);

    void V3(com.yy.appbase.service.callback.n r1);

    void VF(l0 r1);

    void YM(com.yy.appbase.callback.b r1);

    void Zt(long r1, com.yy.appbase.service.callback.w r3);

    com.yy.base.event.kvo.e a();

    void an(long r1, com.yy.appbase.service.callback.r r3);

    void ar(@Nullable UserInfo r1, @NonNull UserInfo r2, @Nullable com.yy.appbase.service.callback.v r3);

    void bA(@NonNull List<Long> r1, @Nullable com.yy.appbase.service.callback.e r2);

    void di(String r1, com.yy.appbase.service.callback.c0 r2);

    void eG(Context r1, int r2, long r3, com.yy.appbase.service.callback.g r5, boolean r6, int r7);

    void fv(@NonNull List<UserInfoKS> r1);

    void gH(com.yy.appbase.callback.b<GetUserHomePageAccessRecordsRsp> r1);

    void gr(long r1, long r3, int r5, com.yy.appbase.service.callback.b r6);

    void hv(@NonNull UserInfoKS r1, boolean r2, @Nullable com.yy.appbase.service.callback.v r3);

    void io(long r1);

    void kp(com.yy.appbase.callback.b<GetUserHomePageAccessRecordsRsp> r1);

    @Nullable
    IPInfo m9();

    void mD(@NonNull UserInfoKS r1, boolean r2, boolean r3, int r4, @NonNull Map<String, String> r5, @Nullable com.yy.appbase.service.callback.v r6);

    void mL(@NonNull UserInfoKS r1, boolean r2, @Nullable com.yy.appbase.service.callback.v r3);

    List<UserInfoKS> oB(@NonNull List<net.ihago.base.srv.strategy.DiscoverUser> r1);

    HashMap<Long, Boolean> oy(ArrayList<Long> r1, com.yy.appbase.service.callback.h r2);

    boolean pf(long r1);

    void pt(Long... r1);

    void q4();

    void qv(@NonNull UserInfoKS r1);

    LiveData<Map<Long, UserOnlineDBBean>> r5(@NonNull List<Long> r1, boolean r2);

    void rK(Context r1, int r2, long r3, com.yy.appbase.service.callback.g r5, boolean r6, int r7, @Nullable Map<String, String> r8);

    void replaceAllAlbum(List<String> r1, com.yy.appbase.service.callback.c0 r2);

    void requestAlbum(long r1, @Nullable com.yy.appbase.service.callback.k r3);

    void rs(@NonNull UserInfoKS r1, long r2, @Nullable com.yy.appbase.service.callback.v r4);

    void ss(@NonNull UserInfoKS r1, boolean r2, @Nullable com.yy.appbase.service.callback.v r3);

    void sz(@NonNull UserInfoKS r1, boolean r2, int r3, @NonNull Map<String, String> r4, @Nullable com.yy.appbase.service.callback.v r5);

    void tG(@NonNull UserInfoKS r1, boolean r2, @Nullable com.yy.appbase.service.callback.v r3);

    @NonNull
    UserInfoKS tr(@Nullable UserInfoKS r1, @NonNull UserInfoKS r2);

    void tt(long r1, int r3, com.yy.appbase.service.callback.n r4);

    @NonNull
    UserInfoKS u3(long r1);

    @NonNull
    UserInfoKS uK(@NonNull TeammateInfo r1);

    void updateAvatar(String r1, com.yy.appbase.service.callback.c0 r2);

    void vM(com.yy.appbase.callback.b r1);

    void vz(com.yy.appbase.service.callback.q r1);

    void xs(long r1, com.yy.appbase.service.callback.c r3);

    void y5(long r1, com.yy.appbase.service.callback.x r3);

    void yx(long r1, com.yy.appbase.service.callback.n r3);
}
