package com.hiyo.netquality.diagno.model.resource.traceroute;

import androidx.annotation.NonNull;
import com.hiyo.netquality.diagno.tester.BaseTestResult;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b implements com.hiyo.netquality.diagno.tester.a<TraceRouteBean> {

    class a implements com.hiyo.netquality.diagno.model.resource.traceroute.a.b {
        final /* synthetic */ List a;
        final /* synthetic */ TraceRouteBean b;
        final /* synthetic */ b c;

        a(b r1, List r2, TraceRouteBean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.hiyo.netquality.diagno.model.resource.traceroute.a.b
        public void a(boolean r2) {
            this.b.setResult(r2);
            this.b.setList(this.a);
        }

        @Override // com.hiyo.netquality.diagno.model.resource.traceroute.a.b
        public void b(TraceRouteBean.a r2) {
            this.a.add(r2.d());
        }
    }

    public b() {
    }

    @NonNull
    public TraceRouteBean a(@NonNull String r6) {
        long r0 = com.hiyo.netquality.diagno.model.utils.a.b();
        TraceRouteBean r2 = new TraceRouteBean();
        com.hiyo.netquality.diagno.model.resource.traceroute.a.c(r6, new a(this, new ArrayList(), r2));
        r2.setTotalTime(com.hiyo.netquality.diagno.model.utils.a.a(r0));
        return r2;
    }

    @Override // com.hiyo.netquality.diagno.tester.a
    @NonNull
    public /* bridge */ /* synthetic */ BaseTestResult executeTest(@NonNull String r1) {
        return a(r1);
    }
}
