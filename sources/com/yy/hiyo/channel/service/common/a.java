package com.yy.hiyo.channel.service.common;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.v9;
import com.yy.appbase.unifyconfig.config.w9;
import com.yy.appbase.unifyconfig.config.x9;
import com.yy.hiyo.channel.common.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements b {

    @NotNull
    private final Random a;
    private boolean b;

    @NotNull
    private final List<v9> c;

    @NotNull
    private final List<v9> d;
    private int f;
    private int g;

    public a() {
        this.a = new Random(System.currentTimeMillis());
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    private final void b() {
        if (this.b == false) goto L5;
        return;
    L5:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RANDOM_AVATAR_LIST);
        if ((r0 instanceof w9) == false) goto L21;
        List<v9> r1 = this.c;
        w9 r2 = (w9) r0;
        x9 r3 = r2.a();
        if (r3 == null) goto L12;
        List<v9> r4 = r3.a();
        if (r4 == null) goto L12;
    L13:
        r1.addAll(r4);
        List<v9> r5 = this.d;
        x9 r6 = r2.a();
        if (r6 == null) goto L18;
        List<v9> r7 = r6.b();
        if (r7 == null) goto L18;
    L19:
        r5.addAll(r7);
    L18:
        r7 = r.m();
    L12:
        r4 = r.m();
    L21:
        if (this.c.isEmpty() == true) goto L23;
    L26:
        boolean r8 = true;
    L27:
        this.b = r8;
        return;
    L23:
        if (this.d.isEmpty() == false) goto L26;
        r8 = false;
        goto L27
    }

    @NotNull
    public String c() {
        b();
        if (this.c.isEmpty() == false) goto L5;
        return "";
    L5:
        int r0 = this.f;
        this.f = (r0 + 1) % this.c.size();
        boolean r2 = false;
        if (r0 >= 0) goto L8;
    L10:
        if (r2 == false) goto L16;
        String r1 = this.c.get(r0).a();
        if (r1 != null) goto L15;
        return "";
    L15:
        return r1;
    L16:
        return "";
    L8:
        if (r0 > r.o(this.c)) goto L10;
        r2 = true;
        goto L10
    }

    @NotNull
    public String d() {
        b();
        if (this.d.isEmpty() == false) goto L5;
        return "";
    L5:
        int r0 = this.g;
        this.g = (r0 + 1) % this.d.size();
        boolean r2 = false;
        if (r0 >= 0) goto L8;
    L10:
        if (r2 == false) goto L16;
        String r1 = this.d.get(r0).a();
        if (r1 != null) goto L15;
        return "";
    L15:
        return r1;
    L16:
        return "";
    L8:
        if (r0 > r.o(this.d)) goto L10;
        r2 = true;
        goto L10
    }

    @Override // com.yy.hiyo.channel.common.b
    @NotNull
    public String zz() {
        b();
        if (this.a.nextInt(2) != 0) goto L6;
        return c();
    L6:
        return d();
    }
}
