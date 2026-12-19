package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l1 {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final l1 c = null;

    @SerializedName("topTabs")
    @Nullable
    private List<Integer> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
        c = new l1();
    }

    public l1() {
        this.a = kotlin.collections.r.p(new Integer[]{0, 1});
    }
}
