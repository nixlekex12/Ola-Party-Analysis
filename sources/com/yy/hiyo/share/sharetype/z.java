package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes9.dex */
public class z extends g {
    private a0 k;
    private String l;
    private long m;
    private String n;

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ z b;

        a(z r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            z.r(this.b, this.a);
        }
    }

    class b implements n {
        final /* synthetic */ z a;

        b(z r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.sharetype.n
        public void a(String r2) {
            z r0 = this.a;
            r0.e = r2;
            r0.p();
            z.s(this.a, null);
        }
    }

    public z(String r1, long r2, String r4, UserInfoKS r5, com.yy.appbase.service.c0 r6, com.yy.framework.core.ui.dialog.frame.h r7) {
        super(r5, r6, r7);
        this.l = r1;
        this.m = r2;
        this.n = r4;
    }

    static /* synthetic */ void r(z r0, Context r1) {
        r0.t(r1);
    }

    static /* synthetic */ a0 s(z r0, a0 r1) {
        r0.k = r1;
        return r1;
    }

    private void t(Context r10) {
        a0 r0 = new a0(r10);
        this.k = r0;
        r0.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.k.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        a0 r11 = this.k;
        r11.layout(0, 0, r11.getMeasuredWidth(), this.k.getMeasuredHeight());
        this.k.Y(this.b, this.l, this.m, new b(this));
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String h(boolean r2) {
        if (r2 == false) goto L7;
        return q(x0.k(R.string.title_invite_share_single_game_text));
    L7:
        return x0.k(R.string.title_invite_share_single_game_text);
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String i(boolean r4) {
        if (r4 == false) goto L7;
        return q(String.format(x0.k(R.string.title_invite_share_single_game_title), new Object[]{this.n}));
    L7:
        return String.format(x0.k(R.string.title_invite_share_single_game_title), new Object[]{this.n});
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String j() {
        return c();
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected void n(Context r2) {
        com.yy.base.taskexecutor.u.W(new a(this, r2));
    }
}
