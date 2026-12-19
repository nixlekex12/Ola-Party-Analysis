package com.yy.hiyo.im.session.chatpanel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.appbase.ui.panel.IPanelView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.im.session.databinding.m;
import com.yy.hiyo.im.session.interfaces.g;
import com.yy.hiyo.im.session.interfaces.h;
import com.yy.hiyo.im.session.model.ChannelEntranceSession;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.model.e0;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends YYLinearLayout implements IPanelView, g, h {
    private final m a;
    private final b b;
    private final com.yy.appbase.ui.panel.b c;

    public d(@NotNull Context r9, com.yy.appbase.ui.panel.b r10, @NotNull t<List<ChatSession>> r11) {
        super(r9);
        setBackgroundResource(R.drawable.bg_ffffff_top_10dp);
        setOrientation(1);
        this.c = r10;
        m r12 = m.b(LayoutInflater.from(r9), this);
        this.a = r12;
        b r7 = new b(r9, r12.b, this, r11, this, 0);
        this.b = r7;
        r12.b.addView(r7.getRoot(), new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.yy.hiyo.im.session.interfaces.g
    public void T3(@Nullable View r3, @Nullable Object r4, int r5) {
        if ((r4 instanceof e0) == false) goto L6;
        e0 r6 = (e0) r4;
        this.c.J3(r6.Q0());
        c.d(r6);
        return;
    L6:
        if ((r4 instanceof ChannelEntranceSession) == false) goto L10;
        this.c.U1(((ChannelEntranceSession) r4).getSessionId());
        return;
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    public boolean Y6() {
        return false;
    }

    @NonNull
    public com.yy.appbase.ui.panel.b getController() {
        return this.c;
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    @NonNull
    public IPanelView.Type getType() {
        return IPanelView.Type.SESSION;
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    public void onDetach() {
        this.b.i1();
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    public void onHide() {
        this.b.f();
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    public void onShow() {
        this.b.g();
    }
}
