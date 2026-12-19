package com.yy.hiyo.channel.plugins.audiopk.pk.data;

import com.squareup.wire.Message;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import com.yy.hiyo.pk.base.audio.e;
import com.yy.hiyo.proto.callback.f;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.AcceptSurrenderNotify;
import net.ihago.channel.srv.roompk.CatchUpAdjustNotify;
import net.ihago.channel.srv.roompk.CatchUpFailNotify;
import net.ihago.channel.srv.roompk.CatchUpNotify;
import net.ihago.channel.srv.roompk.CatchUpSuccessNotify;
import net.ihago.channel.srv.roompk.ContriShortNotify;
import net.ihago.channel.srv.roompk.PkNotify;
import net.ihago.channel.srv.roompk.PunishNotify;
import net.ihago.channel.srv.roompk.ReadyNotify;
import net.ihago.channel.srv.roompk.RejectSurrenderNotify;
import net.ihago.channel.srv.roompk.ResultNotify;
import net.ihago.channel.srv.roompk.ScoreNotify;
import net.ihago.channel.srv.roompk.StartNotify;
import net.ihago.channel.srv.roompk.StateAdjustNotify;
import net.ihago.channel.srv.roompk.SurrenderNotify;
import net.ihago.channel.srv.roompk.Teams;
import net.ihago.channel.srv.roompk.TeamsNotify;
import net.ihago.channel.srv.roompk.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d implements f<PkNotify> {

    @NotNull
    private final com.yy.hiyo.pk.base.audio.a a;

    @Nullable
    private e b;

    @Nullable
    private com.yy.hiyo.pk.base.audio.f c;

    public d(@NotNull com.yy.hiyo.pk.base.audio.a r2) {
        Intrinsics.checkNotNullParameter(r2, "audioPkData");
        this.a = r2;
    }

    private final b b() {
        com.yy.hiyo.pk.base.audio.a r0 = this.a;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.pk.data.AudioPkDataImpl");
        return (b) r0;
    }

    private final void d(int r8, PkNotify r9) {
        if (r8 != Uri.UriTeams.getValue()) goto L8;
        m.l("FTAPk_Data", "notify own teams:" + r9.teams.teams.own_side.cid + ", seat:" + r9.teams.teams.own_side.users + ", theme: [" + r9.teams.teams.own_side.theme + "], notify other teams:" + r9.teams.teams.other_side.cid + ", seat:" + r9.teams.teams.other_side.users + ", theme: [" + r9.teams.teams.other_side.theme + ']', new Object[0]);
        b r10 = b();
        Teams r0 = r9.teams.teams;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.teams.teams");
        r10.P(r0);
        com.yy.hiyo.pk.base.audio.f r11 = this.c;
        if (r11 == null) goto L66;
        TeamsNotify r12 = r9.teams;
        Intrinsics.checkNotNullExpressionValue(r12, "notify.teams");
        r11.a(r12);
        return;
    L66:
        return;
    L8:
        if (r8 != Uri.UriScore.getValue()) goto L14;
        Long r13 = r9.score.danger_seat;
        Intrinsics.checkNotNullExpressionValue(r13, "notify.score.danger_seat");
        if (r13.longValue() <= 0) goto L12;
        m.l("FTAPk_Data", "notify score :cid> " + r9.score.cid + ", score>" + r9.score.score + ", members>" + r9.score.members + ", danger_seat>" + r9.score.danger_seat, new Object[0]);
    L12:
        b r14 = b();
        ScoreNotify r15 = r9.score;
        Intrinsics.checkNotNullExpressionValue(r15, "notify.score");
        r14.T(r15);
        return;
    L14:
        if (r8 != Uri.UriContriShort.getValue()) goto L17;
        m.l("FTAPk_Data", "notify ContriShort :cid> " + r9.contri_short.cid + ", contri_ranks>" + r9.contri_short.contri_ranks + ", joins>" + r9.contri_short.joins, new Object[0]);
        b r16 = b();
        ContriShortNotify r17 = r9.contri_short;
        Intrinsics.checkNotNullExpressionValue(r17, "notify.contri_short");
        r16.R(r17);
        return;
    L17:
        if (r8 != Uri.UriReady.getValue()) goto L20;
        String r18 = b().getPkId();
        m.l("FTAPk_Data", "notify ready: " + r9.ready.pk_id, new Object[0]);
        String r1 = r9.ready.pk_id;
        Intrinsics.checkNotNullExpressionValue(r1, "notify.ready.pk_id");
        ReadyNotify r19 = r9.ready;
        Intrinsics.checkNotNullExpressionValue(r19, "notify.ready");
        g(r18, r1, r19, 99);
        return;
    L20:
        if (r8 != Uri.UriStart.getValue()) goto L23;
        String r20 = b().getPkId();
        m.l("FTAPk_Data", "notify start: " + r9.start.pk_id + ", pkfinishTime " + r9.start.state_pk_finish_timestamp, new Object[0]);
        String r2 = r9.start.pk_id;
        Intrinsics.checkNotNullExpressionValue(r2, "notify.start.pk_id");
        StartNotify r3 = r9.start;
        Intrinsics.checkNotNullExpressionValue(r3, "notify.start");
        g(r20, r2, r3, 100);
        b r21 = b();
        Long r22 = r9.start.state_pk_finish_timestamp;
        Intrinsics.checkNotNullExpressionValue(r22, "notify.start.state_pk_finish_timestamp");
        r21.B(r22.longValue());
        return;
    L23:
        if (r8 != Uri.UriCatchUp.getValue()) goto L26;
        m.l("FTAPk_Data", "notify catch_up: cid:" + r9.catch_up.cid + ", percent:" + r9.catch_up.percent + ", danger_seat:" + r9.catch_up.danger_seat + ", seconds:" + r9.catch_up.seconds, new Object[0]);
        b r23 = b();
        CatchUpNotify r24 = r9.catch_up;
        Intrinsics.checkNotNullExpressionValue(r24, "notify.catch_up");
        r23.V(r24);
        return;
    L26:
        if (r8 != Uri.UriCatchUpFail.getValue()) goto L29;
        m.l("FTAPk_Data", "notify UriCatchUpFail:cid> " + r9.catch_up_fail.cid + ", seat_index>" + r9.catch_up_fail.seat_index, new Object[0]);
        b r25 = b();
        CatchUpFailNotify r26 = r9.catch_up_fail;
        Intrinsics.checkNotNullExpressionValue(r26, "notify.catch_up_fail");
        r25.U(r26);
        return;
    L29:
        if (r8 != Uri.UriCatchUpSuccess.getValue()) goto L32;
        m.l("FTAPk_Data", "notify UriCatchUpSuccess: cid> " + r9.catch_up_success.cid, new Object[0]);
        b r27 = b();
        CatchUpSuccessNotify r28 = r9.catch_up_success;
        Intrinsics.checkNotNullExpressionValue(r28, "notify.catch_up_success");
        r27.W(r28);
        return;
    L32:
        if (r8 != Uri.UriResult.getValue()) goto L37;
        m.l("FTAPk_Data", "notify result: " + r9.result.win_cid, new Object[0]);
        String r29 = this.a.getPkId();
        String r4 = this.a.getPkId();
        Message r30 = r9.result;
        Intrinsics.checkNotNullExpressionValue(r30, "notify.result");
        int r5 = 300;
    L34:
        g(r29, r4, r30, r5);
    L35:
        b().B(0);
        return;
    L37:
        if (r8 != Uri.UriPunish.getValue()) goto L40;
        r29 = this.a.getPkId();
        r4 = this.a.getPkId();
        r30 = r9.punish;
        Intrinsics.checkNotNullExpressionValue(r30, "notify.punish");
        r5 = 301;
        goto L34
    L40:
        if (r8 != Uri.UriFinish.getValue()) goto L45;
        int r31 = b().getPkState();
        String r32 = b().getPkId();
        m.l("FTAPk_Data", "notify finish: oldState:" + r31 + ", lastPkId:" + r32, new Object[0]);
        b().Q();
        e r6 = this.b;
        if (r6 == null) goto L35;
        r6.a(r32, r32, r31, 500);
        goto L35
    L45:
        if (r8 != Uri.UriSurrender.getValue()) goto L50;
        com.yy.hiyo.pk.base.audio.f r33 = this.c;
        if (r33 == null) goto L76;
        SurrenderNotify r34 = r9.surrender;
        Intrinsics.checkNotNullExpressionValue(r34, "notify.surrender");
        r33.d(r34);
        return;
    L76:
        return;
    L50:
        if (r8 != Uri.UriAcceptSurrender.getValue()) goto L55;
        com.yy.hiyo.pk.base.audio.f r35 = this.c;
        if (r35 == null) goto L78;
        AcceptSurrenderNotify r36 = r9.accept_surrender;
        Intrinsics.checkNotNullExpressionValue(r36, "notify.accept_surrender");
        r35.b(r36);
        return;
    L78:
        return;
    L55:
        if (r8 != Uri.UriRejectSurrender.getValue()) goto L60;
        com.yy.hiyo.pk.base.audio.f r37 = this.c;
        if (r37 == null) goto L80;
        RejectSurrenderNotify r38 = r9.reject_surrender;
        Intrinsics.checkNotNullExpressionValue(r38, "notify.reject_surrender");
        r37.c(r38);
        return;
    L80:
        return;
    L60:
        if (r8 != Uri.UriStateAdjust.getValue()) goto L63;
        String r39 = b().getPkId();
        String r7 = r9.state_adjust.pk_id;
        Intrinsics.checkNotNullExpressionValue(r7, "notify.state_adjust.pk_id");
        StateAdjustNotify r40 = r9.state_adjust;
        Intrinsics.checkNotNullExpressionValue(r40, "notify.state_adjust");
        Integer r41 = r9.state_adjust.state;
        Intrinsics.checkNotNullExpressionValue(r41, "notify.state_adjust.state");
        g(r39, r7, r40, r41.intValue());
        return;
    L63:
        if (r8 != Uri.UriCatchUpAdjust.getValue()) goto L83;
        b r42 = b();
        CatchUpAdjustNotify r43 = r9.catch_up_adjust;
        Intrinsics.checkNotNullExpressionValue(r43, "notify.catch_up_adjust");
        r42.Z(r43);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> void g(String r3, String r4, T r5, int r6) {
        int r0 = b().getPkState();
        if ((r5 instanceof ReadyNotify) == false) goto L6;
        b().L((ReadyNotify) r5);
    L17:
        e r7 = this.b;
        if (r7 == null) goto L21;
        r7.a(r3, r4, r0, r6);
        return;
    L21:
        return;
    L6:
        if ((r5 instanceof StartNotify) == false) goto L9;
        b().N((StartNotify) r5);
        goto L17
    L9:
        if ((r5 instanceof ResultNotify) == false) goto L12;
        b().M((ResultNotify) r5);
        goto L17
    L12:
        if ((r5 instanceof PunishNotify) == false) goto L15;
        b().K((PunishNotify) r5);
        goto L17
    L15:
        if ((r5 instanceof StateAdjustNotify) == false) goto L17;
        b().S((StateAdjustNotify) r5);
        goto L17
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    public final void a() {
        this.b = null;
        this.c = null;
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
        m.d("FTAPk_Data", "onNotify %s", new Object[]{r8});
    }

    public final void e(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.b = r2;
    }

    public final void f(@Nullable com.yy.hiyo.pk.base.audio.f r1) {
        this.c = r1;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return com.yy.hiyo.proto.callback.e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.channel.srv.roompk";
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
