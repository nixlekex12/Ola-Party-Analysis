package com.hiyo.netquality.diagno.model.resource.request;

import androidx.annotation.Keep;
import com.hiyo.netquality.diagno.tester.BaseTestResult;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class HttpBean extends BaseTestResult {
    private String address;
    private String checkHeaderServer;
    private List<Map<Object, String>> header;
    private String headerServer;
    private boolean isJump;
    private int responseCode;
    private double size;
    private int speed;
    private int time;
    private int totalTime;

    public HttpBean() {
        super(false);
        this.headerServer = "*";
        this.checkHeaderServer = "*";
    }

    public String getAddress() {
        return this.address;
    }

    public String getCheckHeaderServer() {
        return this.checkHeaderServer;
    }

    public List<Map<Object, String>> getHeader() {
        return this.header;
    }

    public String getHeaderServer() {
        return this.headerServer;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public double getSize() {
        return this.size;
    }

    public int getSpeed() {
        return this.speed;
    }

    public int getTime() {
        return this.time;
    }

    public int getTotalTime() {
        return this.totalTime;
    }

    public boolean isJump() {
        return this.isJump;
    }

    public void setAddress(String r1) {
        this.address = r1;
    }

    public void setCheckHeaderServer(String r1) {
        this.checkHeaderServer = r1;
    }

    public void setHeader(List<Map<Object, String>> r1) {
        this.header = r1;
    }

    public void setHeaderServer(String r1) {
        this.headerServer = r1;
    }

    public void setJump(boolean r1) {
        this.isJump = r1;
    }

    public void setResponseCode(int r1) {
        this.responseCode = r1;
    }

    public void setSize(double r1) {
        this.size = r1;
    }

    public void setSpeed(int r1) {
        this.speed = r1;
    }

    public void setTime(int r1) {
        this.time = r1;
    }

    public void setTotalTime(int r1) {
        this.totalTime = r1;
    }
}
