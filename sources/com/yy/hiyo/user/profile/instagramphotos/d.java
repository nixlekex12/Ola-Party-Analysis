package com.yy.hiyo.user.profile.instagramphotos;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.yy.appbase.data.ViewDimension;
import com.yy.appbase.service.callback.p;
import com.yy.appbase.service.g0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.user.base.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d extends k implements com.yy.hiyo.user.profile.instagramphotos.a {
    private InstagramPhotosWindow a;
    private long b;

    class a implements p {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.p
        public void d(List<String> r2, List<String> r3) {
            if (d.tO(this.a) == null) goto L6;
            d.tO(this.a).Ac(r2, r3);
            return;
        }
    }

    public d(m r1) {
        super(r1);
    }

    static /* synthetic */ InstagramPhotosWindow tO(d r0) {
        return r0.a;
    }

    private void uO() {
        ((g0) getServiceManager().U(g0.class)).Tm(this.b, new a(this));
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r5) {
        super.handleMessage(r5);
        int r0 = r5.what;
        if (r0 != e.r) goto L12;
        InstagramPhotosWindow r1 = this.a;
        if (r1 == null) goto L7;
        this.mWindowMgr.p(false, r1);
    L7:
        Object r6 = r5.obj;
        if ((r6 instanceof Long) == false) goto L10;
        this.b = ((Long) r6).longValue();
    L10:
        this.a = new InstagramPhotosWindow(this.mContext, this);
        uO();
        this.mWindowMgr.r(this.a, true);
        return;
    L12:
        if (r0 != e.s) goto L16;
        this.mWindowMgr.p(true, this.a);
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.user.profile.instagramphotos.a
    public void mo(View r6, List<String> r7, int r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.size() < 1) goto L9;
        com.yy.hiyo.camera.base.b.a.e(r6);
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putLong("uid", this.b);
        r1.putInt("index", r8);
        r1.putStringArrayList("photo_list", new ArrayList(r7));
        r1.putParcelable("view_dimension", new ViewDimension(r6));
        r0.what = com.yy.framework.core.d.OPEN_WINDOW_PHOTO;
        r0.setData(r1);
        sendMessage(r0);
        return;
    }

    @Override // com.yy.hiyo.user.profile.instagramphotos.a
    public void onBack() {
        sendMessage(e.s);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.a != r2) goto L6;
        this.a = null;
        return;
    }
}
