package com.tencent.monet.d;

import android.opengl.EGLContext;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.monet.api.IMonetProcessor;
import com.tencent.monet.api.MonetContext;
import com.tencent.monet.api.data.MonetPacket;
import com.tencent.monet.api.inputstream.IMonetInputStream;
import com.tencent.monet.api.inputstream.IMonetSurfaceInputStream;
import com.tencent.monet.api.module.IMonetModule;
import com.tencent.monet.api.module.IMonetSingleInputModule;
import com.tencent.monet.api.outputstream.IMonetOutputStream;
import com.tencent.monet.api.outputstream.OnNewPacketAvailableListener;
import com.tencent.monet.module.MonetModuleInner;
import com.tencent.monet.module.operator.common.MonetOperatorData;
import com.tencent.monet.process.core.MonetProcessData;
import com.tencent.monet.process.core.MonetProcessParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class i implements IMonetProcessor {
    private MonetContext a;
    private IMonetModule b;
    private ArrayList<IMonetInputStream> c;
    private IMonetOutputStream d;
    private h e;
    private com.tencent.monet.b.b f;

    class a implements com.tencent.monet.b.b {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // com.tencent.monet.b.b
        public void a() {
            if (i.b(this.a) != null) goto L5;
            return;
        L5:
            if ((i.b(this.a) instanceof com.tencent.monet.c.a) == false) goto L9;
            ((com.tencent.monet.c.a) i.b(this.a)).a();
            return;
        }

        @Override // com.tencent.monet.b.b
        public void a(@NonNull String r2, @NonNull MonetPacket r3) {
            i.e(this.a, r2, r3);
        }
    }

    public i() {
        this.a = null;
        this.c = new ArrayList();
        this.f = new a(this);
        com.tencent.monet.e.b.f("MonetProcessor", "createMonetProcessor, ptr=" + this);
    }

    public static /* synthetic */ void a(i r0) {
        r0.d();
    }

    static /* synthetic */ IMonetOutputStream b(i r0) {
        return r0.d;
    }

    @NonNull
    private List<MonetProcessParams> c(@NonNull MonetPacket r3) {
        ArrayList r0 = new ArrayList();
        if (this.b != null) goto L5;
        return r0;
    L5:
        Map<String, String> r4 = r3.getPacketParameter();
        return ((MonetModuleInner) this.b).parseParameters(r4);
    }

    private /* synthetic */ void d() {
        j();
    }

    static /* synthetic */ void e(i r0, String r1, MonetPacket r2) {
        r0.g(r1, r2);
    }

    private void f(MonetModuleInner r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        ArrayList<MonetProcessParams> r5 = r4.getModuleProcessParams();
        if (r5 != null) goto L7;
        return;
    L7:
        if (r5.size() == 0) goto L15;
        int r0 = 0;
    L11:
        if (r0 >= r5.size()) goto L16;
        this.e.k(r5.get(r0));
        r0 = r0 + 1;
        goto L11
    L16:
        return;
    }

    private void g(@NonNull String r4, @NonNull MonetPacket r5) {
        if (this.e != null) goto L5;
        return;
    L5:
        k((MonetModuleInner) this.b);
        f((MonetModuleInner) this.b);
        ArrayList<MonetProcessData> r0 = new ArrayList();
        r0.add(new MonetProcessData(r5, c(r5), r4));
        this.e.m(r0);
    }

    private boolean h(@NonNull IMonetModule r1, @NonNull IMonetModule r2) {
        if ((r1 instanceof IMonetSingleInputModule) == true) goto L5;
        return false;
    L5:
        if ((r2 instanceof IMonetSingleInputModule) == false) goto L10;
        return true;
    L10:
        return false;
    }

    private boolean i(@NonNull ArrayList<IMonetInputStream> r4, @NonNull ArrayList<MonetOperatorData> r5) {
        int r2 = 0;
        if (r5.size() == r4.size()) goto L6;
        return false;
    L6:
        if (r2 >= r4.size()) goto L8;
        ((com.tencent.monet.b.a) r4.get(r2)).a(r5.get(r2));
        r2 = r2 + 1;
        goto L6
    L8:
        return true;
    }

    private void j() {
        i(this.c, ((MonetModuleInner) this.b).getInputData());
        String r0 = ((MonetModuleInner) this.b).getProtocol();
        this.e.r(r0);
    }

    private void k(MonetModuleInner r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        Size r0 = null;
        IMonetOutputStream r1 = this.d;
        if (r1 != null) goto L7;
    L9:
        if (r0 == null) goto L12;
        r4.setCommonParameters("surface_width", Integer.toString(r0.getWidth()));
        r4.setCommonParameters("surface_height", Integer.toString(r0.getHeight()));
        return;
    L12:
        return;
    L7:
        if ((r1 instanceof com.tencent.monet.c.b) == false) goto L9;
        r0 = ((com.tencent.monet.c.b) r1).b();
        goto L9
    }

    @Override // com.tencent.monet.api.IMonetProcessor
    public synchronized void destroy() {
        monitor-enter(this);
        Iterator<IMonetInputStream> r0 = this.c.iterator();     // Catch: Throwable -> L19
    L5:
        if (r0.hasNext() == false) goto L9;
        IMonetInputStream r1 = r0.next();     // Catch: Throwable -> L19
        if ((r1 instanceof com.tencent.monet.b.a) == false) goto L5;
        ((com.tencent.monet.b.a) r1).destroy();     // Catch: Throwable -> L19
        goto L5
    L9:
        this.c.clear();     // Catch: Throwable -> L19
        IMonetOutputStream r2 = this.d;     // Catch: Throwable -> L19
        if (r2 != null) goto L12;
    L14:
        this.d = null;     // Catch: Throwable -> L19
        this.b = null;     // Catch: Throwable -> L19
        h r3 = this.e;     // Catch: Throwable -> L19
        if (r3 == null) goto L17;
        r3.h();     // Catch: Throwable -> L19
        this.e = null;     // Catch: Throwable -> L19
    L17:
        monitor-exit(this);
        return;
    L12:
        if ((r2 instanceof com.tencent.monet.c.a) == false) goto L14;
        ((com.tencent.monet.c.a) r2).destroy();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    @Override // com.tencent.monet.api.IMonetProcessor
    @Nullable
    public MonetContext initialize() {
        return initialize(null);
    }

    @Override // com.tencent.monet.api.IMonetProcessor
    @Nullable
    public synchronized MonetContext initialize(@Nullable EGLContext r3) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.e == null) goto L8;
        com.tencent.monet.e.b.f("MonetProcessor", "duplicate initialize." + this);     // Catch: Throwable -> L14
        MonetContext r4 = this.a;     // Catch: Throwable -> L14
        monitor-exit(this);
        return r4;
    L8:
        h r0 = new h();     // Catch: Throwable -> L14
        MonetContext r5 = r0.g(r3);     // Catch: Throwable -> L14
        if (r5 == null) goto L11;
        this.e = r0;     // Catch: Throwable -> L14
        this.a = r5;     // Catch: Throwable -> L14
        com.tencent.monet.e.b.f("MonetProcessor", "initialize success." + this);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return r5;
    L11:
        com.tencent.monet.e.b.c("MonetProcessor", "initialize failed. ptr=" + this);     // Catch: Throwable -> L14
        goto L12
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.monet.api.IMonetProcessor
    public synchronized void loadModule(@NonNull IMonetSingleInputModule r4, @NonNull IMonetInputStream r5, @NonNull IMonetOutputStream r6) {
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L4:
        if (this.e == null) goto L24;
        if (this.c.size() != 0) goto L22;
        if ((r4 instanceof MonetModuleInner) == false) goto L20;
        MonetModuleInner r0 = (MonetModuleInner) r4;     // Catch: Throwable -> L25
        String r1 = r0.getProtocol();     // Catch: Throwable -> L25
        if (this.e.n(r1) == false) goto L12;
    L16:
        ((com.tencent.monet.b.a) r5).a(r0.getInputData().get(0));     // Catch: Throwable -> L25
        this.b = r4;     // Catch: Throwable -> L25
        this.c.clear();     // Catch: Throwable -> L25
        this.c.add(r5);     // Catch: Throwable -> L25
        this.d = r6;     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L12:
        if (r1.isEmpty() == true) goto L16;
        throw new IllegalStateException("module init failed");     // Catch: Throwable -> L25
    L20:
        throw new IllegalStateException("invalid module.");     // Catch: Throwable -> L25
    L22:
        throw new IllegalStateException("duplicate loadModule.");     // Catch: Throwable -> L25
    L24:
        throw new IllegalStateException("not initialize.");     // Catch: Throwable -> L25
    }

    @Override // com.tencent.monet.api.IMonetProcessor
    public synchronized void run() {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (this.e == null) goto L19;
        if (this.c.size() == 0) goto L17;
        Iterator<IMonetInputStream> r0 = this.c.iterator();     // Catch: Throwable -> L20
    L9:
        if (r0.hasNext() == false) goto L13;
        IMonetInputStream r1 = r0.next();     // Catch: Throwable -> L20
        if ((r1 instanceof IMonetSurfaceInputStream) == false) goto L9;
        ((com.tencent.monet.b.c) r1).h(this.f);     // Catch: Throwable -> L20
        goto L9
    L13:
        this.e.j((OnNewPacketAvailableListener) this.d);     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L17:
        throw new IllegalStateException("not load module");     // Catch: Throwable -> L20
    L19:
        throw new IllegalStateException("not call initialize or initialize failed");     // Catch: Throwable -> L20
    }

    @Override // com.tencent.monet.api.IMonetProcessor
    public synchronized void updateModule(@Nullable IMonetModule r2) {
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L4:
        if (this.e == null) goto L24;
        if (this.c.size() == 0) goto L22;
        if (r2 != null) goto L11;
        this.b = null;     // Catch: Throwable -> L25
        this.e.r(null);     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L11:
        IMonetModule r0 = this.b;     // Catch: Throwable -> L25
        if (r0 != null) goto L14;
    L18:
        this.b = r2;     // Catch: Throwable -> L25
        this.e.l(new j(this));     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L14:
        if (h(r0, r2) == true) goto L18;
        throw new IllegalStateException("module mode not the same.");     // Catch: Throwable -> L25
    L22:
        throw new IllegalStateException("not load module");     // Catch: Throwable -> L25
    L24:
        throw new IllegalStateException("not initialize.");     // Catch: Throwable -> L25
    }
}
