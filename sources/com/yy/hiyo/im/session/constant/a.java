package com.yy.hiyo.im.session.constant;

import com.yy.framework.core.u;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @JvmField
    public static final int b = 0;

    @JvmField
    public static final int c = 0;

    @JvmField
    public static final int d = 0;

    @JvmField
    public static final int e = 0;

    @JvmField
    public static final int f = 0;

    static {
        a r0 = new a();
        a = r0;
        b = r0.a();
        c = r0.a();
        d = r0.a();
        e = r0.a();
        f = r0.a();
    }

    private a() {
    }

    private final int a() {
        return u.generateID();
    }
}
