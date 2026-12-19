package com.yy.appbase.data;

import android.text.TextUtils;
import com.yy.base.utils.p1;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;

/* JADX INFO: loaded from: classes5.dex */
@Entity
public class RechargeDbBean implements b {
    int chargeConfigId;
    int currencyType;
    long diamond;
    String gameId;
    String gpOrderId;

    @Id
    long id;
    boolean isCurrencyCodeEnable;
    boolean msgIntercept;

    @Index
    String orderId;
    String payload;
    String platformPayType;
    double price;
    String productId;
    int productType;
    String purchaseData;
    String purchaseSign;
    String purchaseToken;
    int retryCount;
    long revenueOrderId;
    String srcCurrencySymbol;
    long startTime;
    int state;
    int useChannel;

    private RechargeDbBean() {
    }

    public RechargeDbBean(String r4, String r5, double r6, long r8, String r10, int r11, int r12, String r13, int r14, String r15, boolean r16, boolean r17, int r18, String r19) {
        this.orderId = r4;
        this.productId = r5;
        this.price = r6;
        this.diamond = r8;
        this.srcCurrencySymbol = r10;
        this.chargeConfigId = r11;
        this.useChannel = r12;
        this.gameId = r13;
        this.productType = r14;
        this.payload = r15;
        this.isCurrencyCodeEnable = r16;
        this.msgIntercept = r17;
        this.currencyType = r18;
        this.platformPayType = r19;
        this.state = 1;
        this.startTime = System.currentTimeMillis();
    }

    private boolean u() {
        int r0 = this.state;
        if (r0 != 1) goto L5;
        return true;
    L5:
        if (r0 == 21) goto L10;
        return false;
    L10:
        return true;
    }

    public void A(long r1) {
        this.revenueOrderId = r1;
    }

    public void B(int r2) {
        if (this.state == r2) goto L5;
        this.retryCount = 0;
    L5:
        this.state = r2;
    }

    public int a() {
        return this.chargeConfigId;
    }

    public int b() {
        return this.currencyType;
    }

    public long c() {
        return this.diamond;
    }

    @Override // com.yy.appbase.data.b
    public boolean canDelete() {
        int r0 = this.state;
        if (r0 != 0) goto L5;
    L10:
        return true;
    L5:
        if (r0 == (-1)) goto L10;
        if (r0 == 10) goto L10;
        return false;
    }

    public String d() {
        return this.gameId;
    }

    public String e() {
        return this.gpOrderId;
    }

    public String f() {
        return this.orderId;
    }

    public String g() {
        return this.payload;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return this.orderId;
    }

    @Override // com.yy.appbase.data.b
    public /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public int getMaxStoreNum() {
        return 100;
    }

    public String h() {
        if (TextUtils.isEmpty(this.payload) == false) goto L7;
        return this.orderId;
    L7:
        return this.payload;
    }

    public double i() {
        return this.price;
    }

    public String j() {
        return this.productId;
    }

    public int k() {
        return this.productType;
    }

    public String l() {
        return this.purchaseData;
    }

    public String m() {
        return this.purchaseSign;
    }

    public String n() {
        return this.purchaseToken;
    }

    public long o() {
        long r0 = this.revenueOrderId;
        if (r0 <= 0) goto L6;
        return r0;
    L6:
        if (this.orderId.length() <= 11) goto L9;
        this.revenueOrderId = p1.P(this.orderId.substring(11));
    L9:
        return this.revenueOrderId;
    }

    public String p() {
        return this.srcCurrencySymbol;
    }

    public long q() {
        return this.startTime;
    }

    public int r() {
        return this.state;
    }

    public int s() {
        return this.useChannel;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public void t() {
        if (u() == true) goto L5;
        return;
    L5:
        this.retryCount++;
        if ((System.currentTimeMillis() - this.startTime) >= (com.yy.base.utils.m.a * 2)) goto L8;
        return;
    L8:
        if (this.retryCount < 5) goto L12;
        this.state = -1;
        return;
    }

    public String toString() {
        return "RechargeDbBean{orderId='" + this.orderId + "', productId='" + this.productId + "', price=" + this.price + ", diamond=" + this.diamond + ", state=" + this.state + ", retryCount=" + this.retryCount + ", gpOrderId='" + this.gpOrderId + "'}";
    }

    public boolean v() {
        return this.msgIntercept;
    }

    public boolean w() {
        int r0 = this.state;
        if (r0 != 20) goto L5;
    L10:
        return true;
    L5:
        if (r0 == 11) goto L10;
        if (r0 == 30) goto L10;
        return false;
    }

    public int x() {
        if (u() == true) goto L6;
        return -1;
    L6:
        if (this.retryCount >= 5) goto L8;
    L11:
        boolean r0 = true;
    L12:
        if (r0 == true) goto L15;
        this.state = -1;
        return 0;
    L15:
        return 1;
    L8:
        if ((System.currentTimeMillis() - this.startTime) < (com.yy.base.utils.m.a * 2)) goto L11;
        r0 = false;
        goto L12
    }

    public void y(String r1, String r2, String r3, String r4) {
        this.gpOrderId = r1;
        this.purchaseToken = r2;
        this.purchaseData = r3;
        this.purchaseSign = r4;
    }

    public void z(long r1) {
        this.diamond = r1;
    }
}
