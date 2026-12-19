package com.yy.im.module.room;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import com.yy.im.chatim.OfficialContext;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.im.srv.emoji.FavorItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class r extends YYFrameLayout implements i, InputLayout.m, com.yy.hiyo.emotion.base.g.b, com.yy.hiyo.mvp.base.callback.a {
    private com.yy.appbase.safelivedata.a<Boolean> A;
    private com.yy.im.module.room.callback.d a;
    private j b;
    private RecyclerView c;
    private me.drakeet.multitype.f d;
    private InputLayout f;
    protected View g;
    private com.yy.im.module.room.utils.n h;
    private boolean i;
    private long j;
    private UserInfoKS k;
    private UserInfoKS l;
    private List<UserInfoKS> m;
    private YYImageView n;
    private YYLinearLayout o;
    private int p;
    private s q;
    private String r;
    private com.yy.appbase.util.n.a s;
    private boolean t;
    private List<com.yy.hiyo.im.base.data.c> u;
    private boolean v;
    private int w;
    private com.yy.im.report.a x;
    private YYTextView y;
    private CircleImageView z;

    class a implements View.OnClickListener {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r6) {
            if (r.hc(this.a) != 15) goto L5;
            com.yy.im.module.room.utils.f.a.e();
        L5:
            r.jc(this.a).L9(r6);
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ r a;

        b(r r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            r.wc(this.a).getEmoticonHandler().f();
            r.wc(this.a).getEmoticonHandler().g();
            this.a.g.setVisibility(8);
            r.xc(this.a, false);
        }
    }

    class c extends com.yy.appbase.util.n.a {
        final /* synthetic */ r k;

        class a implements Runnable {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                r.xc(this.a.k, false);
            }
        }

        c(r r1, View r2) {
            this.k = r1;
            super(r2);
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r3, int r4) {
            r.Ac(this.k, r3);
            com.yy.hiyo.emotion.base.g r0 = r.wc(this.k).getEmoticonHandler();
            if (r3 == false) goto L7;
            r0.f();
        L5:
            this.k.g.setVisibility(0);
            r.xc(this.k, false);
        L10:
            r.wc(this.k).S0(r3);
            return;
        L7:
            if (r0.i() == true) goto L5;
            this.k.g.setVisibility(8);
            com.yy.base.taskexecutor.u.X(new a(this), 10);
            goto L10
        }
    }

    class d implements com.yy.appbase.service.callback.t {
        final /* synthetic */ r a;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                r.lc(this.a.a);
            }
        }

        d(r r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r4, long r5) {
            if (r.Ic(this.a) >= 3) goto L6;
            com.yy.base.taskexecutor.u.r(new a(this), 3000);
            return;
        L6:
            if (r5 != (-1)) goto L8;
            int r6 = R.string.check_network_and_retry;
        L9:
            com.yy.appbase.ui.toast.h.c(x0.k(r6), 0);
            return;
        L8:
            r6 = R.string.data_error;
            goto L9
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r7) {
            if (r7 != null) goto L4;
            return;
        L4:
            r.Bc(this.a, r7);
            Iterator<UserInfoKS> r8 = r7.iterator();
        L6:
            if (r8.hasNext() == false) goto L13;
            UserInfoKS r0 = r8.next();
            if (r0.uid == com.yy.appbase.account.b.n()) goto L9;
            if (r0.uid != r.hc(this.a)) goto L6;
            r.Ec(this.a, r0);
            goto L6
        L9:
            r.Cc(this.a, r0);
            goto L6
        L13:
            r.Fc(this.a);
        }
    }

    class e implements Runnable {
        final /* synthetic */ r a;

        e(r r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (r.mc(this.a) == false) goto L6;
            r.pc(this.a, false);
            r r0 = this.a;
            r.uc(r0, r.qc(r0), false);
            return;
        }
    }

    public r(Context r1, g0 r2, com.yy.im.module.room.callback.d r3, j r4, long r5, OfficialContext r7, boolean r8) {
        super(r1);
        this.h = new com.yy.im.module.room.utils.n();
        this.i = false;
        this.p = 0;
        this.u = new ArrayList();
        this.A = new com.yy.appbase.safelivedata.a();
        this.a = r3;
        this.b = r4;
        this.j = r5;
        this.i = r8;
        this.r = com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), r5);
        this.x = new com.yy.im.report.a();
        initView(r1);
        Mc(r7);
        Nc();
    }

    static /* synthetic */ boolean Ac(r r0, boolean r1) {
        r0.t = r1;
        return r1;
    }

    static /* synthetic */ List Bc(r r0, List r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ UserInfoKS Cc(r r0, UserInfoKS r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ UserInfoKS Ec(r r0, UserInfoKS r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ void Fc(r r0) {
        r0.cd();
    }

    static /* synthetic */ int Ic(r r1) {
        int r0 = r1.p + 1;
        r1.p = r0;
        return r0;
    }

    private int Jc(long r5) {
        int r0 = 0;
    L4:
        if (r0 >= this.u.size()) goto L11;
        com.yy.hiyo.im.base.data.c r1 = this.u.get(r0);
        if ((r1 instanceof com.yy.im.model.a) == false) goto L10;
        if (((com.yy.im.model.a) r1).a.getClientSendTime() != r5) goto L10;
        return r0;
    L10:
        r0 = r0 + 1;
        goto L4
    L11:
        return -1;
    }

    private int Kc(String r5) {
        if (r5 != null) goto L5;
        return -1;
    L5:
        if (r5.length() <= 0) goto L22;
        int r1 = 0;
    L9:
        if (r1 >= this.u.size()) goto L23;
        com.yy.hiyo.im.base.data.c r2 = this.u.get(r1);
        if ((r2 instanceof com.yy.im.model.a) == false) goto L15;
        if (r5.equals(((com.yy.im.model.a) r2).a.getTag()) == false) goto L15;
        return r1;
    L15:
        r1 = r1 + 1;
        goto L9
    L23:
        return -1;
    L22:
        return -1;
    }

    private void Mc(OfficialContext r5) {
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f(this.u);
        this.d = r0;
        this.h.b(r0, r5);
        this.c.addItemDecoration(new com.yy.im.ui.widget.d(w0.d(5.0f)));
        this.c.setItemAnimator(null);
        this.c.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.c.setAdapter(this.d);
        this.q = new s(this.c, this.i, this.d);
        Vc();
    }

    private void Nc() {
        ArrayList r0 = new ArrayList(2);
        r0.add(Long.valueOf(com.yy.appbase.account.b.n()));
        r0.add(Long.valueOf(this.j));
        com.yy.base.logger.m.l("OfficialMessagePage", "initUserInfo targetUid: " + this.j + ", isAI: " + SystemUtils.r(this.j), new Object[0]);
        this.b.UI(r0, new d(this));
    }

    private /* synthetic */ void Oc() {
        this.q.a(this.c, 0);
    }

    private void Sc(int r6, boolean r7) {
        RecyclerView r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.getChildLayoutPosition(r0.getChildAt(0));
        RecyclerView r2 = this.c;
        int r3 = r2.getChildLayoutPosition(r2.getChildAt(r2.getChildCount() - 1));
        if (r6 >= r1) goto L10;
        if (r7 == false) goto L9;
        this.c.smoothScrollToPosition(r6);
    L23:
        com.yy.base.taskexecutor.u.X(com.yy.hiyo.mvp.base.callback.n.f(this, new e(this)), 100);
        return;
    L9:
        this.c.scrollToPosition(r6);
        goto L23
    L10:
        if (r6 > r3) goto L19;
        int r8 = r6 - r1;
        if (r8 < 0) goto L23;
        if (r8 >= this.c.getChildCount()) goto L23;
        int r9 = this.c.getChildAt(r8).getTop();
        if (r7 == false) goto L18;
        this.c.smoothScrollBy(0, r9);
        goto L23
    L18:
        this.c.scrollBy(0, r9);
        goto L23
    L19:
        if (r7 == false) goto L21;
        this.c.smoothScrollToPosition(r6);
    L22:
        this.v = true;
        this.w = r6;
        goto L23
    L21:
        this.c.scrollToPosition(r6);
        goto L22
    }

    private void cd() {
        me.drakeet.multitype.f r0 = this.d;
        if (r0 == null) goto L6;
        r0.notifyDataSetChanged();
        return;
    }

    private void dd(boolean r2) {
        me.drakeet.multitype.f r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getItemCount() > 0) goto L7;
        return;
    L7:
        if (this.c == null) goto L13;
        Sc(this.d.getItemCount() - 1, r2);
        return;
    }

    private void ed() {
        long r0 = this.j;
        InputLayout r1 = this.f;
        if (r0 != 16) goto L5;
        int r2 = 8;
    L6:
        r1.setVisibility(r2);
        return;
    L5:
        r2 = 0;
        goto L6
    }

    public static /* synthetic */ void gc(r r0) {
        r0.Oc();
    }

    static /* synthetic */ long hc(r r2) {
        return r2.j;
    }

    private void initView(Context r10) {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_official_message_room, this, true);
        this.c = (RecyclerView) findViewById(R.id.rv_chat);
        this.z = (CircleImageView) findViewById(R.id.hago_logo);
        this.y = (YYTextView) findViewById(R.id.logoTv);
        findViewById(R.id.iv_back).setOnClickListener(new a(this));
        this.f = (InputLayout) findViewById(R.id.input_layout);
        this.n = (YYImageView) findViewById(R.id.iv_xiaolang);
        this.o = (YYLinearLayout) findViewById(R.id.ll_sign_assistant);
        this.f.s0();
        this.f.o0();
        this.f.w0();
        this.f.setInputLayoutCallback(this);
        this.f.getEmoticonHandler().c(this);
        View r0 = findViewById(R.id.view_click);
        this.g = r0;
        r0.setOnClickListener(new b(this));
        if ((r10 instanceof Activity) == false) goto L5;
        c r11 = new c(this, this);
        this.s = r11;
        com.yy.appbase.util.n.d(this, r11);
    L5:
        View r12 = findViewById(R.id.im_input_line);
        r12.setVisibility(8);
        r12.setVisibility(0);
        findViewById(R.id.fl_root).setBackgroundResource(R.color.white);
        if (this.j != 10) goto L8;
    L7:
        this.n.setVisibility(0);
        this.o.setVisibility(8);
    L25:
        if (this.j != 15) goto L27;
        com.yy.im.module.room.utils.f.a.g();
    L27:
        ed();
        return;
    L8:
        this.n.setVisibility(8);
        this.o.setVisibility(0);
        long r2 = this.j;
        if (r2 != 15) goto L13;
        this.z.setImageResource(R.drawable.icon_customer_service);
        YYTextView r13 = this.y;
        int r1 = R.string.short_tips_customer_service;
    L11:
        r13.setText(x0.k(r1));
        goto L25
    L13:
        if (r2 != 16) goto L16;
        this.z.setImageResource(R.drawable.icon_report);
        r13 = this.y;
        r1 = R.string.short_Tips_review_team;
        goto L11
    L16:
        if (r2 != 19) goto L19;
        this.z.setImageResource(R.drawable.icon_customer_service);
        r13 = this.y;
        r1 = R.string.tip_name_custom_normal;
        goto L11
    L19:
        if (r2 != 14) goto L22;
        this.z.setImageResource(R.drawable.icon_sign_assistant);
        r13 = this.y;
        r1 = R.string.title_sign_assistant;
        goto L11
    L22:
        if (r2 != 17) goto L7;
        this.z.setImageResource(R.drawable.icon_act_entrance_session);
        r13 = this.y;
        r1 = R.string.title_im_activity_official;
        goto L11
    }

    static /* synthetic */ com.yy.im.module.room.callback.d jc(r r0) {
        return r0.a;
    }

    static /* synthetic */ void lc(r r0) {
        r0.Nc();
    }

    static /* synthetic */ boolean mc(r r0) {
        return r0.v;
    }

    static /* synthetic */ boolean pc(r r0, boolean r1) {
        r0.v = r1;
        return r1;
    }

    static /* synthetic */ int qc(r r0) {
        return r0.w;
    }

    static /* synthetic */ void uc(r r0, int r1, boolean r2) {
        r0.Sc(r1, r2);
    }

    static /* synthetic */ InputLayout wc(r r0) {
        return r0.f;
    }

    static /* synthetic */ void xc(r r0, boolean r1) {
        r0.dd(r1);
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public boolean B3() {
        return false;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void G(@NotNull FavorItem r1) {
    }

    @Override // com.yy.hiyo.emotion.base.g.b
    public void Gc() {
    }

    @Override // com.yy.hiyo.emotion.base.g.b
    public void H4(View r2) {
        this.g.setVisibility(8);
        dd(false);
    }

    @Override // com.yy.im.module.room.InputLayout.m
    @Nullable
    public void H6() {
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void K8() {
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public com.yy.im.module.room.sticker.view.e M9(Context r1) {
        return null;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void S2(String r10) {
        if (this.j != 15) goto L6;
        com.yy.im.module.room.utils.f.a.l();
    L6:
        if (TextUtils.isEmpty(r10) == false) goto L9;
        return;
    L9:
        if (r10.length() > 500) goto L21;
        com.yy.im.module.room.callback.d r3 = this.a;
        if (r3 == null) goto L20;
        long r5 = this.j;
        UserInfoKS r0 = this.l;
        if (r0 != null) goto L15;
        String r7 = null;
    L16:
        if (r0 != null) goto L18;
        String r8 = null;
    L19:
        r3.IF(r10, r5, r7, r8);
        goto L20
    L18:
        r8 = r0.nick;
        goto L19
    L15:
        r7 = r0.avatar;
    L20:
        this.f.setText("");
        dd(false);
        return;
    L21:
        ToastUtils.q(getContext(), x0.k(R.string.chat_text_too_long_tips), 0);
    }

    public void Tc(com.yy.im.model.a r2) {
        int r3 = this.u.indexOf(r2);
        if (r3 < 0) goto L6;
        this.u.remove(r3);
        this.d.notifyItemRemoved(r3);
        return;
    }

    public boolean Uc() {
        return false;
    }

    public void Vc() {
        this.a.OL(this.r, this);
    }

    public void Yc(com.yy.im.model.a r3) {
        if (Kc(r3.a.getTag()) < 0) goto L6;
        com.yy.base.logger.m.w("OfficialMessagePage", "the tag of message has bean added :%d", new Object[]{r3.a.getTag()});
        return;
    L6:
        this.u.add(r3);
        dd(false);
    }

    public void ad(ImMessageDBBean r5) {
        if (r5.getContentType() != 2) goto L9;
        if (Kc(r5.getTag()) < 0) goto L9;
        bd(r5);
        return;
    L9:
        if (Jc(r5.getClientSendTime()) < 0) goto L12;
        com.yy.base.logger.m.w("OfficialMessagePage", "this id of the message has bean added :%d", new Object[]{Long.valueOf(r5.getClientSendTime())});
        return;
    L12:
        this.u.add(new com.yy.im.model.a(r5));
        this.d.notifyDataSetChanged();
        dd(false);
    }

    public void bd(ImMessageDBBean r6) {
        if (r6.getContentType() == 2) goto L5;
        int r0 = Jc(r6.getClientSendTime());
    L10:
        if (r0 <= (-1)) goto L18;
        com.yy.hiyo.im.base.data.c r1 = this.u.get(r0);
        if (r1 != null) goto L14;
    L16:
        this.u.remove(r0);
        com.yy.im.model.a r2 = new com.yy.im.model.a(r6);
        this.u.add(r0, r2);
        this.d.notifyDataSetChanged();
        return;
    L14:
        if (r1.a() != r6) goto L16;
        this.d.notifyItemChanged(r0);
        return;
    L18:
        return;
    L5:
        if (r6.getToUserId() == this.j) goto L7;
        return;
    L7:
        r0 = Kc(r6.getTag());
        goto L10
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void dc(@NotNull com.yy.hiyo.emotion.base.hotemoji.a r1) {
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void e1(com.yy.im.module.room.data.a r1) {
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void e7() {
        this.f.getEmoticonHandler().g();
        this.f.getEmoticonHandler().f();
        this.g.setVisibility(8);
        com.yy.im.module.room.callback.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.Vu();
        return;
    }

    @Override // com.yy.hiyo.emotion.base.g.b
    public void f3(View r2) {
        if (this.t == true) goto L5;
        this.g.setVisibility(0);
    L5:
        dd(false);
    }

    public List<com.yy.hiyo.im.base.data.c> getMsgData() {
        return this.u;
    }

    public /* bridge */ /* synthetic */ int getSource() {
        return m.a(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.mvp.base.callback.a
    public LiveData<Boolean> isDestroyData() {
        return this.A;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void j0() {
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void k() {
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void kc(GifSet r2) {
        com.yy.im.module.room.callback.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.Tb(r2);
        return;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void l7(boolean r1) {
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public View me(Context r1) {
        return null;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void o(boolean r1, com.yy.appbase.service.q r2) {
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.appbase.util.n.a r0 = this.s;
        if (r0 == null) goto L5;
        com.yy.appbase.util.n.c(this, r0);
    L5:
        this.A.q(Boolean.TRUE);
    }

    @Override // com.yy.hiyo.emotion.base.g.b
    public void r5() {
    }

    @Override // com.yy.im.module.room.i
    public void r8(List<com.yy.im.model.a> r8) {
        boolean r1 = true;
        if (r8 != null) goto L5;
    L14:
        this.u.clear();
        if (r8 == null) goto L17;
        this.u.addAll(r8);
    L17:
        this.d.notifyDataSetChanged();
        if (r1 == false) goto L20;
        dd(false);
    L20:
        com.yy.base.taskexecutor.u.X(new q(this), 800);
        return;
    L5:
        if (r8.size() <= 0) goto L14;
        if (this.u.size() <= 0) goto L14;
        ImMessageDBBean r2 = r8.get(r8.size() - 1).a;
        List<com.yy.hiyo.im.base.data.c> r3 = this.u;
        ImMessageDBBean r4 = ((com.yy.im.model.a) r3.get(r3.size() - 1)).a;
        if (r2 == null) goto L14;
        if (r4 == null) goto L14;
        if (r2.getSendTime() != r4.getSendTime()) goto L14;
        r1 = false;
        goto L14
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void v4() {
        if (this.j != 15) goto L6;
        com.yy.im.module.room.utils.f.a.j();
        return;
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void w(com.yy.appbase.service.p r1) {
    }

    @Override // com.yy.im.module.room.InputLayout.m
    public void z5() {
    }
}
