package com.opensource.svgaplayer.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.opensource.svgaplayer.z;

/* JADX INFO: loaded from: classes4.dex */
public class b implements e.a, com.opensource.svgaplayer.cache.d.a {
    private final a a;
    private final com.opensource.svgaplayer.cache.d b;
    private final c c;

    public b(com.opensource.svgaplayer.cache.d r3) {
        this.b = r3;
        a r0 = new a(true);
        this.a = r0;
        this.c = new c();
        r3.d(this);
        r0.f(this);
    }

    private e d(com.opensource.svgaplayer.cache.a r8) {
        com.opensource.svgaplayer.cache.f<?> r0 = this.b.f(r8);
        if (r0 != null) goto L6;
        return null;
    L6:
        if ((r0 instanceof e) == false) goto L9;
        return (e) r0;
    L9:
        return new e((f) r0, true, true, r8, this);
    }

    @Nullable
    private e e(com.opensource.svgaplayer.cache.a r2, boolean r3) {
        e r4 = this.a.e(r2);
        if (r4 == null) goto L6;
        if (r3 == true) goto L6;
        r4.b();
    L6:
        return r4;
    }

    private e f(com.opensource.svgaplayer.cache.a r2, boolean r3) {
        e r0 = d(r2);
        if (r0 == null) goto L6;
        if (r3 == true) goto L6;
        r0.b();
        this.a.a(r2, r0);
    L6:
        return r0;
    }

    @Nullable
    private e i(d r2, boolean r3, boolean r4, long r5) {
        if (r3 == true) goto L5;
        return null;
    L5:
        e r6 = e(r2, r4);
        if (r6 != null) goto L8;
        e r7 = f(r2, r4);
        if (r7 == null) goto L18;
        if (com.opensource.svgaplayer.utils.log.e.d() == false) goto L16;
        j("Loaded resource from cache", r5, r2);
    L16:
        return r7;
    L18:
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L20;
        j("Resource not found in memory cache", r5, r2);
    L20:
        return null;
    L8:
        if (com.opensource.svgaplayer.utils.log.e.d() == false) goto L10;
        j("Loaded resource from active resources", r5, r2);
    L10:
        return r6;
    }

    private static void j(String r0, long r1, com.opensource.svgaplayer.cache.a r3) {
    }

    @Override // com.opensource.svgaplayer.cache.d.a
    public void a(@NonNull com.opensource.svgaplayer.cache.f<?> r3) {
        this.c.a(r3, true);
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L6;
        com.opensource.svgaplayer.utils.log.d.e("MemoryCacheManager", String.format("onResourceRemoved: %s", new Object[]{r3}));
        return;
    }

    @Override // com.opensource.svgaplayer.load.e.a
    public void b(com.opensource.svgaplayer.cache.a r4, e r5) {
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L5;
        com.opensource.svgaplayer.utils.log.d.e("MemoryCacheManager", String.format("onResourceReleased: %s", new Object[]{r5}));
    L5:
        this.a.d(r4);
        if (r5.d() == true) goto L8;
    L10:
        this.c.a(r5, false);
        return;
    L8:
        if (r5.c().getSize() <= 0) goto L10;
        this.b.e(r4, r5);
    }

    public d c(String r2, int r3, int r4) {
        return new d(r2, r3, r4);
    }

    public z g(String r2, int r3, int r4) {
        return h(r2, r3, r4, false);
    }

    public z h(String r9, int r10, int r11, boolean r12) {
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L5;
        long r0 = com.opensource.svgaplayer.trace.a.b();
    L6:
        e r13 = i(c(r9, r10, r11), true, r12, r0);
        if (r13 != null) goto L10;
        return null;
    L10:
        if (r13.c() != null) goto L14;
        com.opensource.svgaplayer.utils.log.d.b("MemoryCacheManager", String.format("loadFromMemory error: memoryResource.getResource() == null, memoryResource:: %s", new Object[]{r13}));
        r13.e();
        return null;
    L14:
        return r13.c().b();
    L5:
        r0 = 0;
        goto L6
    }

    public boolean k(@Nullable z r12) {
        if (r12 != null) goto L7;
        com.opensource.svgaplayer.utils.log.d.b("MemoryCacheManager", "onSvgaAnimationStart entity is null");
        return false;
    L7:
        if (r12.A().isEmpty() == true) goto L9;
        d r2 = c(r12.A(), r12.v(), r12.u());
        e r3 = e(r2, false);
        if (r3 != null) goto L21;
        r3 = new e(new f(r12), true, true, r2, this);
        r3.b();
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L23;
        String r13 = String.format("onResourceAcquired: %s", new Object[]{r3});
    L19:
        com.opensource.svgaplayer.utils.log.d.e("MemoryCacheManager", r13);
    L23:
        this.a.a(r2, r3);
        return true;
    L21:
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L23;
        r13 = String.format("onResourceAcquired: from active:: %s", new Object[]{r3});
        goto L19
    L9:
        if (com.opensource.svgaplayer.d.l() == true) goto L13;
        com.opensource.svgaplayer.utils.log.d.b("MemoryCacheManager", "Resource must have a valid uri");
        return false;
    L13:
        throw new IllegalArgumentException("Resource must have a valid uri");
    }

    public void l(@Nullable z r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.A().isEmpty() == true) goto L7;
        e r5 = this.a.e(c(r4.A(), r4.v(), r4.u()));
        if (r5 == null) goto L14;
        r5.e();
    L14:
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L18;
        com.opensource.svgaplayer.utils.log.d.e("MemoryCacheManager", String.format("release resource: %s", new Object[]{r5}));
        return;
    L18:
        return;
    L7:
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L17;
        com.opensource.svgaplayer.utils.log.d.e("MemoryCacheManager", "release entity uri is empty");
        return;
    }
}
