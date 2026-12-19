package com.yy.hiyo.channel.plugins.general.seat;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class h implements com.yy.hiyo.channel.component.seat.b, View.OnClickListener, com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a {
    private Runnable A;
    private VoiceSeatView a;
    private YYTextView b;
    private YYTextView c;
    private YYLinearLayout d;
    private YYLinearLayout f;
    private YYFrameLayout g;
    private YYTextView h;
    private YYLinearLayout i;
    private RecyclerView j;
    private d k;
    private List<SeatItem> l;
    private List<SeatItem> m;
    private int n;
    private boolean o;
    private int p;
    private View q;
    private int r;
    private int s;
    private boolean t;
    private com.yy.hiyo.channel.cbase.context.c u;
    private com.yy.hiyo.channel.component.seat.k.a v;
    private VoiceChatSeatPresenter w;
    private int x;
    private long y;
    private View.OnTouchListener z;

    class a implements View.OnTouchListener {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r8, MotionEvent r9) {
            int r1 = 0;
            if (h.e(this.a) == true) goto L5;
            return false;
        L5:
            int r0 = r9.getAction() & 255;
            if (r0 == 0) goto L67;
            if (r0 == 1) goto L39;
            if (r0 != 2) goto L68;
            int r2 = ((int) r9.getRawX()) - h.f(this.a);
            int r3 = ((int) r9.getRawY()) - h.o(this.a);
            int r4 = r8.getLeft() + r2;
            int r10 = r8.getTop() + r3;
            if (Math.abs(r2) <= ViewConfiguration.getTouchSlop()) goto L14;
        L15:
            h.r(this.a, true);
        L16:
            int r5 = h.u(this.a);
            int r6 = w0.d(58.0f);
            int r7 = ((w0.g(h.v(this.a).getContext()) - w0.d(70.0f)) - h.w(this.a).getHeight()) - w0.d(24.0f);
            if (e0.i() == false) goto L24;
            int r11 = h.u(this.a) - r4;
            if (r11 < 0) goto L37;
            if (r11 > r5) goto L37;
            if (r10 < r6) goto L37;
            if (r10 > r7) goto L37;
            h.x(this.a, r11, r10);
        L37:
            h.h(this.a, (int) r9.getRawX());
            h.p(this.a, (int) r9.getRawY());
            goto L68
        L24:
            if (r4 >= 0) goto L26;
            if (r10 < 0) goto L37;
        L26:
            if (r4 <= r5) goto L28;
            r4 = r5;
        L28:
            if (r10 <= r7) goto L30;
            r10 = r7;
        L30:
            if (r4 < 0) goto L33;
            r1 = r4;
        L33:
            if (r10 < r6) goto L36;
            r6 = r10;
        L36:
            h.x(this.a, r1, r6);
            goto L37
        L14:
            if (Math.abs(r3) <= ViewConfiguration.getTouchSlop()) goto L16;
        L68:
            return true;
        L39:
            if (h.q(this.a) == false) goto L41;
        L66:
            h.s(this.a, 255);
            goto L68
        L41:
            if (h.e(this.a) == false) goto L66;
            if (e0.i() == true) goto L51;
            if (r9.getX() < h.w(this.a).getLeft()) goto L68;
            if (r9.getX() > h.w(this.a).getRight()) goto L68;
        L51:
            if (r9.getY() < h.w(this.a).getTop()) goto L55;
            if (r9.getY() > h.z(this.a).getTop()) goto L55;
        L56:
            h.i(this.a);
            h.j(this.a, false, false);
        L63:
            if (e0.i() == false) goto L65;
            h.m(this.a, (a1.f().m() - r8.getRight()) - 0);
            goto L66
        L65:
            h.m(this.a, r8.getLeft());
        L55:
            if (h.g(this.a) == 3) goto L56;
            if (r9.getY() >= h.w(this.a).getBottom()) goto L63;
            h.k(this.a);
            if (h.g(this.a) != 1) goto L63;
            h.l(this.a, "voicecall_up_voice_click");
            goto L63
        L67:
            h.h(this.a, (int) r9.getRawX());
            h.p(this.a, (int) r9.getRawY());
            h.r(this.a, false);
            h.s(this.a, 153);
            goto L68
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ h a;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                m.l("VoiceChatSeatViewWrapper", "hasOpenVoice!", new Object[0]);
            }
        }

        b(h r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            if (h.n(this.a) != null) goto L5;
        L7:
            com.yy.hiyo.channel.base.service.intercepter.a r6 = null;
        L8:
            if (r6 == null) goto L11;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045439").p("function_id", "voiceon_click"));
            r6.a(true, h.n(this.a).getChannel(), new a(this), null);
            return;
        L11:
            if (com.yy.base.g.f == true) goto L14;
            return;
        L14:
            throw new RuntimeException("没有处理者！");
        L5:
            if (h.n(this.a).getChannel().D3() == null) goto L7;
            r6 = h.n(this.a).getChannel().D3().M7();
            goto L8
        }
    }

    public h(com.yy.hiyo.channel.cbase.context.c r3, com.yy.hiyo.channel.component.seat.k.a r4) {
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = -1;
        this.o = true;
        this.p = 0;
        this.t = false;
        this.x = 0;
        this.y = 0;
        this.z = new a(this);
        this.A = new f(this);
        this.u = r3;
        this.v = r4;
    }

    private void A() {
        View r0 = this.q;
        if (r0 == null) goto L6;
        r0.post(new e(this));
        return;
    }

    private void B() {
        VoiceChatSeatPresenter r0 = this.w;
        if (r0 == null) goto L8;
        r0.Ug();
        if (this.x != 2) goto L9;
        Q("voicecall_invite_click");
        return;
    L9:
        return;
    }

    private void C() {
        if (this.m.size() > 3) goto L5;
        return;
    L5:
        this.l.add(0, this.m.get(this.n));
        List<SeatItem> r0 = this.l;
        r0.remove(r0.size() - 1);
        this.k.notifyItemRangeChanged(0, 3);
        u.X(this.A, 10000);
        if (this.n >= (this.m.size() - 1)) goto L8;
        this.n++;
        return;
    L8:
        this.n = 0;
    }

    private int D() {
        return ((w0.j(this.u.getContext()) - this.f.getWidth()) - w0.d(20.0f)) + 0;
    }

    private void E(boolean r2, boolean r3) {
        if (r2 == false) goto L4;
        int r4 = this.p;
    L5:
        if (r3 == false) goto L7;
        K(r4, ((w0.g(this.u.getContext()) - w0.d(70.0f)) - this.f.getHeight()) - w0.d(20.0f));
        return;
    L7:
        J(r4);
        return;
    L4:
        r4 = 0;
        goto L5
    }

    private /* synthetic */ void F() {
        long r0 = System.currentTimeMillis();
        if ((r0 - this.y) > 30) goto L5;
        return;
    L5:
        this.y = r0;
        if (e0.i() == false) goto L11;
        if (this.q.getLeft() >= 0) goto L14;
    L12:
        J(D());
        return;
    L14:
        return;
    L11:
        if (this.q.getRight() > a1.f().m()) goto L12;
    }

    private /* synthetic */ void G() {
        H(true);
    }

    private void I(int r5) {
        YYTextView r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.x != 1) goto L17;
        Drawable[] r1 = r0.getCompoundDrawables();
        int r2 = r1.length;
        int r3 = 0;
    L8:
        if (r3 >= r2) goto L18;
        Drawable r4 = r1[r3];
        if (r4 == null) goto L12;
        r4.setAlpha(r5);
    L12:
        r3 = r3 + 1;
        goto L8
    L18:
        return;
    }

    private void J(int r2) {
        if ((this.q.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
        K(r2, ((ViewGroup.MarginLayoutParams) this.q.getLayoutParams()).topMargin);
        return;
    }

    private void K(int r2, int r3) {
        if ((this.q.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L6;
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.q.getLayoutParams();
        r0.setMarginStart(r2);
        r0.topMargin = r3;
        this.q.setLayoutParams(r0);
        A();
        return;
    }

    private void M(TextView r2, int r3) {
        r2.setCompoundDrawablesWithIntrinsicBounds(x0.e(r3), null, null, null);
    }

    private void N(TextView r2, int r3) {
        r2.setCompoundDrawablesWithIntrinsicBounds(null, x0.e(r3), null, null);
    }

    private void O() {
        this.o = true;
        this.d.setVisibility(8);
        this.f.setVisibility(0);
        VoiceChatSeatPresenter r1 = this.w;
        if (r1 != null) goto L5;
    L7:
        com.yy.hiyo.channel.base.service.intercepter.a r2 = null;
    L8:
        if (r2 != null) goto L10;
    L14:
        this.c.setVisibility(0);
        this.g.setVisibility(8);
    L15:
        if (r2 == null) goto L18;
        r2.e(this);
        return;
    L18:
        return;
    L10:
        if (r2.d(this.w.getChannel()) == false) goto L14;
        this.c.setVisibility(8);
        this.g.setVisibility(0);
        if (this.h != null) goto L15;
        YYTextView r3 = new YYTextView(this.u.getContext());
        this.h = r3;
        r3.setText(x0.k(R.string.tips_textroom_play_voice));
        this.h.setTextSize(1, 11.0f);
        this.h.setTextColor(x0.b(R.color.color_ffffff));
        this.h.setGravity(16);
        this.h.setLayoutParams(new ViewGroup.LayoutParams(-2, x0.d(R.dimen.voice_on_height)));
        this.h.setBackgroundResource(R.drawable.voicecall_btn_voice_on);
        this.h.setPadding(x0.d(R.dimen.voice_on_left_padding), x0.d(R.dimen.voice_on_top_padding), x0.d(R.dimen.voice_on_right_padding), x0.d(R.dimen.voice_on_top_padding));
        this.g.addView(this.h);
        this.g.setOnClickListener(new b(this));
        goto L15
    L5:
        if (r1.getChannel().D3() == null) goto L7;
        r2 = this.w.getChannel().D3().M7();
        goto L8
    }

    private void P() {
        this.o = false;
        this.d.setVisibility(0);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        Q("voicecall_pencil_show");
        Q("voicecall_open_pencil_click");
    }

    private void Q(String r4) {
        VoiceChatSeatPresenter r0 = this.w;
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.service.e0 r1 = r0.getChannel();
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r4).p("room_id", r1.e()).p("user_role", "" + r1.t3().d4()));
        return;
    L9:
        return;
    }

    public static /* synthetic */ void b(h r0) {
        r0.G();
    }

    public static /* synthetic */ void c(h r0) {
        r0.F();
    }

    public static /* synthetic */ void d(h r0) {
        r0.C();
    }

    static /* synthetic */ boolean e(h r0) {
        return r0.o;
    }

    static /* synthetic */ int f(h r0) {
        return r0.r;
    }

    static /* synthetic */ int g(h r0) {
        return r0.x;
    }

    static /* synthetic */ int h(h r0, int r1) {
        r0.r = r1;
        return r1;
    }

    static /* synthetic */ void i(h r0) {
        r0.P();
    }

    static /* synthetic */ void j(h r0, boolean r1, boolean r2) {
        r0.E(r1, r2);
    }

    static /* synthetic */ void k(h r0) {
        r0.B();
    }

    static /* synthetic */ void l(h r0, String r1) {
        r0.Q(r1);
    }

    static /* synthetic */ int m(h r0, int r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ VoiceChatSeatPresenter n(h r0) {
        return r0.w;
    }

    static /* synthetic */ int o(h r0) {
        return r0.s;
    }

    static /* synthetic */ int p(h r0, int r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ boolean q(h r0) {
        return r0.t;
    }

    static /* synthetic */ boolean r(h r0, boolean r1) {
        r0.t = r1;
        return r1;
    }

    static /* synthetic */ void s(h r0, int r1) {
        r0.I(r1);
    }

    static /* synthetic */ int u(h r0) {
        return r0.D();
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.context.c v(h r0) {
        return r0.u;
    }

    static /* synthetic */ YYLinearLayout w(h r0) {
        return r0.f;
    }

    static /* synthetic */ void x(h r0, int r1, int r2) {
        r0.K(r1, r2);
    }

    static /* synthetic */ YYTextView z(h r0) {
        return r0.c;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public Map<Long, Point> F2(boolean r10) {
        HashMap r11 = new HashMap();
        VoiceSeatView r0 = this.a;
        if (r0 != null) goto L5;
        return r11;
    L5:
        int r1 = r0.getViewSize();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L8;
        int[] r4 = new int[2];
        View r5 = this.a.f(r2);
        r5.getLocationInWindow(r4);
        int r6 = r5.getWidth();
        int r7 = r5.getHeight();
        com.yy.weight.f.a.b(r4);
        r4[0] = r4[0] + (r6 / 2);
        r4[1] = r4[1] + (r7 / 2);
        r11.put(Long.valueOf(((Long) r5.getTag()).longValue()), new Point(r4[0], r4[1]));
        r2 = r2 + 1;
        goto L6
    L8:
        return r11;
    }

    public void H(boolean r1) {
        if (r1 == false) goto L5;
        O();
        this.p = D();
        E(true, true);
        return;
    }

    public void L(com.yy.hiyo.channel.component.seat.i r2) {
        if ((r2 instanceof VoiceChatSeatPresenter) == false) goto L6;
        this.w = (VoiceChatSeatPresenter) r2;
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ void P5(int r1, int r2, String r3) {
        com.yy.hiyo.channel.component.seat.a.c(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void Q4(int r2) {
        VoiceSeatView r0 = this.a;
        if (r0 == null) goto L6;
        r0.t(r2);
        return;
    }

    public void R(int r7, int r8) {
        VoiceChatSeatPresenter r0 = this.w;
        if (r0 != null) goto L5;
    L7:
        com.yy.hiyo.channel.base.service.intercepter.a r1 = null;
    L9:
        if (r1 != null) goto L11;
    L12:
        this.c.setVisibility(0);
    L13:
        this.b.setVisibility(8);
        this.x = r7;
        if (r7 != 1) goto L16;
        this.b.setVisibility(0);
        N(this.b, R.drawable.ico_voicecall_spread_join);
        this.b.setText(x0.k(R.string.btn_voicecall_spread_join));
        this.c.setText(x0.k(R.string.btn_voicecall_fold_join));
        this.c.setEnabled(true);
        M(this.c, R.drawable.icon_voice_join);
        if (this.o == false) goto L34;
        String r9 = "voicecall_up_voice_show";
    L28:
        Q(r9);
        return;
    L34:
        return;
    L16:
        if (r7 != 2) goto L18;
        this.b.setVisibility(0);
        N(this.b, R.drawable.ico_voicecall_spread_invite);
        this.b.setText(x0.k(R.string.btn_voicecall_spread_invite));
        this.c.setText(x0.k(R.string.btn_voicecall_fold_invite));
        this.c.setEnabled(true);
        M(this.c, R.drawable.icon_voice_invite);
        r9 = "voicecall_invite_show";
        goto L28
    L18:
        if (r7 == 3) goto L22;
        this.b.setVisibility(8);
    L20:
        this.c.setText(x0.k(R.string.btn_voicecall_calling));
        this.c.setEnabled(false);
    L21:
        M(this.c, R.drawable.ico_voicecall_fold_join);
        return;
    L22:
        this.b.setVisibility(8);
        if (r8 != 10) goto L25;
    L26:
        this.c.setText(x0.k(R.string.btn_voicecall_calling));
        this.c.setEnabled(true);
        goto L21
    L25:
        if (r8 != 15) goto L20;
    L11:
        if (r1.d(this.w.getChannel()) == true) goto L13;
    L5:
        if (r0.getChannel().D3() == null) goto L7;
        r1 = this.w.getChannel().D3().M7();
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void W7(int r2, SeatItem r3) {
        VoiceSeatView r0 = this.a;
        if (r0 == null) goto L6;
        r0.v(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a
    public void a() {
        YYLinearLayout r0 = this.f;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.getVisibility() != 8) goto L8;
        return;
    L8:
        O();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void a1(int r2) {
        VoiceSeatView r0 = this.a;
        if (r0 == null) goto L6;
        r0.u(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void createView(Context r3, ViewGroup r4) {
        if (r3 == null) goto L10;
        if (r4 != null) goto L6;
        return;
    L6:
        if (this.a == null) goto L8;
        return;
    L8:
        View r0 = View.inflate(r3, R.layout.layout_voice_room_chat_seat, r4);
        this.q = r0;
        r0.setVisibility(4);
        this.q.setOnTouchListener(this.z);
        VoiceSeatView r1 = (VoiceSeatView) r4.findViewById(R.id.voice_seat_view);
        this.a = r1;
        r1.setOnSeatItemListener(this.v);
        this.a.setPageContext(this.u);
        this.b = (YYTextView) r4.findViewById(R.id.spreadJoinTv);
        this.c = (YYTextView) r4.findViewById(R.id.foldJoinTv);
        this.d = (YYLinearLayout) r4.findViewById(R.id.spreadLayout);
        this.f = (YYLinearLayout) r4.findViewById(R.id.foldLayout);
        this.g = (YYFrameLayout) r4.findViewById(R.id.VoiceOnContainer);
        this.i = (YYLinearLayout) r4.findViewById(R.id.foldBtn);
        RecyclerView r5 = (RecyclerView) r4.findViewById(R.id.foldRv);
        this.j = r5;
        r5.setLayoutManager(new LinearLayoutManager(r3, 0, false));
        d r6 = new d(r3, this.l);
        this.k = r6;
        this.j.setAdapter(r6);
        this.i.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.w.Zg();
        this.q.post(new g(this));
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        u.Y(this.A);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ com.yy.hiyo.channel.base.service.j getChannel() {
        return com.yy.hiyo.channel.component.seat.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        return 0;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public int getVisibility() {
        VoiceSeatView r0 = this.a;
        if (r0 != null) goto L5;
        return 8;
    L5:
        return r0.getVisibility();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public View k6() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(List<SeatItem> r6) {
        if (r6 == null) goto L11;
        this.m.clear();
        this.m.addAll(r6);
        u.Y(this.A);
        this.l.clear();
        if (r6.size() <= 3) goto L9;
        int r2 = 0;
    L6:
        if (r2 >= 3) goto L8;
        this.l.add(0, r6.get(r2));
        r2 = r2 + 1;
        goto L6
    L8:
        this.n = 3;
        u.X(this.A, 10000);
    L10:
        this.k.notifyDataSetChanged();
        goto L11
    L9:
        this.l.addAll(r6);
    L11:
        VoiceSeatView r0 = this.a;
        if (r0 == null) goto L14;
        r0.setSeatData(r6);
    L14:
        A();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ com.yy.hiyo.channel.cbase.tools.c m3(YYPlaceHolderView r1) {
        return com.yy.hiyo.channel.component.seat.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ YYPlaceHolderView n2(int r1) {
        return com.yy.hiyo.channel.component.seat.a.b(this, r1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r4) {
        if (r4.getId() != R.id.foldBtn) goto L6;
        O();
        E(true, false);
        return;
    L6:
        if (r4.getId() != R.id.spreadJoinTv) goto L12;
        B();
        if (this.x != 1) goto L13;
        Q("voicecall_pencil_up_voice_click");
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void setOnLayoutChangeListener(View.OnLayoutChangeListener r1) {
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        L((com.yy.hiyo.channel.component.seat.i) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r2) {
        return this.a.h(r2);
    }
}
