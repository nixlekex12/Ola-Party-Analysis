package com.bykv.vk.openvk.preload.geckox.a.a;

import android.annotation.SuppressLint;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"CI_StaticFieldLeak"})
public abstract class b {
    public static final b a = null;
    public static final b b = null;
    public static final b c = null;
    protected a d;
    protected File e;
    protected List<String> f;

    static {
        a = new d();
        b = new f();
        c = new e();
    }

    public b() {
    }

    public abstract void a();

    public void a(a r1, File r2, List<String> r3) {
        this.d = r1;
        this.e = r2;
        this.f = r3;
    }
}
