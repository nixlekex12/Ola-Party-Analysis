package com.joyy.hiyo.setting.security.password;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.http.BaseRes;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class VerifyQuestionsRes extends BaseRes {

    @SerializedName("token")
    @NotNull
    private String d;

    @SerializedName("q_and_as")
    @NotNull
    private String e;

    @SerializedName("rest_count")
    private int f;

    @SerializedName("rest_ttl")
    private int g;

    @NotNull
    private final kotlin.j h;

    public static final class a {

        @SerializedName("id")
        @NotNull
        private String a;

        @SerializedName("passed")
        private boolean b;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }

        public a(@NotNull String r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "id");
            this.a = r2;
            this.b = r3;
        }

        public /* synthetic */ a(String r1, boolean r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = "";
        L6:
            if ((r3 & 2) == 0) goto L8;
            r2 = false;
        L8:
            this(r1, r2);
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        public final boolean b() {
            return this.b;
        }
    }

    public VerifyQuestionsRes() {
        this.d = "";
        this.e = "";
        this.h = kotlin.k.b(new VerifyQuestionsRes$questionResult$2(this));
    }

    @NotNull
    public final String d() {
        return this.e;
    }

    @NotNull
    public final List<a> e() {
        return (List) this.h.getValue();
    }

    public final int f() {
        return this.f;
    }

    public final int g() {
        return this.g;
    }

    @NotNull
    public final String h() {
        return this.d;
    }
}
