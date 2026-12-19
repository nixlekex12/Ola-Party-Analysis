package com.yy.hiyo.channel.base.service;

import androidx.lifecycle.LiveData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.money.api.family.CoffersLuckyBagReduce;
import net.ihago.money.api.family.FamilyCallNotify;
import net.ihago.money.api.family.FamilyCallStart;
import net.ihago.money.api.family.GetConfRsp;
import net.ihago.money.api.family.GetInfoByFidRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface f0 extends com.hgrouter.service.b {
    @NotNull
    LiveData<com.yy.appbase.eventobserver.a<String>> Cl();

    boolean Kd();

    @NotNull
    LiveData<com.yy.appbase.eventobserver.a<Boolean>> Of();

    void Sq(@Nullable Function1<? super com.yy.hiyo.channel.base.bean.family.c, Unit> r1);

    @NotNull
    androidx.lifecycle.t<List<Long>> T4(@NotNull String r1);

    void b9(@NotNull String r1);

    boolean k6(long r1, @Nullable String r3);

    @NotNull
    androidx.lifecycle.t<com.yy.hiyo.channel.base.bean.family.b> l9();

    @NotNull
    androidx.lifecycle.t<CoffersLuckyBagReduce> mH();

    @NotNull
    LiveData<com.yy.appbase.eventobserver.a<FamilyCallNotify>> np();

    void ou();

    @NotNull
    LiveData<com.yy.appbase.eventobserver.a<FamilyCallStart>> s3();

    void sM();

    void xv(@Nullable Function1<? super GetConfRsp, Unit> r1);

    @NotNull
    LiveData<com.yy.appbase.eventobserver.a<Boolean>> yF();

    void yH(@NotNull String r1, @Nullable Function1<? super GetInfoByFidRsp, Unit> r2);
}
