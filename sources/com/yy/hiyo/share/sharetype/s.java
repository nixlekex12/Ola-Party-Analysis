package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes9.dex */
public class s extends g {
    private r k;
    private String l;

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ s b;

        a(s r1, Context r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            s.r(this.b, this.a);
        }
    }

    class b implements n {
        final /* synthetic */ s a;

        b(s r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.sharetype.n
        public void a(String r2) {
            s r0 = this.a;
            r0.e = r2;
            r0.p();
            s.s(this.a, null);
        }
    }

    public s(String r1, UserInfoKS r2, com.yy.appbase.service.c0 r3, com.yy.framework.core.ui.dialog.frame.h r4) {
        super(r2, r3, r4);
        this.l = r1;
    }

    static /* synthetic */ void r(s r0, Context r1) {
        r0.t(r1);
    }

    static /* synthetic */ r s(s r0, r r1) {
        r0.k = r1;
        return r1;
    }

    private void t(Context r4) {
        r r0 = new r(r4);
        this.k = r0;
        r0.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.k.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        r r5 = this.k;
        r5.layout(0, 0, r5.getMeasuredWidth(), this.k.getMeasuredHeight());
        this.k.Y(this.b, this.l, new b(this));
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String h(boolean r2) {
        if (r2 == false) goto L7;
        return q(x0.k(R.string.title_invite_share_pk_game_text));
    L7:
        return x0.k(R.string.title_invite_share_pk_game_text);
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String i(boolean r2) {
        if (r2 == false) goto L7;
        return q(x0.k(R.string.title_invite_share_pk_game_title));
    L7:
        return x0.k(R.string.title_invite_share_pk_game_title);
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
