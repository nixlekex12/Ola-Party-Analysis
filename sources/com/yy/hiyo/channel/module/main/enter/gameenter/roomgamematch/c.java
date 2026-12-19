package com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public class c extends YYRelativeLayout {
    private YYTextView a;
    private YYTextView b;
    private YYTextView c;
    private SVGAImageView d;
    private CircleImageView f;
    private YYImageView g;
    private CountDownTimer h;
    private int i;
    private GameInfo j;
    private d k;
    private YYLinearLayout l;
    private YYLinearLayout m;
    private YYTextView n;
    private MatchRoomGameSuccessAvatarView o;

    class a implements View.OnClickListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (c.S(this.a) == null) goto L6;
            c.S(this.a).a();
            return;
        }
    }

    class b extends CountDownTimer {
        final /* synthetic */ c a;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.U(this.a.a);
                c.V(this.a.a).setText(x0.l(R.string.short_tips_room_game_match, new Object[]{Integer.valueOf(c.T(this.a.a))}));
            }
        }

        b(c r1, long r2, long r4) {
            this.a = r1;
            super(r2, r4);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r1) {
            u.W(new a(this));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.main.enter.gameenter.roomgamematch.c$c, reason: collision with other inner class name */
    class C1413c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ c a;

        C1413c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (c.W(this.a) == null) goto L6;
            c.W(this.a).A();
            return;
        }
    }

    interface d {
        void a();
    }

    public c(Context r1) {
        super(r1);
        initView();
        X();
        Y();
    }

    static /* synthetic */ d S(c r0) {
        return r0.k;
    }

    static /* synthetic */ int T(c r0) {
        return r0.i;
    }

    static /* synthetic */ int U(c r2) {
        int r0 = r2.i;
        r2.i = r0 + 1;
        return r0;
    }

    static /* synthetic */ YYTextView V(c r0) {
        return r0.c;
    }

    static /* synthetic */ SVGAImageView W(c r0) {
        return r0.d;
    }

    private void X() {
        GameInfo r0 = this.j;
        if (r0 == null) goto L6;
        this.a.setText(r0.getGname());
        Z();
        return;
    }

    private void Y() {
        this.g.setOnClickListener(new a(this));
    }

    private void Z() {
        b r6 = new b(this, Long.MAX_VALUE, 1000);
        this.h = r6;
        r6.start();
    }

    private void initView() {
        View.inflate(getContext(), R.layout.layout_room_game_macth_channel, this);
        this.a = (YYTextView) findViewById(R.id.tv_room_game_title);
        this.b = (YYTextView) findViewById(R.id.tv_room_game_play_count);
        this.d = (SVGAImageView) findViewById(R.id.svga_matching);
        this.c = (YYTextView) findViewById(R.id.tv_room_game_match_time);
        this.f = (CircleImageView) findViewById(R.id.room_game_my_head);
        this.g = (YYImageView) findViewById(R.id.btn_cancel);
        this.l = (YYLinearLayout) findViewById(R.id.layout_matching);
        this.m = (YYLinearLayout) findViewById(R.id.layout_match_success);
        this.n = (YYTextView) findViewById(R.id.tv_match_count);
        this.o = (MatchRoomGameSuccessAvatarView) findViewById(R.id.view_avatars);
    }

    public void b0() {
        this.d.setVisibility(0);
        DyResLoader.a.k(this.d, x2.S, new C1413c(this));
    }

    public void c0() {
        this.d.setVisibility(8);
        this.d.I();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c0();
        CountDownTimer r0 = this.h;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    public void setGameData(GameInfo r2) {
        this.j = r2;
        if (r2 == null) goto L8;
        YYTextView r0 = this.a;
        if (r0 == null) goto L9;
        r0.setText(r2.getGname());
        Z();
        b0();
        return;
    L9:
        return;
    }

    public void setUICallBack(d r1) {
        this.k = r1;
    }

    public void setUserData(UserInfoKS r3) {
        g.R(this.f, r3.avatar + x1.v(75, 75, true), R.drawable.icon_avatar_default_female);
    }
}
