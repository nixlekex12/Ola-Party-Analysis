package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.gamelist;

import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.plugins.b;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.component.play.RoomGameAndActivityListPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.game.srv.result.GameInnerStatus;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class AssistRoomGameAndActivityListPresenter extends RoomGameAndActivityListPresenter {
    public AssistRoomGameAndActivityListPresenter() {
    }

    public static /* synthetic */ void Qf(AssistRoomGameAndActivityListPresenter r0, GameInfo r1, b r2) {
        Rf(r0, r1, r2);
    }

    private static final void Rf(AssistRoomGameAndActivityListPresenter r9, GameInfo r10, b r11) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        if (r11 != null) goto L5;
    L10:
        ToastUtils.l(((c) r9.getMvpContext()).getContext(), R.string.tips_assist_game_ing_cannot_switch_plugin);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_cant_switch_news_show"));
        return;
    L5:
        if (r11.a() == GameInnerStatus.StatusStart.getValue()) goto L10;
        if (r11.a() == GameInnerStatus.StatusGameingPing.getValue()) goto L10;
        super.If(r10);
    }

    @Override // com.yy.hiyo.channel.component.play.RoomGameAndActivityListPresenter
    public void If(@Nullable final GameInfo r3) {
        e0 r0 = getChannel();
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L9;
        r1.Oc(new a(this, r3));
        return;
    L9:
        return;
    }
}
