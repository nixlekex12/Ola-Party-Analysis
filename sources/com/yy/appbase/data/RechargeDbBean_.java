package com.yy.appbase.data;

import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.annotation.apihint.Internal;

/* JADX INFO: loaded from: classes5.dex */
public final class RechargeDbBean_ implements EntityInfo<RechargeDbBean> {
    public static final Property<RechargeDbBean>[] __ALL_PROPERTIES = null;
    public static final io.objectbox.internal.b<RechargeDbBean> __CURSOR_FACTORY = null;
    public static final Class<RechargeDbBean> __ENTITY_CLASS = null;

    @Internal
    static final a __ID_GETTER = null;
    public static final Property<RechargeDbBean> __ID_PROPERTY = null;
    public static final RechargeDbBean_ __INSTANCE = null;
    public static final Property<RechargeDbBean> chargeConfigId = null;
    public static final Property<RechargeDbBean> currencyType = null;
    public static final Property<RechargeDbBean> diamond = null;
    public static final Property<RechargeDbBean> gameId = null;
    public static final Property<RechargeDbBean> gpOrderId = null;
    public static final Property<RechargeDbBean> id = null;
    public static final Property<RechargeDbBean> isCurrencyCodeEnable = null;
    public static final Property<RechargeDbBean> msgIntercept = null;
    public static final Property<RechargeDbBean> orderId = null;
    public static final Property<RechargeDbBean> payload = null;
    public static final Property<RechargeDbBean> platformPayType = null;
    public static final Property<RechargeDbBean> price = null;
    public static final Property<RechargeDbBean> productId = null;
    public static final Property<RechargeDbBean> productType = null;
    public static final Property<RechargeDbBean> purchaseData = null;
    public static final Property<RechargeDbBean> purchaseSign = null;
    public static final Property<RechargeDbBean> purchaseToken = null;
    public static final Property<RechargeDbBean> retryCount = null;
    public static final Property<RechargeDbBean> revenueOrderId = null;
    public static final Property<RechargeDbBean> srcCurrencySymbol = null;
    public static final Property<RechargeDbBean> startTime = null;
    public static final Property<RechargeDbBean> state = null;
    public static final Property<RechargeDbBean> useChannel = null;

    @Internal
    static final class a implements io.objectbox.internal.c<RechargeDbBean> {
        a() {
        }

        @Override // io.objectbox.internal.c
        public /* bridge */ /* synthetic */ long a(RechargeDbBean r3) {
            return b(r3);
        }

        public long b(RechargeDbBean r3) {
            return r3.id;
        }
    }

    static {
        __ENTITY_CLASS = RechargeDbBean.class;
        __CURSOR_FACTORY = new RechargeDbBeanCursor.a();
        __ID_GETTER = new a();
        RechargeDbBean_ r0 = new RechargeDbBean_();
        __INSTANCE = r0;
        Class r10 = Long.TYPE;
        Property<RechargeDbBean> r9 = new Property(r0, 0, 1, r10, "id", true, "id");
        id = r9;
        Property<RechargeDbBean> r7 = new Property(r0, 1, 2, String.class, "orderId");
        orderId = r7;
        Property<RechargeDbBean> r8 = new Property(r0, 2, 3, String.class, "productId");
        productId = r8;
        Property<RechargeDbBean> r11 = new Property(r0, 3, 4, Double.TYPE, "price");
        price = r11;
        Property<RechargeDbBean> r12 = new Property(r0, 4, 5, r10, "diamond");
        diamond = r12;
        Property<RechargeDbBean> r13 = new Property(r0, 5, 13, String.class, "srcCurrencySymbol");
        srcCurrencySymbol = r13;
        Class r15 = Integer.TYPE;
        Property<RechargeDbBean> r14 = new Property(r0, 6, 14, r15, "chargeConfigId");
        chargeConfigId = r14;
        Property<RechargeDbBean> r16 = new Property(r0, 7, 15, r15, "useChannel");
        useChannel = r16;
        Property<RechargeDbBean> r17 = new Property(r0, 8, 6, String.class, "gpOrderId");
        gpOrderId = r17;
        Property<RechargeDbBean> r18 = new Property(r0, 9, 7, String.class, "purchaseToken");
        purchaseToken = r18;
        Property<RechargeDbBean> r19 = new Property(r0, 10, 8, String.class, "purchaseData");
        purchaseData = r19;
        Property<RechargeDbBean> r20 = new Property(r0, 11, 9, String.class, "purchaseSign");
        purchaseSign = r20;
        Property<RechargeDbBean> r21 = new Property(r0, 12, 16, String.class, "gameId");
        gameId = r21;
        Property<RechargeDbBean> r22 = new Property(r0, 13, 10, r15, "state");
        state = r22;
        Property<RechargeDbBean> r23 = new Property(r0, 14, 11, r10, "startTime");
        startTime = r23;
        Property<RechargeDbBean> r24 = new Property(r0, 15, 12, r15, "retryCount");
        retryCount = r24;
        Property<RechargeDbBean> r25 = new Property(r0, 16, 17, r15, "productType");
        productType = r25;
        Property<RechargeDbBean> r26 = new Property(r0, 17, 18, String.class, "payload");
        payload = r26;
        Class r28 = Boolean.TYPE;
        Property<RechargeDbBean> r27 = new Property(r0, 18, 19, r28, "isCurrencyCodeEnable");
        isCurrencyCodeEnable = r27;
        Property<RechargeDbBean> r29 = new Property(r0, 19, 20, r10, "revenueOrderId");
        revenueOrderId = r29;
        Property<RechargeDbBean> r110 = new Property(r0, 20, 21, r28, "msgIntercept");
        msgIntercept = r110;
        Property<RechargeDbBean> r210 = new Property(r0, 21, 22, r15, "currencyType");
        currencyType = r210;
        Property<RechargeDbBean> r111 = new Property(r0, 22, 23, String.class, "platformPayType");
        platformPayType = r111;
        __ALL_PROPERTIES = new Property[]{r9, r7, r8, r11, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r29, r110, r210, r111};
        __ID_PROPERTY = r9;
    }

    public RechargeDbBean_() {
    }

    @Override // io.objectbox.EntityInfo
    public Property<RechargeDbBean>[] getAllProperties() {
        return __ALL_PROPERTIES;
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.b<RechargeDbBean> getCursorFactory() {
        return __CURSOR_FACTORY;
    }

    @Override // io.objectbox.EntityInfo
    public String getDbName() {
        return "RechargeDbBean";
    }

    @Override // io.objectbox.EntityInfo
    public Class<RechargeDbBean> getEntityClass() {
        return __ENTITY_CLASS;
    }

    @Override // io.objectbox.EntityInfo
    public int getEntityId() {
        return 23;
    }

    @Override // io.objectbox.EntityInfo
    public String getEntityName() {
        return "RechargeDbBean";
    }

    @Override // io.objectbox.EntityInfo
    public io.objectbox.internal.c<RechargeDbBean> getIdGetter() {
        return __ID_GETTER;
    }

    @Override // io.objectbox.EntityInfo
    public Property<RechargeDbBean> getIdProperty() {
        return __ID_PROPERTY;
    }
}
