package com.yy.hiyo.component.publicscreen.widge;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteState;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;

/* JADX INFO: loaded from: classes5.dex */
public class GroupGameInviteView extends YYRelativeLayout {
    private RecycleImageView a;
    private YYTextView b;
    private YYRelativeLayout c;
    private YYLinearLayout d;
    private YYLinearLayout f;
    private YYTextView g;
    private YYTextView h;
    private YYTextView i;
    private GameDownloadingView j;
    private GameInviteState k;
    private boolean l;
    private com.yy.hiyo.component.publicscreen.callback.b m;
    private GameInviteMsg n;
    private final com.yy.base.event.kvo.helper.a o;

    public GroupGameInviteView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.o = new com.yy.base.event.kvo.helper.a(this);
        U();
    }

    public GroupGameInviteView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.o = new com.yy.base.event.kvo.helper.a(this);
        U();
    }

    public static /* synthetic */ void S(GroupGameInviteView r0, View r1) {
        r0.V(r1);
    }

    private void T() {
        if (this.l == true) goto L12;
        GameInviteState r0 = this.k;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.getGameInfo() != null) goto L9;
        return;
    L9:
        if (this.k.getGameInfo().downloadInfo == null) goto L15;
        this.l = true;
        this.o.e("GameDownloadInfo", this.k.getGameInfo().downloadInfo);
        this.j.setGameInfo(this.k.getGameInfo());
        return;
    L15:
        return;
    }

    private void U() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_game_invite_msg_channel, this);
        this.a = (RecycleImageView) findViewById(R.id.iv_plugin);
        this.b = (YYTextView) findViewById(R.id.tv_name);
        this.c = (YYRelativeLayout) findViewById(R.id.rl_func);
        this.d = (YYLinearLayout) findViewById(R.id.ll_count_down);
        this.f = (YYLinearLayout) findViewById(R.id.ll_loading);
        this.g = (YYTextView) findViewById(R.id.tv_join_invalid);
        this.i = (YYTextView) findViewById(R.id.tv_count_down);
        this.h = (YYTextView) findViewById(R.id.tv_join);
        GameDownloadingView r0 = (GameDownloadingView) findViewById(R.id.gdv);
        this.j = r0;
        r0.setMarkBackground(0);
        this.j.setBgSrc(null);
        int r1 = w0.d(42.0f);
        this.j.setType(2);
        this.j.setProgressBarWidth(r1);
        this.j.setDefaultProgressBarWidth(r1);
        this.j.setDefaultLightWidth(r1);
        this.j.setProgressShow(false);
        setOnClickListener(new h(this));
    }

    private /* synthetic */ void V(View r2) {
        GameInviteState r3 = this.k;
        if (r3 == null) goto L8;
        com.yy.hiyo.component.publicscreen.callback.b r0 = this.m;
        if (r0 == null) goto L9;
        r0.a(r3);
        return;
    L9:
        return;
    }

    private void W() {
        if (this.l == false) goto L12;
        GameInviteState r0 = this.k;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.getGameInfo() != null) goto L9;
        return;
    L9:
        if (this.k.getGameInfo().downloadInfo == null) goto L15;
        this.o.b("GameDownloadInfo");
        this.l = false;
        return;
    L15:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public void onDownLoadSuccess(com.yy.base.event.kvo.b r2) {
        if (this.k != null) goto L5;
        return;
    L5:
        if (r2.o() != null) goto L7;
        return;
    L7:
        if (r2.o() == GameDownloadInfo.DownloadState.download_finish) goto L9;
        return;
    L9:
        if (this.k.getState() != 2) goto L15;
        GameInviteState r3 = this.k;
        r3.setState(r3.getPendingState());
        return;
    }

    @KvoMethodAnnotation(name = "countDown", sourceClass = GameInviteState.class, thread = 1)
    public void onInviteCountDownChange(com.yy.base.event.kvo.b r3) {
        int r4 = this.k.getState();
        if (r4 == 1) goto L7;
        if (r4 == 3) goto L7;
        return;
    L7:
        if (this.k == null) goto L11;
        this.i.setText(this.k.getCountDown() + "S");
        return;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameInviteState.class, thread = 1)
    public void onInviteStateChange(com.yy.base.event.kvo.b r7) {
        int r8 = this.k.getState();
        if (r8 != 1) goto L8;
        this.d.setVisibility(0);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        this.c.setBackgroundDrawable(x0.e(R.drawable.bg_yellow_game_count_down));
        YYTextView r9 = this.h;
        String r0 = x0.k(R.string.im_push_join);
    L5:
        r9.setText(r0);
    L6:
        W();
        return;
    L8:
        if (r8 != 2) goto L10;
        this.d.setVisibility(8);
        this.f.setVisibility(0);
        this.g.setVisibility(8);
        this.c.setBackgroundDrawable(x0.e(R.drawable.bg_yellow_game_count_down));
        T();
        return;
    L10:
        int r4 = R.string.btn_cancel;
        if (r8 != 3) goto L14;
        this.d.setVisibility(0);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        this.h.setText(x0.k(R.string.btn_cancel));
        this.c.setBackgroundDrawable(x0.e(R.drawable.bg_yellow_game_count_down));
        goto L6
    L14:
        if (r8 != 4) goto L22;
        this.c.setBackgroundDrawable(x0.e(R.drawable.bg_grey_game_invalid));
        this.d.setVisibility(8);
        this.f.setVisibility(8);
        this.g.setVisibility(0);
        r9 = this.g;
        if (this.n.getFrom() == com.yy.appbase.account.b.n()) goto L19;
        r4 = R.string.joingame;
    L19:
        r0 = x0.k(r4);
        goto L5
    }

    public void setInviteClickCallback(com.yy.hiyo.component.publicscreen.callback.b r1) {
        this.m = r1;
    }
}
