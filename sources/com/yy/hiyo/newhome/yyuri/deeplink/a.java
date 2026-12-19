package com.yy.hiyo.newhome.yyuri.deeplink;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;

/* JADX INFO: loaded from: classes8.dex */
public class a implements f {
    private d a;
    private String b;
    private boolean c;
    private boolean d;

    /* JADX INFO: renamed from: com.yy.hiyo.newhome.yyuri.deeplink.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC2207a implements View.OnClickListener {
        final /* synthetic */ a a;

        ViewOnClickListenerC2207a(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (a.a(this.a) == null) goto L6;
            a.a(this.a).onClose();
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a b;

        b(a r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
            if (a.a(this.b) == null) goto L6;
            a.a(this.b).a();
            return;
        }
    }

    class c implements DialogInterface.OnDismissListener {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
            r1.dismiss();
            if (a.a(this.a) == null) goto L6;
            a.a(this.a).onClose();
            return;
        }
    }

    public interface d {
        void a();

        void onClose();
    }

    public a(String r2, d r3) {
        this(r2, r3, true, true);
    }

    public a(String r1, d r2, boolean r3, boolean r4) {
        this.a = r2;
        this.b = r1;
        this.c = r3;
        this.d = r4;
    }

    static /* synthetic */ d a(a r0) {
        return r0.a;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.p;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r4) {
        if (r4 == null) goto L5;
        r4.setCancelable(this.c);
        r4.setCanceledOnTouchOutside(this.d);
        Window r0 = r4.getWindow();
        r0.setContentView(R.layout.layout_popup_distribution);
        r0.setDimAmount(0.8f);
        r0.setWindowAnimations(R.style.deeplink_dialog_animation);
        YYImageView r1 = (YYImageView) r0.findViewById(R.id.iv_close);
        RecycleImageView r2 = (RecycleImageView) r0.findViewById(R.id.riv_cover);
        com.yy.base.imageloader.g.Q(r2, this.b);
        r1.setOnClickListener(new ViewOnClickListenerC2207a(this));
        r2.setOnClickListener(new b(this, r4));
        r4.setOnDismissListener(new c(this));
        return;
    }
}
