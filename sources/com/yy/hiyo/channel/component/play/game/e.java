package com.yy.hiyo.channel.component.play.game;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class e extends YYConstraintLayout implements c {
    private b d;
    private RecyclerView f;
    private View g;
    private f h;
    private final boolean i;

    class a extends GridLayoutManager.b {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r3) {
            if (e.s3(this.a) == null) goto L10;
            GameInfo r4 = e.s3(this.a).s(r3);
            if (r4 != null) goto L7;
            return 1;
        L7:
            if (r4.getGameType() != (-3)) goto L12;
            return 4;
        L12:
            return 1;
        L10:
            return 1;
        }
    }

    public e(Context r1, boolean r2) {
        super(r1);
        this.i = r2;
        t3(r1);
    }

    public static /* synthetic */ void r3(e r0, View r1) {
        r0.u3(r1);
    }

    static /* synthetic */ f s3(e r0) {
        return r0.h;
    }

    private void t3(Context r3) {
        View.inflate(getContext(), R.layout.voice_room_game_list_panel_channel, this);
        this.f = (RecyclerView) findViewById(R.id.game_list_view);
        this.g = findViewById(R.id.panel_shade);
        GridLayoutManager r0 = new GridLayoutManager(r3, 4);
        r0.t(new a(this));
        this.f.setLayoutManager(r0);
        this.f.addItemDecoration(new com.yy.hiyo.channel.component.play.common.a(w0.d(8.0f)));
        f r4 = new f();
        this.h = r4;
        this.f.setAdapter(r4);
        setOnClickListener(new d(this));
    }

    private /* synthetic */ void u3(View r1) {
        b r2 = this.d;
        if (r2 == null) goto L6;
        r2.j();
        return;
    }

    public View getPanel() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setModel(int r2) {
        if (r2 != 1) goto L6;
        setBackgroundColor(-1);
        this.g.setVisibility(8);
        int r3 = i.e("#999999");
        this.h.u(r3);
        return;
    L6:
        if (this.i == false) goto L8;
        String r4 = "#fc1e1e26";
    L9:
        setBackgroundColor(i.e(r4));
        this.g.setVisibility(0);
        this.h.u(x0.b(R.color.color_80ffffff));
        return;
    L8:
        r4 = "#e6272735";
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.play.game.c
    public void setOnItemClick(com.yy.hiyo.channel.base.play.game.b r2) {
        this.h.w(r2);
    }

    @Override // com.yy.hiyo.channel.component.play.game.c
    public void setPluginGameList(List<GameInfo> r2) {
        f r0 = this.h;
        if (r0 == null) goto L6;
        r0.setData(r2);
        return;
    }

    public void setPresenter(b r2) {
        this.d = r2;
        if (r2 == null) goto L5;
        r2.Dc(this);
    L5:
        this.h.x(((GameListPresenter) r2).e());
        b r3 = this.d;
        if (r3 != null) goto L8;
        return;
    L8:
        if (r3.z0() == false) goto L12;
        ViewGroup.LayoutParams r4 = this.f.getLayoutParams();
        r4.height = w0.d(430.0f);
        this.f.setLayoutParams(r4);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((b) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    public void v3() {
        com.yy.hiyo.channel.component.redpoint.a.a.c();
    }
}
