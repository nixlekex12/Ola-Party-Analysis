package com.yy.hiyo.gamelist.home.route;

import android.os.Message;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import net.ihago.rec.srv.home.TabUIType;

/* JADX INFO: loaded from: classes8.dex */
public class n extends com.yy.hiyo.gamelist.home.route.a {

    @Nullable
    private b b;

    class a implements Runnable {
        final /* synthetic */ n a;

        a(n r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (n.f(this.a) != null) goto L5;
        L7:
            Message r0 = Message.obtain();
            r0.what = com.yy.appbase.a.g.a;
            v.r().v(r0);
            return;
        L5:
            if (n.f(this.a).a() == false) goto L7;
        }
    }

    public interface b {
        boolean a();
    }

    public n() {
    }

    static /* synthetic */ b f(n r0) {
        return r0.b;
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public boolean a(com.yy.hiyo.gamelist.base.bean.d r6) {
        if (r6.getItemType() != 9) goto L5;
    L12:
        return true;
    L5:
        if ((r6 instanceof AModuleData) == false) goto L9;
        if (((AModuleData) r6).tabUiType == TabUIType.TabUITypeBannerRoom.getValue()) goto L12;
    L9:
        if (r6.getItemType() == 20013) goto L12;
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public void d(com.yy.hiyo.gamelist.base.bean.d r1) {
        g();
    }

    public void g() {
        if (com.yy.base.utils.network.g.N(c().getActivity()) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        v.r().e(com.yy.hiyo.channel.b.a, new a(this));
    }

    public void h(@Nullable b r1) {
        this.b = r1;
    }
}
