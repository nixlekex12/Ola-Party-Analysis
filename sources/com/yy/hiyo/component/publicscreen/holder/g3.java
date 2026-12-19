package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.publicscreen.msg.OutsideGameInviteMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.game.service.IGameService;
import com.yy.weight.image.RoundImageView;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class g3 extends e<OutsideGameInviteMsg> {
    private RoundImageView s;
    private YYTextView t;
    private YYTextView u;
    private YYTextView v;
    private GameDownloadingView w;
    private View[] x;
    private Runnable y;

    public g3(@NotNull View r2, boolean r3) {
        super(r2, r3);
        this.x = new View[1];
        this.y = new e3(this);
        this.s = (RoundImageView) r2.findViewById(R.id.iv_game_icon);
        this.t = (YYTextView) r2.findViewById(R.id.tv_game_name);
        this.u = (YYTextView) r2.findViewById(R.id.tv_desc);
        YYTextView r4 = (YYTextView) r2.findViewById(R.id.btn_join);
        this.v = r4;
        r4.setOnClickListener(new f3(this));
        GameDownloadingView r5 = (GameDownloadingView) r2.findViewById(R.id.downloadingView);
        this.w = r5;
        r5.setMarkBackground(-16126);
        this.w.setBgSrc(null);
        int r6 = com.yy.base.utils.w0.d(42.0f);
        this.w.setType(2);
        this.w.setProgressBarWidth(r6);
        this.w.setDefaultProgressBarWidth(r6);
        this.w.setDefaultLightWidth(r6);
        this.w.setProgressShow(false);
        this.x[0] = this.itemView;
    }

    public static /* synthetic */ void i0(g3 r0, View r1) {
        r0.lambda$new$0(r1);
    }

    public static /* synthetic */ void j0(g3 r0) {
        r0.l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void l0() {
        ((OutsideGameInviteMsg) E()).setUseful(false);
    }

    private /* synthetic */ void lambda$new$0(View r2) {
        if (this.d == null) goto L6;
        Message r3 = Message.obtain();
        r3.what = com.yy.hiyo.channel.base.bean.a.t;
        r3.obj = E();
        this.d.b(r3);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void m0() {
        String r0 = com.yy.base.env.l.z();
        if (com.yy.base.utils.p1.G(r0) == false) goto L8;
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        Objects.requireNonNull(r1);
        com.yy.hiyo.channel.base.service.j r2 = ((com.yy.hiyo.channel.base.l) r1.U(com.yy.hiyo.channel.base.l.class)).tm(r0);
        if (r2 == null) goto L9;
        int r3 = r2.t3().H1(com.yy.appbase.account.b.n());
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_invite_card_show").p("room_id", r0).p("gid", "base").p("user_role", String.valueOf(r3)).p("game_id", ((OutsideGameInviteMsg) E()).getGid()));
        return;
    L9:
        return;
    }

    private void n0(OutsideGameInviteMsg r5) {
        if (r5.isUseful() == true) goto L5;
        this.v.setVisibility(0);
        this.v.setText(com.yy.base.utils.x0.k(R.string.btn_invalid));
        this.v.setBackgroundResource(R.drawable.bg_d3d3d3_24_corner);
        this.w.setVisibility(8);
        return;
    L5:
        this.w.setGameInfo(r5.getGameInfo());
        this.v.setBackgroundResource(R.drawable.shape_ffc102_24);
        this.v.setText(com.yy.base.utils.x0.k(R.string.title_join));
        if (((IGameService) ServiceManagerProxy.d().U(IGameService.class)).ry(r5.getGameInfo()) == false) goto L8;
    L7:
        this.v.setVisibility(0);
        this.w.setVisibility(8);
    L14:
        this.q.e("GameDownloadInfo", r5.getGameInfo().downloadInfo);
        return;
    L8:
        GameDownloadInfo.DownloadState r0 = r5.getGameInfo().downloadInfo.getState();
        if (r0 == GameDownloadInfo.DownloadState.download_not) goto L7;
        if (r0 == GameDownloadInfo.DownloadState.download_finish) goto L7;
        this.v.setVisibility(8);
        this.w.setVisibility(0);
        goto L14
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(@NotNull BaseImMsg r1, int r2) {
        k0((OutsideGameInviteMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected View[] F() {
        return this.x;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void O() {
        com.yy.base.taskexecutor.u.Y(this.y);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.e, com.yy.hiyo.component.publicscreen.holder.d
    public void destroy() {
        super.destroy();
        com.yy.base.taskexecutor.u.Y(this.y);
        this.q.a();
    }

    public void k0(@NotNull OutsideGameInviteMsg r5, int r6) {
        super.A(r5, r6);
        com.yy.base.imageloader.g.Q(this.s, r5.getGameInfo().getIconUrl());
        this.u.setText(com.yy.base.utils.x0.k(R.string.tips_invite_channel_desc_text));
        this.t.setText(r5.getGameInfo().getGname());
        this.q.a();
        n0(r5);
        this.q.e(RemoteMessageConst.MessageBody.MSG, r5);
        com.yy.base.taskexecutor.u.Y(this.y);
        long r0 = r5.calculateDelay(com.yy.hiyo.component.publicscreen.j.r0());
        com.yy.base.taskexecutor.u.Y(this.y);
        if (r0 > 0) goto L5;
    L7:
        m0();
        return;
    L5:
        if (r5.isUseful() == false) goto L7;
        com.yy.base.taskexecutor.u.X(this.y, r0 * 1000);
        goto L7
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public void onState(com.yy.base.event.kvo.b r5) {
        GameDownloadInfo r6 = (GameDownloadInfo) r5.t();
        if (r6.getState() != GameDownloadInfo.DownloadState.download_start) goto L6;
        this.v.setVisibility(8);
        this.w.setVisibility(0);
        return;
    L6:
        if (r6.getState() != GameDownloadInfo.DownloadState.download_finish) goto L9;
    L7:
        this.v.setVisibility(0);
        this.w.setVisibility(8);
        return;
    L9:
        if (r6.getState() == GameDownloadInfo.DownloadState.download_fail) goto L7;
    }

    @KvoMethodAnnotation(name = "useful", sourceClass = OutsideGameInviteMsg.class, thread = 1)
    public void onStateChange(com.yy.base.event.kvo.b r1) {
        n0((OutsideGameInviteMsg) r1.t());
    }
}
