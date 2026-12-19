package com.yy.hiyo.camera.camera;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public class y extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {
    public y(Context r4, final View.OnClickListener r5, final View.OnClickListener r6) {
        super(r4, R.style.Dialog_Fullscreen);
        View r7 = View.inflate(getContext(), R.layout.layout_userinfo_edit_avatar_dialog, null);
        YYTextView r0 = (YYTextView) r7.findViewById(R.id.luead_gallery);
        YYTextView r1 = (YYTextView) r7.findViewById(R.id.luead_photo);
        r0.setOnClickListener(new w(this, r6));
        r1.setOnClickListener(new x(this, r5));
        setContentView(r7);
        Window r8 = getWindow();
        WindowManager.LayoutParams r9 = r8.getAttributes();
        r9.height = -2;
        r8.setGravity(80);
        r8.setAttributes(r9);
        r8.setWindowAnimations(R.style.DialogAnimation);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
    }

    public static /* synthetic */ void p(y r0, View.OnClickListener r1, View r2) {
        r0.s(r1, r2);
    }

    public static /* synthetic */ void r(y r0, View.OnClickListener r1, View r2) {
        r0.v(r1, r2);
    }

    private /* synthetic */ void s(View.OnClickListener r1, View r2) {
        dismiss();
        if (r1 == null) goto L6;
        r1.onClick(r2);
        return;
    }

    private /* synthetic */ void v(View.OnClickListener r1, View r2) {
        dismiss();
        if (r1 == null) goto L6;
        r1.onClick(r2);
        return;
    }
}
