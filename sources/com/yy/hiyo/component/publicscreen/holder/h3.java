package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteState;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;

/* JADX INFO: loaded from: classes5.dex */
public class h3 extends e<GameInviteMsg> {
    private View[] A;
    private final com.yy.base.event.kvo.helper.a B;
    private RecycleImageView s;
    private YYTextView t;
    private YYTextView u;
    private GameDownloadingView v;
    private YYTextView w;
    private YYTextView x;
    private GameInviteState y;
    private boolean z;

    class a implements View.OnClickListener {
        final /* synthetic */ h3 a;

        a(h3 r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (this.a.d == null) goto L6;
            Message r3 = Message.obtain();
            r3.what = com.yy.hiyo.channel.base.bean.a.d;
            r3.obj = this.a.E();
            this.a.d.b(r3);
            return;
        }
    }

    public h3(@NonNull View r3, boolean r4) {
        super(r3, r4);
        this.A = new View[1];
        this.B = new com.yy.base.event.kvo.helper.a(this);
        this.s = (RecycleImageView) r3.findViewById(R.id.iv_c_game);
        this.t = (YYTextView) r3.findViewById(R.id.tv_c_name);
        this.u = (YYTextView) r3.findViewById(R.id.tv_c_count_down);
        this.w = (YYTextView) r3.findViewById(R.id.tv_c_func);
        this.x = (YYTextView) r3.findViewById(R.id.tv_c_invalid);
        GameDownloadingView r5 = (GameDownloadingView) r3.findViewById(R.id.gdv_c);
        this.v = r5;
        r5.setMarkBackground(-16126);
        this.v.setBgSrc(null);
        int r6 = com.yy.base.utils.w0.d(42.0f);
        this.v.setType(2);
        this.v.setProgressBarWidth(r6);
        this.v.setDefaultProgressBarWidth(r6);
        this.v.setDefaultLightWidth(r6);
        this.v.setProgressShow(false);
        a r7 = new a(this);
        this.w.setOnClickListener(r7);
        this.x.setOnClickListener(r7);
        FontUtils.d(this.u, FontUtils.b(FontUtils.FontType.HagoNumber));
        this.A[0] = r3;
    }

    private void i0(@NonNull GameInviteMsg r4) {
        if (this.y == null) goto L8;
        if (r4 == null) goto L8;
        if (r4.getGameInviteState() == this.y) goto L8;
        this.B.a();
        this.z = false;
    L8:
        GameInviteState r5 = r4.getGameInviteState();
        this.y = r5;
        this.B.d(r5);
        RecycleImageView r6 = this.s;
        String r1 = "";
        if (this.y.getGameInfo() == null) goto L11;
        String r0 = this.y.getGameInfo().getIconUrl();
    L12:
        com.yy.base.imageloader.g.R(r6, r0, R.drawable.shape_f3f3f3_5dp_corner);
        YYTextView r7 = this.t;
        if (this.y.getGameInfo() == null) goto L15;
        r1 = this.y.getGameInfo().getGname();
    L15:
        r7.setText(r1);
        return;
    L11:
        r0 = "";
        goto L12
    }

    private void j0() {
        if (this.z == true) goto L12;
        GameInviteState r0 = this.y;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.getGameInfo() != null) goto L9;
        return;
    L9:
        if (this.y.getGameInfo().downloadInfo == null) goto L15;
        this.z = true;
        this.B.e("GameDownloadInfo", this.y.getGameInfo().downloadInfo);
        this.v.setGameInfo(this.y.getGameInfo());
        return;
    L15:
        return;
    }

    private void l0() {
        if (this.z == false) goto L12;
        GameInviteState r0 = this.y;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.getGameInfo() != null) goto L9;
        return;
    L9:
        if (this.y.getGameInfo().downloadInfo == null) goto L15;
        this.B.b("GameDownloadInfo");
        this.z = false;
        return;
    L15:
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        k0((GameInviteMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected View[] F() {
        return this.A;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.e, com.yy.hiyo.component.publicscreen.holder.d
    public void destroy() {
        super.destroy();
        this.B.a();
    }

    public void k0(GameInviteMsg r2, int r3) {
        super.A(r2, r3);
        if (r2.getGameInviteState().getGameInfo() != null) goto L6;
        this.itemView.setVisibility(8);
        com.yy.base.logger.m.d("GroupRightUserGameInvit", "receive game invite without game info in cache", new Object[0]);
        return;
    L6:
        this.itemView.setVisibility(0);
        i0(r2);
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public void onDownLoadSuccess(com.yy.base.event.kvo.b r2) {
        if (this.y != null) goto L5;
        return;
    L5:
        if (r2.o() != null) goto L7;
        return;
    L7:
        if (r2.o() == GameDownloadInfo.DownloadState.download_finish) goto L9;
        return;
    L9:
        if (this.y.getState() != 2) goto L15;
        GameInviteState r3 = this.y;
        r3.setState(r3.getPendingState());
        return;
    }

    @KvoMethodAnnotation(name = "countDown", sourceClass = GameInviteState.class, thread = 1)
    public void onInviteCountDownChange(com.yy.base.event.kvo.b r3) {
        if (this.y.getState() != 4) goto L5;
    L7:
        this.u.setText("0");
        this.u.setVisibility(8);
        return;
    L5:
        if (this.y == null) goto L7;
        this.u.setVisibility(0);
        this.u.setText(this.y.getCountDown() + "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "state", sourceClass = GameInviteState.class, thread = 1)
    public void onInviteStateChange(com.yy.base.event.kvo.b r7) {
        int r8 = this.y.getState();
        if (r8 != 1) goto L8;
        this.w.setVisibility(0);
        YYTextView r9 = this.w;
        String r0 = com.yy.base.utils.x0.k(R.string.im_push_join);
    L5:
        r9.setText(r0);
        this.v.setVisibility(8);
        this.x.setVisibility(8);
    L6:
        l0();
        return;
    L8:
        if (r8 != 2) goto L10;
        this.w.setVisibility(8);
        this.v.setVisibility(0);
        this.x.setVisibility(8);
        j0();
        return;
    L10:
        int r3 = R.string.btn_cancel;
        if (r8 != 3) goto L14;
        this.w.setVisibility(0);
        r9 = this.w;
        r0 = com.yy.base.utils.x0.k(R.string.btn_cancel);
        goto L5
    L14:
        if (r8 != 4) goto L22;
        this.w.setVisibility(8);
        this.v.setVisibility(8);
        this.x.setVisibility(0);
        this.u.setText("0");
        this.u.setVisibility(8);
        YYTextView r10 = this.x;
        if (((GameInviteMsg) E()).getFrom() == com.yy.appbase.account.b.n()) goto L19;
        r3 = R.string.joingame;
    L19:
        r10.setText(com.yy.base.utils.x0.k(r3));
        goto L6
    }
}
