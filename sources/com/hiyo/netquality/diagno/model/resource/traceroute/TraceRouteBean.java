package com.hiyo.netquality.diagno.model.resource.traceroute;

import androidx.annotation.Keep;
import com.hiyo.netquality.diagno.tester.BaseTestResult;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class TraceRouteBean extends BaseTestResult {
    private List<JSONObject> list;
    private int status;
    private int totalTime;

    public static class a {
        private int a;
        private String b;
        private String c;
        private String d;

        public a() {
            this.b = "*";
            this.c = "*";
            this.d = "*";
        }

        public void a(int r1) {
            this.a = r1;
        }

        public void b(String r1) {
            this.b = r1;
        }

        public void c(String r1) {
            this.c = r1;
        }

        public JSONObject d() {
            JSONObject r0 = new JSONObject();
            r0.put(RemoteMessageConst.TTL, this.a);     // Catch: JSONException -> L5
            r0.put("ip", this.b);     // Catch: JSONException -> L5
            r0.put(CrashHianalyticsData.TIME, this.c.replace(" ", ""));     // Catch: JSONException -> L5
            r0.put("address", this.d);     // Catch: JSONException -> L5
        L4:
            return r0;
        }

        public String toString() {
            return "TraceRouteDataBean{hop=" + this.a + ", ip='" + this.b + "', time='" + this.c + "', country='" + this.d + "'}";
        }
    }

    public TraceRouteBean() {
        super(false);
    }

    public List<JSONObject> getList() {
        return this.list;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTotalTime() {
        return this.totalTime;
    }

    public void setList(List<JSONObject> r1) {
        this.list = r1;
    }

    public void setStatus(int r1) {
        this.status = r1;
    }

    public void setTotalTime(int r1) {
        this.totalTime = r1;
    }

    public String toString() {
        return "TraceRouteBean{status=" + this.status + ", totalTime=" + this.totalTime + ", list=" + this.list + '}';
    }
}
