package com.yy.game.module.streakwin.ui;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.toast.h;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.network.g;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.game.module.streakwin.e;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.yylite.commonbase.hiido.i;
import ikxd.gameresult.PKWinStreakPush;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class StreakWinWindow extends DefaultWindow implements View.OnClickListener {
    e a;
    StreakWinShareView b;
    StreakWinShowView c;
    GameMasterView d;
    View f;
    TextView g;
    LinearLayout h;
    ImageView i;
    ImageView j;
    com.yy.game.module.streakwin.a k;
    Runnable l;
    int m;
    String n;
    private Animation o;
    private boolean p;
    private boolean q;
    private int r;

    class a implements Runnable {
        final /* synthetic */ StreakWinWindow a;

        a(StreakWinWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            StreakWinWindow r0 = this.a;
            int r1 = r0.m - 1;
            r0.m = r1;
            if (r1 > 0) goto L5;
            r0.k.ix();
            return;
        L5:
            StreakWinWindow.uc(r0);
            this.a.postDelayed(this, 1000);
        }
    }

    class b implements Runnable {
        final /* synthetic */ StreakWinWindow a;

        b(StreakWinWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.N(com.yy.base.g.b) == true) goto L6;
            h.c(x0.k(R.string.network_error), 0);
            return;
        }
    }

    class c implements e.h {
        final /* synthetic */ StreakWinWindow a;

        c(StreakWinWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.game.module.streakwin.e.h
        public void onFailed() {
            h.c(x0.k(R.string.save_to_album_failed_tips), 0);
        }

        @Override // com.yy.game.module.streakwin.e.h
        public void onSuccess() {
            h.e(x0.k(R.string.saved_to_album_tips), 0);
        }
    }

    public StreakWinWindow(Context r2, @NotNull e r3, com.yy.game.module.streakwin.a r4) {
        super(r2, r4, "StreakWin");
        this.m = 10;
        this.n = "";
        this.k = r4;
        this.a = r3;
        wc();
        setNeedFullScreen(true);
    }

    private void Ac(String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "6").p("share_channel", r4).p("gid", getGid()));
    }

    private void Ec() {
        RotateAnimation r7 = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.o = r7;
        r7.setDuration(8000);
        this.o.setFillAfter(true);
        this.o.setInterpolator(new LinearInterpolator());
        this.o.setRepeatMode(1);
        this.o.setRepeatCount(-1);
        this.j.setVisibility(0);
        this.j.startAnimation(this.o);
    }

    private void Fc() {
        this.g.setText(x0.k(R.string.tap_to_continue_no_timer));
    }

    private void Ic() {
        Animation r0 = this.o;
        if (r0 == null) goto L5;
        r0.cancel();
        this.o = null;
    L5:
        this.j.setVisibility(8);
    }

    private void Jc() {
        this.g.setText(x0.l(R.string.tap_to_continue, new Object[]{Integer.valueOf(this.m)}));
    }

    private String getGid() {
        com.yy.game.module.streakwin.a r0 = this.k;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.cD() != null) goto L7;
        return "";
    L7:
        return this.k.cD().getGameID();
    }

    static /* synthetic */ void uc(StreakWinWindow r0) {
        r0.Jc();
    }

    private void wc() {
        View r0 = View.inflate(getContext(), R.layout.game_streakwin_layout, getBaseLayer());
        this.f = r0;
        this.h = (LinearLayout) r0.findViewById(R.id.ll_share_container);
        this.i = (ImageView) this.f.findViewById(R.id.iv_save_album_btn);
        this.j = (ImageView) this.f.findViewById(R.id.iv_save_album_decoration);
        this.b = (StreakWinShareView) this.f.findViewById(R.id.share_content);
        this.c = (StreakWinShowView) this.f.findViewById(R.id.share_content2);
        this.g = (TextView) this.f.findViewById(R.id.count_down_second);
        this.d = (GameMasterView) this.f.findViewById(R.id.game_master_view);
        this.i.setOnClickListener(this);
        this.g.setOnClickListener(this);
        xc();
    }

    private void xc() {
        List<com.yy.hiyo.share.base.a> r0 = this.a.h();
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<com.yy.hiyo.share.base.a> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L28;
        com.yy.hiyo.share.base.a r2 = r1.next();
        YYImageView r3 = new YYImageView(getContext());
        int r4 = x0.d(R.dimen.winning_streak_share_icon_size);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(r4, r4);
        int r6 = w0.d(12.0f);
        r5.leftMargin = r6;
        r5.rightMargin = r6;
        int r7 = r2.b();
        int r8 = 0;
        if (r7 != 1) goto L11;
        r8 = R.id.share_platform_line;
        int r9 = R.drawable.ico_share_line;
    L27:
        r3.setId(r8);
        r3.setImageResource(r9);
        this.h.addView(r3, r5);
        r3.setOnClickListener(this);
        goto L7
    L11:
        if (r7 != 2) goto L13;
        r8 = R.id.share_platform_whatsapp;
        r9 = R.drawable.ico_share_whatsapp;
        goto L27
    L13:
        if (r7 != 3) goto L15;
        r8 = R.id.share_platform_instagram;
        r9 = R.drawable.ico_share_ins;
        goto L27
    L15:
        if (r7 != 5) goto L17;
        r8 = R.id.share_platform_facebook;
        r9 = R.drawable.ico_share_facebook;
        goto L27
    L17:
        if (r7 != 6) goto L19;
        r8 = R.id.share_platform_messenger;
        r9 = R.drawable.ico_share_messenger;
        goto L27
    L19:
        if (r7 == 9) goto L21;
        r9 = 0;
        goto L27
    L21:
        r8 = R.id.share_platform_vk;
        r9 = R.drawable.ico_share_vk;
        goto L27
    }

    public void Bc(int r3) {
        this.q = true;
        this.r = r3;
        this.d.setVisibility(0);
        this.b.setVisibility(8);
        this.c.setVisibility(8);
        this.h.setVisibility(8);
        this.d.u3(r3);
    }

    public void Cc(int r2, List<GameInfo> r3) {
        this.p = true;
        this.b.updateThreeWin(r2, r3);
        this.c.r(r2);
    }

    public void Kc(UserInfoKS r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.ver <= 0) goto L9;
        this.n = r6.nick;
        this.b.updateUIMyselfInfo(r6);
        this.c.updateUIMyselfInfo(r6);
        return;
    }

    public void Mc(PKWinStreakPush r2) {
        this.p = false;
        this.b.updateUIWinStreak(r2);
        this.c.updateUIWinStreak(r2);
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        if (this.l != null) goto L5;
        this.l = new a(this);
    L5:
        this.m = 10;
        Jc();
        removeCallbacks(this.l);
        postDelayed(this.l, 1000);
        Ec();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r5) {
        u.W(new b(this));
        Runnable r0 = this.l;
        if (r0 == null) goto L5;
        removeCallbacks(r0);
    L5:
        Fc();
        int r1 = 1;
        int r2 = this.k.a2() + 1;
        if (this.p == false) goto L8;
        r2 = 3;
    L8:
        int r6 = r5.getId();
        if (r6 != R.id.share_platform_facebook) goto L15;
        Ac("1");
        r1 = 5;
        if (this.q == false) goto L13;
    L12:
        this.k.c6(this.r, r1);
        return;
    L13:
        this.k.uv(r2, this.p, r1);
        return;
    L15:
        if (r6 != R.id.share_platform_messenger) goto L20;
        r1 = 6;
        if (this.q == false) goto L13;
    L20:
        if (r6 != R.id.share_platform_instagram) goto L26;
        Ac("4");
        if (this.q == false) goto L24;
        this.k.c6(this.r, 3);
        return;
    L24:
        this.k.uv(r2, this.p, 3);
        return;
    L26:
        if (r6 != R.id.share_platform_whatsapp) goto L31;
        Ac("3");
        r1 = 2;
        if (this.q == false) goto L13;
    L31:
        if (r6 != R.id.share_platform_line) goto L36;
        Ac("2");
        if (this.q == false) goto L13;
    L36:
        if (r6 != R.id.share_platform_vk) goto L41;
        Ac("6");
        r1 = 9;
        if (this.q == false) goto L13;
    L41:
        if (r6 != R.id.count_down_second) goto L44;
        this.k.ix();
        return;
    L44:
        if (r6 != R.id.iv_save_album_btn) goto L56;
        Ac("8");
        Ic();
        e r7 = this.a;
        if (this.q == false) goto L48;
        View r3 = this.d;
    L49:
        r7.j(r3, new c(this));
        return;
    L48:
        r3 = this.b;
        goto L49
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        removeCallbacks(this.l);
        Ic();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.l);
    }
}
