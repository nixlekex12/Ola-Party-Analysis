package com.yy.appbase.abtest;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.abtest.i;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class ABConfig<T extends i> extends com.yy.base.event.kvo.e implements j<T> {
    private String abTestId;
    private ABType abType;

    @Deprecated
    private T defaultTest;

    @KvoFieldAnnotation(name = "test")
    private T test;
    private final Set<T> testList;

    private ABConfig() {
        this.abTestId = "";
        this.testList = new HashSet();
        this.abType = ABType.NONE;
    }

    private static void checkType(ABConfig<i> r5) {
        i r0 = r5.getTestInner();
        if (r0 != null) goto L5;
    L9:
        Iterator<T> r1 = ((ABConfig) r5).testList.iterator();
    L11:
        if (r1.hasNext() == false) goto L26;
        boolean r2 = r1.next() instanceof com.yy.appbase.abtest.newab.a;
        if (r2 == false) goto L15;
        ABType r3 = ABType.NEW;
    L16:
        ABType r4 = ((ABConfig) r5).abType;
        if (r4 == ABType.NONE) goto L18;
        if (r4 == r3) goto L11;
        throw new IllegalArgumentException("testList must be the same type of " + ((ABConfig) r5).abType);
    L18:
        if (r2 == false) goto L20;
        ABType r6 = ABType.NEW;
    L21:
        ((ABConfig) r5).abType = r6;
        goto L11
    L20:
        r6 = ABType.OLD;
        goto L21
    L15:
        r3 = ABType.OLD;
        goto L16
    L26:
        return;
    L5:
        if ((r0 instanceof com.yy.appbase.abtest.newab.a) == false) goto L7;
        ABType r7 = ABType.NEW;
    L8:
        ((ABConfig) r5).abType = r7;
        goto L9
    L7:
        r7 = ABType.OLD;
        goto L8
    }

    private boolean match(i r2) {
        i r0 = getTest();
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.equals(r0) == false) goto L7;
        return true;
    }

    public static ABConfig<i> obtain(@NonNull String r1, i... r2) {
        return obtainWithDefault(r1, null, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    private static ABConfig<i> obtainWithDefault(@NonNull String r3, ABType r4, @Nullable i r5, i... r6) {
        if (TextUtils.isEmpty(r3) == true) goto L18;
        ABConfig<i> r0 = new ABConfig();
        ((ABConfig) r0).abTestId = r3;
        if (com.yy.base.utils.r.j(r6) == true) goto L7;
        Set<T> r7 = ((ABConfig) r0).testList;
        List r8 = Arrays.asList(r6);
    L8:
        r7.addAll(r8);
        ((ABConfig) r0).defaultTest = r5;
        if (r4 != null) goto L11;
    L14:
        checkType(r0);
    L15:
        com.yy.appbase.abtest.newab.d.l.a(r0);
        return r0;
    L11:
        if (r4 == ABType.NONE) goto L14;
        ((ABConfig) r0).abType = r4;
        goto L15
    L7:
        r7 = ((ABConfig) r0).testList;
        r8 = Arrays.asList(new com.yy.appbase.abtest.newab.a[]{com.yy.appbase.abtest.newab.a.d, com.yy.appbase.abtest.newab.a.f, com.yy.appbase.abtest.newab.a.g, com.yy.appbase.abtest.newab.a.h, com.yy.appbase.abtest.newab.a.i, com.yy.appbase.abtest.newab.a.j, com.yy.appbase.abtest.newab.a.k, com.yy.appbase.abtest.newab.a.l, com.yy.appbase.abtest.newab.a.m});
        goto L8
    L18:
        throw new IllegalArgumentException("abTestId can not be empty!");
    }

    @Deprecated
    public static ABConfig<i> obtainWithDefault(@NonNull String r1, @Nullable i r2, i... r3) {
        return obtainWithDefault(r1, null, r2, r3);
    }

    private T randomTest() {
        int r0 = com.yy.appbase.abtest.localab.g.i(this.testList.size());
        Iterator<T> r1 = this.testList.iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L9;
        T r3 = r1.next();
        if (r2 == r0) goto L7;
        r2 = r2 + 1;
        goto L4
    L7:
        return r3;
    L9:
        return null;
    }

    private void report() {
        com.yy.appbase.abtest.newab.d.l.n(this);
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof ABConfig) == false) goto L10;
        return this.abTestId.equals(((ABConfig) r2).abTestId);
    L10:
        return super.equals(r2);
    }

    public ABType getAbType() {
        if (com.yy.base.g.f == false) goto L9;
        if (d1.e(this.abTestId) == false) goto L9;
        return ABType.of(d1.k(this.abTestId));
    L9:
        return this.abType;
    }

    public String getHiidoValue() {
        if (isValid() == true) goto L7;
        return "";
    L7:
        return getTestInner().getHiidoValue();
    }

    @Nullable
    public T getTest() {
        if (com.yy.base.utils.g.e() == false) goto L9;
        Object[] r0 = new Object[2];
        r0[0] = this.abTestId;
        T r2 = this.test;
        if (r2 == null) goto L7;
        String r3 = r2.toString();
    L8:
        r0[1] = r3;
        com.yy.base.logger.m.l("ABConfig", "abTestId:%s, value:%s", r0);
        goto L9
    L7:
        r3 = "";
    L9:
        report();
        return (T) getTestInner();
    }

    @Override // com.yy.appbase.abtest.j
    @NotNull
    public String getTestId() {
        return this.abTestId;
    }

    synchronized T getTestInner() {
        monitor-enter(this);
        T r0 = this.test;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @NonNull
    @Deprecated
    public T getTestOrDefault() {
        if (isValid() == true) goto L14;
        i r0 = this.defaultTest;
        if (r0 == null) goto L7;
        com.yy.base.logger.m.l("ABConfig", "getTestOrDefault set default test: %s", new Object[]{r0});
    L10:
        setTestAndSave(r0);
        goto L14
    L7:
        String r1 = p1.p("abTestId: %s, defaultTest is null, you need to init by #obtainWithDefault() with defaultTest", new Object[]{this.abTestId});
        if (com.yy.base.g.f == true) goto L12;
        i r4 = randomTest();
        com.yy.base.logger.m.d("ABConfig", "random test: %s, msg: %s", new Object[]{r4, r1});
        r0 = r4;
        goto L10
    L12:
        throw new IllegalArgumentException(r1);
    L14:
        return (T) getTest();
    }

    @Nullable
    public T getTestWithoutReport() {
        if (com.yy.base.g.f == false) goto L10;
        Object[] r0 = new Object[2];
        r0[0] = this.abTestId;
        T r2 = this.test;
        if (r2 == null) goto L7;
        String r3 = r2.toString();
    L8:
        r0[1] = r3;
        com.yy.base.logger.m.b("ABConfig", "abTestId:%s, value:%s", r0);
        goto L10
    L7:
        r3 = "";
    L10:
        return (T) getTestInner();
    }

    public String getValue(String r2) {
        i r0 = getTestInner();
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0.getValue(r2);
    }

    public int hashCode() {
        return this.abTestId.hashCode();
    }

    @Override // com.yy.appbase.abtest.j
    public boolean isValid() {
        i r0 = getTestInner();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isValid() == false) goto L7;
        return true;
    }

    @Override // com.yy.appbase.abtest.j
    public boolean matchA() {
        return match(com.yy.appbase.abtest.newab.a.d);
    }

    @Override // com.yy.appbase.abtest.j
    public boolean matchB() {
        return match(com.yy.appbase.abtest.newab.a.f);
    }

    @Override // com.yy.appbase.abtest.j
    public boolean matchC() {
        return match(com.yy.appbase.abtest.newab.a.g);
    }

    public boolean matchD() {
        return match(com.yy.appbase.abtest.newab.a.h);
    }

    public boolean matchE() {
        return match(com.yy.appbase.abtest.newab.a.i);
    }

    public boolean matchF() {
        return match(com.yy.appbase.abtest.newab.a.j);
    }

    public boolean matchH() {
        return match(com.yy.appbase.abtest.newab.a.k);
    }

    public boolean matchI() {
        return match(com.yy.appbase.abtest.newab.a.l);
    }

    public void setLocalTest(T r3) {
        if (com.yy.base.g.f == false) goto L8;
        if (r3 != null) goto L6;
        d1.t(this.abTestId);
        return;
    L6:
        d1.w(this.abTestId, ABType.LOCAL.value());
        setTestAndSave(r3);
        return;
    }

    @Override // com.yy.appbase.abtest.j
    public void setTest(T r1) {
        setTestAndSave(r1);
    }

    synchronized void setTestAndSave(T r2) {
        monitor-enter(this);
        setValue("test", r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public String toString() {
        return "ABConfig{abTestId='" + this.abTestId + "', test=" + getTestInner() + '}';
    }
}
