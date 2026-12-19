package com.yy.hiyo.channel.plugins.innerpk.services;

import com.squareup.wire.Message;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.plugins.innerpk.services.data.AudioInnerPkDataImpl;
import com.yy.hiyo.pk.base.audio.bean.l;
import com.yy.hiyo.pk.base.audio.e;
import com.yy.hiyo.proto.callback.f;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.innerpk.ContriShortNotify;
import net.ihago.channel.srv.innerpk.PkNotify;
import net.ihago.channel.srv.innerpk.PunishNotify;
import net.ihago.channel.srv.innerpk.ReadyNotify;
import net.ihago.channel.srv.innerpk.ResultNotify;
import net.ihago.channel.srv.innerpk.ScoreNotify;
import net.ihago.channel.srv.innerpk.StartNotify;
import net.ihago.channel.srv.innerpk.StateAdjustNotify;
import net.ihago.channel.srv.innerpk.Teams;
import net.ihago.channel.srv.innerpk.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a implements f<PkNotify> {

    @NotNull
    private final com.yy.hiyo.pk.base.audio.a a;

    @Nullable
    private e b;

    public a(@NotNull com.yy.hiyo.pk.base.audio.a r2) {
        Intrinsics.checkNotNullParameter(r2, "audioPkData");
        this.a = r2;
    }

    private final AudioInnerPkDataImpl b() {
        com.yy.hiyo.pk.base.audio.a r0 = this.a;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.innerpk.services.data.AudioInnerPkDataImpl");
        return (AudioInnerPkDataImpl) r0;
    }

    private final void d(int r7, PkNotify r8) {
        if (r7 != Uri.UriTeams.getValue()) goto L6;
        m.l("FTA_InnerPk_Data", "notify left seat:" + r8.teams.teams.left.users + ", right seat:" + r8.teams.teams.right.users, new Object[0]);
        AudioInnerPkDataImpl r9 = b();
        Teams r10 = r8.teams.teams;
        Intrinsics.checkNotNullExpressionValue(r10, "notify.teams.teams");
        r9.transform(r10);
        return;
    L6:
        if (r7 != Uri.UriScore.getValue()) goto L9;
        AudioInnerPkDataImpl r11 = b();
        ScoreNotify r12 = r8.score;
        Intrinsics.checkNotNullExpressionValue(r12, "notify.score");
        r11.updatePkScore(r12);
        return;
    L9:
        if (r7 != Uri.UriContriShort.getValue()) goto L12;
        m.l("FTA_InnerPk_Data", "contri_ranks>" + r8.contri_short.contri_ranks + ", joins>" + r8.contri_short.joins, new Object[0]);
        AudioInnerPkDataImpl r13 = b();
        ContriShortNotify r14 = r8.contri_short;
        Intrinsics.checkNotNullExpressionValue(r14, "notify.contri_short");
        r13.updateContribution(r14);
        return;
    L12:
        if (r7 != Uri.UriReady.getValue()) goto L15;
        String r15 = b().getPkId();
        m.l("FTA_InnerPk_Data", "notify ready: " + r8.ready.pk_id, new Object[0]);
        String r0 = r8.ready.pk_id;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.ready.pk_id");
        ReadyNotify r16 = r8.ready;
        Intrinsics.checkNotNullExpressionValue(r16, "notify.ready");
        f(r15, r0, r16, 99);
        return;
    L15:
        if (r7 != Uri.UriStart.getValue()) goto L18;
        String r17 = b().getPkId();
        m.l("FTA_InnerPk_Data", "notify start: " + r8.start.pk_id + ", pkfinishTime " + r8.start.pk_finish_timestamp, new Object[0]);
        String r1 = r8.start.pk_id;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.start.pk_id");
        StartNotify r2 = r8.start;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.start");
        f(r17, r1, r2, 100);
        AudioInnerPkDataImpl r18 = b();
        Long r19 = r8.start.pk_finish_timestamp;
        Intrinsics.checkNotNullExpressionValue(r19, "notify.start.pk_finish_timestamp");
        r18.setPkFinishTime(r19.longValue());
        return;
    L18:
        if (r7 != Uri.UriResult.getValue()) goto L23;
        m.l("FTA_InnerPk_Data", "notify result: " + r8.result.win_team, new Object[0]);
        String r20 = this.a.getPkId();
        String r3 = this.a.getPkId();
        Message r21 = r8.result;
        Intrinsics.checkNotNullExpressionValue(r21, "notify.result");
        int r4 = 300;
    L20:
        f(r20, r3, r21, r4);
    L21:
        b().setPkFinishTime(0);
        return;
    L23:
        if (r7 != Uri.UriPunish.getValue()) goto L26;
        r20 = this.a.getPkId();
        r3 = this.a.getPkId();
        r21 = r8.punish;
        Intrinsics.checkNotNullExpressionValue(r21, "notify.punish");
        r4 = 301;
        goto L20
    L26:
        if (r7 != Uri.UriFinish.getValue()) goto L31;
        int r22 = b().getPkState();
        String r23 = b().getPkId();
        m.l("FTA_InnerPk_Data", "notify finish: oldState:" + r22 + ", lastPkId:" + r23, new Object[0]);
        b().transformFinish();
        e r5 = this.b;
        if (r5 == null) goto L21;
        r5.a(r23, r23, r22, 500);
        goto L21
    L31:
        if (r7 != Uri.UriStateAdjust.getValue()) goto L40;
        String r24 = b().getPkId();
        String r6 = r8.state_adjust.pk_id;
        Intrinsics.checkNotNullExpressionValue(r6, "notify.state_adjust.pk_id");
        StateAdjustNotify r25 = r8.state_adjust;
        Intrinsics.checkNotNullExpressionValue(r25, "notify.state_adjust");
        l r26 = l.a;
        Integer r27 = r8.state_adjust.state;
        Intrinsics.checkNotNullExpressionValue(r27, "notify.state_adjust.state");
        f(r24, r6, r25, r26.a(r27.intValue()));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> void f(String r3, String r4, T r5, int r6) {
        int r0 = b().getPkState();
        if ((r5 instanceof ReadyNotify) == false) goto L6;
        b().transform((ReadyNotify) r5);
    L17:
        e r7 = this.b;
        if (r7 == null) goto L21;
        r7.a(r3, r4, r0, r6);
        return;
    L21:
        return;
    L6:
        if ((r5 instanceof StartNotify) == false) goto L9;
        b().transform((StartNotify) r5);
        goto L17
    L9:
        if ((r5 instanceof ResultNotify) == false) goto L12;
        b().transform((ResultNotify) r5);
        goto L17
    L12:
        if ((r5 instanceof PunishNotify) == false) goto L15;
        b().transform((PunishNotify) r5);
        goto L17
    L15:
        if ((r5 instanceof StateAdjustNotify) == false) goto L17;
        b().updateCurrentPkState((StateAdjustNotify) r5);
        goto L17
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    public final void a() {
        this.b = null;
    }

    public void c(@NotNull PkNotify r4) {
        Intrinsics.checkNotNullParameter(r4, "notify");
        String r0 = com.yy.appbase.extensions.a.a();
        if (CommonExtensionsKt.k(r0) == true) goto L5;
    L10:
        List<Integer> r1 = r4.uris;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.uris");
        Iterator<T> r2 = r1.iterator();
    L12:
        if (r2.hasNext() == false) goto L14;
        Integer r3 = (Integer) r2.next();
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        d(r3.intValue(), r4);
        goto L12
    L14:
        Integer r5 = r4.uri;
        int r6 = Uri.UriNone.getValue();
        if (r5 == null) goto L20;
        if (r5.intValue() != r6) goto L20;
        return;
    L20:
        if (r4.uris.contains(r4.uri) == true) goto L25;
        Integer r7 = r4.uri;
        Intrinsics.checkNotNullExpressionValue(r7, "notify.uri");
        d(r7.intValue(), r4);
        return;
    L25:
        return;
    L5:
        if (CommonExtensionsKt.k(r4.header.roomid) == false) goto L10;
        if (p1.k(r0, r4.header.roomid) == true) goto L10;
        String r8 = "语音房pk广播非当前房间 cur: " + r0 + ", notify: " + r4.header.roomid + ", uris: " + r4.uris;
        g.e();
        m.d("FTA_InnerPk_Data", "onNotify %s", new Object[]{r8});
    }

    public final void e(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.b = r2;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return com.yy.hiyo.proto.callback.e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.channel.srv.innerpk";
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(Object r1) {
        c((PkNotify) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
