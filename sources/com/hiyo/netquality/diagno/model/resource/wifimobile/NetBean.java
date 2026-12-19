package com.hiyo.netquality.diagno.model.resource.wifimobile;

import androidx.annotation.Keep;
import com.hiyo.netquality.diagno.tester.BaseTestResult;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class NetBean extends BaseTestResult {
    private String dns;
    private String ip;
    private boolean isNetworkAvailable;
    private boolean isRoaming;
    private int mobAsu;
    private int mobDbm;
    private int mobLevel;
    private String mobLevelValue;
    private int netWorkType;
    private String outputDns;
    private String outputDnsCountry;
    private String outputIp;
    private String outputIpCountry;
    private int totalName;
    private int wifiLevel;
    private String wifiLevelValue;
    private int wifiRssi;

    public NetBean() {
        super(false);
        this.ip = "*";
        this.outputIp = "*";
        this.outputIpCountry = "*";
        this.dns = "*";
        this.outputDns = "*";
        this.outputDnsCountry = "*";
    }

    public String getDns() {
        return this.dns;
    }

    public String getIp() {
        return this.ip;
    }

    public int getMobAsu() {
        return this.mobAsu;
    }

    public int getMobDbm() {
        return this.mobDbm;
    }

    public int getMobLevel() {
        return this.mobLevel;
    }

    public String getMobLevelValue() {
        return this.mobLevelValue;
    }

    public int getNetWorkType() {
        return this.netWorkType;
    }

    public String getOutputDns() {
        return this.outputDns;
    }

    public String getOutputDnsCountry() {
        return this.outputDnsCountry;
    }

    public String getOutputIp() {
        return this.outputIp;
    }

    public String getOutputIpCountry() {
        return this.outputIpCountry;
    }

    @Override // com.hiyo.netquality.diagno.tester.BaseTestResult
    public boolean getResult() {
        return this.isNetworkAvailable;
    }

    public int getTotalName() {
        return this.totalName;
    }

    public int getWifiLevel() {
        return this.wifiLevel;
    }

    public String getWifiLevelValue() {
        return this.wifiLevelValue;
    }

    public int getWifiRssi() {
        return this.wifiRssi;
    }

    public boolean isNetworkAvailable() {
        return this.isNetworkAvailable;
    }

    public boolean isRoaming() {
        return this.isRoaming;
    }

    public void setDns(String r1) {
        this.dns = r1;
    }

    public void setIp(String r1) {
        this.ip = r1;
    }

    public void setMobAsu(int r1) {
        this.mobAsu = r1;
    }

    public void setMobDbm(int r1) {
        this.mobDbm = r1;
    }

    public void setMobLevel(int r1) {
        this.mobLevel = r1;
    }

    public void setMobLevelValue(String r1) {
        this.mobLevelValue = r1;
    }

    public void setNetWorkType(int r1) {
        this.netWorkType = r1;
    }

    public void setNetworkAvailable(boolean r1) {
        this.isNetworkAvailable = r1;
    }

    public void setOutputDns(String r1) {
        this.outputDns = r1;
    }

    public void setOutputDnsCountry(String r1) {
        this.outputDnsCountry = r1;
    }

    public void setOutputIp(String r1) {
        this.outputIp = r1;
    }

    public void setOutputIpCountry(String r1) {
        this.outputIpCountry = r1;
    }

    public void setRoaming(boolean r1) {
        this.isRoaming = r1;
    }

    public void setTotalName(int r1) {
        this.totalName = r1;
    }

    public void setWifiLevel(int r1) {
        this.wifiLevel = r1;
    }

    public void setWifiLevelValue(String r1) {
        this.wifiLevelValue = r1;
    }

    public void setWifiRssi(int r1) {
        this.wifiRssi = r1;
    }
}
