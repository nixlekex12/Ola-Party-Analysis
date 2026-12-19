package com.inmobi.media;

import android.graphics.Point;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class u8 {

    @NotNull
    public static final a v = null;

    @Nullable
    public JSONObject a;
    public byte b;
    public boolean c;
    public boolean d;

    @Nullable
    public JSONObject e;

    @Nullable
    public r8 f;

    @Nullable
    public JSONArray g;

    @Nullable
    public u8 h;

    @Nullable
    public Map<String, String> i;

    @Nullable
    public Map<String, ArrayList<o8>> j;

    @Nullable
    public Map<String, o8> k;

    @Nullable
    public Map<String, String> l;

    @Nullable
    public ue m;

    @Nullable
    public AdConfig n;

    @Nullable
    public l5 o;
    public int p;

    @Nullable
    public b q;
    public boolean r;

    @Nullable
    public y9 s;
    public boolean t;

    @Nullable
    public Map<String, String> u;

    public static final class a {
        public a() {
        }

        public final byte a(@NotNull String r8) {
            Intrinsics.checkNotNullParameter(r8, "referencedCreativeString");
            Locale r0 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(r0, "US");
            String r9 = r8.toLowerCase(r0);
            Intrinsics.checkNotNullExpressionValue(r9, "(this as java.lang.String).toLowerCase(locale)");
            int r1 = r9.length() - 1;
            int r3 = 0;
            boolean r4 = false;
        L3:
            if (r3 > r1) goto L18;
            if (r4 == true) goto L6;
            int r5 = r3;
        L8:
            if (Intrinsics.h(r9.charAt(r5), 32) > 0) goto L10;
            boolean r6 = true;
        L11:
            if (r4 == false) goto L12;
            if (r6 == false) goto L18;
            r1 = r1 - 1;
            goto L3
        L12:
            if (r6 == false) goto L13;
            r3 = r3 + 1;
            goto L3
        L13:
            r4 = true;
            goto L3
        L10:
            r6 = false;
            goto L11
        L6:
            r5 = r1;
        L18:
            String r10 = r9.subSequence(r3, r1 + 1).toString();
            int r2 = r10.hashCode();
            if (r2 == (-1412832500)) goto L31;
            if (r2 == 0) goto L28;
            if (r2 == 112202875) goto L25;
        L32:
            return 0;
        L25:
            if (r10.equals("video") == false) goto L32;
            return 1;
        L28:
            if (r10.equals("") == false) goto L32;
            return 1;
        L31:
            if (r10.equals("companion") == false) goto L32;
            return 2;
        }
    }

    public final class b {

        @Nullable
        public JSONObject a;

        @NotNull
        public a b;

        @Nullable
        public o8 c;

        public final class a {

            @Nullable
            public String a;

            @Nullable
            public String b;

            @Nullable
            public String c;

            @Nullable
            public String d;
            public float e;

            @Nullable
            public String f;
            public boolean g;

            public a(b r2) {
                Intrinsics.checkNotNullParameter(r2, "this$0");
            }
        }

        public b(u8 r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.b = new a(this);
        }
    }

    static {
        v = new a();
    }

    public u8(int r13, @NotNull JSONObject r14, @NotNull AdConfig r15, @Nullable HashMap<String, String> r16, @Nullable ue r17, @Nullable l5 r18) {
        Intrinsics.checkNotNullParameter(r14, "pubContent");
        Intrinsics.checkNotNullParameter(r15, "adConfig");
        this(r13, r14, null, false, r15, r16, r17, null, null, r18);
    }

    public u8(int r12, @NotNull JSONObject r13, @Nullable u8 r14, boolean r15, @NotNull AdConfig r16, @Nullable ue r17, @Nullable l5 r18) {
        Intrinsics.checkNotNullParameter(r13, "pubContent");
        Intrinsics.checkNotNullParameter(r16, "adConfig");
        if (r14 != null) goto L5;
        Map<String, String> r0 = null;
    L6:
        this(r12, r13, r14, r15, r16, r0, null, null, null, r18);
        return;
    L5:
        r0 = r14.u;
        goto L6
    }

    public u8(int r1, JSONObject r2, u8 r3, boolean r4, AdConfig r5, Map<String, String> r6, ue r7, String r8, String r9, l5 r10) {
        this.p = r1;
        this.h = r3;
        this.n = r5;
        this.a = r2;
        this.b = 0;
        this.c = false;
        this.m = r7;
        this.k = new HashMap();
        this.l = new HashMap();
        this.j = new HashMap();
        this.q = new b(this);
        this.t = r4;
        this.u = r6;
        this.o = r10;
        a(null, null);
    }

    public final byte a(String r8) {
        Locale r0 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r0, "US");
        if (r8 == null) goto L29;
        String r9 = r8.toUpperCase(r0);
        Intrinsics.checkNotNullExpressionValue(r9, "(this as java.lang.String).toUpperCase(locale)");
        int r1 = r9.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L5:
        if (r3 > r1) goto L20;
        if (r4 == true) goto L8;
        int r5 = r3;
    L10:
        if (Intrinsics.h(r9.charAt(r5), 32) > 0) goto L12;
        boolean r6 = true;
    L13:
        if (r4 == false) goto L14;
        if (r6 == false) goto L20;
        r1 = r1 - 1;
        goto L5
    L14:
        if (r6 == false) goto L15;
        r3 = r3 + 1;
        goto L5
    L15:
        r4 = true;
        goto L5
    L12:
        r6 = false;
        goto L13
    L8:
        r5 = r1;
    L20:
        String r10 = r9.subSequence(r3, r1 + 1).toString();
        if (Intrinsics.c(r10, "NONE") == false) goto L24;
    L26:
        return 0;
    L24:
        if (Intrinsics.c(r10, "EXIT") == false) goto L26;
        return 1;
    L29:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final int a(int r2) {
        return (int) (r2 * w3.a.b());
    }

    public final int a(int r2, int r3) {
        if (r2 == (-1)) goto L19;
        if (r2 != 0) goto L6;
        return r2;
    L6:
        if (r2 == 25) goto L18;
        if (r2 == 50) goto L22;
        if (r2 != 75) goto L12;
        r3 = r3 * 3;
        goto L18
    L12:
        if (r2 != 100) goto L18;
        return r3;
    L22:
        return r3 / 2;
    L18:
        return r3 / 4;
    L19:
        return r2;
    }

    public final int a(JSONObject r11, boolean r12) {
        JSONObject r1 = c(r11);     // Catch: JSONException -> L31
        if (r12 == false) goto L6;
        String r13 = "delay";
    L8:
        if (r1.isNull(r13) == false) goto L10;
        return -1;
    L10:
        int r14 = r1.getInt(r13);     // Catch: JSONException -> L31
        if (3 != e(r11)) goto L14;
    L38:
        return r14;
    L14:
        if (4 != e(r11)) goto L37;
        if (r14 == 0) goto L38;
        int r3 = 0;
        if (1 > r14) goto L21;
        if (r14 > 100) goto L21;
        boolean r5 = true;
    L22:
        if (r5 == false) goto L39;
        int[] r2 = {25, 50, 75, 100};     // Catch: JSONException -> L31
        double r4 = Double.MAX_VALUE;
        int r15 = -1;
    L24:
        int r6 = r3 + 1;     // Catch: JSONException -> L31
        int r7 = r14 - r2[r3];     // Catch: JSONException -> L31
        double r8 = r7 * r7;     // Catch: JSONException -> L31
        if (r8 >= r4) goto L27;
        r15 = r3;
        r4 = r8;
    L27:
        if (r6 > 3) goto L28;
        r3 = r6;
        goto L24
    L28:
        return r2[r15];
    L39:
        return -1;
    L21:
        r5 = false;
        goto L22
    L37:
        return -1;
    L6:
        r13 = "hideAfterDelay";
    L31:
        e = move-exception;
        w5.a.a(new g2(e));
        return -1;
    }

    public final Point a(JSONObject r3, Point r4) {
        JSONObject r5 = i(r3);     // Catch: JSONException -> L9
        if (r5.isNull("finalGeometry") == true) goto L12;
        JSONArray r6 = r5.getJSONArray("finalGeometry");     // Catch: JSONException -> L9
        Point r0 = new Point();     // Catch: JSONException -> L9
        r0.x = a(r6.getInt(2));     // Catch: JSONException -> L9
        r0.y = a(r6.getInt(3));     // Catch: JSONException -> L9
        return r0;
    L12:
        return r4;
    L13:
        return r4;
    }

    public final m9 a(JSONObject r3) throws JSONException {
        return new m9(s(r3.optJSONObject("startOffset")), s(r3.optJSONObject("timerDuration")));
    }

    public final o8 a(u8 r7, o8 r8) {
        Object r0 = r8.e;
        if ((r0 instanceof String) == false) goto L5;
        String r1 = (String) r0;
    L7:
        if (r1 != null) goto L9;
    L12:
        boolean r4 = true;
    L13:
        if (r4 == false) goto L15;
        return null;
    L15:
        Object[] r2 = new Regex("\\|").split(r1, 0).toArray(new String[0]);
        if (r2 == null) goto L37;
        String[] r3 = (String[]) r2;
        o8 r5 = r7.m(r3[0]);
        if (r5 != null) goto L25;
        u8 r9 = r7.h;
        if (r9 != null) goto L23;
        return null;
    L23:
        return a(r9, r8);
    L25:
        if (Intrinsics.c(r5, r8) == false) goto L28;
        return null;
    L28:
        if (r3.length != 1) goto L31;
        r5.l = 1;
        return r5;
    L31:
        r5.l = v.a(r3[1]);
        l5 r10 = this.o;
        if (r10 == null) goto L35;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r10.c("u8", "Referenced asset ( " + r5.b + " )");
    L35:
        return r5;
    L37:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    L9:
        if (r1.length() == 0) goto L12;
        r4 = false;
        goto L13
    L5:
        r1 = null;
        goto L7
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 24381. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final com.inmobi.media.o8 a(org.json.JSONObject r49, java.lang.String r50, java.lang.String r51) {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0000: MOVE (r7v0 ?? I:??[OBJECT, ARRAY]) = (r48v0 'this' ?? I:??[OBJECT, ARRAY] A[IMMUTABLE_TYPE, THIS]) A[DECLARE_VAR] in method: com.inmobi.media.u8.a(org.json.JSONObject, java.lang.String, java.lang.String):com.inmobi.media.o8, file: classes4.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:348)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.ArgType.getPrimitiveType()" because "type" is null
            	at jadx.core.codegen.ClassGen.useType(ClassGen.java:564)
            	at jadx.core.codegen.InsnGen.useType(InsnGen.java:269)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:166)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:159)
            	at jadx.core.codegen.InsnGen.assignVar(InsnGen.java:152)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:299)
            	... 31 more
            */
        /*
            Method dump skipped, instruction units count: 2438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.u8.a(org.json.JSONObject, java.lang.String, java.lang.String):com.inmobi.media.o8");
    }

    public final p8 a(Point r30, Point r31, Point r32, Point r33, JSONObject r34) throws JSONException {
        String r8 = "none";
        String r10 = "#ff000000";
        String r11 = "straight";
        if (r34.isNull("border") == false) goto L5;
    L4:
        String r24 = r8;
        String r26 = r10;
        String r25 = r11;
        if (r34.isNull("backgroundColor") == false) goto L36;
        String r6 = "#00000000";
    L35:
        String r27 = r6;
        if (r34.isNull("contentMode") == false) goto L56;
    L55:
        String r23 = "fill";
    L95:
        return new p8(r30.x, r30.y, r31.x, r31.y, r32.x, r32.y, r33.x, r33.y, r23, r24, r25, r26, r27, a(r34));
    L56:
        String r7 = r34.getString("contentMode");
        Intrinsics.checkNotNullExpressionValue(r7, "contentModeString");
        int r9 = r7.length() - 1;
        int r15 = 0;
        boolean r16 = false;
    L57:
        if (r15 > r9) goto L72;
        if (r16 == true) goto L60;
        int r12 = r15;
    L62:
        if (Intrinsics.h(r7.charAt(r12), 32) > 0) goto L64;
        boolean r13 = true;
    L65:
        if (r16 == false) goto L66;
        if (r13 == false) goto L72;
        r9 = r9 - 1;
        goto L57
    L66:
        if (r13 == false) goto L67;
        r15 = r15 + 1;
        goto L57
    L67:
        r16 = true;
        goto L57
    L64:
        r13 = false;
        goto L65
    L60:
        r12 = r9;
    L72:
        String r14 = r7.subSequence(r15, r9 + 1).toString();
        int r17 = r14.hashCode();
        if (r17 != (-1626174665)) goto L75;
        r14.equals("unspecified");
    L93:
        r23 = "unspecified";
        goto L95
    L75:
        if (r17 == (-1362001767)) goto L89;
        if (r17 == 3143043) goto L86;
        if (r17 != 727618043) goto L93;
        if (r14.equals("aspectFill") == false) goto L93;
        r23 = "aspectFill";
        goto L95
    L86:
        if (r14.equals("fill") == true) goto L55;
    L89:
        if (r14.equals("aspectFit") == false) goto L93;
        r23 = "aspectFit";
        goto L95
    L36:
        String r18 = r34.getString("backgroundColor");
        Intrinsics.checkNotNullExpressionValue(r18, "assetStyleJson.getString…T_STYLE_BACKGROUND_COLOR)");
        int r19 = r18.length() - 1;
        int r20 = 0;
        boolean r110 = false;
    L37:
        if (r20 > r19) goto L52;
        if (r110 == true) goto L40;
        int r111 = r20;
    L42:
        if (Intrinsics.h(r18.charAt(r111), 32) > 0) goto L44;
        boolean r112 = true;
    L45:
        if (r110 == false) goto L46;
        if (r112 == false) goto L52;
        r19 = r19 - 1;
        goto L37
    L46:
        if (r112 == false) goto L47;
        r20 = r20 + 1;
        goto L37
    L47:
        r110 = true;
        goto L37
    L44:
        r112 = false;
        goto L45
    L40:
        r111 = r19;
    L52:
        r6 = r18.subSequence(r20, r19 + 1).toString();
        goto L35
    L5:
        JSONObject r21 = r34.getJSONObject("border");
        if (r21.isNull("style") == true) goto L4;
        String r22 = r21.getString("style");
        Intrinsics.checkNotNullExpressionValue(r22, "borderStyleJson.getStrin…SSET_STYLE_BORDER_STROKE)");
        r8 = e(r22);
        if (r21.isNull("corner") == true) goto L13;
        String r28 = r21.getString("corner");
        Intrinsics.checkNotNullExpressionValue(r28, "borderStyleJson.getStrin…SSET_STYLE_BORDER_CORNER)");
        r11 = d(r28);
    L13:
        if (r21.isNull(RemoteMessageConst.Notification.COLOR) == true) goto L4;
        String r29 = r21.getString(RemoteMessageConst.Notification.COLOR);
        Intrinsics.checkNotNullExpressionValue(r29, "borderStyleJson.getStrin…ASSET_STYLE_BORDER_COLOR)");
        int r35 = r29.length() - 1;
        int r113 = 0;
        boolean r114 = false;
    L16:
        if (r113 > r35) goto L31;
        if (r114 == true) goto L19;
        int r115 = r113;
    L21:
        if (Intrinsics.h(r29.charAt(r115), 32) > 0) goto L23;
        boolean r116 = true;
    L24:
        if (r114 == false) goto L25;
        if (r116 == false) goto L31;
        r35 = r35 - 1;
        goto L16
    L25:
        if (r116 == false) goto L26;
        r113 = r113 + 1;
        goto L16
    L26:
        r114 = true;
        goto L16
    L23:
        r116 = false;
        goto L24
    L19:
        r115 = r35;
    L31:
        r10 = r29.subSequence(r113, r35 + 1).toString();
        goto L4
    }

    public final p9 a(int r24, String r25, JSONObject r26) throws JSONException {
        String r2 = "params";
        int r5 = 0;
        boolean r6 = true;
        if (r26.isNull(RemoteMessageConst.Notification.URL) == false) goto L5;
        String r3 = "";
    L22:
        HashMap r4 = new HashMap();
        if (Intrinsics.c("VideoImpression", r25) == false) goto L146;
        JSONArray r8 = r26.optJSONArray("events");
        if (r3.length() == 0) goto L28;
        r6 = false;
    L28:
        if (r6 == false) goto L30;
    L35:
        if (r8 != null) goto L37;
        return null;
    L37:
        ArrayList r7 = new ArrayList();
        if (r8 == null) goto L144;
        int r9 = r8.length();
        if (r9 <= 0) goto L144;
    L41:
        int r10 = r5 + 1;
        p9.a r11 = p9.g;
        String r12 = r8.getString(r5);
        String r13 = "click";
        JSONArray r16 = r8;
        String r17 = r2;
        String r18 = r3;
        HashMap r19 = r4;
        int r20 = r9;
        r5 = r10;
        ArrayList r22 = r7;
        if (TextUtils.isEmpty(r12) == false) goto L44;
    L43:
        r13 = "unknown";
    L133:
        if (Intrinsics.c("creativeView", r13) == false) goto L135;
    L140:
        ArrayList r0 = r22;
        r0.add(r13);
    L141:
        if (r5 >= r20) goto L145;
        r7 = r0;
        r9 = r20;
        r8 = r16;
        r2 = r17;
        r3 = r18;
        r4 = r19;
    L145:
        HashMap r14 = r19;
        r14.put("referencedEvents", r0);
    L149:
        HashMap r1 = new HashMap();
        String r15 = r17;
    L158:
        e = move-exception;
        l5 r21 = this.o;
        if (r21 == null) goto L163;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r21.a("u8", "Failed to parser tracker.params", e);
    L163:
        w5.a.a(new g2(e));
    L164:
        p9 r23 = new p9(r18, r24, r25, r1);
        r23.f = new HashMap(r14);
        return r23;
    L151:
        if (r26.isNull(r15) == true) goto L164;
        JSONObject r27 = r26.getJSONObject(r15);     // Catch: JSONException -> L158
        Iterator<String> r28 = r27.keys();     // Catch: JSONException -> L158
        Intrinsics.checkNotNullExpressionValue(r28, "keys");     // Catch: JSONException -> L158
    L154:
        if (r28.hasNext() == false) goto L164;
        String r29 = r28.next();     // Catch: JSONException -> L158
        Intrinsics.checkNotNullExpressionValue(r29, "it");     // Catch: JSONException -> L158
        String r30 = r27.getString(r29);     // Catch: JSONException -> L158
        Intrinsics.checkNotNullExpressionValue(r30, "params.getString(it)");     // Catch: JSONException -> L158
        r1.put(r29, r30);     // Catch: JSONException -> L158
        goto L154
    L135:
        if (Intrinsics.c("start", r13) == true) goto L140;
        if (Intrinsics.c("Impression", r13) == true) goto L140;
        r0 = r22;
        goto L141
    L44:
        if (r12 == null) goto L43;
        switch(r12.hashCode()) {
            case -1638835128: goto L129;
            case -1337830390: goto L125;
            case -934426579: goto L121;
            case -840405966: goto L117;
            case -599445191: goto L113;
            case -284840886: goto L111;
            case -174104201: goto L108;
            case 3327206: goto L104;
            case 3363353: goto L100;
            case 94750088: goto L97;
            case 96784904: goto L93;
            case 106440182: goto L89;
            case 109757538: goto L85;
            case 110066619: goto L81;
            case 113951609: goto L77;
            case 354294980: goto L73;
            case 368426751: goto L69;
            case 560220243: goto L65;
            case 883937877: goto L61;
            case 1342121331: goto L57;
            case 1778167540: goto L53;
            case 2114088489: goto L49;
            default: goto L43;
        };
    L111:
        r12.equals("unknown");
        goto L43
    L49:
        if (r12.equals("Impression") == false) goto L43;
        r13 = "Impression";
        goto L133
    L53:
        if (r12.equals("creativeView") == false) goto L43;
        r13 = "creativeView";
        goto L133
    L57:
        if (r12.equals("closeEndCard") == false) goto L43;
        r13 = "closeEndCard";
        goto L133
    L61:
        if (r12.equals("page_view") == false) goto L43;
        r13 = "page_view";
        goto L133
    L65:
        if (r12.equals("firstQuartile") == false) goto L43;
        r13 = "firstQuartile";
        goto L133
    L69:
        if (r12.equals("OMID_VIEWABILITY") == false) goto L43;
        r13 = "OMID_VIEWABILITY";
        goto L133
    L73:
        if (r12.equals("VideoImpression") == false) goto L43;
        r13 = "VideoImpression";
        goto L133
    L77:
        if (r12.equals("exitFullscreen") == false) goto L43;
        r13 = "exitFullscreen";
        goto L133
    L81:
        if (r12.equals("fullscreen") == false) goto L43;
        r13 = "fullscreen";
        goto L133
    L85:
        if (r12.equals("start") == false) goto L43;
        r13 = "start";
        goto L133
    L89:
        if (r12.equals("pause") == false) goto L43;
        r13 = "pause";
        goto L133
    L93:
        if (r12.equals("error") == false) goto L43;
        r13 = "error";
        goto L133
    L97:
        if (r12.equals("click") == true) goto L133;
    L100:
        if (r12.equals("mute") == false) goto L43;
        r13 = "mute";
        goto L133
    L104:
        if (r12.equals("load") == false) goto L43;
        r13 = "load";
        goto L133
    L108:
        if (r12.equals("client_fill") == false) goto L43;
        r13 = "client_fill";
        goto L133
    L113:
        if (r12.equals("complete") == false) goto L43;
        r13 = "complete";
        goto L133
    L117:
        if (r12.equals("unmute") == false) goto L43;
        r13 = "unmute";
        goto L133
    L121:
        if (r12.equals("resume") == false) goto L43;
        r13 = "resume";
        goto L133
    L125:
        if (r12.equals("thirdQuartile") == false) goto L43;
        r13 = "thirdQuartile";
        goto L133
    L129:
        if (r12.equals("midpoint") == false) goto L43;
        r13 = "midpoint";
    L144:
        r17 = "params";
        r18 = r3;
        r19 = r4;
        r0 = r7;
        goto L145
    L30:
        if (kotlin.text.h.P(r3, "http", false, 2, null) == false) goto L34;
        if (URLUtil.isValidUrl(r3) == false) goto L35;
    L34:
        if (kotlin.text.h.P(r3, "http", false, 2, null) == true) goto L37;
    L146:
        r17 = "params";
        r18 = r3;
        r14 = r4;
        if (URLUtil.isValidUrl(r18) == true) goto L149;
        return null;
    L5:
        String r31 = r26.getString(RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullExpressionValue(r31, "tracker.getString(KEY_ASSET_TRACKER_URL)");
        int r32 = r31.length() - 1;
        int r33 = 0;
        boolean r34 = false;
    L6:
        if (r33 > r32) goto L21;
        if (r34 == true) goto L9;
        int r35 = r33;
    L11:
        if (Intrinsics.h(r31.charAt(r35), 32) > 0) goto L13;
        boolean r36 = true;
    L14:
        if (r34 == false) goto L15;
        if (r36 == false) goto L21;
        r32 = r32 - 1;
        goto L6
    L15:
        if (r36 == false) goto L16;
        r33 = r33 + 1;
        goto L6
    L16:
        r34 = true;
        goto L6
    L13:
        r36 = false;
        goto L14
    L9:
        r35 = r32;
    L21:
        r3 = r31.subSequence(r33, r32 + 1).toString();
        goto L22
    }

    public final ve a(JSONObject r4, String r5, o8 r6) {
        if (kotlin.text.h.z(k(r4), "VIDEO", true) == true) goto L23;
    L22:
        return null;
    L23:
    L20:
        e = move-exception;
        w5.a.a(new g2(e));
        goto L22
    L5:
        if (r4.isNull("assetValue") == false) goto L8;
        return null;
    L8:
        if ((r6 instanceof t9) == false) goto L12;
        Object r7 = ((t9) r6).e;     // Catch: JSONException -> L20
        if ((r7 instanceof ve) == true) goto L26;
        return null;
    L26:
        return (ve) r7;
    L12:
        AdConfig r8 = this.n;     // Catch: JSONException -> L20
        if (r8 == null) goto L27;
        AdConfig.VastVideoConfig r9 = r8.getVastVideo();     // Catch: JSONException -> L20
        if (r9 != null) goto L19;
        return null;
    L19:
        return new re(r9, this.o).a(r5);
    L27:
        return null;
    }

    public final void a() {
        Iterator<T> r0 = n("IMAGE").iterator();
    L4:
        if (r0.hasNext() == false) goto L75;
        o8 r1 = (o8) r0.next();
        Object r2 = r1.e;
        oe.a r4 = null;
        if ((r2 instanceof String) == false) goto L8;
        String r3 = (String) r2;
    L10:
        if (URLUtil.isValidUrl(r3) == true) goto L4;
        o8 r5 = a(this, r1);
        if (r5 == null) goto L14;
        if (Intrinsics.c(r5.c, r1.c) == true) goto L20;
        if (Intrinsics.c(r5.c, "VIDEO") == false) goto L30;
        if (r5.l != 1) goto L30;
        l5 r6 = this.o;
        if (r6 == null) goto L4;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r6.b("u8", "Image asset cannot reference a linear creative in a video element!");
    L30:
        if (Intrinsics.c(r5.c, "VIDEO") == false) goto L4;
        if (r5.l != 2) goto L4;
        if ((r5 instanceof t9) == false) goto L36;
        t9 r7 = (t9) r5;
    L37:
        if (r7 == null) goto L4;
        ve r8 = r7.b();
        oe r9 = ne.a(r7, r1);
        if (r9 != null) goto L42;
        List<oe.a> r10 = null;
    L43:
        if (r10 == null) goto L51;
        Iterator<T> r11 = r10.iterator();
    L47:
        if (r11.hasNext() == false) goto L51;
        oe.a r12 = (oe.a) r11.next();
        if (URLUtil.isValidUrl(r12.b) == false) goto L47;
        r4 = r12;
    L51:
        if (r9 == null) goto L67;
        if (r4 == null) goto L67;
        if (r8 == null) goto L57;
        r8.a(r9);
    L57:
        l5 r13 = this.o;
        if (r13 == null) goto L61;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r13.c("u8", Intrinsics.o("Setting image asset value: ", r4.b));
    L61:
        r1.e = r4.b;
        r1.a(r9.a("creativeView"));
        List<p9> r14 = r7.s;
        Intrinsics.checkNotNullParameter(r14, "trackers");
        Intrinsics.checkNotNullParameter("error", "eventType");
        Iterator<T> r15 = r14.iterator();
    L63:
        if (r15.hasNext() == false) goto L4;
        p9 r16 = (p9) r15.next();
        if (Intrinsics.c("error", r16.c) == false) goto L63;
        r1.s.add(r16);
    L67:
        if (r8 == null) goto L71;
        List<oe> r17 = r8.b();
        if (r17 == null) goto L71;
        int r18 = r17.size();
    L73:
        if (r18 <= 0) goto L4;
        a(r7);
    L71:
        r18 = -1;
        goto L73
    L42:
        r10 = r9.a(1);
        goto L43
    L36:
        r7 = null;
        goto L37
    L20:
        r1.e = r5.e;
        goto L4
    L14:
        l5 r19 = this.o;
        if (r19 == null) goto L4;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r19.b("u8", "Could not find referenced asset for asset (" + r1.b + ')');
        goto L4
    L8:
        r3 = null;
        goto L10
    }

    public final void a(o8 r7, JSONObject r8) throws JSONException {
        boolean r2 = true;
        String r3 = "";
        if (r8.isNull("itemUrl") == false) goto L9;
        l5 r0 = this.o;
        if (r0 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r0.b("u8", "Missing itemUrl on publisher onClick");
    L8:
        String r1 = "";
        boolean r4 = false;
    L11:
        if (r8.isNull("action") == true) goto L13;
        r3 = r8.getString("action");
        Intrinsics.checkNotNullExpressionValue(r3, "jsonObject.getString(KEY_ASSET_ON_CLICK_ACTION)");
    L14:
        r7.b(r1);
        String r5 = r8.optString("fallbackUrl");
        Intrinsics.checkNotNullExpressionValue(r5, "jsonObject.optString(KEY…ET_ON_CLICK_FALLBACK_URL)");
        r7.a(r5);
        Intrinsics.checkNotNullParameter(r3, "<set-?>");
        r7.i = r3;
        r7.g = r2;
        r7.u = r8.optString("appBundleId");
        return;
    L13:
        r2 = r4;
        goto L14
    L9:
        r1 = r8.getString("itemUrl");
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObject.getString(KEY_ASSET_ON_CLICK_ITEM_URL)");
        r4 = true;
        goto L11
    }

    public final void a(t9 r5) {
        r5.v = 8;
        r5.a("error", kotlin.collections.j0.j(new Pair[]{kotlin.o.a("[ERRORCODE]", "601")}), null, this.o);
        l5 r6 = this.o;
        if (r6 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r6.b("u8", "Unable to find the best-fit companion ad! Returning ...");
        return;
    }

    public final void a(@Nullable String r8, @Nullable String r9) {
        JSONObject r1 = this.a;     // Catch: JSONException -> L79
        if (r1 != null) goto L6;
        return;
    L6:
        this.e = r1.optJSONObject("styleRefs");     // Catch: JSONException -> L79
        if (r1.isNull("orientation") == false) goto L9;
        byte r0 = 0;
    L10:
        this.b = r0;     // Catch: JSONException -> L79
        this.r = r1.optBoolean("shouldAutoOpenLandingPage", true);     // Catch: JSONException -> L79
        this.c = r1.optBoolean("disableBackButton");     // Catch: JSONException -> L79
        JSONObject r2 = r1.getJSONObject("rootContainer");     // Catch: JSONException -> L79
        Intrinsics.checkNotNullExpressionValue(r2, "rootAssetJson");     // Catch: JSONException -> L79
        o8 r3 = a(r2, "CONTAINER", "/rootContainer");     // Catch: JSONException -> L79
        if ((r3 instanceof r8) == false) goto L13;
        r8 r4 = (r8) r3;     // Catch: JSONException -> L79
    L14:
        this.f = r4;     // Catch: JSONException -> L79
        f();     // Catch: JSONException -> L79
        this.d = false;     // Catch: JSONException -> L79
        if (r1.has("rewards") == false) goto L17;
        this.i = new HashMap();     // Catch: JSONException -> L79
    L17:
        Map<String, String> r5 = e.Companion.a(r1);     // Catch: JSONException -> L79
        if (r5 == null) goto L24;
        Map<String, String> r6 = this.i;     // Catch: JSONException -> L79
        if (r6 == null) goto L24;
        r6.putAll(r5);     // Catch: JSONException -> L79
    L24:
        a();     // Catch: JSONException -> L79
        b(r8, r9);     // Catch: JSONException -> L79
        Map<String, String> r10 = this.l;     // Catch: JSONException -> L79
        if (r10 == null) goto L74;
        Iterator<Map.Entry<String, String>> r11 = r10.entrySet().iterator();     // Catch: JSONException -> L79
    L29:
        if (r11.hasNext() == false) goto L74;
        Map.Entry<String, String> r12 = r11.next();     // Catch: JSONException -> L79
        Map<String, o8> r7 = this.k;     // Catch: JSONException -> L79
        if (r7 != null) goto L33;
        o8 r13 = null;
    L34:
        if (r13 == null) goto L29;
        if (4 != r13.m) goto L29;
        if (r13.n != (-1)) goto L42;
        if (r13.o == (-1)) goto L29;
    L42:
        Map<String, o8> r14 = this.k;     // Catch: JSONException -> L79
        if (r14 != null) goto L45;
        o8 r15 = null;
    L46:
        if (r15 == null) goto L29;
        if (Intrinsics.c("VIDEO", r15.c) == false) goto L29;
        if ((r15 instanceof t9) == false) goto L53;
        t9 r16 = (t9) r15;     // Catch: JSONException -> L79
    L54:
        if (r16 != null) goto L56;
        ve r17 = null;
    L57:
        if (r17 == null) goto L29;
        if ((r17 instanceof ue) == false) goto L63;
        ue r18 = (ue) r17;     // Catch: JSONException -> L79
    L64:
        if (r18 == null) goto L29;
        int r19 = r18.g();     // Catch: ArrayIndexOutOfBoundsException -> L68 JSONException -> L79
    L70:
        if (r19 != 0) goto L72;
        r13.n = 0;     // Catch: JSONException -> L79
    L73:
        Intrinsics.checkNotNullParameter(r13, "asset");     // Catch: JSONException -> L79
        ((t9) r15).y.add(r13);     // Catch: JSONException -> L79
        goto L29
    L72:
        r13.n = a(r13.n, r19);     // Catch: JSONException -> L79
        r13.o = a(r13.o, r19);     // Catch: JSONException -> L79
        goto L73
    L68:
        e = move-exception;
        w5.a.a(new g2(e));     // Catch: JSONException -> L79
        r19 = 0;
        goto L70
    L63:
        r18 = null;
        goto L64
    L56:
        r17 = r16.b();     // Catch: JSONException -> L79
        goto L57
    L53:
        r16 = null;
        goto L54
    L45:
        r15 = r14.get(r12.getValue());     // Catch: JSONException -> L79
        goto L46
    L33:
        r13 = r7.get(r12.getKey());     // Catch: JSONException -> L79
    L74:
        JSONArray r20 = r1.getJSONArray("pages");     // Catch: JSONException -> L79
        if (r20 != null) goto L77;
        r20 = new JSONArray();     // Catch: JSONException -> L79
    L77:
        this.g = r20;     // Catch: JSONException -> L79
        return;
    L13:
        r4 = null;
        goto L14
    L9:
        String r21 = r1.getString("orientation");     // Catch: JSONException -> L79
        Intrinsics.checkNotNullExpressionValue(r21, "_pubContent.getString(KEY_ORIENTATION)");     // Catch: JSONException -> L79
        r0 = h(r21);     // Catch: JSONException -> L79
    L79:
        e = move-exception;
        w5.a.a(new g2(e));
    }

    public final boolean a(JSONArray r4) {
        int r0 = r4.getInt(2);     // Catch: JSONException -> L7
        int r5 = r4.getInt(3);     // Catch: JSONException -> L7
        if (r0 <= 0) goto L12;
        if (r5 <= 0) goto L13;
        return true;
    L13:
        return false;
    L12:
        return false;
    L7:
        e = move-exception;
        w5.a.a(new g2(e));
        return false;
    }

    public final boolean a(JSONObject r5, String r6) {
        if (r5.isNull("geometry") == true) goto L71;
        JSONArray r2 = r5.getJSONArray("geometry");     // Catch: JSONException -> L54
        Intrinsics.checkNotNullExpressionValue(r2, "geometry");     // Catch: JSONException -> L54
        if (a(r2) == true) goto L9;
        return false;
    L9:
        switch(r6.hashCode()) {
            case -1919329183: goto L51;
            case 67056: goto L33;
            case 70564: goto L30;
            case 2241657: goto L27;
            case 2571565: goto L24;
            case 69775675: goto L21;
            case 79826725: goto L18;
            case 81665115: goto L15;
            case 1942407129: goto L12;
            default: goto L60;
        };     // Catch: JSONException -> L54
    L60:
        return false;
    L12:
        if (r6.equals("WEBVIEW") == false) goto L61;
    L53:
        return true;
    L61:
        return false;
    L15:
        if (r6.equals("VIDEO") == true) goto L53;
        return false;
    L18:
        if (r6.equals("TIMER") == true) goto L53;
        return false;
    L21:
        if (r6.equals("IMAGE") == true) goto L53;
        return false;
    L24:
        if (r6.equals("TEXT") == true) goto L36;
        return false;
    L36:
        if (r5.isNull("text") == false) goto L58;
        return false;
    L58:
        String r7 = r5.getJSONObject("text").getString("size");     // Catch: NumberFormatException -> L43 JSONException -> L54
        Intrinsics.checkNotNullExpressionValue(r7, "textStyleAsJson.getStrin…EY_ASSET_STYLE_TEXT_SIZE)");     // Catch: NumberFormatException -> L43 JSONException -> L54
    L41:
        if (((int) Double.parseDouble(r7)) > 0) goto L53;
        return false;
    L43:
        e = move-exception;
        l5 r8 = this.o;     // Catch: JSONException -> L54
        if (r8 == null) goto L48;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");     // Catch: JSONException -> L54
        r8.b("u8", "Failure in validating text asset! Text size should be an integer");     // Catch: JSONException -> L54
    L48:
        w5.a.a(new g2(e));     // Catch: JSONException -> L54
        return false;
    L27:
        if (r6.equals("ICON") == true) goto L53;
        return false;
    L30:
        if (r6.equals("GIF") == true) goto L53;
        return false;
    L33:
        if (r6.equals("CTA") == true) goto L36;
        return false;
    L51:
        if (r6.equals("CONTAINER") == true) goto L53;
        return false;
    L54:
        e = move-exception;
        w5.a.a(new g2(e));
        return false;
    L71:
        return false;
    }

    public final byte b(String r8) {
        Locale r0 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r0, "US");
        if (r8 == null) goto L43;
        String r9 = r8.toUpperCase(r0);
        Intrinsics.checkNotNullExpressionValue(r9, "(this as java.lang.String).toUpperCase(locale)");
        int r1 = r9.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L5:
        if (r3 > r1) goto L20;
        if (r4 == true) goto L8;
        int r5 = r3;
    L10:
        if (Intrinsics.h(r9.charAt(r5), 32) > 0) goto L12;
        boolean r6 = true;
    L13:
        if (r4 == false) goto L14;
        if (r6 == false) goto L20;
        r1 = r1 - 1;
        goto L5
    L14:
        if (r6 == false) goto L15;
        r3 = r3 + 1;
        goto L5
    L15:
        r4 = true;
        goto L5
    L12:
        r6 = false;
        goto L13
    L8:
        r5 = r1;
    L20:
        String r10 = r9.subSequence(r3, r1 + 1).toString();
        int r2 = r10.hashCode();
        if (r2 == (-2084521848)) goto L38;
        if (r2 != (-1038134325)) goto L25;
        r10.equals("EXTERNAL");
    L39:
        return 2;
    L25:
        if (r2 == 69805756) goto L34;
        if (r2 != 1411860198) goto L39;
        if (r10.equals("DEEPLINK") == false) goto L39;
        return 3;
    L34:
        if (r10.equals("INAPP") == false) goto L39;
        return 1;
    L38:
        if (r10.equals("DOWNLOAD") == false) goto L39;
        return 4;
    L43:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final int b() {
        r8 r0 = this.f;
        if (r0 == null) goto L18;
        Iterator<o8> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L19;
        o8 r2 = r1.next();
        if (kotlin.text.h.z(r2.b, "card_scrollable", true) == false) goto L7;
        if ((r2 instanceof r8) == true) goto L13;
        return 0;
    L13:
        return ((r8) r2).B;
    L19:
        return 0;
    L18:
        return 0;
    }

    public final Point b(JSONObject r4) {
        Point r1 = new Point();
        JSONObject r5 = i(r4);     // Catch: JSONException -> L8
        if (r5.isNull("geometry") == false) goto L6;
        return r1;
    L6:
        JSONArray r6 = r5.getJSONArray("geometry");     // Catch: JSONException -> L8
        r1.x = a(r6.getInt(2));     // Catch: JSONException -> L8
        r1.y = a(r6.getInt(3));     // Catch: JSONException -> L8
    L10:
        return r1;
    L8:
        e = move-exception;
        w5.a.a(new g2(e));
        goto L10
    }

    public final Point b(JSONObject r3, Point r4) {
        JSONObject r5 = i(r3);     // Catch: JSONException -> L9
        if (r5.isNull("finalGeometry") == true) goto L12;
        JSONArray r6 = r5.getJSONArray("finalGeometry");     // Catch: JSONException -> L9
        Point r0 = new Point();     // Catch: JSONException -> L9
        r0.x = a(r6.getInt(0));     // Catch: JSONException -> L9
        r0.y = a(r6.getInt(1));     // Catch: JSONException -> L9
        return r0;
    L12:
        return r4;
    L13:
        return r4;
    }

    public final l9.a b(Point r37, Point r38, Point r39, Point r40, JSONObject r41) throws JSONException {
        String r9 = "straight";
        String r11 = "#ff000000";
        if (r41.isNull("border") == false) goto L5;
    L4:
        String r29 = "straight";
        String r30 = "#ff000000";
        String r28 = "none";
    L36:
        if (r41.isNull("backgroundColor") == false) goto L39;
        String r6 = "#00000000";
    L38:
        String r31 = r6;
        JSONObject r7 = r41.getJSONObject("text");
        String r8 = r7.getString("size");     // Catch: NumberFormatException -> L92
        Intrinsics.checkNotNullExpressionValue(r8, "ctaStyleAsJson.getString…EY_ASSET_STYLE_TEXT_SIZE)");     // Catch: NumberFormatException -> L92
        int r10 = (int) Double.parseDouble(r8);
        if (r7.isNull(RemoteMessageConst.Notification.COLOR) == false) goto L61;
    L60:
        String r33 = r11;
        ArrayList r12 = new ArrayList();
        if (r7.isNull("style") == false) goto L81;
    L80:
        r12.add("none");
    L91:
        return new t8.a(r37.x, r37.y, r38.x, r38.y, r39.x, r39.y, r40.x, r40.y, r28, r29, r30, r31, r10, r33, r12, a(r41));
    L81:
        int r13 = r7.getJSONArray("style").length();
        if (r13 == 0) goto L80;
        if (r13 <= 0) goto L91;
        int r14 = 0;
    L86:
        int r15 = r14 + 1;
        String r16 = r7.getJSONArray("style").getString(r14);
        Intrinsics.checkNotNullExpressionValue(r16, "ctaStyleAsJson\n         …            .getString(i)");
        r12.add(j(r16));
        if (r15 >= r13) goto L91;
        r14 = r15;
        goto L86
    L61:
        String r17 = r7.getString(RemoteMessageConst.Notification.COLOR);
        Intrinsics.checkNotNullExpressionValue(r17, "ctaStyleAsJson.getString…Y_ASSET_STYLE_TEXT_COLOR)");
        int r18 = r17.length() - 1;
        boolean r19 = false;
        int r110 = 0;
    L62:
        if (r110 > r18) goto L77;
        if (r19 == true) goto L65;
        int r111 = r110;
    L67:
        if (Intrinsics.h(r17.charAt(r111), 32) > 0) goto L69;
        boolean r112 = true;
    L70:
        if (r19 == false) goto L71;
        if (r112 == false) goto L77;
        r18 = r18 - 1;
        goto L62
    L71:
        if (r112 == false) goto L72;
        r110 = r110 + 1;
        goto L62
    L72:
        r19 = true;
        goto L62
    L69:
        r112 = false;
        goto L70
    L65:
        r111 = r18;
    L77:
        r11 = r17.subSequence(r110, r18 + 1).toString();
    L92:
        e = move-exception;
        l5 r2 = this.o;
        if (r2 == null) goto L97;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r2.b("u8", "Failure in building text asset! Text size should be an integer");
    L97:
        JSONException r3 = new JSONException(e.getMessage());
        w5.a.a(new g2(e));
        throw r3;
    L39:
        String r20 = r41.getString("backgroundColor");
        Intrinsics.checkNotNullExpressionValue(r20, "assetStyleJson.getString…T_STYLE_BACKGROUND_COLOR)");
        int r21 = r20.length() - 1;
        boolean r22 = false;
        int r113 = 0;
    L40:
        if (r113 > r21) goto L55;
        if (r22 == true) goto L43;
        int r114 = r113;
    L45:
        if (Intrinsics.h(r20.charAt(r114), 32) > 0) goto L47;
        boolean r115 = true;
    L48:
        if (r22 == false) goto L49;
        if (r115 == false) goto L55;
        r21 = r21 - 1;
        goto L40
    L49:
        if (r115 == false) goto L50;
        r113 = r113 + 1;
        goto L40
    L50:
        r22 = true;
        goto L40
    L47:
        r115 = false;
        goto L48
    L43:
        r114 = r21;
    L55:
        r6 = r20.subSequence(r113, r21 + 1).toString();
        goto L38
    L5:
        JSONObject r23 = r41.getJSONObject("border");
        if (r23.isNull("style") == true) goto L4;
        String r24 = r23.getString("style");
        Intrinsics.checkNotNullExpressionValue(r24, "borderStyleJson.getStrin…SSET_STYLE_BORDER_STROKE)");
        String r25 = e(r24);
        if (r23.isNull("corner") == true) goto L13;
        String r26 = r23.getString("corner");
        Intrinsics.checkNotNullExpressionValue(r26, "borderStyleJson.getStrin…SSET_STYLE_BORDER_CORNER)");
        r9 = d(r26);
    L13:
        if (r23.isNull(RemoteMessageConst.Notification.COLOR) == false) goto L15;
        r25 = r25;
        String r27 = "#ff000000";
    L34:
        r30 = r27;
        r29 = r9;
        r28 = r25;
        goto L36
    L15:
        String r32 = r23.getString(RemoteMessageConst.Notification.COLOR);
        Intrinsics.checkNotNullExpressionValue(r32, "borderStyleJson.getStrin…ASSET_STYLE_BORDER_COLOR)");
        int r116 = r32.length() - 1;
        int r117 = 0;
        boolean r118 = false;
    L16:
        r25 = r25;
        if (r117 > r116) goto L33;
        if (r118 == true) goto L20;
        int r34 = r117;
    L22:
        if (Intrinsics.h(r32.charAt(r34), 32) > 0) goto L24;
        boolean r35 = true;
    L25:
        if (r118 == true) goto L29;
        if (r35 == false) goto L27;
        r117 = r117 + 1;
        goto L16
    L27:
        r118 = true;
        goto L16
    L29:
        if (r35 == false) goto L33;
        r116 = r116 - 1;
        goto L16
    L24:
        r35 = false;
        goto L25
    L20:
        r34 = r116;
    L33:
        r27 = r32.subSequence(r117, r116 + 1).toString();
        goto L34
    }

    @Nullable
    public final JSONObject b(int r4) {
        JSONArray r1 = this.g;     // Catch: JSONException -> L8
        if (r1 == null) goto L13;
        return r1.getJSONObject(r4);
    L13:
        return null;
    L8:
        e = move-exception;
        w5.a.a(new g2(e));
        return null;
    }

    public final void b(o8 r8, JSONObject r9) throws JSONException {
        boolean r1 = true;
        String r2 = "";
        if (r(r9) == true) goto L5;
        String r3 = "";
        r1 = false;
    L17:
        r8.b(r3);
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        r8.i = r2;
        r8.g = r1;
        return;
    L5:
        if (r9.getJSONObject("assetOnclick").isNull("itemUrl") == false) goto L11;
        l5 r4 = this.o;
        if (r4 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r4.b("u8", Intrinsics.o("Missing itemUrl on asset ", r9));
    L10:
        r3 = "";
        boolean r5 = false;
    L13:
        if (r9.getJSONObject("assetOnclick").isNull("action") == true) goto L15;
        r2 = r9.getJSONObject("assetOnclick").getString("action");
        Intrinsics.checkNotNullExpressionValue(r2, "jsonObject.getJSONObject…EY_ASSET_ON_CLICK_ACTION)");
        goto L17
    L15:
        r1 = r5;
        goto L17
    L11:
        r3 = r9.getJSONObject("assetOnclick").getString("itemUrl");
        Intrinsics.checkNotNullExpressionValue(r3, "jsonObject.getJSONObject…_ASSET_ON_CLICK_ITEM_URL)");
        r5 = true;
        goto L13
    }

    public final void b(String r14, String r15) {
        Iterator<T> r16 = n("WEBVIEW").iterator();
    L4:
        if (r16.hasNext() == false) goto L87;
        o8 r17 = (o8) r16.next();
        String r1 = null;
        if ((r17 instanceof y9) == false) goto L8;
        y9 r0 = (y9) r17;
    L9:
        if (r0 == null) goto L4;
        if (Intrinsics.c("URL", r0.y) == true) goto L4;
        if (Intrinsics.c("HTML", r0.y) == true) goto L4;
        o8 r2 = a(this, r17);
        if (r2 == null) goto L18;
        if (Intrinsics.c(r2.c, r17.c) == true) goto L24;
        if (Intrinsics.c(r2.c, "VIDEO") == false) goto L4;
        if (2 == r2.l) goto L30;
        l5 r18 = this.o;
        if (r18 == null) goto L4;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r18.b("u8", "Unknown creative type reference for webView asset! Returning ...");
        goto L4
    L30:
        if ((r2 instanceof t9) == false) goto L32;
        t9 r3 = (t9) r2;
    L33:
        if (r3 == null) goto L4;
        ve r5 = r3.b();
        oe r7 = ne.a(r3, r17);
        if (r7 != null) goto L39;
    L58:
        boolean r6 = Intrinsics.c("REF_IFRAME", r0.y);
        boolean r8 = Intrinsics.c("REF_HTML", r0.y);
        if (r6 == true) goto L61;
    L62:
        if (r7 == null) goto L74;
        if (r8 == false) goto L66;
        if (r1 == null) goto L74;
    L66:
        if (r5 == null) goto L69;
        r5.a(r7);
    L69:
        l5 r4 = this.o;
        if (r4 == null) goto L73;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r4.c("u8", Intrinsics.o("Setting asset value: ", r1));
    L73:
        r17.e = r1;
        r17.a(r7.a("creativeView"));
    L74:
        if (r5 == null) goto L78;
        List<oe> r19 = r5.b();
        if (r19 == null) goto L78;
        int r110 = r19.size();
    L80:
        if (r110 <= 0) goto L82;
        a(r3);
    L82:
        r0.y = GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L78:
        r110 = -1;
        goto L80
    L61:
        if (URLUtil.isValidUrl(r1) == false) goto L74;
    L39:
        if (Intrinsics.c("REF_HTML", r0.y) == false) goto L49;
        ArrayList r9 = (ArrayList) r7.a(2);
        if ((!r9.isEmpty()) == false) goto L43;
    L42:
        r1 = ((oe.a) r9.get(0)).b;
        goto L58
    L43:
        ArrayList r10 = (ArrayList) r7.a(3);
        if ((!r10.isEmpty()) == false) goto L58;
        String r11 = ((oe.a) r10.get(0)).b;
        if (URLUtil.isValidUrl(r11) == false) goto L58;
        r0.y = "REF_IFRAME";
    L54:
        r1 = r11;
        goto L58
    L49:
        if (Intrinsics.c("REF_IFRAME", r0.y) == false) goto L58;
        ArrayList r12 = (ArrayList) r7.a(3);
        if ((!r12.isEmpty()) == false) goto L55;
        r11 = ((oe.a) r12.get(0)).b;
        if (URLUtil.isValidUrl(r11) == false) goto L58;
    L55:
        r9 = (ArrayList) r7.a(2);
        if ((!r9.isEmpty()) == false) goto L58;
        r0.y = "REF_HTML";
        goto L42
    L32:
        r3 = null;
        goto L33
    L24:
        r17.e = r2.e;
        goto L4
    L18:
        l5 r13 = this.o;
        if (r13 == null) goto L4;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r13.b("u8", "Could not find referenced asset for asset (" + r17.b + ')');
        goto L4
    L8:
        r0 = null;
        goto L9
    }

    public final l9.a c(Point r39, Point r40, Point r41, Point r42, JSONObject r43) throws JSONException {
        String r8 = "straight";
        String r11 = "#ff000000";
        if (r43.isNull("border") == false) goto L5;
    L4:
        String r29 = "straight";
        String r30 = "#ff000000";
        String r28 = "none";
    L36:
        if (r43.isNull("backgroundColor") == false) goto L39;
        String r6 = "#00000000";
    L38:
        String r31 = r6;
        JSONObject r7 = r43.getJSONObject("text");
        String r9 = r7.getString("size");     // Catch: NumberFormatException -> L131
        Intrinsics.checkNotNullExpressionValue(r9, "textStyleAsJson.getStrin…EY_ASSET_STYLE_TEXT_SIZE)");     // Catch: NumberFormatException -> L131
        int r10 = (int) Double.parseDouble(r9);
        if (r7.isNull("length") == false) goto L61;
        int r34 = Integer.MAX_VALUE;
    L63:
        if (r7.isNull(RemoteMessageConst.Notification.COLOR) == false) goto L65;
    L64:
        String r35 = r11;
        ArrayList r12 = new ArrayList();
        if (r7.isNull("style") == false) goto L85;
    L84:
        r12.add("none");
    L95:
        if (r7.isNull("align") == true) goto L127;
        String r13 = r7.getString("align");
        Intrinsics.checkNotNullExpressionValue(r13, "textStyleAsJson.getStrin…SET_STYLE_TEXT_ALIGNMENT)");
        int r14 = r13.length() - 1;
        boolean r15 = false;
        int r16 = 0;
    L98:
        if (r16 > r14) goto L113;
        if (r15 == true) goto L101;
        int r17 = r16;
    L103:
        if (Intrinsics.h(r13.charAt(r17), 32) > 0) goto L105;
        boolean r18 = true;
    L106:
        if (r15 == false) goto L107;
        if (r18 == false) goto L113;
        r14 = r14 - 1;
        goto L98
    L107:
        if (r18 == false) goto L108;
        r16 = r16 + 1;
        goto L98
    L108:
        r15 = true;
        goto L98
    L105:
        r18 = false;
        goto L106
    L101:
        r17 = r14;
    L113:
        String r19 = r13.subSequence(r16, r14 + 1).toString();
        int r110 = r19.hashCode();
        if (r110 == (-1364013605)) goto L126;
        if (r110 != 3317767) goto L118;
        r19.equals("left");
        goto L127
    L118:
        if (r110 != 108511772) goto L127;
        if (r19.equals("right") == false) goto L127;
        byte r33 = 1;
    L130:
        return new l9.a(r39.x, r39.y, r40.x, r40.y, r41.x, r41.y, r42.x, r42.y, r28, r29, r30, r31, r10, r33, r34, r35, r12, a(r43));
    L126:
        if (r19.equals("centre") == false) goto L127;
        r33 = 2;
    L127:
        r33 = 0;
        goto L130
    L85:
        int r111 = r7.getJSONArray("style").length();
        if (r111 == 0) goto L84;
        if (r111 <= 0) goto L95;
        int r112 = 0;
    L90:
        int r113 = r112 + 1;
        String r114 = r7.getJSONArray("style").getString(r112);
        Intrinsics.checkNotNullExpressionValue(r114, "textStyleAsJson\n        …            .getString(i)");
        r12.add(j(r114));
        if (r113 >= r111) goto L95;
        r112 = r113;
        goto L90
    L65:
        String r20 = r7.getString(RemoteMessageConst.Notification.COLOR);
        Intrinsics.checkNotNullExpressionValue(r20, "textStyleAsJson.getStrin…Y_ASSET_STYLE_TEXT_COLOR)");
        int r115 = r20.length() - 1;
        boolean r116 = false;
        int r117 = 0;
    L66:
        if (r117 > r115) goto L81;
        if (r116 == true) goto L69;
        int r118 = r117;
    L71:
        if (Intrinsics.h(r20.charAt(r118), 32) > 0) goto L73;
        boolean r119 = true;
    L74:
        if (r116 == false) goto L75;
        if (r119 == false) goto L81;
        r115 = r115 - 1;
        goto L66
    L75:
        if (r119 == false) goto L76;
        r117 = r117 + 1;
        goto L66
    L76:
        r116 = true;
        goto L66
    L73:
        r119 = false;
        goto L74
    L69:
        r118 = r115;
    L81:
        r11 = r20.subSequence(r117, r115 + 1).toString();
        goto L64
    L61:
        String r21 = r7.getString("length");
        Intrinsics.checkNotNullExpressionValue(r21, "textStyleAsJson.getStrin…_ASSET_STYLE_TEXT_LENGTH)");
        r34 = Integer.parseInt(r21);
    L131:
        e = move-exception;
        l5 r2 = this.o;
        if (r2 == null) goto L136;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r2.b("u8", "Failure in building text asset! Text size should be an integer");
    L136:
        JSONException r3 = new JSONException(e.getMessage());
        w5.a.a(new g2(e));
        throw r3;
    L39:
        String r22 = r43.getString("backgroundColor");
        Intrinsics.checkNotNullExpressionValue(r22, "assetStyleJson.getString…T_STYLE_BACKGROUND_COLOR)");
        int r23 = r22.length() - 1;
        boolean r24 = false;
        int r120 = 0;
    L40:
        if (r120 > r23) goto L55;
        if (r24 == true) goto L43;
        int r121 = r120;
    L45:
        if (Intrinsics.h(r22.charAt(r121), 32) > 0) goto L47;
        boolean r122 = true;
    L48:
        if (r24 == false) goto L49;
        if (r122 == false) goto L55;
        r23 = r23 - 1;
        goto L40
    L49:
        if (r122 == false) goto L50;
        r120 = r120 + 1;
        goto L40
    L50:
        r24 = true;
        goto L40
    L47:
        r122 = false;
        goto L48
    L43:
        r121 = r23;
    L55:
        r6 = r22.subSequence(r120, r23 + 1).toString();
        goto L38
    L5:
        JSONObject r25 = r43.getJSONObject("border");
        if (r25.isNull("style") == true) goto L4;
        String r26 = r25.getString("style");
        Intrinsics.checkNotNullExpressionValue(r26, "borderStyleJson.getStrin…SSET_STYLE_BORDER_STROKE)");
        String r27 = e(r26);
        if (r25.isNull("corner") == true) goto L13;
        String r32 = r25.getString("corner");
        Intrinsics.checkNotNullExpressionValue(r32, "borderStyleJson.getStrin…SSET_STYLE_BORDER_CORNER)");
        r8 = d(r32);
    L13:
        if (r25.isNull(RemoteMessageConst.Notification.COLOR) == false) goto L15;
        r27 = r27;
        String r36 = "#ff000000";
    L34:
        r30 = r36;
        r29 = r8;
        r28 = r27;
        goto L36
    L15:
        String r37 = r25.getString(RemoteMessageConst.Notification.COLOR);
        Intrinsics.checkNotNullExpressionValue(r37, "borderStyleJson.getStrin…ASSET_STYLE_BORDER_COLOR)");
        int r123 = r37.length() - 1;
        int r124 = 0;
        boolean r125 = false;
    L16:
        r27 = r27;
        if (r124 > r123) goto L33;
        if (r125 == true) goto L20;
        int r38 = r124;
    L22:
        if (Intrinsics.h(r37.charAt(r38), 32) > 0) goto L24;
        boolean r44 = true;
    L25:
        if (r125 == true) goto L29;
        if (r44 == false) goto L27;
        r124 = r124 + 1;
        goto L16
    L27:
        r125 = true;
        goto L16
    L29:
        if (r44 == false) goto L33;
        r123 = r123 - 1;
        goto L16
    L24:
        r44 = false;
        goto L25
    L20:
        r38 = r123;
    L33:
        r36 = r37.subSequence(r124, r123 + 1).toString();
        goto L34
    }

    @Nullable
    public final r8 c() {
        return this.f;
    }

    @Nullable
    public final r8 c(int r7) {
        r8 r0 = this.f;
        if (r0 == null) goto L34;
        r8.a r2 = new r8.a(r0);
    L7:
        if (r2.hasNext() == false) goto L36;
        o8 r1 = (o8) r2.next();
        if (kotlin.text.h.z(r1.b, "card_scrollable", true) == false) goto L7;
        if ((r1 instanceof r8) == false) goto L13;
        r8 r3 = (r8) r1;
    L14:
        if (r3 != null) goto L16;
        int r4 = 0;
    L17:
        if (r7 >= r4) goto L35;
        if (r3 == null) goto L25;
        if (r7 < 0) goto L25;
        if (r7 >= r3.B) goto L25;
        o8 r8 = r3.A.get(r7);
    L27:
        if ((r8 instanceof r8) == true) goto L29;
        return null;
    L29:
        return (r8) r8;
    L25:
        r8 = null;
        goto L27
    L35:
        return null;
    L16:
        r4 = r3.B;
        goto L17
    L13:
        r3 = null;
        goto L14
    L36:
        return null;
    L34:
        return null;
    }

    public final String c(String r8) {
        Locale r0 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r0, "US");
        if (r8 == null) goto L62;
        String r9 = r8.toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r9, "(this as java.lang.String).toLowerCase(locale)");
        int r1 = r9.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L5:
        if (r3 > r1) goto L20;
        if (r4 == true) goto L8;
        int r5 = r3;
    L10:
        if (Intrinsics.h(r9.charAt(r5), 32) > 0) goto L12;
        boolean r6 = true;
    L13:
        if (r4 == false) goto L14;
        if (r6 == false) goto L20;
        r1 = r1 - 1;
        goto L5
    L14:
        if (r6 == false) goto L15;
        r3 = r3 + 1;
        goto L5
    L15:
        r4 = true;
        goto L5
    L12:
        r6 = false;
        goto L13
    L8:
        r5 = r1;
    L20:
        String r10 = r9.subSequence(r3, r1 + 1).toString();
        switch(r10.hashCode()) {
            case -938102371: goto L57;
            case -410956671: goto L55;
            case 98832: goto L52;
            case 102340: goto L48;
            case 3226745: goto L44;
            case 3556653: goto L40;
            case 100313435: goto L36;
            case 110364485: goto L32;
            case 112202875: goto L28;
            case 1224424441: goto L24;
            default: goto L82;
        };
    L55:
        r10.equals("container");
        return "CONTAINER";
    L82:
        return "CONTAINER";
    L24:
        if (r10.equals("webview") == false) goto L83;
        return "WEBVIEW";
    L83:
        return "CONTAINER";
    L28:
        if (r10.equals("video") == false) goto L84;
        return "VIDEO";
    L84:
        return "CONTAINER";
    L32:
        if (r10.equals("timer") == false) goto L85;
        return "TIMER";
    L85:
        return "CONTAINER";
    L36:
        if (r10.equals("image") == false) goto L86;
        return "IMAGE";
    L86:
        return "CONTAINER";
    L40:
        if (r10.equals("text") == false) goto L87;
        return "TEXT";
    L87:
        return "CONTAINER";
    L44:
        if (r10.equals(RemoteMessageConst.Notification.ICON) == false) goto L88;
        return "ICON";
    L88:
        return "CONTAINER";
    L48:
        if (r10.equals("gif") == false) goto L89;
        return "GIF";
    L89:
        return "CONTAINER";
    L52:
        if (r10.equals("cta") == false) goto L90;
        return "CTA";
    L90:
        return "CONTAINER";
    L57:
        if (r10.equals("rating") == false) goto L91;
        return "RATING";
    L91:
        return "CONTAINER";
    L62:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final JSONObject c(JSONObject r3) {
    L9:
        e = move-exception;
        w5.a.a(new g2(e));
        return new JSONObject();
    L4:
        if (r3.isNull("display") == false) goto L6;
        JSONObject r4 = new JSONObject();     // Catch: JSONException -> L9
    L7:
        Intrinsics.checkNotNullExpressionValue(r4, "{\n            if (elemen…)\n            }\n        }");     // Catch: JSONException -> L9
        return r4;
    L6:
        r4 = r3.getJSONObject("display");     // Catch: JSONException -> L9
        goto L7
    }

    public final String d(String r8) {
        Locale r0 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r0, "US");
        if (r8 == null) goto L28;
        String r9 = r8.toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r9, "(this as java.lang.String).toLowerCase(locale)");
        int r1 = r9.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L5:
        if (r3 > r1) goto L20;
        if (r4 == true) goto L8;
        int r5 = r3;
    L10:
        if (Intrinsics.h(r9.charAt(r5), 32) > 0) goto L12;
        boolean r6 = true;
    L13:
        if (r4 == false) goto L14;
        if (r6 == false) goto L20;
        r1 = r1 - 1;
        goto L5
    L14:
        if (r6 == false) goto L15;
        r3 = r3 + 1;
        goto L5
    L15:
        r4 = true;
        goto L5
    L12:
        r6 = false;
        goto L13
    L8:
        r5 = r1;
    L20:
        String r10 = r9.subSequence(r3, r1 + 1).toString();
        if (Intrinsics.c(r10, "straight") == false) goto L24;
        return "straight";
    L24:
        if (Intrinsics.c(r10, "curved") == true) goto L26;
        return "straight";
    L26:
        return "curved";
    L28:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final String d(JSONObject r4) {
        JSONObject r5 = c(r4);     // Catch: JSONException -> L9
        if (r5.isNull("reference") == false) goto L6;
        String r6 = "";
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "{\n            val elemen…)\n            }\n        }");     // Catch: JSONException -> L9
        return r6;
    L6:
        r6 = r5.getString("reference");     // Catch: JSONException -> L9
    L9:
        e = move-exception;
        w5.a.a(new g2(e));
        return "";
    }

    public final boolean d() {
        r8 r0 = this.f;
        if (r0 != null) goto L9;
        l5 r1 = this.o;
        if (r1 == null) goto L29;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        String r2 = "Invalid Data Model: No Root Container";
    L8:
        r1.b("u8", r2);
    L29:
        return false;
    L9:
        Iterator<o8> r3 = r0.iterator();
    L10:
        r8.a r4 = (r8.a) r3;
        if (r4.hasNext() == false) goto L17;
        o8 r5 = (o8) r4.next();
        if (kotlin.text.h.z(r5.b, "card_scrollable", true) == false) goto L10;
        if ((r5 instanceof r8) == false) goto L17;
        r8 r6 = (r8) r5;
    L18:
        if (r6 != null) goto L24;
        l5 r7 = this.o;
        if (r7 == null) goto L31;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r7.b("u8", "No Card Scrollable in the data model");
    L31:
        return e();
    L24:
        if (b() > 0) goto L31;
        r1 = this.o;
        if (r1 == null) goto L29;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r2 = "Invalid Data Model: No Cards in Card Scrollable";
    L17:
        r6 = null;
        goto L18
    }

    public final byte e(JSONObject r3) {
        JSONObject r4 = c(r3);     // Catch: JSONException -> L8
        if (r4.isNull("type") == true) goto L10;
        String r5 = r4.getString("type");     // Catch: JSONException -> L8
        Intrinsics.checkNotNullExpressionValue(r5, "elementDisplayOnProperti…EY_ASSET_DISPLAY_ON_TYPE)");     // Catch: JSONException -> L8
        return f(r5);
    L10:
        return 2;
    L8:
        e = move-exception;
        w5.a.a(new g2(e));
        goto L10
    }

    public final String e(String r8) {
        Locale r0 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r0, "US");
        if (r8 == null) goto L28;
        String r9 = r8.toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r9, "(this as java.lang.String).toLowerCase(locale)");
        int r1 = r9.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L5:
        if (r3 > r1) goto L20;
        if (r4 == true) goto L8;
        int r5 = r3;
    L10:
        if (Intrinsics.h(r9.charAt(r5), 32) > 0) goto L12;
        boolean r6 = true;
    L13:
        if (r4 == false) goto L14;
        if (r6 == false) goto L20;
        r1 = r1 - 1;
        goto L5
    L14:
        if (r6 == false) goto L15;
        r3 = r3 + 1;
        goto L5
    L15:
        r4 = true;
        goto L5
    L12:
        r6 = false;
        goto L13
    L8:
        r5 = r1;
    L20:
        String r10 = r9.subSequence(r3, r1 + 1).toString();
        if (Intrinsics.c(r10, "none") == false) goto L24;
        return "none";
    L24:
        if (Intrinsics.c(r10, "line") == true) goto L26;
        return "none";
    L26:
        return "line";
    L28:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final boolean e() {
        List<o8> r0 = n("VIDEO");
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        return true;
    L11:
        Iterator<T> r1 = r0.iterator();
    L13:
        if (r1.hasNext() == false) goto L70;
        o8 r4 = (o8) r1.next();
        if (r4.a.length() != 0) goto L17;
        boolean r5 = true;
    L19:
        if (r5 == false) goto L25;
        l5 r6 = this.o;
        if (r6 == null) goto L25;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r6.b("u8", "Video asset has invalid ID! CTA link resolution may not work");
    L25:
        if ((r4 instanceof t9) == false) goto L27;
        t9 r7 = (t9) r4;
    L28:
        if (r7 != null) goto L30;
        ve r8 = null;
    L31:
        if (r8 == null) goto L32;
        ve r9 = r7.b();
        if (r9 != null) goto L40;
        List<pe> r10 = null;
    L41:
        if (r10 != null) goto L43;
    L46:
        boolean r11 = true;
    L47:
        if (r11 == true) goto L48;
        ve r12 = r7.b();
        if (r12 != null) goto L56;
        String r13 = null;
    L57:
        if (r13 != null) goto L59;
    L62:
        boolean r14 = true;
    L63:
        if (r14 == false) goto L13;
        l5 r2 = this.o;
        if (r2 == null) goto L68;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r2.b("u8", "Invalid Media URL.Discarding the model");
    L68:
        r7.a("error", kotlin.collections.j0.j(new Pair[]{kotlin.o.a("[ERRORCODE]", "403")}), null, this.o);
        return false;
    L59:
        if (r13.length() == 0) goto L62;
        r14 = false;
        goto L63
    L56:
        r13 = r12.a();
        goto L57
    L48:
        l5 r15 = this.o;
        if (r15 == null) goto L52;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r15.b("u8", "No Media files. Discarding DataModel");
    L52:
        return false;
    L43:
        if (r10.isEmpty() == true) goto L46;
        r11 = false;
        goto L47
    L40:
        r10 = r9.e();
        goto L41
    L32:
        l5 r16 = this.o;
        if (r16 == null) goto L36;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r16.b("u8", "No Vast XML. Discarding DataModel");
    L36:
        return false;
    L30:
        r8 = r7.b();
        goto L31
    L27:
        r7 = null;
        goto L28
    L17:
        r5 = false;
        goto L19
    L70:
        return true;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r3 = false;
        goto L9
    }

    public final byte f(String r8) {
        int r0 = r8.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L3:
        if (r3 > r0) goto L18;
        if (r4 == true) goto L6;
        int r5 = r3;
    L8:
        if (Intrinsics.h(r8.charAt(r5), 32) > 0) goto L10;
        boolean r6 = true;
    L11:
        if (r4 == false) goto L12;
        if (r6 == false) goto L18;
        r0 = r0 - 1;
        goto L3
    L12:
        if (r6 == false) goto L13;
        r3 = r3 + 1;
        goto L3
    L13:
        r4 = true;
        goto L3
    L10:
        r6 = false;
        goto L11
    L6:
        r5 = r0;
    L18:
        String r9 = r8.subSequence(r3, r0 + 1).toString();
        Locale r1 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r1, "US");
        if (r9 == null) goto L38;
        String r10 = r9.toLowerCase(r1);
        Intrinsics.checkNotNullExpressionValue(r10, "(this as java.lang.String).toLowerCase(locale)");
        int r2 = r10.hashCode();
        if (r2 == (-921832806)) goto L33;
        if (r2 != (-284840886)) goto L25;
        r10.equals("unknown");
        return 1;
    L25:
        if (r2 == 1728122231) goto L28;
        return 1;
    L28:
        if (r10.equals("absolute") == false) goto L52;
        return 3;
    L52:
        return 1;
    L33:
        if (r10.equals("percentage") == false) goto L53;
        return 4;
    L53:
        return 1;
    L38:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final String f(JSONObject r4) {
        String r0 = r4.getString("assetId");     // Catch: JSONException -> L4
        Intrinsics.checkNotNullExpressionValue(r0, "{\n            element.ge…g(KEY_ASSET_ID)\n        }");     // Catch: JSONException -> L4
        return r0;
    L4:
        e = move-exception;
        w5.a.a(new g2(e));
        return String.valueOf(r4.hashCode());
    }

    public final void f() {
        JSONObject r4 = this.a;     // Catch: JSONException -> L44
        if (r4 != null) goto L11;
        b r0 = this.q;     // Catch: JSONException -> L44
        if (r0 == null) goto L53;
        r0.c = new o8(null, null, null, null, null, 31);     // Catch: JSONException -> L44
        return;
    L53:
        return;
    L11:
        if (r4.isNull("passThroughJson") == true) goto L16;
        b r5 = this.q;     // Catch: JSONException -> L44
        if (r5 == null) goto L16;
        r5.a = r4.getJSONObject("passThroughJson");     // Catch: JSONException -> L44
    L16:
        JSONObject r2 = r4.optJSONObject("adContent");     // Catch: JSONException -> L44
        if (r2 == null) goto L23;
        b r6 = this.q;     // Catch: JSONException -> L44
        if (r6 == null) goto L23;
        b.a r7 = r6.b;     // Catch: JSONException -> L44
        r7.a = r2.optString("title", null);     // Catch: JSONException -> L44
        r7.b = r2.optString("description", null);     // Catch: JSONException -> L44
        r7.d = r2.optString("ctaText", null);     // Catch: JSONException -> L44
        r7.c = r2.optString("iconUrl", null);     // Catch: JSONException -> L44
        r7.e = r2.optLong("rating", 0);     // Catch: JSONException -> L44
        r7.f = r2.optString("landingPageUrl", null);     // Catch: JSONException -> L44
        r7.g = r2.optBoolean("isApp");     // Catch: JSONException -> L44
    L23:
        o8 r3 = new o8(null, null, null, null, null, 31);     // Catch: JSONException -> L44
        JSONObject r8 = r4.optJSONObject("onClick");     // Catch: JSONException -> L44
        if (r8 != null) goto L51;
    L35:
        List<p9> r1 = j(r4);     // Catch: JSONException -> L44
        if (r1 == null) goto L39;
        r3.a(r1);     // Catch: JSONException -> L44
    L39:
        b r9 = this.q;     // Catch: JSONException -> L44
        if (r9 == null) goto L54;
        r9.c = r3;     // Catch: JSONException -> L44
        return;
    L54:
        return;
    L51:
        a(r3, r8);     // Catch: JSONException -> L28
    L33:
        if (r8.isNull("openMode") == true) goto L35;
        String r10 = r8.getString("openMode");     // Catch: JSONException -> L44
        Intrinsics.checkNotNullExpressionValue(r10, "interactionModeAsString");     // Catch: JSONException -> L44
        r3.h = b(r10);     // Catch: JSONException -> L44
        r3.a(o(r8));     // Catch: JSONException -> L44
    L28:
        l5 r11 = this.o;     // Catch: JSONException -> L44
        if (r11 == null) goto L33;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");     // Catch: JSONException -> L44
        r11.b("u8", "JSONException in parsing click params for publisher CTA");     // Catch: JSONException -> L44
    L44:
        e = move-exception;
        w5.a.a(new g2(e));
        l5 r12 = this.o;
        if (r12 == null) goto L56;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r12.b("u8", "Exception in getting publisher values from JSON");
        return;
    }

    public final String g(String r11) {
        Locale r0 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r0, "US");
        if (r11 == null) goto L97;
        String r1 = r11.toUpperCase(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "(this as java.lang.String).toUpperCase(locale)");
        int r3 = r1.length() - 1;
        int r6 = 0;
        boolean r7 = false;
    L6:
        if (r6 > r3) goto L21;
        if (r7 == true) goto L9;
        int r9 = r6;
    L11:
        if (Intrinsics.h(r1.charAt(r9), 32) > 0) goto L13;
        boolean r10 = true;
    L14:
        if (r7 == false) goto L15;
        if (r10 == false) goto L21;
        r3 = r3 - 1;
        goto L6
    L15:
        if (r10 == false) goto L16;
        r6 = r6 + 1;
        goto L6
    L16:
        r7 = true;
        goto L6
    L13:
        r10 = false;
        goto L14
    L9:
        r9 = r3;
    L21:
        String r2 = r1.subSequence(r6, r3 + 1).toString();
        switch(r2.hashCode()) {
            case -1881262698: goto L52;
            case -825499301: goto L49;
            case 2342118: goto L45;
            case 2634405: goto L41;
            case 64212328: goto L37;
            case 368426751: goto L33;
            case 1963885793: goto L29;
            case 2008409463: goto L25;
            default: goto L55;
        };
    L55:
        Locale r4 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r4, "US");
        String r12 = r11.toUpperCase(r4);
        Intrinsics.checkNotNullExpressionValue(r12, "(this as java.lang.String).toUpperCase(locale)");
        int r5 = r12.length() - 1;
        int r8 = 0;
        boolean r13 = false;
    L56:
        if (r8 > r5) goto L71;
        if (r13 == true) goto L59;
        int r14 = r8;
    L61:
        if (Intrinsics.h(r12.charAt(r14), 32) > 0) goto L63;
        boolean r15 = true;
    L64:
        if (r13 == false) goto L65;
        if (r15 == false) goto L71;
        r5 = r5 - 1;
        goto L56
    L65:
        if (r15 == false) goto L66;
        r8 = r8 + 1;
        goto L56
    L66:
        r13 = true;
        goto L56
    L63:
        r15 = false;
        goto L64
    L59:
        r14 = r5;
    L71:
        String r16 = r12.subSequence(r8, r5 + 1).toString();
        int r17 = r16.hashCode();
        if (r17 == (-1836567951)) goto L92;
        if (r17 == (-1099027408)) goto L88;
        if (r17 == 1331888222) goto L84;
        if (r17 == 1346121898) goto L81;
    L93:
        return "unknown";
    L81:
        if (r16.equals("DOWNLOADER_INITIALIZED") == false) goto L93;
        return "TRACKER_EVENT_TYPE_FALLBACK_URL";
    L84:
        if (r16.equals("DOWNLOADER_ERROR") == false) goto L93;
        return "TRACKER_EVENT_TYPE_DOWNLOADER_ERROR";
    L88:
        if (r16.equals("DOWNLOADER_DOWNLOADING") == false) goto L93;
        return "TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADING";
    L92:
        if (r16.equals("DOWNLOADER_DOWNLOADED") == false) goto L93;
        return "TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADED";
    L25:
        if (r2.equals("CLIENT_FILL") == false) goto L55;
        return "client_fill";
    L29:
        if (r2.equals("VIDEO_VIEWABILITY") == false) goto L55;
        return "VideoImpression";
    L33:
        if (r2.equals("OMID_VIEWABILITY") == false) goto L55;
        return "OMID_VIEWABILITY";
    L37:
        if (r2.equals("CLICK") == false) goto L55;
        return "click";
    L41:
        if (r2.equals("VIEW") == false) goto L55;
        return "page_view";
    L45:
        if (r2.equals("LOAD") == false) goto L55;
        return "load";
    L49:
        if (r2.equals("FALLBACK_URL_CLICK") == false) goto L55;
        return "TRACKER_EVENT_TYPE_FALLBACK_URL";
    L52:
        if (r2.equals("RENDER") == false) goto L55;
        return "Impression";
    L97:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final String g(JSONObject r3) {
        String r4 = r3.getString("assetName");     // Catch: JSONException -> L4
        Intrinsics.checkNotNullExpressionValue(r4, "{\n            element.ge…KEY_ASSET_NAME)\n        }");     // Catch: JSONException -> L4
        return r4;
    L4:
        e = move-exception;
        w5.a.a(new g2(e));
        return "";
    }

    public final byte h(String r8) {
        Locale r0 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r0, "US");
        if (r8 == null) goto L38;
        String r9 = r8.toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r9, "(this as java.lang.String).toLowerCase(locale)");
        int r1 = r9.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L5:
        if (r3 > r1) goto L20;
        if (r4 == true) goto L8;
        int r5 = r3;
    L10:
        if (Intrinsics.h(r9.charAt(r5), 32) > 0) goto L12;
        boolean r6 = true;
    L13:
        if (r4 == false) goto L14;
        if (r6 == false) goto L20;
        r1 = r1 - 1;
        goto L5
    L14:
        if (r6 == false) goto L15;
        r3 = r3 + 1;
        goto L5
    L15:
        r4 = true;
        goto L5
    L12:
        r6 = false;
        goto L13
    L8:
        r5 = r1;
    L20:
        String r10 = r9.subSequence(r3, r1 + 1).toString();
        int r2 = r10.hashCode();
        if (r2 != (-1626174665)) goto L23;
        r10.equals("unspecified");
    L35:
        return 0;
    L23:
        if (r2 == 729267099) goto L32;
        if (r2 != 1430647483) goto L35;
        if (r10.equals("landscape") == false) goto L35;
        return 2;
    L32:
        if (r10.equals("portrait") == false) goto L35;
        return 1;
    L38:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final Point h(JSONObject r4) {
        Point r1 = new Point();
        JSONObject r5 = i(r4);     // Catch: JSONException -> L8
        if (r5.isNull("geometry") == false) goto L6;
        return r1;
    L6:
        JSONArray r6 = r5.getJSONArray("geometry");     // Catch: JSONException -> L8
        r1.x = a(r6.getInt(0));     // Catch: JSONException -> L8
        r1.y = a(r6.getInt(1));     // Catch: JSONException -> L8
    L10:
        return r1;
    L8:
        e = move-exception;
        w5.a.a(new g2(e));
        goto L10
    }

    public final byte i(String r8) {
        int r0 = r8.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L3:
        if (r3 > r0) goto L18;
        if (r4 == true) goto L6;
        int r5 = r3;
    L8:
        if (Intrinsics.h(r8.charAt(r5), 32) > 0) goto L10;
        boolean r6 = true;
    L11:
        if (r4 == false) goto L12;
        if (r6 == false) goto L18;
        r0 = r0 - 1;
        goto L3
    L12:
        if (r6 == false) goto L13;
        r3 = r3 + 1;
        goto L3
    L13:
        r4 = true;
        goto L3
    L10:
        r6 = false;
        goto L11
    L6:
        r5 = r0;
    L18:
        String r9 = r8.subSequence(r3, r0 + 1).toString();
        if (Intrinsics.c(r9, "paged") == false) goto L22;
    L24:
        return 0;
    L22:
        if (Intrinsics.c(r9, "free") == false) goto L24;
        return 1;
    }

    public final JSONObject i(JSONObject r5) {
        JSONObject r3 = null;
        if (r5.isNull("assetStyle") == false) goto L6;
        JSONObject r1 = null;
    L7:
        if (r1 == null) goto L9;
        return r1;
    L9:
        if (r5.isNull("assetStyleRef") == false) goto L12;
        JSONObject r6 = new JSONObject();     // Catch: JSONException -> L20
    L25:
        return r6;
    L12:
        String r7 = r5.getString("assetStyleRef");     // Catch: JSONException -> L20
        JSONObject r0 = this.e;     // Catch: JSONException -> L20
        if (r0 == null) goto L16;
        r3 = r0.getJSONObject(r7);     // Catch: JSONException -> L20
    L16:
        if (r3 != null) goto L26;
        r6 = new JSONObject();     // Catch: JSONException -> L20
        goto L25
    L26:
        return r3;
    L6:
        r1 = r5.getJSONObject("assetStyle");     // Catch: JSONException -> L20
    L20:
        e = move-exception;
        w5.a.a(new g2(e));
        return new JSONObject();
    }

    public final String j(String r8) {
        Locale r0 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r0, "US");
        if (r8 == null) goto L42;
        String r9 = r8.toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r9, "(this as java.lang.String).toLowerCase(locale)");
        int r1 = r9.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L5:
        if (r3 > r1) goto L20;
        if (r4 == true) goto L8;
        int r5 = r3;
    L10:
        if (Intrinsics.h(r9.charAt(r5), 32) > 0) goto L12;
        boolean r6 = true;
    L13:
        if (r4 == false) goto L14;
        if (r6 == false) goto L20;
        r1 = r1 - 1;
        goto L5
    L14:
        if (r6 == false) goto L15;
        r3 = r3 + 1;
        goto L5
    L15:
        r4 = true;
        goto L5
    L12:
        r6 = false;
        goto L13
    L8:
        r5 = r1;
    L20:
        String r10 = r9.subSequence(r3, r1 + 1).toString();
        switch(r10.hashCode()) {
            case -1178781136: goto L37;
            case -1026963764: goto L33;
            case -891985998: goto L29;
            case 3029637: goto L26;
            case 3387192: goto L23;
            default: goto L53;
        };
    L23:
        r10.equals("none");
        goto L53
    L26:
        if (r10.equals("bold") == false) goto L53;
        return "bold";
    L29:
        if (r10.equals("strike") == false) goto L53;
        return "strike";
    L33:
        if (r10.equals("underline") == false) goto L53;
        return "underline";
    L37:
        if (r10.equals("italic") == false) goto L53;
        return "italic";
    L53:
        return "none";
    L42:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final List<p9> j(JSONObject r12) {
        if (r12.isNull("trackers") == false) goto L6;
        return null;
    L6:
        ArrayList r3 = new ArrayList();
        JSONArray r13 = r12.getJSONArray("trackers");     // Catch: JSONException -> L36
        Intrinsics.checkNotNullExpressionValue(r13, "trackers");     // Catch: JSONException -> L36
        if (r2.a(r13) == false) goto L10;
        return r3;
    L10:
        int r2 = r13.length();     // Catch: JSONException -> L36
        if (r2 <= 0) goto L38;
        int r5 = 0;
    L13:
        int r6 = r5 + 1;     // Catch: JSONException -> L36
        JSONObject r7 = r13.getJSONObject(r5);     // Catch: JSONException -> L36
        if (r7.isNull("trackerType") == true) goto L33;
        String r8 = r7.getString("trackerType");     // Catch: JSONException -> L36
        Intrinsics.checkNotNullExpressionValue(r8, "trackerTypeString");     // Catch: JSONException -> L36
        if (Intrinsics.c("url_ping", k(r8)) == false) goto L33;
        int r9 = r7.optInt("eventId", 0);     // Catch: JSONException -> L36
        if (r7.isNull("uiEvent") == true) goto L33;
        String r10 = r7.getString("uiEvent");     // Catch: JSONException -> L36
        Intrinsics.checkNotNullExpressionValue(r10, "eventTypeString");     // Catch: JSONException -> L36
        String r11 = g(r10);     // Catch: JSONException -> L36
        if (Intrinsics.c("unknown", r11) == true) goto L33;
        if (Intrinsics.c("OMID_VIEWABILITY", r11) == true) goto L32;
        Intrinsics.checkNotNullExpressionValue(r7, "tracker");     // Catch: JSONException -> L36
        p9 r14 = a(r9, r11, r7);     // Catch: JSONException -> L36
        if (r14 == null) goto L33;
        r3.add(r14);     // Catch: JSONException -> L36
        goto L33
    L32:
        Intrinsics.checkNotNullExpressionValue(r7, "tracker");     // Catch: JSONException -> L36
        r3.addAll(p(r7));     // Catch: JSONException -> L36
    L33:
        if (r6 >= r2) goto L38;
        r5 = r6;
    L38:
        return r3;
    L36:
        e = move-exception;
        w5.a.a(new g2(e));
        goto L38
    }

    public final String k(String r8) {
        Locale r0 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r0, "US");
        if (r8 == null) goto L41;
        String r9 = r8.toUpperCase(r0);
        Intrinsics.checkNotNullExpressionValue(r9, "(this as java.lang.String).toUpperCase(locale)");
        int r1 = r9.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L5:
        if (r3 > r1) goto L20;
        if (r4 == true) goto L8;
        int r5 = r3;
    L10:
        if (Intrinsics.h(r9.charAt(r5), 32) > 0) goto L12;
        boolean r6 = true;
    L13:
        if (r4 == false) goto L14;
        if (r6 == false) goto L20;
        r1 = r1 - 1;
        goto L5
    L14:
        if (r6 == false) goto L15;
        r3 = r3 + 1;
        goto L5
    L15:
        r4 = true;
        goto L5
    L12:
        r6 = false;
        goto L13
    L8:
        r5 = r1;
    L20:
        String r10 = r9.subSequence(r3, r1 + 1).toString();
        int r2 = r10.hashCode();
        if (r2 == (-1430070305)) goto L36;
        if (r2 == (-158113182)) goto L32;
        if (r2 == 1110926088) goto L28;
    L37:
        return "unknown";
    L28:
        if (r10.equals("URL_WEBVIEW_PING") == false) goto L37;
        return "webview_ping";
    L32:
        if (r10.equals("URL_PING") == false) goto L37;
        return "url_ping";
    L36:
        if (r10.equals("HTML_SCRIPT") == false) goto L37;
        return "html_script";
    L41:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final String k(JSONObject r3) {
        String r4 = r3.getString("assetType");     // Catch: JSONException -> L4
        Intrinsics.checkNotNullExpressionValue(r4, "{\n            element.ge…KEY_ASSET_TYPE)\n        }");     // Catch: JSONException -> L4
        return r4;
    L4:
        e = move-exception;
        w5.a.a(new g2(e));
        return "";
    }

    public final byte l(String r8) {
        int r0 = r8.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L3:
        if (r3 > r0) goto L18;
        if (r4 == true) goto L6;
        int r5 = r3;
    L8:
        if (Intrinsics.h(r8.charAt(r5), 32) > 0) goto L10;
        boolean r6 = true;
    L11:
        if (r4 == false) goto L12;
        if (r6 == false) goto L18;
        r0 = r0 - 1;
        goto L3
    L12:
        if (r6 == false) goto L13;
        r3 = r3 + 1;
        goto L3
    L13:
        r4 = true;
        goto L3
    L10:
        r6 = false;
        goto L11
    L6:
        r5 = r0;
    L18:
        String r9 = r8.subSequence(r3, r0 + 1).toString();
        if (Intrinsics.c(r9, "absolute") == false) goto L22;
    L24:
        return 0;
    L22:
        if (Intrinsics.c(r9, "reference") == false) goto L24;
        return 1;
    }

    public final String l(JSONObject r6) {
        boolean r4 = true;
        if (kotlin.text.h.z(k(r6), "ICON", true) == false) goto L6;
    L9:
        String r2 = r6.getJSONArray("assetValue").getString(0);     // Catch: JSONException -> L16
        Intrinsics.checkNotNullExpressionValue(r2, "element.getJSONArray(KEY_ASSET_VALUE).getString(0)");     // Catch: JSONException -> L16
        if (r2.length() > 0) goto L13;
        r4 = false;
    L13:
        if (r4 == false) goto L23;
        String r7 = r6.getJSONArray("assetValue").getString(0);     // Catch: JSONException -> L16
        Intrinsics.checkNotNullExpressionValue(r7, "element.getJSONArray(KEY_ASSET_VALUE).getString(0)");     // Catch: JSONException -> L16
        return r7;
    L23:
        return "";
    L6:
        if (kotlin.text.h.z(k(r6), "IMAGE", true) == true) goto L9;
        if (kotlin.text.h.z(k(r6), "GIF", true) == true) goto L9;
        return "";
    L16:
        e = move-exception;
        w5.a.a(new g2(e));
        return "";
    }

    @Nullable
    public final o8 m(@Nullable String r3) {
        if (r3 != null) goto L4;
    L7:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        return null;
    L11:
        Map<String, o8> r1 = this.k;
        if (r1 != null) goto L14;
        o8 r2 = null;
    L15:
        if (r2 != null) goto L24;
        u8 r4 = this.h;
        if (r4 == null) goto L26;
        Map<String, o8> r5 = r4.k;
        if (r5 != null) goto L25;
        return null;
    L25:
        return r5.get(r3);
    L26:
        return null;
    L24:
        return r2;
    L14:
        r2 = r1.get(r3);
        goto L15
    L4:
        if (r3.length() == 0) goto L7;
        r0 = false;
        goto L9
    }

    public final JSONArray m(JSONObject r3) {
        JSONArray r4 = r3.getJSONArray("assetValue");     // Catch: JSONException -> L4
        Intrinsics.checkNotNullExpressionValue(r4, "element.getJSONArray(KEY_ASSET_VALUE)");     // Catch: JSONException -> L4
        return r4;
    L4:
        e = move-exception;
        w5.a.a(new g2(e));
        return new JSONArray();
    }

    public final String n(JSONObject r3) {
        String r4 = r3.getString("valueType");     // Catch: JSONException -> L4
        Intrinsics.checkNotNullExpressionValue(r4, "{\n            element.ge…SET_VALUE_TYPE)\n        }");     // Catch: JSONException -> L4
        return r4;
    L4:
        e = move-exception;
        w5.a.a(new g2(e));
        return "";
    }

    @NotNull
    public final List<o8> n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "assetType");
        Map<String, ArrayList<o8>> r0 = this.j;
        if (r0 != null) goto L5;
        ArrayList<o8> r3 = null;
    L6:
        if (r3 == null) goto L8;
        return r3;
    L8:
        return kotlin.collections.r.m();
    L5:
        r3 = r0.get(r2);
        goto L6
    }

    public final String o(JSONObject r2) {
        String r3 = r2.optString("fallbackUrl");
        Intrinsics.checkNotNullExpressionValue(r3, "json.optString(KEY_ASSET_ON_CLICK_FALLBACK_URL)");
        return r3;
    }

    public final List<p9> p(JSONObject r15) {
        ArrayList r2 = new ArrayList();
        HashMap r10 = new HashMap();     // Catch: Exception -> L22
        if (r15.isNull("macros") == true) goto L9;
        JSONObject r0 = r15.getJSONObject("macros");     // Catch: Exception -> L22
        Iterator<String> r3 = r0.keys();     // Catch: Exception -> L22
        Intrinsics.checkNotNullExpressionValue(r3, "keys");     // Catch: Exception -> L22
    L7:
        if (r3.hasNext() == false) goto L9;
        String r4 = r3.next();     // Catch: Exception -> L22
        String r5 = r0.getString(r4);     // Catch: Exception -> L22
        Intrinsics.checkNotNullExpressionValue(r4, "it");     // Catch: Exception -> L22
        Intrinsics.checkNotNullExpressionValue(r5, "value");     // Catch: Exception -> L22
        r10.put(r4, r5);     // Catch: Exception -> L22
    L9:
        JSONArray r16 = r15.getJSONArray("adVerifications");     // Catch: Exception -> L22
        int r1 = r16.length();     // Catch: Exception -> L22
        if (r1 <= 0) goto L19;
        int r6 = 0;
    L12:
        int r12 = r6 + 1;     // Catch: Exception -> L22
        JSONObject r7 = r16.getJSONObject(r6);     // Catch: Exception -> L22
        if (r7.isNull(RemoteMessageConst.Notification.URL) == true) goto L15;
        String r8 = r7.optString("vendor");     // Catch: Exception -> L22
        String r9 = r7.optString("verificationParams");     // Catch: Exception -> L22
        String r11 = r7.getString(RemoteMessageConst.Notification.URL);     // Catch: Exception -> L22
        Intrinsics.checkNotNullExpressionValue(r8, "vendorKey");     // Catch: Exception -> L22
        Intrinsics.checkNotNullExpressionValue(r11, RemoteMessageConst.Notification.URL);     // Catch: Exception -> L22
        r2.add(new oa(r8, r9, r11, 0, "OMID_VIEWABILITY", r10));     // Catch: Exception -> L22
    L15:
        if (r12 >= r1) goto L19;
        r6 = r12;
    L19:
        if (r2.isEmpty() == false) goto L28;
        r2.add(new p9("", 0, "OMID_VIEWABILITY", r10));     // Catch: Exception -> L22
    L28:
        return r2;
    L22:
        e = move-exception;
        l5 r13 = this.o;
        if (r13 == null) goto L27;
        Intrinsics.checkNotNullExpressionValue("u8", "TAG");
        r13.b("u8", Intrinsics.o("Failed to parse OMID tracker : ", e.getMessage()));
    L27:
        w5.a.a(new g2(e));
        goto L28
    }

    public final String q(JSONObject r3) {
        String r4 = r3.getString("dataType");     // Catch: JSONException -> L4
        Intrinsics.checkNotNullExpressionValue(r4, "{\n            element.ge…SET_VALUE_TYPE)\n        }");     // Catch: JSONException -> L4
        return r4;
    L4:
        e = move-exception;
        w5.a.a(new g2(e));
        return "";
    }

    public final boolean r(JSONObject r2) {
        return !r2.isNull("assetOnclick");
    }

    public final m9.a s(JSONObject r9) {
        if (r9 != null) goto L5;
        return null;
    L5:
        long r2 = r9.optLong("absolute");
        long r4 = r9.optLong("percentage");
        String r6 = r9.optString("reference");
        Intrinsics.checkNotNullExpressionValue(r6, "referenceId");
        return new m9.a(r2, r4, r6, this);
    }
}
