package com.yy.hiyo.channel.component.gameroom;

import android.os.Bundle;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.account.b;
import com.yy.base.logger.m;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.e;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.proto.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import net.ihago.room.api.rrec.QuickMatchOne4ClientReq;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class GameRoomPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final String h;

    @NotNull
    private String i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public GameRoomPresenter() {
        this.h = "key_not_show_guowangjizhan_confirm_dialog";
        this.i = "";
    }

    public static final /* synthetic */ void jf(GameRoomPresenter r0) {
        r0.nf();
    }

    public static final /* synthetic */ String kf(GameRoomPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void lf(GameRoomPresenter r0, String r1) {
        r0.rf(r1);
    }

    public static final /* synthetic */ void mf(GameRoomPresenter r0) {
        r0.sf();
    }

    private final void nf() {
        if (h.C(this.i) == false) goto L6;
        return;
    L6:
        if (Intrinsics.c(cf(), this.i) == true) goto L8;
    L11:
        Bundle r0 = new Bundle();
        r0.putString("game_id", this.i);
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.i1;
        r1.setData(r0);
        v.r().v(r1);
        return;
    L8:
        if (getChannel().getOwnerUid() != b.n()) goto L11;
        m.d("GameRoomPresenter", "already in owner's BoCai room: " + this.i, new Object[0]);
    }

    private final boolean pf() {
        return e.b.getBoolean(this.h, false);
    }

    private final void rf(String r8) {
        if (Intrinsics.c(e(), r8) == false) goto L6;
        m.d("GameRoomPresenter", "already in same room: " + r8, new Object[0]);
        return;
    L6:
        EnterParam r9 = EnterParam.of(r8).Z(209).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, null, null, 6, null)).V();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r9;
        v.r().v(r0);
    }

    private final void sf() {
        QuickMatchOne4ClientReq r0 = new QuickMatchOne4ClientReq.Builder().match_gid(this.i).build();
        net.ihago.room.api.rrec.a r1 = (net.ihago.room.api.rrec.a) p0.a.a(net.ihago.room.api.rrec.a.class);
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).a().a(new GameRoomPresenter$requestQuickMatchRoom$1(this)).a(new GameRoomPresenter$requestQuickMatchRoom$2(this));
    }

    private final void tf() {
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        GameRoomConfirmDialog r0 = new GameRoomConfirmDialog.a(r1).p(new GameRoomPresenter$showConfirmDialog$dialog$1(this)).n(new GameRoomPresenter$showConfirmDialog$dialog$2(this)).o(new GameRoomPresenter$showConfirmDialog$dialog$3(this)).l();
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(r0);
    }

    public final void qf(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        this.i = r5;
        m.l("GameRoomPresenter", "click game id: " + this.i, new Object[0]);
        GameInfo r6 = ((i) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(i.class)).getGameInfoByIdWithType(this.i, GameInfoSource.IN_VOICE_ROOM);
        if (r6 != null) goto L7;
        m.d("GameRoomPresenter", "can not find game info: " + this.i, new Object[0]);
        return;
    L7:
        if (com.yy.hiyo.channel.cbase.utils.a.c(r6) == 103) goto L11;
        m.d("GameRoomPresenter", "gid is not illegal: " + this.i, new Object[0]);
        return;
    L11:
        if (pf() == false) goto L13;
        sf();
    L14:
        com.yy.hiyo.channel.cbase.channelhiido.b.a.e(((com.yy.hiyo.channel.service.bocaigame.b) getChannel().c3(com.yy.hiyo.channel.service.bocaigame.b.class)).Wh(), cf());
        return;
    L13:
        tf();
        goto L14
    }
}
