package com.yy.appbase.abtest.localab;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.abtest.i;
import com.yy.appbase.abtest.j;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements j<LocalAB> {

    @NotNull
    private final String a;
    private final int b;

    @NotNull
    private final List<d> c;

    @NotNull
    private final String d;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull String r2, int r3, @NotNull List<? extends d> r4) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r4, "hitList");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        StringBuilder r5 = new StringBuilder(r2);
        if ((!r4.isEmpty()) == false) goto L8;
        Iterator r6 = r4.iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        d r7 = (d) r6.next();
        r5.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        r5.append(r7);
    L8:
        String r8 = r5.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "builder.toString()");
        this.d = r8;
        f.c.a(this);
    }

    @NotNull
    public final List<d> a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public LocalAB c() {
        return g.c(this);
    }

    public final int d() {
        return this.b;
    }

    public void e(@NotNull LocalAB r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
    }

    @Override // com.yy.appbase.abtest.j
    @NotNull
    public String getTestId() {
        return this.a;
    }

    @Override // com.yy.appbase.abtest.j
    public boolean isValid() {
        return g.c(this).isValid();
    }

    @Override // com.yy.appbase.abtest.j
    public boolean matchA() {
        return g.e(this);
    }

    @Override // com.yy.appbase.abtest.j
    public boolean matchB() {
        return g.f(this);
    }

    @Override // com.yy.appbase.abtest.j
    public boolean matchC() {
        return g.g(this);
    }

    @Override // com.yy.appbase.abtest.j
    public /* bridge */ /* synthetic */ void setTest(i r1) {
        e((LocalAB) r1);
    }

    @NotNull
    public String toString() {
        return this.d;
    }
}
