package com.yy.game.gamemodule.simplegame.single.list;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import androidx.annotation.ColorInt;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.toast.h;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameMiddleBullet;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameMiddleInfo;
import com.yy.game.gamemodule.simplegame.single.list.widget.SingleGameListView;
import com.yy.game.gamemodule.simplegame.single.list.widget.SingleGamePlayButton;
import com.yy.hago.gamesdk.remotedebug.RemoteGameDebugService;
import com.yy.hiyo.game.base.singlegame.SingleGamePref;
import com.yy.hiyo.game.framework.download.j;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class SingleGameListWindow extends DefaultWindow implements View.OnClickListener, SingleGameListView.c, com.yy.game.gamemodule.simplegame.single.list.callback.b {
    private final String a;
    private com.yy.game.gamemodule.simplegame.single.list.callback.a b;
    private SingleGameListView c;
    private CommonStatusLayout d;
    private SingleGamePlayButton f;
    private YYImageView g;
    private YYImageView h;
    private ViewStub i;
    private RecycleImageView j;
    private View k;
    private View l;
    private ObjectAnimator m;
    private SingleGameMiddleInfo n;
    private boolean o;
    private boolean p;
    private com.yy.game.gamemodule.simplegame.single.list.a q;
    private String r;
    private boolean s;
    private YYImageView t;
    private boolean u;
    private boolean v;
    private Context w;
    private Runnable x;
    private List<Runnable> y;
    private Animator.AnimatorListener z;

    class a implements Runnable {
        final /* synthetic */ SingleGameListWindow a;

        a(SingleGameListWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SingleGameListWindow.uc(this.a) == null) goto L6;
            SingleGameListWindow.uc(this.a).showError();
            return;
        }
    }

    class b implements com.yy.appbase.ui.widget.status.b {
        final /* synthetic */ SingleGameListWindow a;

        b(SingleGameListWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.widget.status.b
        public void a(int r1) {
            if (SingleGameListWindow.wc(this.a) == false) goto L6;
            SingleGameListWindow.xc(this.a).TF();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ SingleGameListWindow a;

        c(SingleGameListWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r9) {
            MotionEvent r10 = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, 500.0f, 200.0f, 0);
            if (SingleGameListWindow.Ac(this.a).getGameListVP() == null) goto L5;
            SingleGameListWindow.Ac(this.a).getGameListVP().dispatchTouchEvent(r10);
        L5:
            r10.recycle();
            SingleGameListWindow.Bc(this.a);
        }
    }

    class d implements Runnable {
        final /* synthetic */ SingleGameListWindow a;

        class a implements ValueAnimator.AnimatorUpdateListener {
            MotionEvent a;
            long b;
            final /* synthetic */ d c;

            a(d r1) {
                this.c = r1;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator r12) {
                Float r13 = (Float) r12.getAnimatedValue();     // Catch: Exception -> L20
                if (this.a != null) goto L10;
                long r1 = SystemClock.uptimeMillis();     // Catch: Exception -> L20
                this.b = r1;     // Catch: Exception -> L20
                this.a = MotionEvent.obtain(r1, SystemClock.uptimeMillis(), 0, 500.0f, 200.0f, 0);     // Catch: Exception -> L20
                if (SingleGameListWindow.Ac(this.c.a).getGameListVP() == null) goto L7;
                SingleGameListWindow.Ac(this.c.a).getGameListVP().dispatchTouchEvent(this.a);     // Catch: Exception -> L20
            L7:
                MotionEvent r14 = this.a;     // Catch: Exception -> L20
            L8:
                r14.recycle();     // Catch: Exception -> L20
                return;
            L10:
                if (r13.floatValue() == 0.0f) goto L15;
                this.a = MotionEvent.obtain(this.b, SystemClock.uptimeMillis(), 2, r13.floatValue() + 500.0f, 200.0f, 0);     // Catch: Exception -> L20
                if (SingleGameListWindow.Ac(this.c.a).getGameListVP() == null) goto L14;
                SingleGameListWindow.Ac(this.c.a).getGameListVP().dispatchTouchEvent(this.a);     // Catch: Exception -> L20
            L14:
                r14 = this.a;     // Catch: Exception -> L20
                goto L8
            L15:
                this.a = MotionEvent.obtain(this.b, SystemClock.uptimeMillis(), 1, r13.floatValue() + 500.0f, 200.0f, 0);     // Catch: Exception -> L20
                if (SingleGameListWindow.Ac(this.c.a).getGameListVP() == null) goto L18;
                SingleGameListWindow.Ac(this.c.a).getGameListVP().dispatchTouchEvent(this.a);     // Catch: Exception -> L20
            L18:
                r14 = this.a;     // Catch: Exception -> L20
            L20:
                e = move-exception;
                m.d("SingleGameListWindow", "onAnimationUpdate error: %s", new Object[]{e.toString()});
            }
        }

        d(SingleGameListWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            float r0 = SingleGameListWindow.Cc(this.a).getTranslationX() - w0.d(30.0f);
            SingleGameListWindow r1 = this.a;
            SingleGameListWindow.Fc(r1, com.yy.base.ani.g.a(SingleGameListWindow.Cc(r1), View.TRANSLATION_X, new float[]{SingleGameListWindow.Cc(this.a).getTranslationX(), r0, SingleGameListWindow.Cc(this.a).getTranslationX()}));
            SingleGameListWindow.Ec(this.a).setInterpolator(new LinearInterpolator());
            SingleGameListWindow.Ec(this.a).setDuration(3000);
            SingleGameListWindow.Ec(this.a).addUpdateListener(new a(this));
            SingleGameListWindow.Ec(this.a).addListener(SingleGameListWindow.Ic(this.a));
            SingleGameListWindow.Ec(this.a).start();
        }
    }

    class e implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ SingleGameListWindow d;

        e(SingleGameListWindow r1, String r2, String r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SingleGameListWindow.Ac(this.d) == null) goto L6;
            SingleGameListWindow.Ac(this.d).hc(this.a, this.b, this.c);
            return;
        }
    }

    class f implements Animator.AnimatorListener {
        final /* synthetic */ SingleGameListWindow a;

        f(SingleGameListWindow r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            SingleGameListWindow.Bc(this.a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class g implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ int f;
        final /* synthetic */ SingleGameListWindow g;

        g(SingleGameListWindow r1, String r2, String r3, int r4, String r5, int r6) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            SingleGameListWindow.xc(this.g).oi(this.a, this.b, this.c, this.d, this.f);
            SingleGameListWindow.xc(this.g).n();
        }
    }

    public SingleGameListWindow(Context r2, g0 r3, com.yy.game.gamemodule.simplegame.single.list.callback.a r4) {
        super(r2, r3, "SingleGameList");
        this.a = "SingleGameListWindow";
        this.q = new com.yy.game.gamemodule.simplegame.single.list.a(300);
        this.s = false;
        this.u = false;
        this.v = false;
        this.x = new a(this);
        this.y = new ArrayList(20);
        this.z = new f(this);
        this.w = r2;
        this.b = r4;
        init();
        setWindowType(110);
        setNeedFullScreen(true);
    }

    static /* synthetic */ SingleGameListView Ac(SingleGameListWindow r0) {
        return r0.c;
    }

    static /* synthetic */ void Bc(SingleGameListWindow r0) {
        r0.Vc();
    }

    static /* synthetic */ RecycleImageView Cc(SingleGameListWindow r0) {
        return r0.j;
    }

    static /* synthetic */ ObjectAnimator Ec(SingleGameListWindow r0) {
        return r0.m;
    }

    static /* synthetic */ ObjectAnimator Fc(SingleGameListWindow r0, ObjectAnimator r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ Animator.AnimatorListener Ic(SingleGameListWindow r0) {
        return r0.z;
    }

    private void Jc(String r2, String r3, @ColorInt int r4, long r5) {
        e r0 = new e(this, r2, r3, r4);
        this.y.add(r0);
        u.X(r0, r5);
    }

    private boolean Kc() {
        if (this.d != null) goto L6;
        return true;
    L6:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L9;
        this.d.showNetworkError();
        return false;
    L9:
        this.d.showLoading();
        u.Z(this.x);
        u.X(this.x, 5000);
        return true;
    }

    private void Mc(View r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (SingleGamePref.getBoolean("has_showed_guide", false) == true) goto L11;
        this.v = true;
        ViewStub r5 = (ViewStub) r4.findViewById(R.id.single_game_new_guide_layout);
        this.i = r5;
        View r6 = r5.inflate();
        this.l = r6;
        if (r6 != null) goto L9;
        return;
    L9:
        r6.setOnClickListener(new c(this));
        this.j = (RecycleImageView) this.l.findViewById(R.id.single_game_guide_finger);
        Tc();
        SingleGamePref.setBoolean("has_showed_guide", true);
        return;
    }

    private int Nc(SingleGameMiddleBullet r2) {
        if (r2 != null) goto L6;
        return -1;
    L6:
        switch(r2.bulletType) {
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            default: goto L7;
        };
    L7:
        return -1;
    L8:
        return 4;
    L10:
        return 5;
    L12:
        return 3;
    L14:
        return 2;
    L16:
        return 1;
    L18:
        return 0;
    }

    private void Sc() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20024337").p("function_id", "play_click").p("page_id", "1").p("gid", getCurGame());
        if (ServiceManagerProxy.d() != null) goto L5;
        String r1 = null;
    L6:
        i.O(r0.p("token", r1));
        SingleGameMiddleInfo r2 = this.n;
        if (r2 != null) goto L9;
        return;
    L9:
        if (this.b.Qw(r2.gameId) == false) goto L47;
        SingleGameMiddleInfo r3 = this.n;
        boolean r4 = true;
        if (r3.isBetaTest == false) goto L15;
        h.c(x0.k(R.string.tips_beta_test_game), 1);
    L23:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L27;
        h.c(x0.k(R.string.str_network_not_capable), 0);
        return;
    L27:
        if (TextUtils.isEmpty(getCurGame()) == true) goto L38;
        boolean r5 = RemoteGameDebugService.k.f(getCurGame());
        if (r5 == false) goto L31;
        j.c();
    L31:
        if (r5 == false) goto L33;
    L35:
        r4 = false;
    L36:
        if (r4 == true) goto L45;
        this.b.Tq(this.n.gameId);
        this.f.lc(Math.max(0.1f, this.b.e9(getCurGame())));
        this.b.Nu(this.n.gameId);
        ToastUtils.k((Activity) getContext(), R.string.single_game_download_tip, 0);
        setAutoStartGid(this.n.gameId);
        return;
    L45:
        return;
    L33:
        if (this.b.CD(this.n.gameId) == false) goto L35;
    L38:
        Object[] r6 = new Object[1];
        SingleGameMiddleInfo r7 = this.n;
        if (r7 != null) goto L41;
        String r8 = "null";
    L42:
        r6[0] = r8;
        m.l("SingleGameListWindow", "[onClick] wrong game, id: %s", r6);
        return;
    L41:
        r8 = r7.gameId;
        goto L42
    L15:
        if (r3.isFull == false) goto L19;
        h.c(x0.k(R.string.tips_game_full), 1);
        return;
    L19:
        if (r3.fixing == false) goto L23;
        h.c(x0.k(R.string.game_maintening), 1);
        return;
    L47:
        return;
    L5:
        r1 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getAlgorithmTokenUrlencode();
        goto L6
    }

    private void Tc() {
        RecycleImageView r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.post(new d(this));
    }

    private void Uc() {
        Iterator<Runnable> r0 = this.y.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        Runnable r1 = r0.next();
        if (r1 == null) goto L4;
        u.Y(r1);
        goto L4
    }

    private void Vc() {
        ObjectAnimator r0 = this.m;
        if (r0 == null) goto L5;
        r0.cancel();
        this.m = null;
    L5:
        View r1 = this.k;
        if (r1 == null) goto L10;
        View r2 = this.l;
        if (r2 == null) goto L10;
        ((YYFrameLayout) r1).removeView(r2);
    L10:
        this.v = false;
        com.yy.game.gamemodule.simplegame.single.list.callback.a r3 = this.b;
        if (r3 == null) goto L14;
        setBulletData(r3.zK());
        return;
    }

    private void ad(List<SingleGameMiddleBullet> r15) {
        if (r15 != null) goto L4;
        return;
    L4:
        if (r15.isEmpty() == true) goto L35;
        Random r0 = new Random(5);
        long r1 = 0;
        int r3 = r15.size();
        int r5 = 0;
    L7:
        if (r5 >= r3) goto L36;
        SingleGameMiddleBullet r6 = r15.get(r5);
        if (r6 == null) goto L30;
        String r8 = r6.avatar;
        int r7 = Nc(r6);
        int r9 = x0.b(R.color.barrage_default);
        if (r7 != 0) goto L16;
        String r10 = p1.p(x0.k(R.string.single_game_middle_page_barrage_friend_champion), new Object[]{r6.nickName, r6.gameName});
        int r11 = R.color.barrage_friend_champion;
    L14:
        String r12 = r10;
        int r13 = x0.b(r11);
    L29:
        r1 = r1 + ((long) (r0.nextInt(8) * 1000));
        Jc(r8, r12, r13, r1);
        goto L30
    L16:
        if (r7 != 1) goto L18;
        r10 = p1.p(x0.k(R.string.single_game_middle_page_barrage_friend_ranked), new Object[]{r6.nickName, Integer.valueOf(r6.rank), r6.gameName});
        r11 = R.color.barrage_friend_ranked;
        goto L14
    L18:
        if (r7 != 2) goto L20;
        r10 = p1.p(x0.k(R.string.single_game_middle_page_barrage_friend_playing), new Object[]{r6.nickName});
        r11 = R.color.barrage_friend_play;
        goto L14
    L20:
        if (r7 != 3) goto L23;
        r10 = p1.p(x0.k(R.string.single_game_middle_page_barrage_other_champion), new Object[]{r6.nickName, r6.gameName});
        r11 = R.color.barrage_other_champion;
        goto L14
    L23:
        if (r7 != 4) goto L26;
        r10 = p1.p(x0.k(R.string.single_game_middle_page_barrage_other_ranked), new Object[]{r6.nickName, Integer.valueOf(r6.rank), r6.gameName});
        r11 = R.color.barrage_other_ranked;
        goto L14
    L26:
        if (r7 != 5) goto L28;
        r10 = p1.p(x0.k(R.string.single_game_middle_page_barrage_other_played), new Object[]{r6.nickName});
        r11 = R.color.barrage_other_play;
        goto L14
    L28:
        r13 = r9;
        r12 = "";
    L30:
        r5 = r5 + 1;
        goto L7
    L36:
        return;
    }

    private void init() {
        this.k = LayoutInflater.from(getContext()).inflate(R.layout.window_single_game_list_new, null);
        getBaseLayer().addView(this.k, new ViewGroup.LayoutParams(-1, -1));
        SingleGameListView r0 = (SingleGameListView) this.k.findViewById(R.id.single_game_list_view);
        this.c = r0;
        r0.setCallback(this);
        this.c.setSingleGameSwitchCallback(this);
        this.c.qc(2);
        SingleGamePlayButton r1 = (SingleGamePlayButton) this.k.findViewById(R.id.single_game_item_play);
        this.f = r1;
        r1.setOnClickListener(this);
        YYImageView r2 = (YYImageView) this.k.findViewById(R.id.single_game_item_back);
        this.g = r2;
        r2.setOnClickListener(this);
        YYImageView r3 = (YYImageView) this.k.findViewById(R.id.single_game_item_share);
        this.h = r3;
        r3.setOnClickListener(this);
        Mc(this.k);
        this.t = (YYImageView) findViewById(R.id.iv_mpl_banner);
        CommonStatusLayout r4 = (CommonStatusLayout) findViewById(R.id.status_layout);
        this.d = r4;
        r4.setRequestCallback(new b(this));
        Yc(this.b.Tf(), this.b.g5());
    }

    static /* synthetic */ CommonStatusLayout uc(SingleGameListWindow r0) {
        return r0.d;
    }

    static /* synthetic */ boolean wc(SingleGameListWindow r0) {
        return r0.Kc();
    }

    static /* synthetic */ com.yy.game.gamemodule.simplegame.single.list.callback.a xc(SingleGameListWindow r0) {
        return r0.b;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.widget.SingleGameListView.c
    public void L3(SingleGameMiddleInfo r5) {
        int r0 = 0;
        if (r5 != null) goto L5;
        m.d("SingleGameListWindow", "[onSingleGameSwitch] empty game info", new Object[0]);
    L5:
        if (r5 != null) goto L7;
    L14:
        this.n = r5;
        if (TextUtils.isEmpty(getCurGame()) == true) goto L20;
        if (TextUtils.equals(this.b.g5(), getCurGame()) == true) goto L20;
        this.b.FG(getCurGame());
    L20:
        if (this.b.Ur(getCurGame()) == false) goto L22;
        float r1 = this.b.e9(getCurGame());
        this.f.lc(Math.max(0.1f, r1));
    L23:
        SingleGamePlayButton r2 = this.f;
        if (this.n != null) goto L26;
    L27:
        r0 = 8;
    L28:
        r2.setVisibility(r0);
        if (r5 != null) goto L31;
        return;
    L31:
        if (r5.isBetaTest == false) goto L35;
    L32:
        this.f.getPlayBtn().setBackgroundDrawable(x0.e(R.drawable.game_single_game_list_play_btn_bg));
        Button r6 = this.f.getPlayBtn();
        String r3 = x0.k(R.string.single_game_btn_play);
    L33:
        r6.setText(r3);
        return;
    L35:
        if (r5.isFull == false) goto L39;
        this.f.getPlayBtn().setBackgroundDrawable(x0.e(R.drawable.selector_game_card_mentaining_btn_bg));
        r6 = this.f.getPlayBtn();
        int r4 = R.string.btn_full;
    L37:
        r3 = x0.k(r4);
        goto L33
    L39:
        if (r5.fixing == false) goto L32;
        this.f.getPlayBtn().setBackgroundDrawable(x0.e(R.drawable.selector_game_card_mentaining_btn_bg));
        r6 = this.f.getPlayBtn();
        r4 = R.string.maintaining;
        goto L37
    L26:
        if (this.u == false) goto L28;
    L22:
        this.f.jc();
        goto L23
    L7:
        if (TextUtils.equals(getCurGame(), r5.gameId) == true) goto L14;
        if (TextUtils.equals(this.r, r5.gameId) == false) goto L14;
        if (this.s == false) goto L13;
        this.s = false;
        this.r = "";
        goto L14
    L13:
        this.s = true;
        goto L14
    }

    public void Oc(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        setAutoStartGid(r2);
        this.c.pc(r2);
        return;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.b
    public void S0() {
        m.l("SingleGameListWindow", "onSingleGameBackClick clicked", new Object[0]);
        com.yy.game.gamemodule.simplegame.single.list.callback.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.n();
        return;
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.b
    public void X0(String r2) {
        com.yy.game.gamemodule.simplegame.single.list.callback.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.Wj(r2);
        return;
    }

    public void Yc(List<SingleGameMiddleInfo> r2, String r3) {
        if (r.f(r2) == false) goto L5;
        Kc();
        return;
    L5:
        u.Z(this.x);
        CommonStatusLayout r0 = this.d;
        if (r0 == null) goto L9;
        r0.hideAllStatus();
    L9:
        if (this.o == true) goto L11;
        this.c.Ac(r2, r3);
        return;
    L11:
        this.p = true;
    }

    public void bd(String r11, String r12, int r13, String r14, int r15) {
        if (p1.E(r11) == false) goto L7;
        m.d("SingleGameListWindow", "switchToMplTransitionMode: gameId is empty", new Object[0]);
        return;
    L7:
        if (p1.E(r12) == false) goto L10;
        m.d("SingleGameListWindow", "switchToMplTransitionMode: roomId is empty", new Object[0]);
        return;
    L10:
        if (r13 != 0) goto L13;
        m.d("SingleGameListWindow", "switchToMplTransitionMode: mplType is null", new Object[0]);
        return;
    L13:
        this.u = true;
        this.f.setVisibility(8);
        this.c.setCanScroll(false);
        ViewStub r0 = this.i;
        if (r0 == null) goto L16;
        r0.setVisibility(8);
    L16:
        RecycleImageView r1 = this.j;
        if (r1 == null) goto L20;
        r1.setVisibility(8);
    L20:
        if (this.j == null) goto L22;
        this.l.setVisibility(8);
    L22:
        this.t.setVisibility(0);
        Oc(r11);
        u.X(new g(this, r11, r12, r13, r14, r15), 2000);
    }

    public void cd(String r2, float r3) {
        if (TextUtils.isEmpty(getCurGame()) == false) goto L5;
        return;
    L5:
        if (TextUtils.equals(r2, getCurGame()) == true) goto L7;
        return;
    L7:
        if (r3 <= 1.0f) goto L11;
        this.f.jc();
        if (TextUtils.isEmpty(this.r) == true) goto L15;
        this.r = "";
        this.s = false;
        this.b.CD(getCurGame());
        return;
    L15:
        return;
    L11:
        this.f.lc(Math.max(0.1f, r3));
    }

    public String getCurGame() {
        SingleGameMiddleInfo r0 = this.n;
        if (r0 == null) goto L6;
        String r1 = r0.gameId;
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r7) {
        if (this.q.a() == true) goto L5;
        return;
    L5:
        this.q.b();
        long r0 = r7.getId();
        if (r0 != R.id.single_game_item_play) goto L9;
        Sc();
        this.b.fA();
        return;
    L9:
        if (r0 != R.id.single_game_item_back) goto L14;
        this.r = "";
        this.s = false;
        com.yy.game.gamemodule.simplegame.single.list.callback.a r8 = this.b;
        if (r8 == null) goto L20;
        r8.n();
        return;
    L20:
        return;
    L14:
        if (r0 != R.id.single_game_item_share) goto L22;
        this.r = "";
        this.s = false;
        com.yy.game.gamemodule.simplegame.single.list.callback.a r9 = this.b;
        if (r9 == null) goto L23;
        r9.Wj(getCurGame());
        return;
    L23:
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        Uc();
        SingleGameListView r0 = this.c;
        if (r0 == null) goto L5;
        r0.jc();
        this.c.lc();
    L5:
        super.onDetached();
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.o = true;
        this.c.uc();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20024337").p("function_id", "show").p("page_id", "1");
        if (ServiceManagerProxy.d() != null) goto L5;
        String r1 = null;
    L6:
        i.O(r0.p("token", r1));
        this.o = false;
        if (r.f(this.b.Tf()) == false) goto L9;
        Kc();
    L15:
        this.c.Bc();
        return;
    L9:
        u.Z(this.x);
        CommonStatusLayout r2 = this.d;
        if (r2 == null) goto L13;
        r2.hideAllStatus();
    L13:
        if (this.p == false) goto L15;
        Yc(this.b.Tf(), this.b.g5());
        this.p = false;
        goto L15
    L5:
        r1 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getAlgorithmTokenUrlencode();
        goto L6
    }

    @Override // com.yy.game.gamemodule.simplegame.single.list.callback.b
    public void r0(String r2) {
        if (this.q.a() == false) goto L6;
        this.s = false;
        this.r = "";
        this.b.nd(r2);
        this.q.b();
        return;
    }

    public void setAutoStartGid(String r2) {
        this.r = r2;
        this.s = TextUtils.equals(this.b.g5(), getCurGame());
    }

    public void setBulletData(List<SingleGameMiddleBullet> r2) {
        if (this.o == false) goto L5;
        return;
    L5:
        if (this.v == true) goto L13;
        if (r2 != null) goto L8;
        return;
    L8:
        if (r2.isEmpty() == true) goto L15;
        ad(r2);
        return;
    L15:
        return;
    }
}
