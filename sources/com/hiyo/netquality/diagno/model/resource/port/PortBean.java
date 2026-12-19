package com.hiyo.netquality.diagno.model.resource.port;

import androidx.annotation.Keep;
import com.hiyo.netquality.diagno.tester.BaseTestResult;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class PortBean extends BaseTestResult {
    private String address;
    private List<JSONObject> portNetBeans;
    private int totalTime;

    public PortBean() {
        super(true);
        this.address = "*";
    }

    public String getAddress() {
        return this.address;
    }

    public List<JSONObject> getPortNetBeans() {
        return this.portNetBeans;
    }

    public int getTotalTime() {
        return this.totalTime;
    }

    public void setAddress(String r1) {
        this.address = r1;
    }

    public void setPortNetBeans(List<JSONObject> r1) {
        this.portNetBeans = r1;
    }

    public void setTotalTime(int r1) {
        this.totalTime = r1;
    }
}
