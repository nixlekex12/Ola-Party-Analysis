package com.yy.hiyo.game.framework.module.group.gamegroup;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @SerializedName("groupId")
    @Nullable
    private final String a;

    @SerializedName("uri")
    @Nullable
    private final String b;

    @Expose(deserialize = false, serialize = false)
    @Nullable
    private IComGameCallAppCallBack c;

    @SerializedName("seq")
    @Nullable
    private final String d;

    @SerializedName("params")
    @Nullable
    private final String e;

    @SerializedName("code")
    private int f;

    @SerializedName("errorMsg")
    @NotNull
    private String g;

    @SerializedName("response")
    @Nullable
    private String h;

    @SerializedName("notify")
    @Nullable
    private String i;

    @SerializedName("urlUtf8Encode")
    private boolean j;

    public e(@Nullable String r1, @Nullable String r2) {
        this.a = r1;
        this.b = r2;
        this.g = "";
    }

    @Nullable
    public final IComGameCallAppCallBack a() {
        return this.c;
    }

    @Nullable
    public final String b() {
        return this.a;
    }

    @Nullable
    public final String c() {
        return this.e;
    }

    @Nullable
    public final String d() {
        return this.b;
    }

    public final boolean e() {
        return this.j;
    }

    public final void f(@Nullable IComGameCallAppCallBack r1) {
        this.c = r1;
    }

    public final void g(int r1) {
        this.f = r1;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void i(@Nullable String r1) {
        this.i = r1;
    }

    public final void j(@Nullable String r1) {
        this.h = r1;
    }

    public final void k(boolean r1) {
        this.j = r1;
    }

    @NotNull
    public String toString() {
        return "GroupRequestEntity(groupId=" + this.a + ", uri=" + this.b + ", seq=" + this.d + ", params=" + this.e + ", code=" + this.f + ", errorMsg='" + this.g + "', response=" + this.h + ", notify=" + this.i + ", useUrlUtf8Encode=" + this.j + ')';
    }
}
