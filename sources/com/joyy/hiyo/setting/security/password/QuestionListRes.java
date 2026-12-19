package com.joyy.hiyo.setting.security.password;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.http.BaseRes;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class QuestionListRes extends BaseRes {

    @SerializedName("q_and_as")
    @NotNull
    private String d;

    @NotNull
    private final kotlin.j e;

    public QuestionListRes() {
        this.d = "";
        this.e = kotlin.k.b(new QuestionListRes$questionList$2(this));
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    @NotNull
    public final List<Question> e() {
        return (List) this.e.getValue();
    }
}
