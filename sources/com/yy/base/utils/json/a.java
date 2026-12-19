package com.yy.base.utils.json;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.e;
import com.google.gson.f;
import com.google.gson.h;
import com.google.gson.k;
import com.google.gson.n;
import com.google.gson.o;
import com.google.gson.p;
import com.google.gson.q;
import com.yy.base.utils.p1;
import com.yy.base.utils.v;
import com.yy.base.utils.w1;
import com.yy.base.yyprotocol.Int64;
import com.yy.base.yyprotocol.Uint16;
import com.yy.base.yyprotocol.Uint32;
import com.yy.base.yyprotocol.Uint64;
import com.yy.base.yyprotocol.Uint8;
import java.io.Closeable;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static com.yy.base.utils.json.c a;
    private static e b;

    /* JADX INFO: renamed from: com.yy.base.utils.json.a$a, reason: collision with other inner class name */
    class C0848a implements com.google.gson.b {
        C0848a() {
        }

        @Override // com.google.gson.b
        public boolean a(Class<?> r2) {
            if (r2 != Field.class) goto L5;
            return true;
        L5:
            if (r2 == Method.class) goto L11;
            return false;
        L11:
            return true;
        }

        @Override // com.google.gson.b
        public boolean b(com.google.gson.c r3) {
            if (r3.a().contains("imSession") == false) goto L5;
        L10:
            return true;
        L5:
            if (r3.a().contains("_kvoSourceTagList") == true) goto L10;
            if (r3.a().contains("__isDefaultInstance") == true) goto L10;
            return false;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> extends com.google.gson.reflect.a<T[]> {
        b() {
        }
    }

    private static class c extends JSONObject {
        public c() {
        }

        public c(String r4) throws JSONException {
            super(r4);
            if (a.a() != null) goto L5;
            return;
        L5:
            if (com.yy.base.a.b == false) goto L7;
            a.a().c("MyJSONObject " + r4);
            return;
        L7:
            a.a().c("MyJSONObject");
        }

        @Override // org.json.JSONObject
        public String toString() {
            if (com.yy.base.a.b == false) goto L13;
            SystemClock.uptimeMillis();
            String r0 = super.toString();
            SystemClock.uptimeMillis();
            if (a.a() != null) goto L7;
        L11:
            return r0;
        L7:
            if (com.yy.base.a.b == false) goto L9;
            com.yy.base.utils.json.c r1 = a.a();
            String r2 = "JsonToString  " + r0;
        L10:
            r1.c(r2);
            goto L11
        L9:
            r1 = a.a();
            r2 = "JsonToString";
            goto L10
        L13:
            return super.toString();
        }
    }

    private static class d implements q<Number> {
        private d() {
        }

        /* synthetic */ d(com.yy.base.utils.json.b r1) {
            this();
        }

        @Override // com.google.gson.q
        public /* bridge */ /* synthetic */ k a(Number r1, Type r2, p r3) {
            return b(r1, r2, r3);
        }

        public k b(Number r1, Type r2, p r3) {
            return new o(r1);
        }
    }

    static {
        com.yy.base.utils.json.b r3 = null;
        b = new f().e(Int64.class, new d(r3)).e(Uint8.class, new d(r3)).e(Uint16.class, new d(r3)).e(Uint32.class, new d(r3)).e(Uint64.class, new d(r3)).h(new com.google.gson.b[]{new C0848a()}).c().d(new int[]{TJ.FLAG_FORCESSE3, 8}).g().b();
    }

    static /* bridge */ /* synthetic */ com.yy.base.utils.json.c a() {
        return a;
    }

    @Nullable
    public static <T> T b(String r0, Class<T> r1) {
        return (T) j(r0, r1);
    }

    public static String c(String r1, String r2) {
        return d(new n().a(r1), r2);
    L4:
        e = move-exception;
        com.yy.base.a.c("JsonParser", "getValueFromKey error:%s", new Object[]{e});
        return "";
    }

    private static String d(k r3, String r4) {
        String r1 = "";
        if (r3.i() == false) goto L6;
        return "";
    L6:
        if (r3.k() == false) goto L9;
        return "";
    L9:
        if (r3.h() == false) goto L18;
        h r0 = r3.d();
        if (r0 == null) goto L18;
        Iterator<k> r2 = r0.iterator();
    L14:
        if (r2.hasNext() == false) goto L18;
        r1 = d(r2.next(), r4);
        if (p1.G(r1) == false) goto L14;
    L18:
        if (r3.j() == false) goto L28;
        Iterator<Map.Entry<String, k>> r5 = r3.e().entrySet().iterator();
    L21:
        if (r5.hasNext() == false) goto L28;
        Map.Entry<String, k> r6 = r5.next();
        if (r6.getKey().equalsIgnoreCase(r4) == true) goto L25;
        r1 = d(r6.getValue(), r4);
        if (p1.G(r1) == false) goto L21;
    L25:
        return r6.getValue().toString();
    L28:
        return r1;
    }

    public static JSONObject e() {
        return new c();
    }

    public static JSONObject f(String r1) throws JSONException {
        if (r1 != null) goto L6;
        r1 = "";
    L6:
        return new c(r1);
    }

    public static <T> T[] g(String r1, Class<T> r2) {
        m("parseJsonArray", r2);
        return (T[]) ((Object[]) b.m(r1, new b().getType()));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0043: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:27:0x0043 */
    @Nullable
    public static <T> T h(String r5, Type r6) {
        Closeable r1 = null;
        m("parseJsonFile", r6);     // Catch: Throwable -> L19 Exception -> L21
        if (w1.j0(r5) == true) goto L7;
        v.b(null);
        return null;
    L7:
        FileReader r2 = new FileReader(r5);     // Catch: Throwable -> L19 Exception -> L21
        T r7 = (T) b.k(r2, r6);
        r2.close();     // Catch: Exception -> L11 Throwable -> L26
    L15:
        v.b(r2);
        return r7;
    L11:
        e = move-exception;
        r2.close();     // Catch: Exception -> L14 Throwable -> L26
    L14:
        com.yy.base.a.d("JsonParser", e);     // Catch: Exception -> L17 Throwable -> L26
    L17:
        e = e;
    L23:
        com.yy.base.a.c("JsonParser", "parseJsonFile error", new Object[]{e});     // Catch: Throwable -> L26
        v.b(r2);
        return null;
    L26:
        th = th;
        r1 = r2;
    L28:
        v.b(r1);
        throw th;
    L21:
        e = e;
        r2 = null;
    L19:
        th = th;
        goto L28
    }

    public static <T> List<T> i(String r3, Class<T> r4) throws Exception {
        m("parseJsonList", r4);
        ArrayList r0 = new ArrayList();
        if (TextUtils.isEmpty(r3) == true) goto L10;
        k r5 = new n().a(r3);
        if (r5.h() == false) goto L10;
        Iterator<k> r6 = r5.d().iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        k r1 = r6.next();
        r0.add(b.g(r1, r4));
    L10:
        return r0;
    }

    public static <T> T j(String r2, Class<T> r3) {
        m("parseJsonObject", r3);     // Catch: Exception -> L4
        return (T) b.l(r2, r3);
    L4:
        e = move-exception;
        com.yy.base.a.c("JsonParser", "parse json: " + r2 + " fail", new Object[]{e});
        return null;
    }

    @Nullable
    public static <T> T k(String r1, Type r2) {
        m("parseJsonObject", r2);     // Catch: Exception -> L4
        return (T) b.m(r1, r2);
    L4:
        e = move-exception;
        com.yy.base.a.c("JsonParser", "[fromJson_type] fail", new Object[]{e});
        return null;
    }

    public static <T> T l(String r1, Type r2) {
        m("parseJsonTye", r2);
        return (T) b.m(r1, r2);
    }

    private static void m(String r2, Object r3) {
        if (a != null) goto L5;
        return;
    L5:
        if (com.yy.base.a.b == false) goto L11;
        com.yy.base.utils.json.c r0 = a;
        StringBuilder r1 = new StringBuilder();
        r1.append(r2);
        if (r3 == null) goto L9;
        String r4 = r3.toString();
    L10:
        r1.append(r4);
        r0.c(r1.toString());
        return;
    L9:
        r4 = "";
        goto L10
    L11:
        a.c(r2);
    }

    public static void n(com.yy.base.utils.json.c r0) {
        a = r0;
    }

    public static String o(Object r3) {
        m("toJson", r3);     // Catch: Throwable -> L4
        return b.u(r3);
    L4:
        th = move-exception;
        com.yy.base.a.c("JsonParser", "toJson %s", new Object[]{th, r3});
        return "{}";
    }

    public static String p(Object r1, Type r2) {
        m("toJson", r2);     // Catch: Throwable -> L4
        return b.v(r1, r2);
    L4:
        th = move-exception;
        com.yy.base.a.c("JsonParser", "Throwable : %s", new Object[]{th});
        return "{}";
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void q(String r4, Object r5, Type r6) {
        m("writeJsonFile", r6);
        FileWriter r1 = null;
        com.google.gson.stream.b r2 = null;
        r2 = null;
        r1 = null;
        FileWriter r3 = new FileWriter(w1.z(r4, false));     // Catch: Throwable -> L10 Exception -> L12
    L24:
        r2 = b.s(r3);     // Catch: Throwable -> L6 Exception -> L8
        b.y(r5, r6, r2);     // Catch: Throwable -> L6 Exception -> L8
        r2.flush();     // Catch: Throwable -> L6 Exception -> L8
        r3.flush();     // Catch: Throwable -> L6 Exception -> L8
        v.b(r3);
        v.b(r2);
        return;
    L8:
        e = e;
        com.google.gson.stream.b r7 = r2;
        r1 = r3;
    L20:
        com.yy.base.a.c("JsonParser", "writeJsonFile error", new Object[]{e});     // Catch: Throwable -> L17
        v.b(r1);
        v.b(r7);
        return;
    L17:
        th = th;
    L18:
        v.b(r1);
        v.b(r7);
        throw th;
    L6:
        th = th;
        r7 = r2;
        r1 = r3;
    L12:
        e = e;
        r7 = null;
    L10:
        th = th;
        r7 = null;
        goto L18
    }
}
