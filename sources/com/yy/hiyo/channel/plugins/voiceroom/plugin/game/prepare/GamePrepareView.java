package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.channel.component.seat.DownloadingView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.x;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class GamePrepareView extends YYConstraintLayout implements p {
    private Pair<Boolean, String> A;
    private YYTextView d;
    private TextSwitcher f;
    private YYTextView g;
    private View h;
    private YYTextView i;
    private DownloadingView j;
    private GameInfo k;
    private String l;
    private String m;
    private View n;
    private com.yy.hiyo.channel.component.seat.h o;
    private RecycleImageView p;
    private View q;
    private LinearLayout r;
    private x s;
    private View t;
    private Runnable u;
    private String v;
    private boolean w;
    private boolean x;
    private boolean y;
    private Boolean z;

    class a implements View.OnClickListener {
        final /* synthetic */ GamePrepareView a;

        a(GamePrepareView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (GamePrepareView.B3(this.a) != null) goto L5;
            return;
        L5:
            if (GamePrepareView.C3(this.a) == null) goto L9;
            GamePrepareView.B3(this.a).showGameRule(GamePrepareView.C3(this.a));
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ GamePrepareView a;

        b(GamePrepareView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            GamePrepareView.D3(this.a);
            if (GamePrepareView.B3(this.a) == null) goto L6;
            GamePrepareView.B3(this.a).nb();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ GamePrepareView a;

        c(GamePrepareView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (GamePrepareView.B3(this.a) == null) goto L6;
            GamePrepareView.B3(this.a).Ce();
            return;
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ GamePrepareView a;

        d(GamePrepareView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (GamePrepareView.B3(this.a) != null) goto L5;
            return;
        L5:
            if (GamePrepareView.B3(this.a).md() != null) goto L7;
            return;
        L7:
            if (GamePrepareView.B3(this.a).md().f() != null) goto L9;
            return;
        L9:
            if ("FAIL".equals(GamePrepareView.B3(this.a).md().f().second) == false) goto L15;
            GamePrepareView.B3(this.a).ye();
            return;
        }
    }

    class e implements h0 {
        final /* synthetic */ GamePrepareView a;

        e(GamePrepareView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.base.logger.m.l("FTVoiceRoomGame GamePrepareView", "取消 关闭游戏", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.base.logger.m.l("FTVoiceRoomGame GamePrepareView", "确认 关闭游戏", new Object[0]);
            if (GamePrepareView.B3(this.a) != null) goto L5;
            com.yy.base.logger.m.d("FTVoiceRoomGame GamePrepareView", "onOk mPresenter is null", new Object[0]);
            return;
        L5:
            if (GamePrepareView.B3(this.a).X6() == false) goto L7;
            GamePrepareView.B3(this.a).G9();
            return;
        L7:
            com.yy.base.logger.m.l("FTVoiceRoomGame GamePrepareView", "关闭游戏失败", new Object[0]);
        }
    }

    public GamePrepareView(Context r1) {
        super(r1);
        this.s = new x();
        this.w = false;
        this.x = false;
        this.y = false;
        M3(null);
    }

    public GamePrepareView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.s = new x();
        this.w = false;
        this.x = false;
        this.y = false;
        M3(r2);
    }

    public GamePrepareView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.s = new x();
        this.w = false;
        this.x = false;
        this.y = false;
        M3(r2);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.seat.h B3(GamePrepareView r0) {
        return r0.o;
    }

    static /* synthetic */ GameInfo C3(GamePrepareView r0) {
        return r0.k;
    }

    static /* synthetic */ void D3(GamePrepareView r0) {
        r0.L3();
    }

    private void H3() {
        com.yy.hiyo.channel.component.seat.h r0 = this.o;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.E8() == false) goto L9;
        K3();
        return;
    L9:
        if (this.o.A5() == false) goto L13;
        J3();
        return;
    }

    private void L3() {
        new com.yy.framework.core.ui.dialog.frame.h(getContext()).x(new f0.e().c(true).e(x0.k(R.string.short_tips_close_prepare)).d(new e(this)).a());
    }

    private void M3(@Nullable AttributeSet r2) {
        setClipChildren(false);
        View.inflate(getContext(), R.layout.seat_game_prepare_channel, this);
        this.t = findViewById(R.id.rule_icon);
        this.p = (RecycleImageView) findViewById(R.id.bg_image);
        this.d = (YYTextView) findViewById(R.id.player_count);
        this.n = findViewById(R.id.close_icon);
        this.f = (TextSwitcher) findViewById(R.id.game_name_switcher);
        this.g = (YYTextView) findViewById(R.id.tips);
        this.h = findViewById(R.id.action_layout);
        this.q = findViewById(R.id.action_icon);
        YYTextView r3 = (YYTextView) findViewById(R.id.action_btn);
        this.i = r3;
        FontUtils.d(r3, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        this.j = (DownloadingView) findViewById(R.id.downloading);
        this.r = (LinearLayout) findViewById(R.id.func_btn_container);
        com.yy.weight.press.c.b(this.t);
        this.t.setOnClickListener(new a(this));
        com.yy.weight.press.c.b(this.n);
        this.n.setOnClickListener(new b(this));
        com.yy.weight.press.a.a(this.h);
        this.h.setOnClickListener(new c(this));
        this.g.setOnClickListener(new d(this));
        this.s.E0(Lifecycle.Event.ON_START);
        this.s.E0(Lifecycle.Event.ON_RESUME);
    }

    private boolean O3() {
        Object r0 = getTag(R.id.yy_be_removed_by_recycle);
        if ((r0 instanceof Boolean) == true) goto L5;
    L7:
        return false;
    L5:
        if (((Boolean) r0).booleanValue() == false) goto L7;
        return true;
    }

    private /* synthetic */ void P3(GameInfo r3) {
        int r1 = 0;
        if (this.o == null) goto L7;
        if (r3 == null) goto L6;
        r1 = r3.getMinPlayerCount();
    L6:
        a4(r3, r1, this.o.td());
        return;
    L7:
        com.yy.base.logger.m.d("FTVoiceRoomGame GamePrepareView", "setPresenter1 mPresenter is null", new Object[0]);
    }

    private /* synthetic */ void Q3(String r1) {
        this.m = r1;
        d4(true);
    }

    private /* synthetic */ void R3(Pair r3) {
        if (r3 == null) goto L7;
        com.yy.hiyo.channel.component.seat.h r0 = this.o;
        if (r0 == null) goto L8;
        c4(Boolean.TRUE.equals(r0.ke().f()), r3);
        return;
    L8:
        return;
    }

    private /* synthetic */ void S3(Integer r1) {
        if (r1 == null) goto L5;
        setProgress(r1.intValue());
        return;
    }

    private /* synthetic */ void T3(Boolean r2) {
        if (Boolean.TRUE.equals(r2) == true) goto L8;
        this.s.E0(Lifecycle.Event.ON_DESTROY);
        Runnable r3 = this.u;
        if (r3 == null) goto L9;
        u.Y(r3);
        this.u = null;
        return;
    L9:
        return;
    }

    private /* synthetic */ void V3(List r4) {
        this.r.removeAllViews();
        if (com.yy.base.utils.r.f(r4) == true) goto L11;
        Iterator r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L15;
        View r0 = (View) r5.next();
        if ((r0.getParent() instanceof ViewGroup) == false) goto L10;
        ((ViewGroup) r0.getParent()).removeView(r0);
    L10:
        int r1 = w0.d(38.0f);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(r1, r1);
        this.r.addView(r0, r2);
        goto L6
    L15:
        return;
    }

    private /* synthetic */ void W3(Boolean r3) {
        View r0 = this.n;
        if (Boolean.TRUE.equals(r3) == false) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        return;
    L5:
        r4 = 4;
        goto L6
    }

    private /* synthetic */ void X3() {
        if (this.w == false) goto L5;
        return;
    L5:
        if (com.yy.appbase.util.u.j(this.f) == false) goto L8;
        return;
    L8:
        if (com.yy.base.utils.r.k(this.v, this.l) == false) goto L10;
        String r0 = this.m;
    L11:
        this.f.setText(r0);
        this.v = r0;
        u.X(this.u, 5000);
        return;
    L10:
        r0 = this.l;
        goto L11
    }

    private void Y3() {
        GameInfo r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if ("ktv".equals(r0.gid) == false) goto L9;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.E3();
        return;
    }

    private void d4(boolean r3) {
        if (O3() == false) goto L5;
        return;
    L5:
        this.x = r3;
        Runnable r0 = this.u;
        if (r0 == null) goto L9;
        u.Y(r0);
    L9:
        if (com.yy.base.utils.r.e(this.m) == false) goto L17;
        if (com.yy.base.utils.r.k(this.v, this.l) == false) goto L13;
        return;
    L13:
        if (com.yy.appbase.util.u.j(this.f) == true) goto L15;
        this.f.setText(this.l);
    L15:
        this.v = this.l;
        return;
    L17:
        if (this.u != null) goto L19;
        this.u = new h(this);
    L19:
        if (r3 == false) goto L25;
        if (com.yy.appbase.util.u.j(this.f) == true) goto L23;
        this.f.setText(this.m);
    L23:
        String r4 = this.m;
    L28:
        this.v = r4;
        u.X(this.u, 5000);
        return;
    L25:
        if (com.yy.appbase.util.u.j(this.f) == true) goto L27;
        this.f.setText(this.l);
    L27:
        r4 = this.l;
        goto L28
    }

    public static /* synthetic */ void r3(GamePrepareView r0, String r1) {
        r0.Q3(r1);
    }

    public static /* synthetic */ void s3(GamePrepareView r0, Boolean r1) {
        r0.T3(r1);
    }

    private void setGuestShowState(Pair<Boolean, String> r9) {
        String r0 = (String) r9.second;
        r0.hashCode();
        int r2 = 2;
        byte r7 = -1;
        switch(r0.hashCode()) {
            case -2101200055: goto L26;
            case -1348829661: goto L22;
            case 2150174: goto L18;
            case 2252048: goto L14;
            case 1054633244: goto L10;
            case 1798396242: goto L6;
            default: goto L30;
        };
    L6:
        if (r0.equals("READIED") == false) goto L30;
        r7 = 5;
        goto L30
    L10:
        if (r0.equals("LOADING") == false) goto L30;
        r7 = 4;
        goto L30
    L14:
        if (r0.equals("INIT") == false) goto L30;
        r7 = 3;
        goto L30
    L18:
        if (r0.equals("FAIL") == false) goto L30;
        r7 = 2;
        goto L30
    L22:
        if (r0.equals("NOT_SUPPORT") == false) goto L30;
        r7 = 1;
        goto L30
    L26:
        if (r0.equals("JOINED") == false) goto L30;
        r7 = 0;
    L30:
        switch(r7) {
            case 0: goto L41;
            case 1: goto L40;
            case 2: goto L39;
            case 3: goto L34;
            case 4: goto L33;
            case 5: goto L32;
            default: goto L43;
        };
    L32:
        this.g.setVisibility(8);
        this.j.setVisibility(8);
        this.h.setVisibility(0);
        this.q.setVisibility(8);
        this.i.setText(R.string.btn_game_ready_cancel);
        this.h.getBackground().setLevel(3);
        goto L43
    L33:
        this.g.setVisibility(8);
        this.h.setVisibility(4);
        this.j.setVisibility(0);
        goto L43
    L34:
        this.g.setVisibility(8);
        this.j.setVisibility(8);
        this.h.setVisibility(0);
        this.q.setVisibility(0);
        this.i.setText(R.string.join);
        Drawable r1 = this.h.getBackground();
        if (((Boolean) r9.first).booleanValue() == true) goto L38;
        r2 = 3;
    L38:
        r1.setLevel(r2);
        goto L43
    L39:
        this.g.setVisibility(0);
        this.g.setText(R.string.tips_room_game_load_error);
        com.yy.weight.e.a(this.g, 0, 0, R.drawable.ico_retry, 0);
        this.h.setVisibility(4);
        this.j.setVisibility(8);
        goto L43
    L40:
        this.g.setVisibility(0);
        this.g.setText(R.string.short_tips_game_not_compat);
        com.yy.weight.e.a(this.g, 0, 0, 0, 0);
        this.h.setVisibility(4);
        this.j.setVisibility(8);
        Y3();
        goto L43
    L41:
        this.g.setVisibility(8);
        this.j.setVisibility(8);
        this.h.setVisibility(0);
        this.q.setVisibility(8);
        this.i.setText(R.string.btn_game_ready);
        this.h.getBackground().setLevel(1);
    L43:
        if (((Boolean) r9.first).booleanValue() == false) goto L45;
        com.yy.weight.press.a.a(this.h);
        return;
    L45:
        com.yy.weight.press.a.c(this.h);
    }

    private void setOwnerShowState(Pair<Boolean, String> r9) {
        String r0 = (String) r9.second;
        r0.hashCode();
        int r2 = 2;
        byte r7 = -1;
        switch(r0.hashCode()) {
            case -2101200055: goto L22;
            case 2150174: goto L18;
            case 2252048: goto L14;
            case 1054633244: goto L10;
            case 1798396242: goto L6;
            default: goto L26;
        };
    L6:
        if (r0.equals("READIED") == false) goto L26;
        r7 = 4;
        goto L26
    L10:
        if (r0.equals("LOADING") == false) goto L26;
        r7 = 3;
        goto L26
    L14:
        if (r0.equals("INIT") == false) goto L26;
        r7 = 2;
        goto L26
    L18:
        if (r0.equals("FAIL") == false) goto L26;
        r7 = 1;
        goto L26
    L22:
        if (r0.equals("JOINED") == false) goto L26;
        r7 = 0;
    L26:
        switch(r7) {
            case 0: goto L37;
            case 1: goto L35;
            case 2: goto L34;
            case 3: goto L33;
            case 4: goto L28;
            default: goto L39;
        };
    L28:
        this.g.setVisibility(8);
        this.q.setVisibility(0);
        this.h.setVisibility(0);
        this.i.setText(R.string.pk);
        Drawable r1 = this.h.getBackground();
        if (((Boolean) r9.first).booleanValue() == true) goto L32;
        r2 = 3;
    L32:
        r1.setLevel(r2);
    L36:
        this.j.setVisibility(8);
        goto L39
    L33:
        this.g.setVisibility(8);
        this.h.setVisibility(4);
        this.j.setVisibility(0);
        goto L39
    L34:
        this.g.setVisibility(8);
        this.h.setVisibility(0);
        this.q.setVisibility(0);
        this.i.setText(R.string.pk);
        this.h.getBackground().setLevel(3);
        goto L36
    L35:
        this.g.setVisibility(0);
        this.g.setText(R.string.tips_room_game_load_error);
        com.yy.weight.e.a(this.g, 0, 0, R.drawable.ico_retry, 0);
        this.h.setVisibility(4);
        goto L36
    L37:
        this.g.setVisibility(8);
        this.j.setVisibility(8);
        this.h.setVisibility(0);
        this.q.setVisibility(8);
        this.i.setText(R.string.btn_game_ready);
        this.h.getBackground().setLevel(1);
    L39:
        if (((Boolean) r9.first).booleanValue() == false) goto L41;
        com.yy.weight.press.a.a(this.h);
        return;
    L41:
        com.yy.weight.press.a.c(this.h);
    }

    private void setProgress(@IntRange int r5) {
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePrepareView", "setProgress %s", new Object[]{Integer.valueOf(r5)});
        if (r5 >= 0) goto L5;
    L7:
        this.j.setVisibility(8);
        return;
    L5:
        if (r5 >= 100) goto L7;
        this.j.setVisibility(0);
        this.j.setProgress(r5);
    }

    public static /* synthetic */ void t3(GamePrepareView r0, Integer r1) {
        r0.S3(r1);
    }

    public static /* synthetic */ void u3(GamePrepareView r0, Pair r1) {
        r0.R3(r1);
    }

    public static /* synthetic */ void v3(GamePrepareView r0) {
        r0.X3();
    }

    public static /* synthetic */ void w3(GamePrepareView r0, List r1) {
        r0.V3(r1);
    }

    public static /* synthetic */ void y3(GamePrepareView r0, Boolean r1) {
        r0.W3(r1);
    }

    public static /* synthetic */ void z3(GamePrepareView r0, GameInfo r1) {
        r0.P3(r1);
    }

    public void J3() {
        this.t.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(4);
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.j.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) r0).bottomMargin = w0.d(45.0f);
        this.j.setLayoutParams(r0);
    }

    public void K3() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, (a1.f().m() * 5) / 8));
        this.t.setVisibility(8);
        this.d.setVisibility(8);
        androidx.constraintlayout.widget.b r0 = new androidx.constraintlayout.widget.b();
        r0.l(this);
        r0.o(R.id.downloading, 3, 0, 3, 0);
        r0.o(R.id.downloading, 6, 0, 6, 0);
        r0.o(R.id.downloading, 7, 0, 7, (getHeight() / 2) - 30);
        r0.o(R.id.game_name, 3, R.id.downloading, 4, w0.d(15.0f));
        r0.d(this);
    }

    public boolean N3() {
        com.yy.hiyo.mvp.base.e r0 = this.o;
        if (r0 == null) goto L10;
        RoomData r1 = ((BaseChannelPresenter) r0).df();
        if (r1.isInAssistGame() == false) goto L7;
    L8:
        return true;
    L7:
        if (r1.isInInteractiveGame() == true) goto L8;
        return false;
    L10:
        com.yy.base.logger.m.d("FTVoiceRoomGame GamePrepareView", "hideActionLayout mPresenter is null", new Object[0]);
        return false;
    }

    public void a4(GameInfo r6, int r7, int r8) {
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePrepareView", "setData %s, count %d", new Object[]{r6, Integer.valueOf(r7)});
        if (r6 == null) goto L10;
        this.k = r6;
        this.d.setText(x0.l(R.string.team_match_player_count, new Object[]{r7 + "-" + r8}));
        com.yy.base.imageloader.g.Q(this.p, r6.getGamePrepareBgUrl());
        this.l = this.k.getGname();
        d4(false);
        Boolean r9 = this.z;
        if (r9 != null) goto L7;
        return;
    L7:
        if (this.A == null) goto L12;
        c4(r9.booleanValue(), this.A);
        this.z = null;
        this.A = null;
        return;
    L12:
        return;
    }

    public void c4(boolean r4, Pair<Boolean, String> r5) {
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePrepareView", "setState isManager %b, state的第一个值%s, 第二个值:%s", new Object[]{Boolean.valueOf(r4), r5.first, r5.second});
        if (this.k != null) goto L5;
        this.z = Boolean.valueOf(r4);
        this.A = r5;
    L5:
        if (r4 == false) goto L7;
        setOwnerShowState(r5);
    L9:
        if (N3() == false) goto L12;
        this.h.setVisibility(4);
        return;
    L12:
        return;
    L7:
        setGuestShowState(r5);
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.p
    public void destroy() {
        this.w = true;
        DownloadingView r0 = this.j;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        Runnable r1 = this.u;
        if (r1 == null) goto L8;
        u.Y(r1);
    L8:
        this.o = null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.u != null) goto L5;
        return;
    L5:
        if (this.y == false) goto L9;
        d4(this.x);
        this.y = false;
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable r0 = this.u;
        if (r0 == null) goto L6;
        u.Y(r0);
        this.y = true;
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare.p
    public void setPresenter(com.yy.hiyo.channel.component.seat.h r4) {
        com.yy.base.logger.m.l("FTVoiceRoomGame GamePrepareView", "setPresenter %s", new Object[]{r4});
        this.o = r4;
        H3();
        r4.V().j(this.s, new i(this));
        r4.S3().j(r4.getMvpContext().G2(), new j(this));
        r4.md().j(this.s, new k(this));
        r4.Ya().j(this.s, new l(this));
        r4.S9().j(this.s, new m(this));
        r4.Ma().j(this.s, new n(this));
        r4.C0().j(this.s, new o(this));
    }
}
