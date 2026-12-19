package com.yy.appbase.abtest.localab;

import kotlin.collections.r;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends com.yy.appbase.abtest.f {

    @NotNull
    public static final f c = null;

    @JvmField
    @NotNull
    public static final e d = null;

    @JvmField
    @NotNull
    public static final e e = null;

    @JvmField
    @NotNull
    public static final e f = null;

    @JvmField
    @NotNull
    public static final e g = null;

    @JvmField
    @NotNull
    public static final e h = null;

    @JvmField
    @NotNull
    public static final e i = null;

    static {
        f r0 = new f();
        c = r0;
        r0.b("LocalABDefine");
        d = new e("login_request", 100, r.p(new d[]{new a(99), new b(1)}));
        e = new e("brazil_google_guest", 20, r.p(new d[]{new a(50), new b(50)}));
        f = new e("pwd_login_entrance_test", 50, r.p(new d[]{new a(25), new b(25), new c(50)}));
        g = new e("bbs_contact_list_authorization", 20, r.p(new d[]{new a(50), new b(50)}));
        h = new e("bbs_register_avatar", 45, r.p(new d[]{new a(33), new b(33), new c(33)}));
        i = new e("tiktok_login_button_at_front", 100, r.p(new d[]{new a(50), new b(50)}));
    }

    private f() {
    }
}
