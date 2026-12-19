package com.ycloud.gpuimagefilter.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class s {
    static String o = "attribute vec4 aPosition; \nattribute vec4 aTextureCoord; \nvarying vec2 vTextureCoord; \nvoid main() \n{ \n  gl_Position = aPosition; \n  vec2 uv = aTextureCoord.xy;\n  vTextureCoord = vec2(uv.x, 1.0 - uv.y);\n}";
    static String p = "precision lowp float; \nvarying vec2 vTextureCoord;\nuniform sampler2D from;\nuniform sampler2D to;\nuniform float progress;\nuniform float ratio;\nuniform float _fromR;\nuniform float _toR;\n\nvec4 getFromColor(vec2 uv) {\n  return texture2D(from, vec2(uv.x, 1.0 - uv.y));\n}\n\nvec4 getToColor(vec2 uv) {\n  return texture2D(to, vec2(uv.x, 1.0 - uv.y));\n}\n\n\n\n";
    static String q = "void main() {\n  gl_FragColor = transition(vTextureCoord);\n}\n";
    private String a;
    private String b;
    private com.google.gson.m c;
    private com.google.gson.m d;
    private LinkedHashMap<String, Integer> e;
    private LinkedHashMap<String, Integer> f;
    private Integer g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private HashMap<String, Integer> n;

    static {
    }

    public s() {
        this.a = "";
        this.b = "";
        this.g = 0;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = 0;
        this.n = null;
    }

    static String a(String r2) {
        return p + r2 + q;
    }

    public static int b(String r6, String r7) {
        int r8 = h(35633, r6);
        int r0 = 0;
        if (r8 != 0) goto L5;
        return 0;
    L5:
        int r9 = h(35632, r7);
        if (r9 != 0) goto L8;
        return 0;
    L8:
        int r1 = GLES20.glCreateProgram();
        if (r1 != 0) goto L11;
        com.ycloud.toolbox.log.c.e("GLTransitionRender", "Could not create program");
    L11:
        GLES20.glAttachShader(r1, r8);
        GLES20.glAttachShader(r1, r9);
        GLES20.glLinkProgram(r1);
        int[] r4 = new int[1];
        GLES20.glGetProgramiv(r1, 35714, r4, 0);
        if (r4[0] == 1) goto L14;
        com.ycloud.toolbox.log.c.e("GLTransitionRender", "Could not link program: ");
        com.ycloud.toolbox.log.c.e("GLTransitionRender", GLES20.glGetProgramInfoLog(r1));
        GLES20.glDeleteProgram(r1);
    L15:
        GLES20.glDeleteShader(r8);
        GLES20.glDeleteShader(r9);
        return r0;
    L14:
        r0 = r1;
        goto L15
    }

    private void e() {
        if (this.c != null) goto L5;
        return;
    L5:
        if (this.d == null) goto L13;
        this.n = new HashMap();
        Iterator<Map.Entry<String, com.google.gson.k>> r0 = this.c.entrySet().iterator();
    L9:
        if (r0.hasNext() == false) goto L14;
        Map.Entry<String, com.google.gson.k> r1 = r0.next();
        String r2 = r1.getKey();
        Integer r3 = Integer.valueOf(GLES20.glGetUniformLocation(this.m, r2));
        this.n.put(r1.getKey(), r3);
        goto L9
    L14:
        return;
    }

    private void g() {
        Iterator<Map.Entry<String, com.google.gson.k>> r0 = this.d.entrySet().iterator();     // Catch: ClassCastException -> L20
    L3:
        if (r0.hasNext() == false) goto L30;
        Map.Entry<String, com.google.gson.k> r1 = r0.next();     // Catch: ClassCastException -> L20
        if (r1.getValue().g().equals("sampler2D") == false) goto L3;
        if (this.e != null) goto L11;
        this.e = new LinkedHashMap();     // Catch: ClassCastException -> L20
    L11:
        if (this.f != null) goto L13;
        this.f = new LinkedHashMap();     // Catch: ClassCastException -> L20
    L13:
        Bitmap r2 = BitmapFactory.decodeFile(this.c.p(r1.getKey()).g());     // Catch: ClassCastException -> L20
        int r3 = new com.ycloud.toolbox.gles.utils.h(r2, false).f();     // Catch: ClassCastException -> L20
        if (r2 != null) goto L16;
    L18:
        this.e.put(r1.getKey(), Integer.valueOf(r3));     // Catch: ClassCastException -> L20
        LinkedHashMap<String, Integer> r4 = this.f;     // Catch: ClassCastException -> L20
        String r5 = r1.getKey();     // Catch: ClassCastException -> L20
        Integer r6 = Integer.valueOf(this.g.intValue() + 1);     // Catch: ClassCastException -> L20
        this.g = r6;     // Catch: ClassCastException -> L20
        r4.put(r5, r6);     // Catch: ClassCastException -> L20
        goto L3
    L16:
        if (r2.isRecycled() == true) goto L18;
        r2.recycle();     // Catch: ClassCastException -> L20
        goto L18
    L30:
        return;
    L20:
        e = move-exception;
        e.printStackTrace();
    }

    public static int h(int r2, String r3) {
        int r4 = GLES20.glCreateShader(r2);
        GLES20.glShaderSource(r4, r3);
        GLES20.glCompileShader(r4);
        int[] r5 = new int[1];
        GLES20.glGetShaderiv(r4, 35713, r5, 0);
        if (r5[0] != 0) goto L6;
        GLES20.glDeleteShader(r4);
        return 0;
    L6:
        return r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i(String r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (this.d.p(r6) == null) goto L59;
        String r0 = this.d.p(r6).g();
        if (r0.equals("vec4") == false) goto L12;
        if (this.c.p(r6).h() == false) goto L47;
        com.google.gson.h r1 = this.c.p(r6).d();
        GLES20.glUniform4f(this.n.get(r6).intValue(), r1.m(0).b(), r1.m(1).b(), r1.m(2).b(), r1.m(3).b());
        return;
    L47:
        return;
    L12:
        if (r0.equals("float") == false) goto L15;
        float r2 = this.c.p(r6).b();
        GLES20.glUniform1f(this.n.get(r6).intValue(), r2);
        return;
    L15:
        if (r0.equals("int") == false) goto L19;
        int r3 = this.c.p(r6).c();
    L17:
        GLES20.glUniform1i(this.n.get(r6).intValue(), r3);
        return;
    L19:
        if (r0.equals("ivec2") == false) goto L24;
        if (this.c.p(r6).h() == false) goto L51;
        com.google.gson.h r4 = this.c.p(r6).d();
        GLES20.glUniform2i(this.n.get(r6).intValue(), r4.m(0).c(), r4.m(1).c());
        return;
    L51:
        return;
    L24:
        if (r0.equals("vec2") == false) goto L29;
        if (this.c.p(r6).h() == false) goto L53;
        com.google.gson.h r5 = this.c.p(r6).d();
        GLES20.glUniform2f(this.n.get(r6).intValue(), r5.m(0).b(), r5.m(1).b());
        return;
    L53:
        return;
    L29:
        if (r0.equals("vec3") == false) goto L34;
        if (this.c.p(r6).h() == false) goto L55;
        com.google.gson.h r7 = this.c.p(r6).d();
        GLES20.glUniform3f(this.n.get(r6).intValue(), r7.m(0).b(), r7.m(1).b(), r7.m(1).b());
        return;
    L55:
        return;
    L34:
        if (r0.equals("bool") == false) goto L37;
        r3 = this.c.p(r6).a();
        goto L17
    L37:
        if (r0.equals("sampler2D") == true) goto L39;
        return;
    L39:
        if (this.e == null) goto L44;
        LinkedHashMap<String, Integer> r8 = this.f;
        if (r8 == null) goto L44;
        GLES20.glActiveTexture(r8.get(r6).intValue() + 33985);
        GLES20.glBindTexture(3553, this.e.get(r6).intValue());
        GLES20.glUniform1i(this.n.get(r6).intValue(), this.f.get(r6).intValue() + 1);
        return;
    L44:
        com.ycloud.toolbox.log.c.e("SwitchSource", "GLTransitionRender mapUniform sampler2D error! ");
        return;
    }

    private void l() {
        com.google.gson.m r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<Map.Entry<String, com.google.gson.k>> r1 = r0.entrySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        i(r1.next().getKey());
        goto L7
    }

    public void c() {
        GLES20.glDeleteProgram(this.m);
        this.c = null;
        this.d = null;
        this.a = "";
        LinkedHashMap<String, Integer> r1 = this.e;
        if (r1 == null) goto L5;
        r1.clear();
    L5:
        this.e = null;
        LinkedHashMap<String, Integer> r2 = this.f;
        if (r2 == null) goto L8;
        r2.clear();
    L8:
        this.f = null;
        this.g = 0;
    }

    public final String d() {
        return this.b;
    }

    public void f(String r2) {
        int r3 = b(o, a(r2));
        this.m = r3;
        this.h = GLES20.glGetAttribLocation(r3, "aPosition");
        this.i = GLES20.glGetAttribLocation(this.m, "aTextureCoord");
        this.j = GLES20.glGetUniformLocation(this.m, "progress");
        this.k = GLES20.glGetUniformLocation(this.m, RemoteMessageConst.FROM);
        this.l = GLES20.glGetUniformLocation(this.m, RemoteMessageConst.TO);
    }

    public void j(String r4) {
        if (this.d != null) goto L23;
        if (r4 == null) goto L23;
        if (r4.isEmpty() == true) goto L23;
        com.google.gson.m r5 = new com.google.gson.n().a(r4).e();     // Catch: RuntimeException -> L10
        this.d = r5.r("paramsTypes");     // Catch: RuntimeException -> L10
        this.c = r5.r("defaultParams");     // Catch: RuntimeException -> L10
        this.a = r5.p("glsl").g();     // Catch: RuntimeException -> L10
        this.b = r5.p("name").g();     // Catch: RuntimeException -> L10
    L12:
        com.google.gson.m r6 = this.d;
        if (r6 != null) goto L15;
    L21:
        com.ycloud.toolbox.log.c.e("SwitchSource", "GLTransitionRender parseTransitionJSON error! ");
        return;
    L15:
        if (this.c == null) goto L21;
        if (r6.size() != this.c.size()) goto L21;
        g();
        f(this.a);
        e();
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
    L23:
        com.ycloud.toolbox.log.c.e("SwitchSource", "GLTransitionRender parseTransitionJSON error jsonString " + r4);
    }

    public void k(int r8, int r9, float r10, int r11, int r12) {
        com.ycloud.toolbox.gles.utils.d.a("render start");
        GLES20.glViewport(0, 0, r11, r12);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        GLES20.glUseProgram(this.m);
        GLES20.glVertexAttribPointer(this.h, 2, 5126, false, 0, com.ycloud.toolbox.gles.utils.b.h);
        GLES20.glEnableVertexAttribArray(this.h);
        GLES20.glVertexAttribPointer(this.i, 2, 5126, false, 0, com.ycloud.toolbox.gles.utils.b.j);
        GLES20.glEnableVertexAttribArray(this.i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, r8);
        GLES20.glUniform1i(this.k, 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, r9);
        GLES20.glUniform1i(this.l, 1);
        GLES20.glUniform1f(this.j, r10);
        l();
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.h);
        GLES20.glDisableVertexAttribArray(this.i);
        GLES20.glBindTexture(3553, 0);
        com.ycloud.toolbox.gles.utils.d.a("render end");
    }
}
