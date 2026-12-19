package org.chromium.support_lib_boundary;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
public interface WebSettingsBoundaryInterface {

    @Retention(RetentionPolicy.SOURCE)
    public @interface AttributionBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ForceDarkBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface WebAuthnSupport {
    }

    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface WebViewMediaIntegrityApiStatus {
    }

    int getAttributionBehavior();

    int getDisabledActionModeMenuItems();

    boolean getEnterpriseAuthenticationAppLinkPolicyEnabled();

    int getForceDark();

    int getForceDarkBehavior();

    boolean getOffscreenPreRaster();

    Set<String> getRequestedWithHeaderOriginAllowList();

    boolean getSafeBrowsingEnabled();

    Map<String, Object> getUserAgentMetadataMap();

    int getWebAuthnSupport();

    int getWebViewMediaIntegrityApiDefaultStatus();

    Map<String, Integer> getWebViewMediaIntegrityApiOverrideRules();

    boolean getWillSuppressErrorPage();

    boolean isAlgorithmicDarkeningAllowed();

    void setAlgorithmicDarkeningAllowed(boolean r1);

    void setAttributionBehavior(int r1);

    void setDisabledActionModeMenuItems(int r1);

    void setEnterpriseAuthenticationAppLinkPolicyEnabled(boolean r1);

    void setForceDark(int r1);

    void setForceDarkBehavior(int r1);

    void setOffscreenPreRaster(boolean r1);

    void setRequestedWithHeaderOriginAllowList(Set<String> r1);

    void setSafeBrowsingEnabled(boolean r1);

    void setUserAgentMetadataFromMap(Map<String, Object> r1);

    void setWebAuthnSupport(int r1);

    void setWebViewMediaIntegrityApiStatus(int r1, Map<String, Integer> r2);

    void setWillSuppressErrorPage(boolean r1);
}
