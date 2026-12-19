package com.xiaomi.push;

import com.xiaomi.channel.commonutils.logger.LoggerInterface;

/* JADX INFO: loaded from: classes4.dex */
public class aq implements LoggerInterface {
    private LoggerInterface a;
    private LoggerInterface b;

    public aq(LoggerInterface r1, LoggerInterface r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public void log(String r2) {
        LoggerInterface r0 = this.a;
        if (r0 == null) goto L5;
        r0.log(r2);
    L5:
        LoggerInterface r1 = this.b;
        if (r1 == null) goto L9;
        r1.log(r2);
        return;
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public void log(String r2, Throwable r3) {
        LoggerInterface r0 = this.a;
        if (r0 == null) goto L5;
        r0.log(r2, r3);
    L5:
        LoggerInterface r1 = this.b;
        if (r1 == null) goto L9;
        r1.log(r2, r3);
        return;
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public void setTag(String r1) {
    }
}
