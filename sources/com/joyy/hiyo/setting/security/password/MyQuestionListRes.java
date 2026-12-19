package com.joyy.hiyo.setting.security.password;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.http.BaseRes;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class MyQuestionListRes extends BaseRes {

    @SerializedName("enable_trust_device")
    private boolean d;

    @SerializedName("q_and_as")
    @NotNull
    private String e;

    @NotNull
    private final kotlin.j f;

    @SerializedName("has_password")
    private boolean g;

    public MyQuestionListRes() {
        this.e = "";
        this.f = kotlin.k.b(new MyQuestionListRes$questionList$2(this));
    }

    public final boolean d() {
        return this.g;
    }

    @NotNull
    public final String e() {
        return this.e;
    }

    @NotNull
    public final List<Question> f() {
        return (List) this.f.getValue();
    }

    public final boolean g() {
        return this.d;
    }
}
