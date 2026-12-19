package com.yy.transvod.preference;

/* JADX INFO: loaded from: classes10.dex */
public class DnsHostInfo {
    public int dnsResolveType;
    public String errMsg;
    public String[] ipsV4;
    public String[] ipsV6;
    public boolean success;

    public DnsHostInfo() {
        this.ipsV4 = new String[0];
        this.ipsV6 = new String[0];
        this.errMsg = "";
        this.success = true;
    }
}
