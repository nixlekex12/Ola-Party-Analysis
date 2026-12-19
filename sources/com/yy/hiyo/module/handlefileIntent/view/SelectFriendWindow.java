package com.yy.hiyo.module.handlefileIntent.view;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.module.handlefileIntent.common.IndexBar;
import com.yy.hiyo.module.handlefileIntent.f;
import com.yy.hiyo.module.handlefileIntent.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class SelectFriendWindow extends DefaultWindow implements com.yy.hiyo.module.handlefileIntent.c {
    private SimpleTitleBar a;
    private RecyclerView b;
    private LinearLayoutManager c;
    private LinkedHashMap<Integer, String> d;
    private ArrayList<o> f;
    private com.yy.hiyo.module.handlefileIntent.a g;
    private PopupWindow h;
    private View i;
    private com.yy.hiyo.module.handlefileIntent.b j;
    private LoadingStatusLayout k;
    private com.yy.hiyo.module.handlefileIntent.view.a l;
    private boolean m;

    class a implements IndexBar.b {
        final /* synthetic */ String a;
        final /* synthetic */ SelectFriendWindow b;

        a(SelectFriendWindow r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.module.handlefileIntent.common.IndexBar.b
        public void a(String r4) {
            SelectFriendWindow.xc(this.b, r4);
            if (p1.n(r4, "*") == false) goto L5;
            r4 = this.a;
        L5:
            Iterator r0 = SelectFriendWindow.Ac(this.b).keySet().iterator();
        L7:
            if (r0.hasNext() == false) goto L15;
            Integer r1 = (Integer) r0.next();
            if (p1.n((String) SelectFriendWindow.Ac(this.b).get(r1), r4) == false) goto L7;
            SelectFriendWindow.Bc(this.b).scrollToPositionWithOffset(r1.intValue(), 0);
            return;
        }

        @Override // com.yy.hiyo.module.handlefileIntent.common.IndexBar.b
        public void b(String r2) {
            SelectFriendWindow.xc(this.b, r2);
        }

        @Override // com.yy.hiyo.module.handlefileIntent.common.IndexBar.b
        public void c(String r1) {
            SelectFriendWindow.Cc(this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ SelectFriendWindow a;

        b(SelectFriendWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            SelectFriendWindow.Ec(this.a).showAtLocation(((Activity) this.a.getContext()).getWindow().getDecorView().findViewById(R.id.content), 17, 0, 0);
        }
    }

    public SelectFriendWindow(Context r1, g0 r2, String r3) {
        super(r1, r2, r3);
        this.d = new LinkedHashMap();
        this.m = false;
        init();
    }

    static /* synthetic */ LinkedHashMap Ac(SelectFriendWindow r0) {
        return r0.d;
    }

    static /* synthetic */ LinearLayoutManager Bc(SelectFriendWindow r0) {
        return r0.c;
    }

    static /* synthetic */ void Cc(SelectFriendWindow r0) {
        r0.Ic();
    }

    static /* synthetic */ PopupWindow Ec(SelectFriendWindow r0) {
        return r0.h;
    }

    private void Fc(int r2, String r3) {
        this.d.put(Integer.valueOf(r2), r3);
    }

    private void Ic() {
        this.h.dismiss();
    }

    private void Jc() {
        com.yy.hiyo.module.handlefileIntent.a r0 = new com.yy.hiyo.module.handlefileIntent.a(LayoutInflater.from(getContext()), this.f);
        this.g = r0;
        r0.t(new c(this));
    }

    private void Kc() {
        View r0 = LayoutInflater.from(getContext()).inflate(com.live.party.R.layout.handle_image_friends_list, null);
        RecyclerView r1 = (RecyclerView) r0.findViewById(com.live.party.R.id.share_add_contact_recyclerview);
        this.b = r1;
        LinearLayoutManager r2 = new LinearLayoutManager(getContext());
        this.c = r2;
        r1.setLayoutManager(r2);
        this.b.addItemDecoration(new i(getContext(), 1));
        IndexBar r3 = (IndexBar) r0.findViewById(com.live.party.R.id.share_add_contact_sidebar);
        r3.setNavigators(new ArrayList(this.d.values()));
        String r4 = x0.k(com.live.party.R.string.select_recently_chat_friend);
        if (this.d.size() > 0) goto L5;
    L7:
        this.b.addItemDecoration(new com.yy.hiyo.module.handlefileIntent.common.b(getContext(), this.d));
        Jc();
        this.b.setAdapter(this.g);
        r3.setOnTouchingLetterChangedListener(new a(this, r4));
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(-1, -1);
        r5.topMargin = w0.d(48.0f);
        getBarLayer().addView(r0, r5);
        return;
    L5:
        if (p1.n(this.d.get(0), "*") == false) goto L7;
        this.m = true;
        this.d.put(0, r4);
        goto L7
    }

    private static /* synthetic */ void Mc(View r2) {
        v.r().e(f.b, Boolean.TRUE);
    }

    private /* synthetic */ void Nc(o r2) {
        com.yy.hiyo.module.handlefileIntent.b r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.c() == false) goto L7;
        this.j.b(r2);
        return;
    L7:
        this.j.a(r2);
    }

    private void Oc() {
        this.d.clear();
        if (this.f.size() != 0) goto L5;
        return;
    L5:
        Fc(0, this.f.get(0).c());
        int r0 = 1;
    L7:
        if (r0 >= this.f.size()) goto L12;
        if (this.f.get(r0 - 1).c().equalsIgnoreCase(this.f.get(r0).c()) == true) goto L11;
        Fc(r0, this.f.get(r0).c());
    L11:
        r0 = r0 + 1;
        goto L7
    }

    private void Sc(String r5) {
        if (this.h != null) goto L5;
        this.i = LayoutInflater.from(getContext()).inflate(com.live.party.R.layout.dialog_letter_hint, null);
        PopupWindow r0 = new PopupWindow(this.i, -2, -2, false);
        this.h = r0;
        r0.setOutsideTouchable(true);
    L5:
        ((TextView) this.i.findViewById(com.live.party.R.id.dialog_letter_hint_textview)).setText(r5);
        ((Activity) getContext()).getWindow().getDecorView().post(new b(this));
    }

    private void init() {
        setBackgroundColor(getResources().getColor(com.live.party.R.color.common_widget_bg));
        SimpleTitleBar r0 = new SimpleTitleBar(getContext());
        this.a = r0;
        r0.setLeftTitle(x0.k(com.live.party.R.string.select_a_friend));
        this.a.C3(com.live.party.R.drawable.icon_nav_back, new com.yy.hiyo.module.handlefileIntent.view.b());
        getBarLayer().addView(this.a, new FrameLayout.LayoutParams(-1, w0.d(48.0f)));
        this.k = new LoadingStatusLayout(getContext());
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, -1);
        r1.gravity = 17;
        getBarLayer().addView(this.k, r1);
    }

    public static /* synthetic */ void uc(SelectFriendWindow r0, o r1) {
        r0.Nc(r1);
    }

    public static /* synthetic */ void wc(View r0) {
        Mc(r0);
    }

    static /* synthetic */ void xc(SelectFriendWindow r0, String r1) {
        r0.Sc(r1);
    }

    @Override // com.yy.hiyo.module.handlefileIntent.c
    public Context getContextD() {
        return getContext();
    }

    @Override // com.yy.hiyo.module.handlefileIntent.c
    public void h5(ArrayList<o> r3) {
        if (this.k == null) goto L5;
        getBarLayer().removeView(this.k);
        this.k = null;
    L5:
        this.f = r3;
        if (r3 != null) goto L8;
    L11:
        this.l = new com.yy.hiyo.module.handlefileIntent.view.a(getContext());
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-1, -1);
        r4.gravity = 1;
        r4.topMargin = w0.d(58.0f);
        getBarLayer().addView(this.l, r4);
    L12:
        com.yy.hiyo.camera.base.c.a.j();
        return;
    L8:
        if (r3.size() == 0) goto L11;
        Oc();
        Kc();
        goto L12
    }

    public void setPresenter(com.yy.framework.core.mvp.a r1) {
        this.j = (com.yy.hiyo.module.handlefileIntent.b) r1;
    }
}
