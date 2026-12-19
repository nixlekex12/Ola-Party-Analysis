package com.yy.hiyo.login.security.setting;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class QuestionTypeInfo {

    @NotNull
    private String digits;

    @NotNull
    private String regex;

    @NotNull
    private String tips;

    @NotNull
    private String type;

    public QuestionTypeInfo() {
        this.type = "";
        this.tips = "";
        this.regex = "";
        this.digits = "";
    }

    @NotNull
    public final String getDigits() {
        return this.digits;
    }

    @NotNull
    public final String getRegex() {
        return this.regex;
    }

    @NotNull
    public final String getTips() {
        return this.tips;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setDigits(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.digits = r2;
    }

    public final void setRegex(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.regex = r2;
    }

    public final void setTips(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.tips = r2;
    }

    public final void setType(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.type = r2;
    }

    @NotNull
    public String toString() {
        return "QuestionTypeInfo(type='" + this.type + "', tips='" + this.tips + "', regex='" + this.regex + "', digits='" + this.digits + "')";
    }
}
