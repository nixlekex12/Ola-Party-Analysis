package com.yy.appbase.unifyconfig.config.opt.crash.protect;

import android.text.TextUtils;
import androidx.core.util.d;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.util.i;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends com.yy.appbase.unifyconfig.config.a {
    private CrashProtectConfigData a;

    /* JADX INFO: renamed from: com.yy.appbase.unifyconfig.config.opt.crash.protect.a$a, reason: collision with other inner class name */
    class RunnableC0785a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        RunnableC0785a(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.b, this.a);
        }
    }

    public a() {
    }

    static /* synthetic */ void a(a r0, String r1) {
        r0.parseConfigInner(r1);
    }

    private boolean b(Throwable r3, CrashProtectItem r4) {
        if (d(r4, r3.toString()) == false) goto L6;
        return true;
    L6:
        if (d(r4, r3.getMessage()) == false) goto L8;
        return true;
    L8:
        return false;
    }

    private boolean c(int r2, int r3) {
        if (p1.j(Integer.valueOf(r2), Integer.valueOf(r3)) == false) goto L5;
    L8:
        return true;
    L5:
        if (p1.j(Integer.valueOf(r3), -1) == true) goto L8;
        return false;
    }

    private boolean d(CrashProtectItem r4, String r5) {
        if (p1.E(r5) == false) goto L6;
        return false;
    L6:
        if (p1.G(r4.crashContainInfo) == false) goto L11;
        if (r5.contains(r4.crashContainInfo) == false) goto L11;
        return true;
    L11:
        if (p1.G(r4.crashEqualInfo) == true) goto L13;
    L15:
        return false;
    L13:
        if (r5.equals(r4.crashEqualInfo) == false) goto L15;
        return true;
    }

    private d<Boolean, String> e(StackTraceElement r5, StackTraceElement r6, StackTraceElement r7, CrashProtectItem r8) {
        if (p1.k(r5.getClassName(), r8.lineOne.declaringClass) == true) goto L7;
        if (r8.lineOne.equalFileName(r5.getFileName()) == true) goto L7;
    L12:
        if (p1.k(r6.getClassName(), r8.lineOne.declaringClass) == true) goto L16;
        if (r8.lineOne.equalFileName(r6.getFileName()) == true) goto L16;
    L22:
        String r9 = null;
        r6 = null;
    L23:
        if (r6 == null) goto L41;
        CrashProtectCodeLine r10 = r8.lineTwo;
        if (r10 == null) goto L39;
        if (r10.isValid() == false) goto L39;
        if (p1.k(r6.getClassName(), r8.lineTwo.declaringClass) == true) goto L33;
        if (r8.lineTwo.equalFileName(r6.getFileName()) == false) goto L41;
    L33:
        if (p1.k(r6.getMethodName(), r8.lineTwo.methodName) == false) goto L41;
        int r11 = r6.getLineNumber();
        CrashProtectCodeLine r12 = r8.lineTwo;
        if (r11 != r12.lineNumber) goto L41;
        return new d(Boolean.TRUE, r12.toString());
    L39:
        return new d(Boolean.TRUE, r9);
    L41:
        return new d(Boolean.FALSE, null);
    L16:
        if (p1.k(r6.getMethodName(), r8.lineOne.methodName) == false) goto L22;
        if (r5.getLineNumber() != r8.lineOne.lineNumber) goto L20;
    L21:
        r9 = r8.lineOne.toString();
        r6 = r7;
        goto L23
    L20:
        if (r6.getLineNumber() != r8.lineOne.lineNumber) goto L22;
    L7:
        if (p1.k(r5.getMethodName(), r8.lineOne.methodName) == false) goto L12;
        int r0 = r5.getLineNumber();
        CrashProtectCodeLine r2 = r8.lineOne;
        if (r0 != r2.lineNumber) goto L12;
        r9 = r2.toString();
        goto L23
    }

    private d<Boolean, String> f(StackTraceElement[] r5, CrashProtectItem r6) {
        if (r5.length <= 4) goto L5;
        StackTraceElement r0 = r5[0];
        StackTraceElement r2 = r5[1];
        StackTraceElement r7 = r5[2];
        if (r0 == null) goto L14;
        if (r2 == null) goto L14;
        if (r7 == null) goto L14;
        return e(r0, r2, r7, r6);
    L14:
        return new d(Boolean.FALSE, null);
    L5:
        return new d(Boolean.FALSE, null);
    }

    private d<Boolean, String> g(StackTraceElement r4, CrashProtectItem r5) {
        if (r4 != null) goto L5;
        return null;
    L5:
        CrashProtectCodeLine r1 = r5.lineSpecify;
        if (r1 == null) goto L23;
        if (r1.isValid() == false) goto L23;
        if (p1.k(r4.getClassName(), r5.lineSpecify.declaringClass) == true) goto L14;
        if (r5.lineSpecify.equalFileName(r4.getFileName()) == true) goto L14;
    L18:
        boolean r2 = false;
    L19:
        if (r2 == false) goto L23;
        return new d(Boolean.TRUE, r5.lineSpecify.toString());
    L14:
        if (p1.k(r4.getMethodName(), r5.lineSpecify.methodName) == false) goto L18;
        if (c(r4.getLineNumber(), r5.lineSpecify.lineNumber) == false) goto L18;
        r2 = true;
    L23:
        if (TextUtils.isEmpty(r5.lineInfo) == true) goto L30;
        String r6 = r4.toString();
        if (TextUtils.isEmpty(r6) == true) goto L30;
        if (p1.k(r5.lineInfo, r6) == false) goto L30;
        return new d(Boolean.TRUE, r5.lineInfo);
    L30:
        return null;
    }

    private d<Boolean, String> h(StackTraceElement[] r3, CrashProtectItem r4) {
        if (r4.isSpecifyCodeLineValid() == false) goto L12;
        int r0 = r4.lineNumInStack - 1;
        if (r0 >= r3.length) goto L12;
        d<Boolean, String> r1 = g(r3[r0], r4);
        if (r1 == null) goto L12;
        if (r1.a.booleanValue() == false) goto L12;
        return r1;
    L12:
        if (r4.isCodeLineValid() == false) goto L17;
        d<Boolean, String> r5 = f(r3, r4);
        if (r5.a.booleanValue() == false) goto L17;
        return r5;
    L17:
        return new d(Boolean.FALSE, null);
    }

    private void parseConfigInner(String r4) {
        CrashProtectConfigData r5 = (CrashProtectConfigData) com.yy.base.utils.json.a.j(r4, CrashProtectConfigData.class);     // Catch: Exception -> L11
        this.a = r5;     // Catch: Exception -> L11
        if (r5 == null) goto L16;
        List<CrashProtectItem> r6 = r5.items;     // Catch: Exception -> L11
        if (r6 != null) goto L8;
        return;
    L8:
        if (r6.size() <= 0) goto L18;
        i.a("CrashProtectConfig");     // Catch: Exception -> L11
        return;
    L18:
        return;
    L16:
        return;
    L11:
        e = move-exception;
        m.c("CrashProtectConfig", "parse config error: %s", e, new Object[0]);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.CRASH_PROTECT;
    }

    public d<Boolean, String> i(boolean r11, Throwable r12, int r13) {
        CrashProtectConfigData r0 = this.a;
        if (r0 == null) goto L46;
        List<CrashProtectItem> r1 = r0.items;
        if (r1 == null) goto L46;
        if (r1.size() < 1) goto L46;
        if (r12 == null) goto L11;
        if (r11 == false) goto L14;
    L47:
        StackTraceElement[] r14 = r12.getStackTrace();     // Catch: Throwable -> L43
        Iterator<CrashProtectItem> r2 = this.a.items.iterator();
    L20:
        if (r2.hasNext() == false) goto L42;
        CrashProtectItem r3 = r2.next();
        if (r3 == null) goto L20;
        if (r3.catchTimes <= r13) goto L20;
        d<Boolean, String> r4 = h(r14, r3);
        if (r4.a.booleanValue() == true) goto L29;
        Throwable r6 = r12;
        int r5 = 0;
    L32:
        if (r5 >= r3.matchCause) goto L20;
        m.d("CrashProtectConfig", "needCatch match cause deep: %d", new Object[]{Integer.valueOf(r5)});
        r5 = r5 + 1;
        r6 = r6.getCause();
        if (r6 == null) goto L20;
        d<Boolean, String> r7 = h(r6.getStackTrace(), r3);
        if (r7.a.booleanValue() == false) goto L32;
        return r7;
    L29:
        return r4;
    L42:
        return new d(Boolean.FALSE, null);
    L44:
        return new d(Boolean.FALSE, null);
    L14:
        if (this.a.includeNonUITHread == true) goto L47;
        return new d(Boolean.FALSE, null);
    L11:
        return new d(Boolean.FALSE, null);
    L46:
        return new d(Boolean.FALSE, null);
    }

    public boolean j(boolean r9, int r10, Throwable r11) {
        CrashProtectConfigData r0 = this.a;
        if (r0 == null) goto L36;
        List<CrashProtectItem> r1 = r0.items;
        if (r1 == null) goto L36;
        if (r1.size() < 1) goto L36;
        if (r9 == false) goto L11;
    L13:
        Iterator<CrashProtectItem> r12 = this.a.items.iterator();
    L15:
        if (r12.hasNext() == false) goto L36;
        CrashProtectItem r2 = r12.next();
        if (r2 == null) goto L15;
        if (r2.isCrashInfoValid() == false) goto L15;
        if (r2.getCatchTimes() <= r10) goto L15;
        if (b(r11, r2) == true) goto L26;
        Throwable r4 = r11;
        int r3 = 0;
    L29:
        if (r3 >= r2.matchCause) goto L15;
        m.d("CrashProtectConfig", "needCatchByExtInfoContain match cause deep: %d", new Object[]{Integer.valueOf(r3)});
        r3 = r3 + 1;
        r4 = r4.getCause();
        if (r4 == null) goto L15;
        if (b(r4, r2) == false) goto L29;
        return true;
    L26:
        return true;
    L11:
        if (this.a.includeNonUITHread == true) goto L13;
        return false;
    L36:
        return false;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        if (u.O() == false) goto L5;
        u.r(new RunnableC0785a(this, r4), 2000);
        return;
    L5:
        parseConfigInner(r4);
    }
}
