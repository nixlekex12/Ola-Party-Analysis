package com.hiyo.netquality.diagno.model.resource.dns.localdns;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class DnsException extends IOException {
    public DnsException(String r2, String r3) {
        super(r2 + ": " + r3);
    }
}
