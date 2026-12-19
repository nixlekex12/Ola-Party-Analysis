package com.yy.socialplatform.platform.vk;

import android.app.Activity;
import android.content.Intent;
import com.live.party.R;
import com.vk.sdk.VKSdk;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.socialplatformbase.callback.i;
import com.yy.socialplatformbase.data.LoginErrorResult;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private static final String[] d = null;
    private Activity a;
    private boolean b;
    private final ArrayList<i> c;

    class a implements com.vk.sdk.c<com.vk.sdk.a> {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.vk.sdk.c
        public void a(com.vk.sdk.api.c r5) {
            m.l("VkLoginManager", "onError %s", new Object[]{r5});
            b.a(this.a, false);
            b.c(this.a, r5);
        }

        public void b(com.vk.sdk.a r5) {
            m.l("VkLoginManager", "onResult VKAccessToken %s", new Object[]{r5});
            b.a(this.a, false);
            b.b(this.a, r5);
        }

        @Override // com.vk.sdk.c
        public /* bridge */ /* synthetic */ void onResult(com.vk.sdk.a r1) {
            b(r1);
        }
    }

    static {
        d = new String[]{"friends", "wall", "photos", "docs", "email"};
    }

    public b(Activity r3) {
        this.c = new ArrayList(3);
        this.a = r3;
    }

    static /* synthetic */ boolean a(b r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ void b(b r0, com.vk.sdk.a r1) {
        r0.f(r1);
    }

    static /* synthetic */ void c(b r0, com.vk.sdk.api.c r1) {
        r0.e(r1);
    }

    private void e(com.vk.sdk.api.c r3) {
        if (this.c.size() > 0) goto L5;
        return;
    L5:
        LoginErrorResult r0 = new LoginErrorResult();
        r0.a = 108;
        if (r3 == null) goto L8;
        String r1 = r3.f;
    L9:
        if (r3 == null) goto L11;
        String r4 = com.yy.socialplatformbase.data.d.b(String.valueOf(r3.d));
    L12:
        r0.d = r4;
        r0.b = new RuntimeException(r1);
        Iterator<i> r5 = this.c.iterator();
    L14:
        if (r5.hasNext() == false) goto L18;
        i r2 = r5.next();
        if (r2 == null) goto L14;
        r2.a(r0);
        goto L14
    L18:
        this.c.clear();
        return;
    L11:
        r4 = com.yy.socialplatformbase.data.d.a("99999");
        goto L12
    L8:
        r1 = "";
        goto L9
    }

    private void f(com.vk.sdk.a r4) {
        if (this.c.size() > 0) goto L5;
        return;
    L5:
        com.yy.socialplatformbase.data.c r0 = new com.yy.socialplatformbase.data.c();
        com.yy.socialplatformbase.data.b r1 = r0.a;
        r1.a = r4.c;
        r1.b = r4.a;
        r1.c = x0.k(R.integer.com_vk_sdk_AppId);
        com.yy.socialplatformbase.data.b r2 = r0.a;
        r2.d = r4.g;
        Iterator<i> r5 = this.c.iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        i r3 = r5.next();
        if (r3 == null) goto L7;
        r3.b(r0);
        goto L7
    L11:
        this.c.clear();
    }

    public void d() {
        com.vk.sdk.a r0 = com.vk.sdk.a.b();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.c() == false) goto L9;
        i();
        return;
    }

    public boolean g() {
        com.vk.sdk.a r0 = com.vk.sdk.a.b();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.c() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public void h(i r3) {
        if (this.b == true) goto L5;
        this.b = true;
        VKSdk.login(this.a, d);
    L5:
        if (r3 != null) goto L7;
        return;
    L7:
        if (this.c.contains(r3) == true) goto L11;
        this.c.add(r3);
        return;
    }

    public void i() {
        VKSdk.logout();
    }

    protected void j(int r2, int r3, Intent r4) {
        VKSdk.onActivityResult(r2, r3, r4, new a(this));
    }
}
