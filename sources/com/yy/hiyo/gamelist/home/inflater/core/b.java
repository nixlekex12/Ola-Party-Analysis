package com.yy.hiyo.gamelist.home.inflater.core;

import com.yy.hiyo.gamelist.base.bean.d;
import com.yy.hiyo.gamelist.home.adapter.c;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.inflater.RoomGameMatchDataInflater;
import com.yy.hiyo.gamelist.home.q;
import com.yy.hiyo.gamelist.home.r;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    private final Map<com.yy.hiyo.gamelist.home.inflater.core.a, Boolean> a;

    @SourceDebugExtension
    public static final class a implements r.a {
        private boolean a;
        final /* synthetic */ b b;

        a(b r1) {
            this.b = r1;
        }

        private final void i(com.yy.hiyo.gamelist.home.inflater.core.a r2, AModuleData r3, boolean r4) {
            if (r4 == false) goto L4;
            r2.f(r3);
            return;
        L4:
            b.a(this.b).put(r2, Boolean.TRUE);
            r2.c(r3);
            if (this.a == false) goto L9;
            r2.e();
            return;
        }

        private final void j(com.yy.hiyo.gamelist.home.inflater.core.a r2, boolean r3) {
            if (r3 == false) goto L8;
            b.a(this.b).put(r2, Boolean.FALSE);
            if (this.a == false) goto L6;
            r2.b();
        L6:
            r2.d();
            return;
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public void a(@Nullable List<? extends d> r8) {
            if (r8 != null) goto L8;
            Iterator r9 = b.a(this.b).entrySet().iterator();
        L5:
            if (r9.hasNext() == false) goto L7;
            Map.Entry r0 = (Map.Entry) r9.next();
            j((com.yy.hiyo.gamelist.home.inflater.core.a) r0.getKey(), ((Boolean) r0.getValue()).booleanValue());
            goto L5
        L7:
            return;
        L8:
            Iterator r1 = b.a(this.b).entrySet().iterator();
        L10:
            if (r1.hasNext() == false) goto L27;
            Map.Entry r2 = (Map.Entry) r1.next();
            com.yy.hiyo.gamelist.home.inflater.core.a r3 = (com.yy.hiyo.gamelist.home.inflater.core.a) r2.getKey();
            boolean r4 = ((Boolean) r2.getValue()).booleanValue();
            Iterator<T> r5 = r8.iterator();
        L13:
            if (r5.hasNext() == false) goto L22;
            Object r6 = r5.next();
            d r7 = (d) r6;
            if ((r7 instanceof AModuleData) == true) goto L17;
        L19:
            boolean r10 = false;
        L20:
            if (r10 == false) goto L13;
        L23:
            d r11 = (d) r6;
            if (r11 != null) goto L25;
            j(r3, r4);
            goto L10
        L25:
            i(r3, (AModuleData) r11, r4);
            goto L10
        L17:
            if (r3.a((AModuleData) r7) == false) goto L19;
            r10 = true;
            goto L20
        L22:
            r6 = null;
            goto L23
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public /* synthetic */ void d() {
            q.f(this);
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public void f(boolean r3) {
            this.a = true;
            Iterator r4 = b.a(this.b).entrySet().iterator();
        L4:
            if (r4.hasNext() == false) goto L8;
            Map.Entry r0 = (Map.Entry) r4.next();
            com.yy.hiyo.gamelist.home.inflater.core.a r1 = (com.yy.hiyo.gamelist.home.inflater.core.a) r0.getKey();
            if (((Boolean) r0.getValue()).booleanValue() == false) goto L4;
            r1.e();
            goto L4
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public /* synthetic */ void g(d r1) {
            q.c(this, r1);
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public void h() {
            this.a = false;
            Iterator r0 = b.a(this.b).entrySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            Map.Entry r1 = (Map.Entry) r0.next();
            com.yy.hiyo.gamelist.home.inflater.core.a r2 = (com.yy.hiyo.gamelist.home.inflater.core.a) r1.getKey();
            if (((Boolean) r1.getValue()).booleanValue() == false) goto L4;
            r2.b();
            goto L4
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public /* synthetic */ void onBindViewHolder(c r1, int r2) {
            q.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.gamelist.home.r.a
        public /* synthetic */ void onCreateViewHolder(c r1) {
            q.b(this, r1);
        }
    }

    public b(@NotNull r r2) {
        Intrinsics.checkNotNullParameter(r2, "homeManager");
        this.a = new LinkedHashMap();
        r2.addHomeListObserver(new a(this));
        c();
    }

    public static final /* synthetic */ Map a(b r0) {
        return r0.a;
    }

    private final List<com.yy.hiyo.gamelist.home.inflater.core.a> b() {
        return kotlin.collections.r.e(new RoomGameMatchDataInflater());
    }

    private final void c() {
        Iterator<com.yy.hiyo.gamelist.home.inflater.core.a> r0 = b().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        com.yy.hiyo.gamelist.home.inflater.core.a r1 = r0.next();
        this.a.put(r1, Boolean.FALSE);
        goto L4
    }
}
