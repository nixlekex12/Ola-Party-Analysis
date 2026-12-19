package com.apm.insight.nativecrash;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.l.o;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private Map<String, String> a;

    public a(File r8) {
        File r9 = o.c(r8);
        if (r9.exists() == true) goto L5;
        return;
    L5:
        if (r9.length() == 0) goto L20;
        String r10 = NativeImpl.a(r9.getAbsolutePath());
        if (r10 != null) goto L10;
        return;
    L10:
        String[] r11 = r10.split("\n");
        this.a = new HashMap();
        int r0 = r11.length;
        int r2 = 0;
    L11:
        if (r2 >= r0) goto L21;
        String[] r3 = r11[r2].split(ContainerUtils.KEY_VALUE_DELIMITER);
        if (r3.length != 2) goto L15;
        this.a.put(r3[0], r3[1]);
    L15:
        r2 = r2 + 1;
        goto L11
    L21:
        return;
    }

    public boolean a() {
        Map<String, String> r0 = this.a;
        if (r0 != null) goto L5;
    L30:
        return false;
    L5:
        if (r0.isEmpty() == true) goto L30;
        if (TextUtils.isEmpty(this.a.get("process_name")) == false) goto L11;
        return false;
    L11:
        if (TextUtils.isEmpty(this.a.get("crash_thread_name")) == false) goto L14;
        return false;
    L14:
        if (TextUtils.isEmpty(this.a.get("pid")) == false) goto L17;
        return false;
    L17:
        if (TextUtils.isEmpty(this.a.get("tid")) == false) goto L20;
        return false;
    L20:
        if (TextUtils.isEmpty(this.a.get("start_time")) == false) goto L23;
        return false;
    L23:
        if (TextUtils.isEmpty(this.a.get("crash_time")) == false) goto L26;
        return false;
    L26:
        if (TextUtils.isEmpty(this.a.get("signal_line")) == false) goto L28;
        return false;
    L28:
        return true;
    }

    @Nullable
    public String b() {
        return this.a.get("signal_line");
    }

    public Map<String, String> c() {
        return this.a;
    }
}
