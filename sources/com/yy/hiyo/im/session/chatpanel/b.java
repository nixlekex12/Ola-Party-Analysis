package com.yy.hiyo.im.session.chatpanel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.live.party.R;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.session.databinding.y0;
import com.yy.hiyo.im.session.interfaces.g;
import com.yy.hiyo.im.session.interfaces.h;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class b implements com.yy.hiyo.im.session.interfaces.c, com.yy.hiyo.im.session.ui.adapter.a.InterfaceC1964a {
    private View a;
    private PullToRefreshListView b;
    private com.yy.hiyo.im.session.ui.adapter.a c;
    private boolean d;
    private final Set<String> f;

    class a implements AdapterView.OnItemClickListener {
        final /* synthetic */ t a;
        final /* synthetic */ g b;
        final /* synthetic */ b c;

        a(b r1, t r2, g r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> r1, View r2, int r3, long r4) {
            if (r3 >= ((ListView) b.c(this.c).getRefreshableView()).getHeaderViewsCount()) goto L5;
            return;
        L5:
            int r5 = r3 - ((ListView) b.c(this.c).getRefreshableView()).getHeaderViewsCount();
            if (b.d(this.c).b.get() == false) goto L8;
            List r6 = b.d(this.c).c();
        L10:
            if (r.f(r6) == false) goto L12;
            return;
        L12:
            if (r5 >= r.t(r6)) goto L23;
            ChatSession r7 = (ChatSession) r6.get(r5);
            g r8 = this.b;
            if (r8 == null) goto L24;
            r8.T3(r2, r7, r5);
            r7.d0(false);
            if ((r7 instanceof com.yy.hiyo.im.session.model.r) == true) goto L18;
            r7.x0(0);
        L18:
            z.i().l(y.a(com.yy.hiyo.im.session.constant.b.b));
            if ((r7 instanceof com.yy.hiyo.im.session.model.c) == false) goto L25;
            z.i().l(y.a(com.yy.appbase.notify.a.j0));
            z.i().l(y.a(com.yy.appbase.notify.a.t0));
            return;
        L25:
            return;
        L24:
            return;
        L23:
            return;
        L8:
            r6 = (List) this.a.f();
            goto L10
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public b(Context r5, ViewGroup r6, g r7, final t<List<ChatSession>> r8, final h r9, final int r10) {
        this.f = new HashSet();
        y0 r11 = (y0) androidx.databinding.g.e(LayoutInflater.from(r5), R.layout.im_session_list, r6, false);
        com.yy.hiyo.im.session.ui.adapter.a r1 = new com.yy.hiyo.im.session.ui.adapter.a(r8, ((ImModule) e.i(ImModule.class)).M(3).a());
        this.c = r1;
        r11.M(r1);
        this.a = r11.getRoot();
        this.b = r11.A;
        YYFrameLayout r0 = new YYFrameLayout(r5);
        YYImageView r2 = new YYImageView(r5);
        r2.setImageResource(R.drawable.ca_icon_content_empty);
        FrameLayout.LayoutParams r12 = new FrameLayout.LayoutParams(-2, -2);
        r12.gravity = 17;
        r0.addView(r2, r12);
        r0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        r11.A.setEmptyView(r0);
        this.b.setPullToRefreshEnabled(false);
        ((ListView) this.b.getRefreshableView()).setSelector(x0.e(R.drawable.bg_item_transparent_selector));
        ((ListView) this.b.getRefreshableView()).setOnItemClickListener(new a(this, r8, r7));
        ((ListView) this.b.getRefreshableView()).setOnItemLongClickListener(new com.yy.hiyo.im.session.chatpanel.a(this, r8, r9, r10));
        this.c.n(this);
    }

    public static /* synthetic */ boolean b(b r0, t r1, h r2, int r3, AdapterView r4, View r5, int r6, long r7) {
        return r0.e(r1, r2, r3, r4, r5, r6, r7);
    }

    static /* synthetic */ PullToRefreshListView c(b r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.im.session.ui.adapter.a d(b r0) {
        return r0.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ boolean e(t r1, h r2, int r3, AdapterView r4, View r5, int r6, long r7) {
        int r8 = r6 - ((ListView) this.b.getRefreshableView()).getHeaderViewsCount();
        List r9 = (List) r1.f();
        if (r6 >= ((ListView) this.b.getRefreshableView()).getHeaderViewsCount()) goto L5;
    L11:
        return true;
    L5:
        if (r.f(r9) == true) goto L11;
        if (r8 >= r9.size()) goto L11;
        if (r2 == null) goto L11;
        ChatSession r10 = (ChatSession) r9.get(r8);
        com.yy.hiyo.im.session.report.b.a.i(r10);
        ((ImModule) e.i(ImModule.class)).t0(r10, r5, r6, r3);
        goto L11
    }

    @Override // com.yy.hiyo.im.session.ui.adapter.a.InterfaceC1964a
    public void a(View r1, ChatSession r2, int r3) {
        if (this.d == true) goto L5;
        return;
    L5:
        if (this.f.add(r2.getSessionId()) == false) goto L9;
        c.b(r2);
        return;
    }

    public void f() {
        this.d = false;
    }

    public void g() {
        this.d = true;
        this.f.clear();
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public View getRoot() {
        return this.a;
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i1() {
        com.yy.hiyo.im.session.ui.adapter.a r0 = this.c;
        if (r0 == null) goto L6;
        r0.h();
        return;
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i3() {
        com.yy.hiyo.im.session.ui.adapter.a r0 = this.c;
        if (r0 == null) goto L6;
        r0.j();
        return;
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void setPageCallback(LiveData<Boolean> r1) {
    }
}
