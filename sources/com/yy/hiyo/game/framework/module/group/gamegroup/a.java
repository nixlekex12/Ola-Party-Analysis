package com.yy.hiyo.game.framework.module.group.gamegroup;

import com.yy.base.logger.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public class a {

    @NotNull
    public static final C1844a d = null;

    @NotNull
    private final String a;

    @NotNull
    private final List<com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.b> b;

    @Nullable
    private com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a c;

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.group.gamegroup.a$a, reason: collision with other inner class name */
    public static final class C1844a {
        private C1844a() {
        }

        public /* synthetic */ C1844a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C1844a(null);
    }

    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "groupId");
        this.a = r2;
        this.b = new ArrayList();
    }

    @NotNull
    protected final List<com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.b> a() {
        return this.b;
    }

    public void b(@NotNull String r2, @NotNull com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a r3) {
        Intrinsics.checkNotNullParameter(r2, "groupId");
        Intrinsics.checkNotNullParameter(r3, "notifier");
        this.c = r3;
        this.b.clear();
    }

    public final void c() {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.b) r0.next()).deInit();
        goto L4
    L6:
        this.b.clear();
    }

    public final void d(@NotNull e r3) {
        Intrinsics.checkNotNullParameter(r3, "requestEntity");
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (((com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.b) r0.next()).a(r3) == false) goto L4;
        return;
    L8:
        m.d("GGTAG_BaseGroupProcessorCenter", "no processor handle the request!!!" + r3, new Object[0]);
    }
}
