package com.yy.appbase.unifyconfig;

import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final enum UnifyConfig extends Enum<UnifyConfig> {
    private static final /* synthetic */ UnifyConfig[] $VALUES = null;
    public static final UnifyConfig INSTANCE = null;
    private f mConfigController;

    static {
        UnifyConfig r0 = new UnifyConfig("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new UnifyConfig[]{r0};
    }

    private UnifyConfig(String r1, int r2) {
        super(r1, r2);
    }

    public static UnifyConfig valueOf(String r1) {
        return (UnifyConfig) Enum.valueOf(UnifyConfig.class, r1);
    }

    public static UnifyConfig[] values() {
        return (UnifyConfig[]) $VALUES.clone();
    }

    public List<BssCode> bssCodesNewCountryStrictMatch() {
        ArrayList r0 = new ArrayList(5);
        r0.add(BssCode.HOME_CONFIG);
        return r0;
    }

    @Nullable
    public <D extends com.yy.appbase.unifyconfig.config.a> com.yy.appbase.unifyconfig.config.a fetchConfigData(BssCode r2, e<D> r3) {
        return fetchConfigData(r2, false, r3);
    }

    @Nullable
    public <D extends com.yy.appbase.unifyconfig.config.a> com.yy.appbase.unifyconfig.config.a fetchConfigData(BssCode r4, boolean r5, e<D> r6) {
        registerListener(r4, r6);
        com.yy.appbase.unifyconfig.config.a r7 = getConfigData(r4);
        Object[] r0 = new Object[3];
        boolean r1 = false;
        r0[0] = r4;
        if (r7 != null) goto L5;
        r1 = true;
    L5:
        r0[1] = Boolean.valueOf(r1);
        r0[2] = Boolean.valueOf(r5);
        m.l("UnifyConfig", "fetchConfigData bssCode: %s, data == null: %b, forceRequest %b", r0);
        if (r7 == null) goto L8;
        if (r5 == true) goto L8;
    L11:
        return r7;
    L8:
        f r8 = this.mConfigController;
        if (r8 == null) goto L11;
        r8.g9(r4);
        goto L11
    }

    @Nullable
    public com.yy.appbase.unifyconfig.config.a getConfigData(BssCode r2) {
        f r0 = this.mConfigController;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.ds(r2);
    }

    @Nullable
    public <D extends com.yy.appbase.unifyconfig.config.a> com.yy.appbase.unifyconfig.config.a getConfigData(BssCode r1, e<D> r2) {
        registerListener(r1, r2);
        return getConfigData(r1);
    }

    public <T> T getConfigDataBySpecifiedType(BssCode r2) {
        f r0 = this.mConfigController;
        if (r0 != null) goto L5;
        return null;
    L5:
        return (T) r0.ds(r2);
    }

    public String getLocalDefaultConfigJson(BssCode r2) {
        f r0 = this.mConfigController;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.iD(r2);
    }

    @Nullable
    public Collection<BssCode> getRegisterCodeList() {
        f r0 = this.mConfigController;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.Hd();
    }

    public List<BssCode> getRequestBssCode() {
        if (com.yy.appbase.account.b.n() > 0) goto L10;
        ArrayList r0 = new ArrayList(21);
        r0.add(BssCode.APP_POLICY_CONFIG);
        r0.add(BssCode.LOGIN_TYPE_CONFIG);
        r0.add(BssCode.HIIDO_EVENT_FILTER);
        r0.add(BssCode.DEFAULT_IP_CONFIG);
        r0.add(BssCode.CAMPAIGN_DP);
        r0.add(BssCode.PACKAGE_CHANNEL_DEEP_LINK);
        r0.add(BssCode.AF_FIREBASE_STAT_CONFIG);
        r0.add(BssCode.PRE_RESOLVE_HOSTS);
        r0.add(BssCode.BBS_CONFIG);
        r0.add(BssCode.HOME_CONFIG);
        r0.add(BssCode.PRE_CONNECT);
        r0.add(BssCode.NETWORK);
        r0.add(BssCode.PERFORMANCE_CONFIG);
        r0.add(BssCode.GROWTH);
        r0.add(BssCode.GROWTH_BUSINESS);
        r0.add(BssCode.WEB_PRELOAD_CONFIG);
        r0.add(BssCode.DP_JUMP_OPT_CONFIG);
        r0.add(BssCode.USER_GUIDE_CONFIG);
        r0.add(BssCode.STATISTICS_SAMPLE_CONFIG);
        r0.add(BssCode.PUSH_CLEAR_CONFIG);
        r0.add(BssCode.LOGIN_COMMON);
        r0.add(BssCode.LOGIN_BG);
        r0.add(BssCode.FEEDBACK_ENTRY_SWITCH);
        if (com.yy.base.env.a.c() == false) goto L7;
        BssCode r1 = BssCode.HAGO_APP_BACKUP_HOST;
    L8:
        r0.add(r1);
        r0.add(BssCode.HOST_REPLACE_CONFIG);
        return r0;
    L7:
        r1 = BssCode.PARTY_APP_BACKUP_HOST;
        goto L8
    L10:
        return null;
    }

    public void initController(f r1) {
        this.mConfigController = r1;
    }

    public void onLoginSuccess() {
        f r0 = this.mConfigController;
        if (r0 == null) goto L6;
        r0.f2();
        return;
    }

    public <D extends com.yy.appbase.unifyconfig.config.a> boolean registerListener(BssCode r2, e<D> r3) {
        f r0 = this.mConfigController;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.Xg(r2, r3);
    }

    public <D extends com.yy.appbase.unifyconfig.config.a> void unregisterListener(BssCode r2, e<D> r3) {
        f r0 = this.mConfigController;
        if (r0 == null) goto L6;
        r0.kf(r2, r3);
        return;
    }
}
