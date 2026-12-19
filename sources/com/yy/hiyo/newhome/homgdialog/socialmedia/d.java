package com.yy.hiyo.newhome.homgdialog.socialmedia;

import android.app.Dialog;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.yylite.commonbase.hiido.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements f {
    public d() {
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(Dialog r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void c(View r0) {
        d(r0);
    }

    private static final void d(View r2) {
        com.yy.hiyo.coins.base.f.b(ServiceManagerProxy.d(), "sidebar");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20038709").p("function_id", "gocoin_pop_click"));
    }

    private static final void e(Dialog r0, View r1) {
        if (r0 == null) goto L5;
        r0.dismiss();
        return;
    }

    private static final void f(Dialog r0, View r1) {
        if (r0 == null) goto L5;
        r0.dismiss();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.n0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r6) {
        if (r6 == null) goto L4;
        r6.setContentView(R.layout.dialog_social_media_reward);
    L4:
        YYTextView r0 = null;
        if (r6 == null) goto L7;
        YYTextView r1 = (YYTextView) r6.findViewById(R.id.tvBtnGet);
    L9:
        if ((r1 instanceof YYTextView) == true) goto L12;
        r1 = null;
    L12:
        if (r6 == null) goto L14;
        YYImageView r2 = (YYImageView) r6.findViewById(R.id.ivClose);
    L16:
        if ((r2 instanceof YYImageView) == true) goto L19;
        r2 = null;
    L19:
        if (r6 == null) goto L21;
        YYTextView r3 = (YYTextView) r6.findViewById(R.id.tvLinkToShop);
    L23:
        if ((r3 instanceof YYTextView) == false) goto L25;
        r0 = r3;
    L25:
        if (r0 == null) goto L27;
        r0.setOnClickListener(new a());
    L27:
        if (r2 == null) goto L29;
        r2.setOnClickListener(new b(r6));
    L29:
        if (r1 == null) goto L32;
        r1.setOnClickListener(new c(r6));
        return;
    L32:
        return;
    L21:
        r3 = null;
        goto L23
    L14:
        r2 = null;
        goto L16
    L7:
        r1 = null;
        goto L9
    }
}
