package com.yy.hiyo.bbs.bussiness.post.postdetail;

import android.app.Activity;
import android.content.Context;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.common.a0;
import com.yy.hiyo.bbs.bussiness.post.postdetail.v2.PostDetailPageV2;

/* JADX INFO: loaded from: classes6.dex */
public class PostDetailWindow extends DefaultWindow {
    private b a;
    private c b;
    private com.yy.framework.core.ui.t c;
    private boolean d;
    private long f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View, com.yy.hiyo.bbs.bussiness.post.postdetail.b] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.ViewGroup] */
    public PostDetailWindow(Context r2, c r3, boolean r4) {
        super(r2, r3, "PostDetailWindow");
        this.b = r3;
        if (r4 == false) goto L5;
        PostDetailPageV2 r5 = new PostDetailPageV2(getContext(), getPanelLayer(), r3);
        r5.setWindowHeight(AbstractWindow.getWindowHeight());
        ?? r6 = r5;
    L6:
        getBaseLayer().addView(r6);
        this.a = r6;
        setEnableSwipeGesture(false);
        return;
    L5:
        j r7 = new j(getContext(), getPanelLayer(), r3);
        r7.setWindowHeight(AbstractWindow.getWindowHeight());
        r6 = r7;
        goto L6
    }

    private void Da() {
        b r0 = getPage();
        if (r0 == null) goto L6;
        r0.Da();
    L6:
        if (this.f <= 0) goto L13;
        if (r0 == null) goto L13;
        BasePostInfo r1 = r0.getCurPostInfo();
        if (r1 == null) goto L11;
        String r2 = r1.getToken();
    L12:
        b1.a.s(1, (int) (System.currentTimeMillis() - this.f), r0.getDetailFrom(), r2);
        goto L13
    L11:
        r2 = "";
    L13:
        this.f = 0;
    }

    private void sb() {
        b r0 = getPage();
        if (r0 == null) goto L6;
        r0.sb();
    L6:
        if (this.f != 0) goto L9;
        this.f = System.currentTimeMillis();
        return;
    }

    public void a4(int r2) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.a4(r2);
        return;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public void adjustStatusBar(Activity r2, com.yy.framework.core.ui.t r3) {
        this.c = r3;
        if ((getPage() instanceof PostDetailPageV2) == false) goto L6;
    L4:
        getPage().Y7(r3);
        return;
    L6:
        if ((getPage() instanceof j) == true) goto L4;
        super.adjustStatusBar(r2, r3);
    }

    public void e6(a0 r2) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.e6(r2);
        return;
    }

    public b getPage() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public boolean isEnableSwipeGesture() {
        return this.d;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.framework.core.t
    public void notify(y r3) {
        super.notify(r3);
        if (r3.a != com.yy.framework.core.e.e) goto L11;
        Object r4 = r3.b;
        if ((r4 instanceof Boolean) == true) goto L7;
        return;
    L7:
        if (((Boolean) r4).booleanValue() == false) goto L9;
        sb();
        return;
    L9:
        Da();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        z.i().p(com.yy.framework.core.e.e, this);
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        z.i().t(com.yy.framework.core.e.e, this);
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.f();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        getPage().onHidden();
        Da();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        getPage().onShown();
        sb();
    }

    public void uc(int r1, int r2) {
        if (r1 != 2) goto L5;
    L10:
        this.d = true;
        setSwipeLeftGesture(true);
        return;
    L5:
        if (r1 == 8) goto L10;
        if (r1 == 3) goto L10;
        this.d = false;
    }

    public void wc() {
        b r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.b != null) goto L7;
        return;
    L7:
        if ((r0 instanceof j) == false) goto L14;
        PostDetailPageV2 r1 = new PostDetailPageV2(getContext(), getPanelLayer(), this.b);
        r1.setWindowHeight(AbstractWindow.getWindowHeight());
        r1.setEnterDetailFromPage(this.a.getDetailFrom());
        getBaseLayer().addView(r1);
        getBaseLayer().removeView((j) this.a);
        this.a = r1;
        com.yy.framework.core.ui.t r2 = this.c;
        if (r2 == null) goto L15;
        r1.Y7(r2);
        return;
    L15:
        return;
    }
}
