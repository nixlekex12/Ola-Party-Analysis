package com.apm.insight.entity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.i;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;

/* JADX INFO: loaded from: classes.dex */
public class c extends a {
    private String c;

    public c(String r1) {
        this.c = r1;
    }

    @NonNull
    public static c a(@NonNull StackTraceElement r5, @NonNull String r6, @Nullable String r7, @NonNull String r8, boolean r9, String r10, String r11) {
        c r0 = new c(r11);
        String r1 = r5.getClassName();
        String r2 = r5.getMethodName();
        int r12 = r5.getLineNumber();
        r0.a("event_type", "exception");
        r0.a("log_type", r11);
        r0.a("timestamp", Long.valueOf(System.currentTimeMillis()));
        r0.a("crash_time", Long.valueOf(System.currentTimeMillis()));
        r0.a("class_ref", r1);
        r0.a("method", r2);
        r0.a("line_num", Integer.valueOf(r12));
        r0.a("stack", r6);
        r0.a("exception_type", 1);
        r0.a("ensure_type", r10);
        r0.a("is_core", Integer.valueOf(r9 ? 1 : 0));
        r0.a(CrashHianalyticsData.MESSAGE, r7);
        r0.a("process_name", com.apm.insight.l.a.c(i.g()));
        r0.a("crash_thread_name", r8);
        d.b(r0.h());
        return r0;
    }
}
