package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes9.dex */
public class y extends g {
    private Context k;
    private int l;

    class a implements Runnable {
        final /* synthetic */ y a;

        a(y r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("ShareMasterModel", "start load image", new Object[0]);
            y.r(this.a);
        }
    }

    class b implements n {
        final /* synthetic */ GameMasterView[] a;
        final /* synthetic */ y b;

        b(y r1, GameMasterView[] r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.share.sharetype.n
        public void a(String r3) {
            y r0 = this.b;
            r0.e = r3;
            r0.p();
            this.a[0] = null;
        }
    }

    public y(UserInfoKS r1, com.yy.appbase.service.c0 r2, com.yy.framework.core.ui.dialog.frame.h r3, int r4) {
        super(r1, r2, r3);
        this.l = r4;
    }

    static /* synthetic */ void r(y r0) {
        r0.s();
    }

    private void s() {
        GameMasterView r1 = new GameMasterView(this.k);
        GameMasterView[] r0 = {r1};
        r1.w3(R.drawable.ico_profile_page_share_bg_horizontal);
        r0[0].setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        r0[0].measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        GameMasterView r2 = r0[0];
        r2.layout(0, 0, r2.getMeasuredWidth(), r0[0].getMeasuredHeight());
        r0[0].v3(this.b, this.l, new b(this, r0));
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String h(boolean r2) {
        if (r2 == false) goto L7;
        return q(x0.k(R.string.subtitle_share_streak_win));
    L7:
        return x0.k(R.string.subtitle_share_streak_win);
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String i(boolean r4) {
        if (r4 == false) goto L7;
        return q(String.format(x0.k(R.string.title_share_streak_win), new Object[]{this.b.nick}));
    L7:
        return String.format(x0.k(R.string.title_share_streak_win), new Object[]{this.b.nick});
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected String j() {
        return c();
    }

    @Override // com.yy.hiyo.share.sharetype.g
    protected void n(Context r1) {
        this.k = r1;
        com.yy.base.taskexecutor.u.W(new a(this));
    }
}
