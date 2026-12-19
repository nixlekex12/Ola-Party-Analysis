package com.yy.game.gamemodule.webgame;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public class o {
    private View a;
    private View b;
    private View c;
    private View d;
    private View e;
    private View f;
    private YYTextView g;
    private Runnable h;

    class a implements View.OnClickListener {
        final /* synthetic */ com.yy.game.gamemodule.webgame.a a;
        final /* synthetic */ o b;

        a(o r1, com.yy.game.gamemodule.webgame.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (this.a != null) goto L5;
            return;
        L5:
            if (r2 != o.a(this.b)) goto L8;
            this.a.p();
            return;
        L8:
            if (r2 != o.b(this.b)) goto L10;
        L18:
            this.a.onBack();
            return;
        L10:
            if (r2 == o.c(this.b)) goto L18;
            if (r2 != o.d(this.b)) goto L16;
            this.b.g();
            return;
        L16:
            if (r2 != o.e(this.b)) goto L23;
            this.a.q();
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ o a;

        b(o r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.k("", 0);
        }
    }

    public o(Context r3, ViewGroup r4, com.yy.game.gamemodule.webgame.a r5) {
        View r6 = LayoutInflater.from(r3).inflate(R.layout.layout_webgame_topbar, r4, true);
        this.a = r6;
        this.b = r6.findViewById(R.id.iv_left_back);
        this.c = this.a.findViewById(R.id.iv_right_close);
        this.e = this.a.findViewById(R.id.iv_shortcut);
        this.d = this.a.findViewById(R.id.iv_more);
        this.f = this.a.findViewById(R.id.iv_tip_angle);
        this.g = (YYTextView) this.a.findViewById(R.id.tv_tip_content);
        a r7 = new a(this, r5);
        this.b.setOnClickListener(r7);
        this.c.setOnClickListener(r7);
        this.e.setOnClickListener(r7);
        this.d.setOnClickListener(r7);
        this.g.setOnClickListener(r7);
        this.b.setVisibility(8);
        this.d.setVisibility(8);
    }

    static /* synthetic */ View a(o r0) {
        return r0.d;
    }

    static /* synthetic */ View b(o r0) {
        return r0.b;
    }

    static /* synthetic */ View c(o r0) {
        return r0.c;
    }

    static /* synthetic */ YYTextView d(o r0) {
        return r0.g;
    }

    static /* synthetic */ View e(o r0) {
        return r0.e;
    }

    public void f() {
        View r0 = this.c;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    public void g() {
        k("", 0);
    }

    public void h(boolean r2) {
        View r0 = this.d;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }

    public void i(boolean r2) {
        View r0 = this.e;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }

    public void j(boolean r4, int r5) {
        int r0 = 8;
        if (r4 == false) goto L15;
        View r6 = this.b;
        if (r6 == null) goto L10;
        if (r5 != 0) goto L8;
        int r2 = 0;
    L9:
        r6.setVisibility(r2);
        goto L10
    L8:
        r2 = 8;
    L10:
        View r7 = this.c;
        if (r7 != null) goto L13;
        return;
    L13:
        if (r5 != 1) goto L20;
        r0 = 0;
    L20:
        r7.setVisibility(r0);
        return;
    L15:
        View r8 = this.b;
        if (r8 == null) goto L18;
        r8.setVisibility(8);
    L18:
        r7 = this.c;
        if (r7 != null) goto L20;
    }

    public void k(String r3, long r4) {
        if (p1.E(r3) == false) goto L8;
        this.g.setVisibility(8);
        this.f.setVisibility(8);
        Runnable r5 = this.h;
        if (r5 == null) goto L20;
        u.Y(r5);
        return;
    L20:
        return;
    L8:
        if (this.g.getText() == null) goto L10;
        String r0 = this.g.getText().toString();
    L12:
        if (p1.k(r0, r3) == true) goto L22;
        this.g.setText(r3);
        this.g.setVisibility(0);
        this.f.setVisibility(0);
        if (r4 > 0) goto L16;
        return;
    L16:
        if (this.h != null) goto L18;
        this.h = new b(this);
    L18:
        u.Y(this.h);
        u.X(this.h, r4);
        return;
    L22:
        return;
    L10:
        r0 = "";
        goto L12
    }
}
