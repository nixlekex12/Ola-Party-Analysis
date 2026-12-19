package com.yy.hiyo.pk.video.data.notify;

import android.content.Context;
import android.text.TextUtils;
import biz.ActivityEntry;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.show.api.pk.ConnectInfo;
import net.ihago.show.api.pk.ConnectNotify;
import net.ihago.show.api.pk.MatchStatus;
import net.ihago.show.api.pk.PKActivityEntryNotify;
import net.ihago.show.api.pk.PKAnchorEntranceNotify;
import net.ihago.show.api.pk.PkChangeNotify;
import net.ihago.show.api.pk.PkInviteNotify;
import net.ihago.show.api.pk.PkNotify;
import net.ihago.show.api.pk.PkPhaseInfo;
import net.ihago.show.api.pk.ToggleMediaNotify;
import net.ihago.show.api.pk.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements f<PkNotify> {

    @NotNull
    private final b a;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[MatchStatus.values().length];
            r0[MatchStatus.MatchStatus_Success.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[MatchStatus.MatchStatus_Failed.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[MatchStatus.MatchStatus_Timeout.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public d(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = r2;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    public void a(@NotNull PkNotify r12) {
        Intrinsics.checkNotNullParameter(r12, "notify");
        String r0 = com.yy.appbase.extensions.a.a();
        if (p1.G(r12.header.roomid) == true) goto L5;
    L12:
        Integer r1 = r12.uri;
        int r2 = Uri.UriPKInvite.getValue();
        if (r1 != null) goto L16;
    L21:
        int r3 = Uri.UriPKChange.getValue();
        if (r1 != null) goto L25;
    L35:
        int r4 = Uri.UriPKActivityEntry.getValue();
        if (r1 != null) goto L39;
    L45:
        int r5 = Uri.UriConnect.getValue();
        if (r1 != null) goto L49;
    L53:
        int r6 = Uri.UriPKAnchorEntrance.getValue();
        if (r1 != null) goto L57;
    L61:
        int r7 = Uri.UriMatchResult.getValue();
        if (r1 != null) goto L65;
    L81:
        int r8 = Uri.UriToggleMute.getValue();
        if (r1 != null) goto L85;
        return;
    L85:
        if (r1.intValue() != r8) goto L103;
        m.l("FTPK_PkData", "Uri.UriToggleMute, cid: " + r12.toggle_media_notify.cid + ", operator: " + r12.toggle_media_notify.operator + ", uid: " + r12.toggle_media_notify.uid + ", media_status: " + r12.toggle_media_notify.media_status, new Object[0]);
        b r9 = this.a;
        ToggleMediaNotify r13 = r12.toggle_media_notify;
        Intrinsics.checkNotNullExpressionValue(r13, "notify.toggle_media_notify");
        r9.a(r13);
        return;
    L103:
        return;
    L65:
        if (r1.intValue() != r7) goto L81;
        MatchStatus r10 = r12.match_result_notify.status;
        if (r10 != null) goto L69;
        int r11 = -1;
    L71:
        if (r11 != 1) goto L73;
        Context r14 = g.b;
        int r15 = R.string.short_title_room_game_match_success;
    L80:
        ToastUtils.m(r14, r15, 0);
        return;
    L73:
        if (r11 != 2) goto L75;
        r14 = g.b;
        r15 = R.string.tips_match_fail_try;
        goto L80
    L75:
        if (r11 == 3) goto L77;
        m.l("FTPK_PkData", "Uri.UriMatchResult: " + r12.match_result_notify.status, new Object[0]);
        return;
    L77:
        ToastUtils.q(g.b, x0.k(R.string.tip_video_pk_match_timeout), 0);
        return;
    L69:
        r11 = a.a[r10.ordinal()];
        goto L71
    L57:
        if (r1.intValue() != r6) goto L61;
        PKAnchorEntranceNotify r16 = r12.pk_anchor_entrance;
        if (r16 == null) goto L98;
        b r17 = this.a;
        Intrinsics.checkNotNullExpressionValue(r16, "notify.pk_anchor_entrance");
        r17.b(r16);
        m.l("FTPK_PkData", "PKNotification uri：" + r12.uri + "，uid:" + r12.connect_notify.uid + ", otherUid:" + r12.connect_notify.otherUID + ", connect:" + r12.connect_notify.connected + ", pkId:" + r12.connect_notify.pkID + ", triggerCid:" + r12.connect_notify.trigger_cid, new Object[0]);
        return;
    L98:
        return;
    L49:
        if (r1.intValue() != r5) goto L53;
        ConnectNotify r18 = r12.connect_notify;
        if (r18 == null) goto L96;
        b r19 = this.a;
        Intrinsics.checkNotNullExpressionValue(r18, "notify.connect_notify");
        r19.e(r18);
        m.l("FTPK_PkData", "PKNotification uri：" + r12.uri + "，uid:" + r12.connect_notify.uid + ", otherUid:" + r12.connect_notify.otherUID + ", connect:" + r12.connect_notify.connected + ", pkId:" + r12.connect_notify.pkID + ", triggerCid:" + r12.connect_notify.trigger_cid, new Object[0]);
        return;
    L96:
        return;
    L39:
        if (r1.intValue() != r4) goto L45;
        PKActivityEntryNotify r20 = r12.pk_activity_entry;
        if (r20 == null) goto L93;
        ActivityEntry r21 = r20.activity_entry;
        if (r21 == null) goto L94;
        b r22 = this.a;
        Intrinsics.checkNotNullExpressionValue(r21, "notify.pk_activity_entry.activity_entry");
        r22.g(r21);
        m.l("FTPK_PkData", "PKNotification uri：" + r12.uri + "，isOpen:" + r12.pk_activity_entry.activity_entry.is_open + ", min:" + r12.pk_activity_entry.activity_entry.and.min + ", max:" + r12.pk_activity_entry.activity_entry.and.max, new Object[0]);
        return;
    L94:
        return;
    L93:
        return;
    L25:
        if (r1.intValue() != r3) goto L35;
        PkChangeNotify r23 = r12.pk_change;
        if (r23 == null) goto L34;
        PkPhaseInfo r24 = r23.pk_phase_info;
        if (r24 == null) goto L34;
        b r25 = this.a;
        Intrinsics.checkNotNullExpressionValue(r24, "notify.pk_change.pk_phase_info");
        ConnectInfo r26 = r12.pk_change.connect_info;
        Intrinsics.checkNotNullExpressionValue(r26, "notify.pk_change.connect_info");
        r25.c(r24, r26);
        if (g.f == true) goto L104;
        m.l("FTPK_PkData", "PKNotification uri：" + r12.uri + "，pkId:" + r12.pk_change.pk_phase_info.pk_id + ",phase:" + r12.pk_change.pk_phase_info.phase + ",uid:" + r12.pk_change.connect_info.uid + ", otherUid:" + r12.pk_change.connect_info.other_uid + ", connectStatus:" + r12.pk_change.connect_info.status + ", isEmptyPunish: " + TextUtils.isEmpty(r12.pk_change.pk_phase_info.punish) + ", count_down:" + r12.pk_change.pk_phase_info.count_down, new Object[0]);
        return;
    L104:
        return;
    L34:
        m.l("FTPK_PkData", "notify pk_change is empty", new Object[0]);
        return;
    L16:
        if (r1.intValue() != r2) goto L21;
        PkInviteNotify r27 = r12.pk_invite;
        if (r27 == null) goto L20;
        b r28 = this.a;
        Intrinsics.checkNotNullExpressionValue(r27, "notify.pk_invite");
        r28.d(r27);
        m.l("FTPK_PkData", "PKNotification uri：" + r12.uri + "，pkId:" + r12.pk_invite.pk_id + ", fromUid:" + r12.pk_invite.from_uid + ", toUid:" + r12.pk_invite.to_uid + ", operation:" + r12.pk_invite.operation, new Object[0]);
        return;
    L20:
        m.l("FTPK_PkData", "notify pk_invite is empty", new Object[0]);
        return;
    L5:
        if (p1.G(r0) == false) goto L12;
        if (p1.k(r0, r12.header.roomid) == true) goto L12;
        String r110 = "PK收到非房间的广播 " + r12.header.roomid + ", 当前：" + r0 + ", uri: " + r12.uri;
        if (com.yy.base.utils.g.e() == true) goto L88;
        m.d("FTPK_PkData", r110, new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.show.api.pk";
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(Object r1) {
        a((PkNotify) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
