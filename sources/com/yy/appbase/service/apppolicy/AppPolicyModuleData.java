package com.yy.appbase.service.apppolicy;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class AppPolicyModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "policy_check_status")
    private boolean policyCheckStatus;

    @KvoFieldAnnotation(name = "policy_version_upgraded")
    private boolean policyVersionUpgraded;

    @KvoFieldAnnotation(name = "show_policy_popup")
    private boolean showPolicyPopup;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public AppPolicyModuleData() {
        this.showPolicyPopup = true;
    }

    public final boolean getPolicyCheckStatus() {
        return this.policyCheckStatus;
    }

    public final boolean getPolicyVersionUpgraded() {
        return this.policyVersionUpgraded;
    }

    public final boolean getShowPolicyPopup() {
        return this.showPolicyPopup;
    }

    public final void setPolicyCheckStatus(boolean r2) {
        setValue("policy_check_status", Boolean.valueOf(r2));
    }

    public final void setPolicyVersionUpgraded(boolean r4) {
        m.l("AppPolicyModuleData", "policyVersionUpgraded: " + r4, new Object[0]);
        setValue("policy_version_upgraded", Boolean.valueOf(r4));
    }

    public final void setShowPolicyPopup(boolean r2) {
        setValue("show_policy_popup", Boolean.valueOf(r2));
    }
}
