package com.yy.mobile.framework.revenuesdk.baseapi.data;

import android.os.Handler;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final enum RevenueDataParser extends Enum<RevenueDataParser> implements a {
    private static final /* synthetic */ RevenueDataParser[] $VALUES = null;
    public static final RevenueDataParser INSTANCE = null;
    private Handler parserHandler;
    private List<b> revenueDataReceivers;

    static {
        RevenueDataParser r0 = new RevenueDataParser("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new RevenueDataParser[]{r0};
    }

    private RevenueDataParser(String r3, int r4) {
        super(r3, r4);
        this.revenueDataReceivers = new ArrayList();
        com.yy.base.taskexecutor.hook.b r5 = new com.yy.base.taskexecutor.hook.b("RevenueDataParser", "\u200bcom.yy.mobile.framework.revenuesdk.baseapi.data.RevenueDataParser", "com.yy.mobile.framework.revenuesdk.baseapi.data.RevenueDataParser#<init>");
        com.yy.base.taskexecutor.hook.f.h(r5, "\u200bcom.yy.mobile.framework.revenuesdk.baseapi.data.RevenueDataParser").start();
        this.parserHandler = new Handler(r5.getLooper());
    }

    public static /* synthetic */ void a(RevenueDataParser r0, d r1) {
        r0.lambda$parserRevenueBroadcastData$2(r1);
    }

    public static /* synthetic */ void b(RevenueDataParser r0, int r1, String r2, j r3, int r4) {
        r0.lambda$onRequestError$3(r1, r2, r3, r4);
    }

    public static /* synthetic */ void c(RevenueDataParser r0, k r1) {
        r0.lambda$parserRevenueUnicastData$1(r1);
    }

    public static /* synthetic */ void d(RevenueDataParser r0, String r1, byte[] r2) {
        r0.lambda$parserRevenueResponseData$0(r1, r2);
    }

    private /* synthetic */ void lambda$onRequestError$3(int r4, String r5, j r6, int r7) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("RevenueDataParser", "onRequestError appId = %d, seq = %s, error = %s", new Object[]{Integer.valueOf(r4), r5, r6.toString()});
        Iterator<b> r0 = this.revenueDataReceivers.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().d(r4, r5, r7, r6);
        goto L4
    }

    private /* synthetic */ void lambda$parserRevenueBroadcastData$2(d r1) {
        throw null;
    }

    private /* synthetic */ void lambda$parserRevenueResponseData$0(String r3, byte[] r4) {
        com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r0 = new com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c(r3, r4);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("RevenueDataParser", "parserRevenueResponseData: %s", new Object[]{r0.toString()});
        Iterator<b> r5 = this.revenueDataReceivers.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().b(r0.e, r0);
        goto L4
    }

    private /* synthetic */ void lambda$parserRevenueUnicastData$1(k r1) {
        throw null;
    }

    public static RevenueDataParser valueOf(String r1) {
        return (RevenueDataParser) Enum.valueOf(RevenueDataParser.class, r1);
    }

    public static RevenueDataParser[] values() {
        return (RevenueDataParser[]) $VALUES.clone();
    }

    public void onRequestError(final int r9, final String r10, final int r11, @NonNull final j r12) {
        this.parserHandler.post(new f(this, r9, r10, r12, r11));
    }

    public void parserRevenueBroadcastData(final d r3) {
        this.parserHandler.post(new g(this, r3));
    }

    public void parserRevenueResponseData(final String r3, final byte[] r4) {
        this.parserHandler.post(new h(this, r3, r4));
    }

    public void parserRevenueUnicastData(final k r3) {
        this.parserHandler.post(new e(this, r3));
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.data.a
    public void registerDataReceivers(b r2) {
        if (this.revenueDataReceivers.contains(r2) == true) goto L6;
        this.revenueDataReceivers.add(r2);
        return;
    }
}
