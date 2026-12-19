package com.tencent.tcr.sdk.plugin.manager;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public final List<a> a;
    public long b;
    public boolean c;
    public boolean d;
    public long e;

    public static class a {
        public int a;
        public int b;
        public int c;
        public InterfaceC0626c d;

        public a(int r1, int r2, int r3, InterfaceC0626c r4) {
            this.b = r1;
            this.c = r2;
            this.a = r3;
            this.d = r4;
        }
    }

    public static class b {
        public static final c a = null;

        static {
            a = new c();
        }
    }

    /* JADX INFO: renamed from: com.tencent.tcr.sdk.plugin.manager.c$c, reason: collision with other inner class name */
    public interface InterfaceC0626c {
    }

    public c() {
        this.a = new ArrayList();
        this.b = 0;
        this.c = true;
        this.d = false;
    }
}
