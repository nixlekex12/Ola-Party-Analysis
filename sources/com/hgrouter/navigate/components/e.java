package com.hgrouter.navigate.components;

import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class e implements com.hgrouter.navigate.core.c {
    public static final e a = null;

    static {
        a = new e();
    }

    public e() {
    }

    @Override // com.hgrouter.navigate.core.c
    public void a(@NonNull com.hgrouter.navigate.core.h r1) {
    }

    @Override // com.hgrouter.navigate.core.c
    public void b(@NonNull com.hgrouter.navigate.core.h r3, int r4) {
        String r0 = r3.h("com.hgrouter.navigate.core.error.msg", null);
        if (TextUtils.isEmpty(r0) == true) goto L5;
    L11:
        String r5 = r0 + "(" + r4 + ")";
        if (com.yy.base.a.b == false) goto L14;
        r5 = r5 + "\n" + r3.i().toString();
    L14:
        Toast.makeText(r3.b(), r5, 1).show();
        return;
    L5:
        if (r4 != 403) goto L7;
        r0 = "没有权限";
        goto L11
    L7:
        if (r4 == 404) goto L9;
        r0 = "跳转失败";
        goto L11
    L9:
        r0 = "不支持的跳转链接";
        goto L11
    }
}
