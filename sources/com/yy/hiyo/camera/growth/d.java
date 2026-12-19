package com.yy.hiyo.camera.growth;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    private int a;
    private int b;

    @Nullable
    private String c;
    private int d;

    @Nullable
    private List<a> e;

    public static final class a {

        @Nullable
        private String a;

        @Nullable
        private String b;
        private int c;

        public a() {
        }

        @Nullable
        public final String a() {
            return this.a;
        }

        public final int b() {
            return this.c;
        }

        @Nullable
        public final String c() {
            return this.b;
        }

        public final void d(@Nullable String r1) {
            this.a = r1;
        }

        public final void e(int r1) {
            this.c = r1;
        }

        public final void f(@Nullable String r1) {
            this.b = r1;
        }

        @NotNull
        public String toString() {
            return "LeadChannel{ id='" + this.a + "', url='" + this.b + "', pluginType=" + this.c + " }";
        }
    }

    public d() {
        this.a = 3;
    }

    @Nullable
    public final List<a> a() {
        return this.e;
    }

    public final int b() {
        return this.d;
    }

    public final int c() {
        return this.a;
    }

    public final int d() {
        return this.b;
    }

    @Nullable
    public final String e() {
        return this.c;
    }

    public final void f(@Nullable List<a> r1) {
        this.e = r1;
    }

    public final void g(int r1) {
        this.d = r1;
    }

    public final void h(int r1) {
        this.b = r1;
    }

    public final void i(@Nullable String r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("SchemeLeadData{ showMax=");
        r0.append(this.a);
        r0.append(", source=");
        r0.append(this.b);
        r0.append(", title='");
        r0.append(this.c);
        r0.append("', pluginType=");
        r0.append(this.d);
        r0.append(", channelList=");
        List<a> r1 = this.e;
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.size());
    L6:
        r0.append(r2);
        r0.append('-');
        r0.append(this.e);
        r0.append('}');
        return r0.toString();
    L5:
        r2 = null;
        goto L6
    }
}
