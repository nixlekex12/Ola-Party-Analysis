package com.hiyo.grace.components.dispatcher;

import com.hago.kmmbase.g;
import com.hiyo.grace.a0;
import com.hiyo.grace.components.DefaultNetworkDispatcher;
import com.hiyo.grace.components.config.GlobalNetFlow;
import com.hiyo.grace.components.config.d;
import com.hiyo.grace.q0;
import com.hiyo.netlibbase.NetLibDef;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class NetLibDispatcherItem implements com.hiyo.grace.dispatcher.network.a {

    @NotNull
    public static final a f = null;
    private final int a;

    @NotNull
    private final DispatchType b;

    @NotNull
    private final DefaultNetworkDispatcher.b c;

    @NotNull
    private final a0 d;

    @NotNull
    private final ConcurrentHashMap<String, NetLibDef> e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DispatchType.values().length];
            r0[DispatchType.DOWNLOADER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L16
        L31:
            r0[DispatchType.IMAGELOADER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L17
        L47:
            r0[DispatchType.VIDEODOWNLOADER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L18
        L35:
            r0[DispatchType.LOGIN.ordinal()] = 4;     // Catch: NoSuchFieldError -> L19
        L39:
            r0[DispatchType.UPLOAD.ordinal()] = 5;     // Catch: NoSuchFieldError -> L20
        L27:
            r0[DispatchType.HTTP.ordinal()] = 6;     // Catch: NoSuchFieldError -> L21
        L41:
            r0[DispatchType.HTTP_RPC.ordinal()] = 7;     // Catch: NoSuchFieldError -> L22
        L43:
            r0[DispatchType.GENERAL.ordinal()] = 8;     // Catch: NoSuchFieldError -> L23
        L33:
            r0[DispatchType.WEBSOCKET.ordinal()] = 9;     // Catch: NoSuchFieldError -> L24
        L37:
            r0[DispatchType.WEB.ordinal()] = 10;     // Catch: NoSuchFieldError -> L25
        L29:
            r0[DispatchType.DEFAULT.ordinal()] = 11;     // Catch: NoSuchFieldError -> L26
        L14:
            a = r0;
        }
    }

    static {
        f = new a(null);
    }

    public NetLibDispatcherItem(int r2, @NotNull DispatchType r3, @NotNull DefaultNetworkDispatcher.b r4, @NotNull a0 r5) {
        Intrinsics.checkNotNullParameter(r3, "dispatchType");
        Intrinsics.checkNotNullParameter(r4, "configProvider");
        Intrinsics.checkNotNullParameter(r5, "graceContext");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = new ConcurrentHashMap();
        g r6 = r5.logger();
        if (r6 == null) goto L6;
        r6.i("NetLibDispatcherItem", "init netLib dispatcher for " + r3);
        return;
    }

    public static final /* synthetic */ a0 b(NetLibDispatcherItem r0) {
        return r0.d;
    }

    public static final /* synthetic */ int c(NetLibDispatcherItem r0) {
        return r0.a;
    }

    private final GlobalNetFlow f(d r4, DispatchType r5) {
        if (r4 != null) goto L4;
        GlobalNetFlow r6 = null;
    L19:
        g r0 = this.d.logger();
        if (r0 == null) goto L26;
        StringBuilder r1 = new StringBuilder();
        r1.append("dispatch ");
        r1.append(r5.getDesc());
        r1.append(", config exist = ");
        if (r6 == null) goto L24;
        boolean r7 = true;
    L25:
        r1.append(r7);
        r0.i("NetLibDispatcherItem", r1.toString());
        goto L26
    L24:
        r7 = false;
    L26:
        return r6;
    L4:
        switch(b.a[r5.ordinal()]) {
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L15;
            case 4: goto L14;
            case 5: goto L13;
            case 6: goto L12;
            case 7: goto L11;
            case 8: goto L10;
            case 9: goto L9;
            case 10: goto L8;
            case 11: goto L7;
            default: goto L6;
        };
    L7:
        r6 = r4.a();
        goto L19
    L8:
        r6 = r4.j();
        goto L19
    L9:
        r6 = r4.k();
        goto L19
    L10:
        r6 = r4.c();
        goto L19
    L11:
        r6 = r4.e();
        goto L19
    L12:
        r6 = r4.d();
        goto L19
    L13:
        r6 = r4.h();
        goto L19
    L14:
        r6 = r4.g();
        goto L19
    L15:
        r6 = r4.i();
        goto L19
    L16:
        r6 = r4.f();
        goto L19
    L17:
        r6 = r4.b();
        goto L19
    L6:
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v5, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v9 */
    private final NetLibDef h(GlobalNetFlow r4) {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (k(r4) == false) goto L12;
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        final Ref$ObjectRef r1 = new Ref$ObjectRef();
        r4.e(new NetLibDispatcherItem$findTargetNetLib$1(this, r0, r1));
        String r5 = (String) r0.element;
        ?? r6 = r5;
        if (r5 != null) goto L8;
        r6 = (String) r1.element;
    L8:
        r0.element = r6;
        return l(r6);
    L12:
        return null;
    }

    private final NetLibDef i(String r7, String r8) {
        String r9 = com.hiyo.grace.bridge.d.d(r7);
        NetLibDef r0 = this.e.get(r9);
        boolean r1 = true;
        if (r0 == null) goto L12;
        q0 r3 = this.d.s();
        if (r3 != null) goto L7;
    L9:
        boolean r4 = false;
    L10:
        if (r4 == true) goto L12;
        return r0;
    L7:
        if (r3.a(this.d, r0.getNetLibName()) != true) goto L9;
        r4 = true;
    L12:
        com.hiyo.grace.components.dispatcher.config.a r2 = this.c.getConfig();
        NetLibDef r5 = null;
        if (r2 == null) goto L15;
        d r6 = r2.d();
    L16:
        g r10 = this.d.logger();
        GlobalNetFlow r11 = f(r6, this.b);
        if (r11 == null) goto L19;
        r5 = h(r11);
    L24:
        if (r10 == null) goto L26;
        r10.i("NetLibDispatcherItem", "select mNetLibraryType = " + r5);
    L26:
        if (r6 == null) goto L35;
        if (r9 != null) goto L29;
    L32:
        if (r1 == true) goto L35;
        if (r5 == null) goto L35;
        this.e.put(r9, r5);
        goto L35
    L29:
        if (r9.length() == 0) goto L32;
        r1 = false;
    L35:
        return r5;
    L19:
        NetLibDef r12 = l(r8);
        if (r12 == null) goto L22;
        r5 = r12;
        goto L24
    L22:
        if (r6 == null) goto L24;
        r5 = h(r6.a());
        goto L24
    L15:
        r6 = null;
        goto L16
    }

    private final boolean k(GlobalNetFlow r2) {
        if (r2 != null) goto L4;
    L6:
        return false;
    L4:
        if (r2.d() != 100) goto L6;
        return true;
    }

    private final NetLibDef l(String r3) {
        if (r3 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L17;
        String r4 = r3.toUpperCase(Locale.ROOT);     // Catch: Throwable -> L14
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toUpperCase(Locale.ROOT)");     // Catch: Throwable -> L14
        return NetLibDef.valueOf(r4);
    L18:
        return null;
    L17:
        return null;
    L4:
        if (r3.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    @Override // com.hiyo.grace.dispatcher.c
    public void a() {
        this.e.clear();
        g r0 = this.d.logger();
        if (r0 == null) goto L6;
        r0.d("NetLibDispatcherItem", "config update for " + this.b);
        return;
    }

    @Override // com.hiyo.grace.dispatcher.network.a
    @Nullable
    public String j(@Nullable String r1, @Nullable String r2) {
        NetLibDef r3 = i(r1, r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getNetLibName();
    }
}
