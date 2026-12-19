package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public class IncapableCause {
    private int a;
    private String b;
    private String c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Form {
    }

    public IncapableCause(String r1) {
        this.c = r1;
    }

    public static void a(Context r2, IncapableCause r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        int r0 = r3.a;
        if (r0 != 1) goto L7;
        c.a(r3.b, r3.c).show(((FragmentActivity) r2).getSupportFragmentManager(), c.class.getName());
        return;
    L7:
        if (r0 == 2) goto L11;
        ToastUtils.q(r2, r3.c, 0);
        return;
    }
}
