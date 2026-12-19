package com.duowan.hiyo.virtualscene.module.dressup;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final C0297a e = null;

    @SerializedName("format")
    @NotNull
    private final String a;

    @SerializedName("avatar")
    @NotNull
    private final b b;

    @SerializedName(UserInfoKS.kvo_scene)
    @NotNull
    private final b c;

    @SerializedName("bodyWithoutBg")
    @NotNull
    private final b d;

    /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.module.dressup.a$a, reason: collision with other inner class name */
    public static final class C0297a {
        private C0297a() {
        }

        public /* synthetic */ C0297a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new C0297a(null);
    }

    public a() {
        this.a = "";
        this.b = new b();
        this.c = new b();
        this.d = new b();
    }

    @NotNull
    public final b a() {
        return this.b;
    }

    @NotNull
    public final b b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "DressScreenshotData(format='" + this.a + "', avatar=" + this.b + ", scene=" + this.c + ')';
    }
}
