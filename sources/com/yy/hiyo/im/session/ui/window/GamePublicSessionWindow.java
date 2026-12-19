package com.yy.hiyo.im.session.ui.window;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.model.r;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class GamePublicSessionWindow extends DefaultWindow {
    private com.yy.hiyo.im.session.ui.component.o a;
    private t<List<ChatSession>> b;
    private YYFrameLayout c;
    private SimpleTitleBar d;
    private ChatSession f;
    private u<List<ChatSession>> g;

    class a implements View.OnClickListener {
        final /* synthetic */ g0 a;
        final /* synthetic */ GamePublicSessionWindow b;

        a(GamePublicSessionWindow r1, g0 r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            g0 r3 = this.a;
            if (r3 == null) goto L6;
            r3.onWindowExitEvent(true);
            return;
        }
    }

    class b implements u<List<ChatSession>> {
        final /* synthetic */ GamePublicSessionWindow a;

        b(GamePublicSessionWindow r1) {
            this.a = r1;
        }

        public void a(@Nullable List<ChatSession> r2) {
            if (GamePublicSessionWindow.uc(this.a) != null) goto L5;
            return;
        L5:
            GamePublicSessionWindow.uc(this.a).removeAllViews();
            if (r2 != null) goto L8;
            return;
        L8:
            if (r2.isEmpty() == true) goto L13;
            GamePublicSessionWindow.uc(this.a).addView(GamePublicSessionWindow.wc(this.a).getRoot());
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable List<ChatSession> r1) {
            a(r1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GamePublicSessionWindow(Context r9, g0 r10, com.yy.hiyo.im.session.interfaces.g r11, t<List<ChatSession>> r12, ChatSession r13, com.yy.hiyo.im.session.interfaces.h r14) {
        super(r9, r10, "GamePublicSession");
        this.g = new b(this);
        LayoutInflater.from(r9).inflate(R.layout.im_stranger_session_window, getBaseLayer());
        SimpleTitleBar r0 = (SimpleTitleBar) findViewById(R.id.stb);
        this.d = r0;
        r0.C3(R.drawable.icon_nav_back, new a(this, r10));
        this.f = r13;
        this.d.setLeftTitle(x0.k(R.string.im_game_entrance_session));
        this.b = r12;
        YYFrameLayout r2 = (YYFrameLayout) findViewById(R.id.fl_container);
        this.c = r2;
        this.a = new com.yy.hiyo.im.session.ui.component.o(r9, r2, r11, this.b, r14, ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).M(1), 1);
        this.b.j((androidx.lifecycle.n) r9, this.g);
    }

    static /* synthetic */ YYFrameLayout uc(GamePublicSessionWindow r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.hiyo.im.session.ui.component.o wc(GamePublicSessionWindow r0) {
        return r0.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.d;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        com.yy.hiyo.im.session.ui.component.o r0 = this.a;
        if (r0 == null) goto L6;
        r0.i3();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        t<List<ChatSession>> r0 = this.b;
        if (r0 == null) goto L5;
        r0.o(this.g);
        this.b = null;
    L5:
        com.yy.hiyo.im.session.ui.component.o r1 = this.a;
        if (r1 == null) goto L8;
        r1.i1();
    L8:
        this.c = null;
        if ((this.f instanceof r) == false) goto L12;
        v.r().a(com.yy.framework.core.d.MSG_CLEAR_AUTO_DOWNLOAD_GAMEID);
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
    }
}
