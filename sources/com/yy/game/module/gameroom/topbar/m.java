package com.yy.game.module.gameroom.topbar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.p0;

/* JADX INFO: loaded from: classes5.dex */
public class m extends com.yy.game.module.gameroom.topbar.e {
    private ConstraintLayout b;
    private BaseInfoView c;
    private BaseInfoView d;
    private BaseInfoView e;
    private BaseInfoView f;
    private RecycleImageView g;
    private RecycleImageView h;

    class a implements View.OnClickListener {
        final /* synthetic */ m a;

        a(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (p0.a() == false) goto L5;
            return;
        L5:
            this.a.a.t2();
            if (r2.isSelected() == false) goto L9;
            r2.setSelected(false);
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ m a;

        b(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.a.d();
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ long a;
        final /* synthetic */ m b;

        c(m r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            this.b.a.X1(this.a);
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ long a;
        final /* synthetic */ m b;

        d(m r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            this.b.a.X1(this.a);
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ long a;
        final /* synthetic */ m b;

        e(m r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            this.b.a.X1(this.a);
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ long a;
        final /* synthetic */ m b;

        f(m r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            this.b.a.X1(this.a);
        }
    }

    public m(h r1) {
        super(r1);
    }

    @Override // com.yy.game.module.gameroom.topbar.a
    public View a(Context r4) {
        if (this.b != null) goto L6;
        ConstraintLayout r5 = (ConstraintLayout) LayoutInflater.from(r4).inflate(R.layout.pk_2v2_ver_topbar, null, false);
        this.b = r5;
        this.g = (RecycleImageView) r5.findViewById(R.id.top_bar_back);
        this.h = (RecycleImageView) this.b.findViewById(R.id.top_bar_mic);
        this.e = (BaseInfoView) this.b.findViewById(R.id.game_2v2_ohter_left);
        this.f = (BaseInfoView) this.b.findViewById(R.id.game_2v2_ohter_right);
        this.c = (BaseInfoView) this.b.findViewById(R.id.game_2v2_mine_left);
        this.d = (BaseInfoView) this.b.findViewById(R.id.game_2v2_mine_right);
        this.h.setOnClickListener(new a(this));
        this.g.setOnClickListener(new b(this));
    L6:
        return this.b;
    }

    @Override // com.yy.game.module.gameroom.topbar.a
    public void d(boolean r2) {
        this.h.setActivated(r2);
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void e(UserInfoKS r4) {
        this.d.b0(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        long r0 = r4.uid;
        this.d.setOnClickListener(new d(this, r0));
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void f(UserInfoKS r4) {
        this.c.b0(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        long r0 = r4.uid;
        this.c.setOnClickListener(new c(this, r0));
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void g(boolean r1) {
        if (r1 == false) goto L4;
        this.c.V();
        return;
    L4:
        this.c.T();
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void h(boolean r1) {
        if (r1 == false) goto L4;
        this.d.V();
        return;
    L4:
        this.d.T();
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void i(UserInfoKS r4) {
        this.e.b0(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        long r0 = r4.uid;
        this.e.setOnClickListener(new e(this, r0));
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void j(boolean r1) {
        if (r1 == false) goto L4;
        this.e.V();
        return;
    L4:
        this.e.T();
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void k(UserInfoKS r4) {
        this.f.b0(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        long r0 = r4.uid;
        this.f.setOnClickListener(new f(this, r0));
    }

    @Override // com.yy.game.module.gameroom.topbar.e
    public void l(boolean r1) {
        if (r1 == false) goto L4;
        this.f.V();
        return;
    L4:
        this.f.T();
    }

    public BaseInfoView m() {
        return this.c;
    }

    public BaseInfoView n() {
        return this.d;
    }

    public BaseInfoView o() {
        return this.e;
    }

    public BaseInfoView p() {
        return this.f;
    }
}
