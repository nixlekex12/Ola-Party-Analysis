package com.yy.mobile.framework.revenuesdk.payapi.bean;

import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class g {
    private Map<Integer, a> a;
    private Map<Integer, b> b;
    private long c;

    public static class a {
        public int a;
        public long b;
        public long c;
        public int d;
        public long e;
        public String f;

        public a() {
        }

        public String toString() {
            return "Account{currencyType=" + this.a + ", amount=" + this.b + ", freezed=" + this.c + ", accountFrozen=" + this.d + ", expireAmount = " + this.e + ", expireDate = " + this.f + '}';
        }
    }

    public static class b {
        public int a;
        public int b;
        public long c;
        public long d;

        public b() {
        }

        public String toString() {
            return "AccountPeriod{currencyType=" + this.a + ", amount=" + this.b + ", startTime=" + this.c + ", endTime=" + this.d + '}';
        }
    }

    public g(Map<Integer, a> r1, Map<Integer, b> r2, long r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public String toString() {
        return "MyBalanceInfo{myBalanceMap=" + this.a + "minAmountLimit=" + this.c + '}';
    }
}
