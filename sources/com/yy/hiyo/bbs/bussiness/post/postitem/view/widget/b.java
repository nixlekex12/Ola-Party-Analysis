package com.yy.hiyo.bbs.bussiness.post.postitem.view.widget;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;

/* JADX INFO: loaded from: classes6.dex */
public class b implements f {
    private YYTextView a;
    private YYTextView b;
    private String c;
    private a d;

    public interface a {
        void a();
    }

    public b() {
    }

    public static /* synthetic */ void a(b r0, View r1) {
        r0.b(r1);
    }

    private /* synthetic */ void b(View r1) {
        this.d.a();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    public void c(String r1) {
        this.c = r1;
    }

    public void d(a r1) {
        this.d = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.h;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r5) {
        Window r0 = r5.getWindow();
        r5.setCancelable(true);
        r5.setCanceledOnTouchOutside(true);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setContentView(R.layout.layout_profile_music_delete_dialog);
        WindowManager.LayoutParams r6 = r0.getAttributes();
        r6.height = -2;
        r6.width = -1;
        r0.setGravity(80);
        r0.setAttributes(r6);
        r0.setWindowAnimations(R.style.DialogAnimation);
        this.b = (YYTextView) r0.findViewById(R.id.tvDelete);
        YYTextView r7 = (YYTextView) r0.findViewById(R.id.tvName);
        this.a = r7;
        r7.setText(String.format(x0.k(R.string.title_music) + "：%s", new Object[]{this.c}));
        this.b.setOnClickListener(new com.yy.hiyo.bbs.bussiness.post.postitem.view.widget.a(this));
    }
}
