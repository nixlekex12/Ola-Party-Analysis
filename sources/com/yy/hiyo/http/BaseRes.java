package com.yy.hiyo.http;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class BaseRes {

    @SerializedName("result_code")
    @NotNull
    private String a;

    @NotNull
    private final kotlin.j b;

    @SerializedName("result_desc")
    @NotNull
    private String c;

    public BaseRes() {
        this.a = "";
        this.b = kotlin.k.b(new BaseRes$resultCode$2(this));
        this.c = "";
    }

    public static final /* synthetic */ String a(BaseRes r0) {
        return r0.a;
    }

    public final int b() {
        return ((Number) this.b.getValue()).intValue();
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public String toString() {
        return "BaseRes(resultCode='" + this.a + "', resultDesc='" + this.c + "')";
    }
}
