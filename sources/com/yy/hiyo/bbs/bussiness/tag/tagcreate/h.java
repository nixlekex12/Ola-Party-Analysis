package com.yy.hiyo.bbs.bussiness.tag.tagcreate;

import com.yy.hiyo.bbs.base.bean.TagBean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h {

    public static final class a extends h {

        @NotNull
        public static final a a = null;

        static {
            a = new a();
        }

        private a() {
            super(null);
        }
    }

    public static final class b extends h {

        @NotNull
        private final Function1<TagBean, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull Function1<? super TagBean, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            super(null);
            this.a = r2;
        }

        @NotNull
        public final Function1<TagBean, Unit> a() {
            return this.a;
        }
    }

    public static final class c extends h {

        @NotNull
        public static final c a = null;

        static {
            a = new c();
        }

        private c() {
            super(null);
        }
    }

    public static final class d extends h {

        @NotNull
        public static final d a = null;

        static {
            a = new d();
        }

        private d() {
            super(null);
        }
    }

    private h() {
    }

    public /* synthetic */ h(DefaultConstructorMarker r1) {
        this();
    }
}
