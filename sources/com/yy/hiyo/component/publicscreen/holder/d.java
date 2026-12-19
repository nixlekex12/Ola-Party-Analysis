package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.component.base.util.PrivilegeHelper;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import java.io.File;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d<ItemMsg extends BaseImMsg> extends RecyclerView.a0 {
    private ItemMsg b;
    private com.yy.hiyo.channel.component.textgroup.protocol.a c;

    @Nullable
    protected com.yy.hiyo.component.publicscreen.callback.e d;
    protected com.yy.hiyo.component.publicscreen.theme.c f;
    protected com.yy.hiyo.component.publicscreen.theme.e g;
    protected Map<String, Object> h;
    protected boolean i;
    protected int j;
    protected androidx.lifecycle.n k;
    protected boolean l;
    protected int m;
    private View.OnLongClickListener n;
    private BaseImMsg.b o;
    private long p;
    protected final com.yy.base.event.kvo.helper.a q;

    class a implements View.OnLongClickListener {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View r2) {
            if (this.a.d == null) goto L6;
            Message r3 = Message.obtain();
            r3.what = com.yy.hiyo.channel.base.bean.a.i;
            r3.obj = d.v(this.a);
            r3.arg1 = this.a.getAdapterPosition();
            this.a.d.b(r3);
            return true;
        L6:
            return false;
        }
    }

    class b implements BaseImMsg.b {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg.b
        public void a(Message r2) {
            com.yy.hiyo.component.publicscreen.callback.e r0 = this.a.d;
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg.b
        public void b(long r7, BaseImMsg r9) {
            if (this.a.d == null) goto L12;
            Message r0 = Message.obtain();
            r0.what = com.yy.hiyo.channel.base.bean.a.k;
            com.yy.base.logger.m.l("AbsMsgItemHolder", "type:%d robotInfo:%s", new Object[]{Integer.valueOf(r9.getRobotMsgType()), r9.getChannelRobotInfo()});
            if (r9.getRobotMsgType() == 2) goto L7;
        L9:
            Object r8 = Long.valueOf(r7);
        L10:
            r0.obj = r8;
            this.a.d.b(r0);
            return;
        L7:
            if (r9.getChannelRobotInfo() == null) goto L9;
            r0.arg1 = 1;
            r8 = r9.getChannelRobotInfo();
            goto L10
        }
    }

    class c implements com.yy.hiyo.component.publicscreen.theme.e.a {
        final /* synthetic */ d a;

        class a implements com.bumptech.glide.request.h<File> {
            final /* synthetic */ com.yy.hiyo.component.publicscreen.theme.h a;
            final /* synthetic */ long b;
            final /* synthetic */ String c;
            final /* synthetic */ c d;

            a(c r1, com.yy.hiyo.component.publicscreen.theme.h r2, long r3, String r5) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
            }

            public boolean a(File r1, Object r2, com.bumptech.glide.request.target.k<File> r3, DataSource r4, boolean r5, com.bumptech.glide.load.engine.s r6) {
                return d.y(this.d.a, this.b, r1);
            }

            @Override // com.bumptech.glide.request.h
            public /* bridge */ /* synthetic */ boolean c(File r1, Object r2, com.bumptech.glide.request.target.k<File> r3, DataSource r4, boolean r5, com.bumptech.glide.load.engine.s r6) {
                return a(r1, r2, r3, r4, r5, r6);
            }

            @Override // com.bumptech.glide.request.h
            public boolean f(@org.jetbrains.annotations.Nullable GlideException r1, Object r2, com.bumptech.glide.request.target.k<File> r3, boolean r4) {
                d.x(this.d.a, this.a);
                com.yy.base.logger.m.d("AbsMsgItemHolder", "onLoadFailed uid:%d, mCutUId:%d, error: %s", new Object[]{Long.valueOf(this.b), Long.valueOf(d.w(this.d.a)), this.c});
                return true;
            }

            @Override // com.bumptech.glide.request.h
            public /* synthetic */ boolean j(File r1, Object r2, com.bumptech.glide.request.target.k<File> r3, DataSource r4, boolean r5) {
                return com.bumptech.glide.request.g.a(this, r1, r2, r3, r4, r5);
            }
        }

        c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.component.publicscreen.theme.e.a
        public boolean a(@org.jetbrains.annotations.Nullable com.yy.hiyo.component.publicscreen.theme.h r10) {
            long r4 = d.w(this.a);
            if (com.yy.base.g.f == false) goto L6;
            com.yy.base.logger.m.l("AbsMsgItemHolder", "intercept theme, uid:%d", new Object[]{Long.valueOf(r4)});
        L6:
            if (ChannelDefine.a(this.a.j) == false) goto L9;
            return false;
        L9:
            if (r4 <= 0) goto L23;
            com.yy.hiyo.wallet.base.privilege.bean.a r0 = PrivilegeHelper.a.c(r4);
            if (r0 != null) goto L13;
        L21:
            d.x(this.a, r10);
        L22:
            return true;
        L13:
            if (ChannelDefine.b(this.a.j) == true) goto L21;
            if ((this.a instanceof y0) == true) goto L21;
            if (com.yy.base.utils.p1.E(r0.b()) == false) goto L19;
            String r1 = r0.c();
        L20:
            String r6 = r1;
            com.bumptech.glide.h<File> r2 = com.bumptech.glide.c.y(this.a.itemView).p();
            r2.J0(r6);
            r2.F0(new a(this, r10, r4, r6));
            r2.N0();
            goto L22
        L19:
            r1 = r0.b();
            goto L20
        L23:
            return false;
        }
    }

    public d(@NonNull View r2, boolean r3) {
        this(r2, r3, -1);
    }

    public d(@NonNull View r2, boolean r3, int r4) {
        super(r2);
        this.m = -1;
        this.n = new a(this);
        this.o = new b(this);
        this.q = new com.yy.base.event.kvo.helper.a(this);
        this.i = r3;
        this.m = r4;
        KeyEvent.Callback r5 = r2.findViewById(R.id.channel_msg_item_status_view);
        if ((r5 instanceof com.yy.hiyo.channel.component.textgroup.protocol.a) == false) goto L6;
        this.c = (com.yy.hiyo.channel.component.textgroup.protocol.a) r5;
        return;
    }

    private /* synthetic */ Unit J() {
        if (this.l == false) goto L13;
        return null;
    L13:
        destroy();     // Catch: Throwable -> L7
    L11:
        return null;
    L7:
        th = move-exception;
        if (com.yy.base.utils.g.e() == true) goto L12;
        com.yy.base.logger.m.e("AbsMsgItemHolder", th);
        goto L11
    L12:
        throw th;
    }

    private /* synthetic */ void K(long r4, Drawable r6) {
        if (r4 == this.p) goto L5;
        return;
    L5:
        ((View) this.g).setBackground(r6);
        if ((r6 instanceof NinePatchDrawable) == false) goto L9;
        U();
        return;
    }

    private /* synthetic */ void L(File r3, final long r4) {
        final Drawable r5 = PrivilegeHelper.a.f(r3, this.itemView.getResources());
        if (r5 != null) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.component.publicscreen.holder.c(this, r4, r5));
    }

    private void X(@org.jetbrains.annotations.Nullable com.yy.hiyo.component.publicscreen.theme.h r4) {
        if (r4 == null) goto L24;
        com.yy.hiyo.component.publicscreen.theme.e r0 = this.g;
        if (r0 != null) goto L6;
        return;
    L6:
        if ((r0 instanceof YYThemeTextView) == false) goto L16;
        int r1 = r4.b().intValue();
        if (r1 == 0) goto L10;
        ((YYThemeTextView) this.g).setTextColor(com.yy.base.utils.x0.b(r1));
    L10:
        Integer r2 = r4.d();
        if (this.i == true) goto L16;
        if (r2 == null) goto L16;
        if (r2.intValue() == 0) goto L16;
        ((YYThemeTextView) this.g).setTextColor(com.yy.base.utils.x0.b(r2.intValue()));
    L16:
        View r3 = (View) this.g;
        if (this.j == 1) goto L21;
        Drawable r5 = r4.a();
    L19:
        r3.setBackground(r5);
        return;
    L21:
        if (this.i == false) goto L23;
        r5 = H(r4);
        goto L19
    L23:
        r5 = C(r4);
        goto L19
    }

    private boolean Y(final long r6, final File r8) {
    L8:
        e = move-exception;
        com.yy.base.logger.m.c("AbsMsgItemHolder", "load ChatBubble fail", e, new Object[0]);
        e.printStackTrace();
    L10:
        return false;
    L4:
        if (r6 != this.p) goto L6;
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.component.publicscreen.holder.b(this, r8, r6));     // Catch: Exception -> L8
    L11:
        goto L10
    L6:
        com.yy.base.logger.m.d("AbsMsgItemHolder", "uid not equal!!!,a:%d, b:%d", new Object[]{Long.valueOf(r6), Long.valueOf(this.p)});     // Catch: Exception -> L8
        goto L11
    }

    private void a0(View r5, com.yy.hiyo.component.publicscreen.theme.c r6) {
        boolean r0 = true;
        int r1 = 0;
        if (r5 == 0) goto L21;
        if (r6 == null) goto L21;
        if ((r5 instanceof com.yy.hiyo.component.publicscreen.theme.e) == false) goto L10;
        com.yy.hiyo.component.publicscreen.theme.e r2 = (com.yy.hiyo.component.publicscreen.theme.e) r5;
        r2.X1(r6.d(r2.getThemePackageKey()));
    L10:
        if ((r6 instanceof com.yy.hiyo.component.publicscreen.theme.d) == true) goto L12;
    L15:
        b0(r6, r0);
        if ((r5 instanceof ViewGroup) == false) goto L20;
    L17:
        ViewGroup r3 = (ViewGroup) r5;
        if (r1 >= r3.getChildCount()) goto L24;
        a0(r3.getChildAt(r1), r6);
        r1 = r1 + 1;
        goto L17
    L24:
        return;
    L20:
        return;
    L12:
        if (((com.yy.hiyo.component.publicscreen.theme.d) r6).b() == true) goto L15;
        r0 = false;
    L21:
        com.yy.base.logger.m.d("AbsMsgItemHolder", "updateTheme error, v:%s, theme:%s", new Object[]{r5, r6});
    }

    private void c0(com.yy.hiyo.component.publicscreen.theme.c r2) {
        if ((r2 instanceof com.yy.hiyo.component.publicscreen.theme.b) == false) goto L6;
        d0(r2, r2 instanceof com.yy.hiyo.component.publicscreen.theme.d);
        return;
    }

    public static /* synthetic */ void s(d r0, long r1, Drawable r3) {
        r0.K(r1, r3);
    }

    public static /* synthetic */ Unit t(d r0) {
        return r0.J();
    }

    public static /* synthetic */ void u(d r0, File r1, long r2) {
        r0.L(r1, r2);
    }

    static /* synthetic */ BaseImMsg v(d r0) {
        return r0.b;
    }

    static /* synthetic */ long w(d r2) {
        return r2.p;
    }

    static /* synthetic */ void x(d r0, com.yy.hiyo.component.publicscreen.theme.h r1) {
        r0.X(r1);
    }

    static /* synthetic */ boolean y(d r0, long r1, File r3) {
        return r0.Y(r1, r3);
    }

    public void A(ItemMsg r4, int r5) {
        BaseImMsg r6 = E();
        int r1 = 0;
        boolean r2 = true;
        if (r6 == null) goto L7;
        if (r4 == null) goto L6;
        if (r4 == r6) goto L7;
    L6:
        this.q.b(RemoteMessageConst.MessageBody.MSG);
    L10:
        P(r4);
        if (r4 != null) goto L13;
        return;
    L13:
        Z();
        if (r2 == false) goto L16;
        this.q.e(RemoteMessageConst.MessageBody.MSG, r4);
    L16:
        View[] r7 = F();
        if (r7 != null) goto L19;
    L26:
        r4.setIFuncBridge(this.o);
        com.yy.hiyo.component.publicscreen.theme.c r8 = this.f;
        if (r8 == null) goto L30;
        a0(this.itemView, r8);
        c0(this.f);
    L30:
        if (I() == false) goto L36;
        z();
        return;
    L36:
        return;
    L19:
        if (r7.length <= 0) goto L26;
    L21:
        if (r1 >= r7.length) goto L26;
        View r0 = r7[r1];
        if (r0 == null) goto L25;
        r0.setOnLongClickListener(this.n);
    L25:
        r1 = r1 + 1;
    L7:
        if (r6 == null) goto L10;
        r2 = false;
        goto L10
    }

    public void B(ItemMsg r1, ItemMsg r2, int r3) {
        A(r1, r3);
    }

    protected Drawable C(com.yy.hiyo.component.publicscreen.theme.h r1) {
        return r1.a();
    }

    protected long D() {
        return this.p;
    }

    public ItemMsg E() {
        return this.b;
    }

    protected View[] F() {
        return null;
    }

    public com.yy.hiyo.channel.component.textgroup.protocol.a G() {
        return this.c;
    }

    protected Drawable H(com.yy.hiyo.component.publicscreen.theme.h r1) {
        return r1.e();
    }

    protected boolean I() {
        com.yy.hiyo.component.publicscreen.callback.e r0 = this.d;
        if (r0 == null) goto L8;
        Object r1 = r0.c("singleLineMode", new Object[]{new Object()});
        if ((r1 instanceof Boolean) == false) goto L8;
        return ((Boolean) r1).booleanValue();
    L8:
        return false;
    }

    public void M() {
    }

    public void N() {
    }

    public void O() {
    }

    public void P(ItemMsg r1) {
        this.b = r1;
    }

    public void Q(Map<String, Object> r1) {
        this.h = r1;
    }

    public void R(long r1) {
        this.p = r1;
    }

    public void S(androidx.lifecycle.n r1) {
        this.k = r1;
    }

    public void T(com.yy.hiyo.component.publicscreen.callback.e r2) {
        if (this.d == null) goto L5;
        return;
    L5:
        this.d = r2;
    }

    protected void U() {
        ((View) this.g).setPadding(0, 0, 0, 0);
    }

    public void V(com.yy.hiyo.component.publicscreen.theme.c r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2 == this.f) goto L6;
    L8:
        this.f = r2;
        a0(this.itemView, r2);
        c0(this.f);
        return;
    L6:
        if (r2.c() == true) goto L8;
    }

    public void W() {
        com.yy.hiyo.component.publicscreen.callback.e r0 = this.d;
        if (r0 == null) goto L7;
        Object r1 = r0.c("pluginMode", new Object[0]);
        if ((r1 instanceof Integer) == false) goto L7;
        this.j = ((Integer) r1).intValue();
    L7:
        KeyEvent.Callback r2 = null;
        if (this.j != 1) goto L10;
        r2 = this.itemView.findViewWithTag("basic_background_tag");
    L10:
        if (r2 != null) goto L12;
        r2 = this.itemView.findViewById(R.id.channel_msg_content);
    L12:
        if (r2 != null) goto L14;
        return;
    L14:
        if ((r2 instanceof com.yy.hiyo.component.publicscreen.theme.e) == false) goto L18;
        com.yy.hiyo.component.publicscreen.theme.e r3 = (com.yy.hiyo.component.publicscreen.theme.e) r2;
        this.g = r3;
        r3.setThemeInterceptor(new c(this));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Z() {
        BaseImMsg r0 = E();
        com.yy.hiyo.channel.component.textgroup.protocol.a r1 = G();
        if (r1 != 0) goto L6;
        return;
    L6:
        if (r0.getMsgState() != 1) goto L12;
        if ((r1 instanceof View) == false) goto L10;
        ((View) r1).setVisibility(8);
    L10:
        r1.I6(r0);
        return;
    L12:
        if (r0.getMsgState() != 0) goto L18;
        if ((r1 instanceof View) == false) goto L16;
        ((View) r1).setVisibility(0);
    L16:
        r1.n6(r0);
        return;
    L18:
        if (r0.getMsgState() == 2) goto L20;
        return;
    L20:
        if ((r1 instanceof View) == false) goto L22;
        ((View) r1).setVisibility(0);
    L22:
        r1.f6(r0);
    }

    protected void b0(com.yy.hiyo.component.publicscreen.theme.c r1, boolean r2) {
    }

    protected void d0(com.yy.hiyo.component.publicscreen.theme.c r1, boolean r2) {
    }

    public void destroy() {
        this.d = null;
        this.l = true;
    }

    protected void finalize() throws Throwable {
        if (this.l == false) goto L5;
        return;
    L5:
        com.yy.hiyo.mvp.base.a.d(new com.yy.hiyo.component.publicscreen.holder.a(this));
        super.finalize();
    }

    @KvoMethodAnnotation(name = "msgState", sourceClass = BaseImMsg.class, thread = 1)
    public void updateState(com.yy.base.event.kvo.b r1) {
        Z();
    }

    protected void z() {
    }
}
