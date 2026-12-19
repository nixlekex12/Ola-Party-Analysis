package com.duowan.sword.core;

import com.duowan.sword.plugin.Issue;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class g implements com.duowan.sword.plugin.f {

    @Nullable
    private List<com.duowan.sword.plugin.b<Issue>> a;

    @NotNull
    private final HashSet<String> b;

    public g() {
        this.b = new HashSet();
    }

    @Override // com.duowan.sword.plugin.f
    public void a(@Nullable String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.b.add(r2);
    }

    @Override // com.duowan.sword.plugin.f
    public void b(@Nullable Issue r3) {
        if (this.a == null) goto L13;
        if (r3 != null) goto L7;
        return;
    L7:
        if (c(r3.getKey()) == false) goto L9;
        return;
    L9:
        List<com.duowan.sword.plugin.b<Issue>> r0 = this.a;
        Intrinsics.e(r0);
        Iterator<com.duowan.sword.plugin.b<Issue>> r1 = r0.iterator();
    L11:
        if (r1.hasNext() == false) goto L16;
        r1.next().accept(r3);
        goto L11
    L16:
        return;
    }

    @Override // com.duowan.sword.plugin.f
    public boolean c(@Nullable String r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        return this.b.contains(r2);
    }

    @Override // com.duowan.sword.plugin.f
    public void d(@NotNull com.duowan.sword.plugin.b<Issue> r3) {
        Intrinsics.checkNotNullParameter(r3, "issueConsumer");
        if (this.a != null) goto L5;
        this.a = new ArrayList(3);
    L5:
        List<com.duowan.sword.plugin.b<Issue>> r0 = this.a;
        Intrinsics.e(r0);
        r0.add(r3);
    }
}
