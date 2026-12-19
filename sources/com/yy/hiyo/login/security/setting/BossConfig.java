package com.yy.hiyo.login.security.setting;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class BossConfig {

    @SerializedName("is_setting_account_security_visible")
    private boolean isAccountSecurityVisible;

    @SerializedName("is_device_manage_visible_v2")
    private boolean isDeviceManageVisible;

    @SerializedName("is_security_center_visible")
    private boolean isSecurityCenterVisible;

    @SerializedName("is_security_password_enable")
    private boolean isSecurityPasswordEnable;

    @SerializedName("security_questions_type_info")
    @NotNull
    private List<QuestionTypeInfo> questionTypeInfos;

    public BossConfig() {
        this.questionTypeInfos = r.m();
    }

    @NotNull
    public final List<QuestionTypeInfo> getQuestionTypeInfos() {
        return this.questionTypeInfos;
    }

    public final boolean isAccountSecurityVisible() {
        return this.isAccountSecurityVisible;
    }

    public final boolean isDeviceManageVisible() {
        return this.isDeviceManageVisible;
    }

    public final boolean isSecurityCenterVisible() {
        return this.isSecurityCenterVisible;
    }

    public final boolean isSecurityPasswordEnable() {
        return this.isSecurityPasswordEnable;
    }

    public final void setAccountSecurityVisible(boolean r1) {
        this.isAccountSecurityVisible = r1;
    }

    public final void setDeviceManageVisible(boolean r1) {
        this.isDeviceManageVisible = r1;
    }

    public final void setQuestionTypeInfos(@NotNull List<QuestionTypeInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.questionTypeInfos = r2;
    }

    public final void setSecurityCenterVisible(boolean r1) {
        this.isSecurityCenterVisible = r1;
    }

    public final void setSecurityPasswordEnable(boolean r1) {
        this.isSecurityPasswordEnable = r1;
    }
}
