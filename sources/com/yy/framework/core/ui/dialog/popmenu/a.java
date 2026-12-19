package com.yy.framework.core.ui.dialog.popmenu;

import com.live.party.R;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public CharSequence a;
    public int b;
    public InterfaceC0858a c;
    public int d;

    /* JADX INFO: renamed from: com.yy.framework.core.ui.dialog.popmenu.a$a, reason: collision with other inner class name */
    public interface InterfaceC0858a {
        void onClick();
    }

    public a(CharSequence r1, int r2, InterfaceC0858a r3) {
        this.a = r1;
        this.c = r3;
        this.d = r2;
        if (r2 != 2) goto L7;
        int r4 = R.layout.layout_common_popup_dialog_warn_button;
    L5:
        this.b = r4;
        return;
    L7:
        if (r2 != 3) goto L10;
        r4 = R.layout.layout_common_popup_dialog_new_button;
        goto L5
    L10:
        if (r2 != 4) goto L13;
        r4 = R.layout.layout_common_popup_dialog_cornel_button;
        goto L5
    L13:
        if (r2 == 5) goto L16;
        r4 = R.layout.layout_common_popup_dialog_button;
        goto L5
    }

    public a(CharSequence r2, InterfaceC0858a r3) {
        this(r2, 0, r3);
    }

    public void a(CharSequence r1) {
        this.a = r1;
    }
}
