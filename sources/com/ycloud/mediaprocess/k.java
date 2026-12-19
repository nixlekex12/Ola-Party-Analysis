package com.ycloud.mediaprocess;

import android.content.Context;
import android.text.TextUtils;
import com.ycloud.mediarecord.utils.MediaUtils;
import com.ycloud.ymrmodel.AudioMixBean;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class k {
    public static final String m = "k";
    public String a;
    public String b;
    public int c;
    public float d;
    public float e;
    private double f;
    private String g;
    private Map<Integer, AudioMixBean> h;
    private a i;
    private String j;
    private String k;
    private List<com.ycloud.api.common.h> l;

    static {
        com.ycloud.api.common.g.e(false);     // Catch: UnsatisfiedLinkError -> L5
        com.yy.hiyo.aab.aop.a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(m, "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
        if (e.getMessage() != null) goto L9;
        return;
    L9:
        if (e.getMessage().isEmpty() == false) goto L11;
        return;
    L11:
        if (e.getMessage().contains("unexpected e_machine: 40") == false) goto L18;
        com.ycloud.api.common.g.e(true);
        return;
    }

    public k(Context r3) {
        this.a = "";
        this.d = 1.0f;
        this.f = 50.0d;
        a r0 = new a();
        this.i = r0;
        r0.k("longest");
        this.h = new HashMap();
        this.j = com.ycloud.toolbox.file.a.k(r3) + File.separator;
    }

    public String a() {
        return this.g;
    }

    public String b() {
        return this.k;
    }

    public float c() {
        return this.e;
    }

    public List<com.ycloud.api.common.h> d() {
        return this.l;
    }

    public float e() {
        return this.d;
    }

    public boolean f() {
        if (this.d == 0.0f) goto L5;
    L9:
        return false;
    L5:
        if (this.e != 0.0f) goto L9;
        if (this.k != null) goto L9;
        return true;
    }

    public int g(String r1, float r2, float r3, int r4, double r5) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L8:
        this.a = r1;
        this.d = r2;
        this.e = r3;
        this.c = r4;
        return 0;
    L5:
        if (MediaUtils.isSupportAudioFormat(r1) == true) goto L8;
        com.ycloud.toolbox.log.c.v(m, "music format is not support");
        return -1;
    }

    public void h(String r2, float r3, float r4) {
        i(r2, r3, r4, 0);
    }

    public void i(String r8, float r9, float r10, int r11) {
        g(r8, r9, r10, r11, this.f);
    }

    public void j(String r1) {
        this.g = r1;
    }

    public void k(float r1) {
        this.e = r1;
    }

    public void l(float r1) {
        this.d = r1;
    }
}
