package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.yy.hiyo.bbs.base.bean.a1;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 {

    @NotNull
    public static final a c = null;

    @NotNull
    private final o a;

    @NotNull
    private final List<a1> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b0 a() {
            return new b0(new o(kotlin.collections.r.m(), kotlin.collections.r.m(), kotlin.collections.r.m()), kotlin.collections.r.m());
        }
    }

    static {
        c = new a(null);
    }

    public b0(@NotNull o r2, @NotNull List<a1> r3) {
        Intrinsics.checkNotNullParameter(r2, "allHotTagsData");
        Intrinsics.checkNotNullParameter(r3, "allTopics");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final o a() {
        return this.a;
    }

    @NotNull
    public final List<a1> b() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "TopicsAndHotTags(allTopics=" + this.b + ", allHotTagsData=" + this.a + ')';
    }
}
