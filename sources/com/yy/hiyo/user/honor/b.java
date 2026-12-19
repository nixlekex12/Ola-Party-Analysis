package com.yy.hiyo.user.honor;

import android.os.Message;
import com.live.party.R;
import com.yy.appbase.honor.HonorInfo;
import com.yy.appbase.ui.toast.h;
import com.yy.base.utils.x0;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.share.base.f;
import com.yy.hiyo.user.honor.ui.HonorShowWindow;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b extends l implements c, f {
    private HonorShowWindow a;
    private HonorInfo b;
    private com.yy.hiyo.user.honor.a c;

    class a implements com.yy.hiyo.user.honor.a.h {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.user.honor.a.h
        public void onFailed() {
            h.c(x0.k(R.string.save_to_album_failed_tips), 0);
        }

        @Override // com.yy.hiyo.user.honor.a.h
        public void onSuccess() {
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "9").p("share_channel", "8"));
            h.e(x0.k(R.string.saved_to_album_tips), 0);
        }
    }

    public b(m r1) {
        super(r1);
    }

    private void tO() {
        if (this.a != null) goto L6;
        this.a = new HonorShowWindow(this.mContext, this, "HonorShowWindow");
    L6:
        if (this.c != null) goto L8;
        this.c = new com.yy.hiyo.user.honor.a((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class));
    L8:
        this.mWindowMgr.r(this.a, false);
    }

    @Override // com.yy.hiyo.user.honor.c
    public HonorInfo II() {
        return this.b;
    }

    @Override // com.yy.hiyo.share.base.f
    public String cE() {
        return "honor_show_page";
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        if (r3.what != com.yy.framework.core.d.MSG_SHOW_HONOR_GET) goto L8;
        Object r4 = r3.obj;
        if ((r4 instanceof HonorInfo) == false) goto L9;
        this.b = (HonorInfo) r4;
        tO();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.user.honor.c
    public List<com.yy.hiyo.share.base.a> i1() {
        return ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).r0(this);
    }

    @Override // com.yy.hiyo.user.honor.c
    public void lA() {
        this.c.c(this.a.getShareView(), new a(this));
    }

    @Override // com.yy.hiyo.user.honor.c
    public void o8(int r8) {
        HonorInfo r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = 0;
        long r2 = r0.getId();
        if (r8 == 1) goto L20;
        if (r8 == 2) goto L19;
        if (r8 != 3) goto L10;
        this.c.h(r2, this.a.getShareView());
        r1 = 4;
    L21:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "1").p("page_id", "9").p("share_channel", String.valueOf(r1)));
        return;
    L10:
        if (r8 == 5) goto L17;
        if (r8 != 6) goto L13;
        this.c.j(r2);
        r1 = 7;
        goto L21
    L13:
        if (r8 != 9) goto L21;
        this.c.k(r2);
        r1 = 6;
        goto L21
    L17:
        this.c.g(r2);
        r1 = 1;
        goto L21
    L19:
        this.c.l(r2, this.a.getShareView());
        r1 = 3;
        goto L21
    L20:
        this.c.i(r2, this.a.getShareView());
        r1 = 2;
        goto L21
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (r2 != this.a) goto L6;
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r3) {
        super.onWindowShown(r3);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026535").p("function_id", "show").p("title_id", String.valueOf(this.b.getId())));
    }

    @Override // com.yy.hiyo.user.honor.c
    public void zj() {
        HonorShowWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20026535").p("function_id", "click"));
        return;
    }
}
