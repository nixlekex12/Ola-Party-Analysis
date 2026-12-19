package com.yy.game.gamemodule.teamgame.teammatch.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.game.base.teamgame.IInviteCallback;
import com.yy.hiyo.game.base.teamgame.InviteItem;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class InviteListView extends YYFrameLayout {
    private RecyclerView a;
    private com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.a b;
    private boolean c;
    private boolean d;
    private int f;

    public InviteListView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public InviteListView(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        TypedArray r6 = r3.obtainStyledAttributes(r4, new int[]{R.attr.layoutLandscape});
        this.d = r6.getBoolean(0, false);
        r6.recycle();
        if (this.d == false) goto L5;
        int r7 = R.layout.view_invite_bottom_land;
    L6:
        View.inflate(r3, r7, this);
        this.a = (RecyclerView) findViewById(R.id.rv_invite);
        return;
    L5:
        r7 = R.layout.view_invite_bottom;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setCallback(IInviteCallback r2) {
        setDatas(null);
        this.b.setCallback(r2);
    }

    public void setDatas(List<InviteItem> r6) {
        if (this.b != null) goto L5;
        this.b = new com.yy.game.gamemodule.teamgame.teammatch.ui.adapter.invite.a(this.d);
        this.a.setLayoutManager(new LinearLayoutManager(getContext(), this.d ? 1 : 0, false));
        this.a.setAdapter(this.b);
    L5:
        this.b.setDatas(r6);
    }

    public void setTotalGone(boolean r1) {
        this.c = r1;
        setVisibility(this.f);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View
    public void setVisibility(int r2) {
        this.f = r2;
        if (this.c == false) goto L5;
        r2 = 8;
    L5:
        super.setVisibility(r2);
    }
}
