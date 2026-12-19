package com.yy.appbase.unifyconfig.config.data;

import androidx.annotation.Keep;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class AfAndFirebaseStatConfig extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a c = null;
    private boolean a;
    private boolean b;

    @Keep
    public static final class Event {

        @NotNull
        private final List<KeyCondition> keyConditions;

        @NotNull
        private final String newEventId;

        public Event() {
            this.newEventId = "";
            this.keyConditions = r.m();
        }

        @NotNull
        public final List<KeyCondition> getKeyConditions() {
            return this.keyConditions;
        }

        @NotNull
        public final String getNewEventId() {
            return this.newEventId;
        }
    }

    @Keep
    public static final class EventTransform {
        private final boolean cover;

        @NotNull
        private List<Event> events;

        public EventTransform() {
            this.cover = true;
            this.events = r.m();
        }

        public final boolean getCover() {
            return this.cover;
        }

        @NotNull
        public final List<Event> getEvents() {
            return this.events;
        }

        public final void setEvents(@NotNull List<Event> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.events = r2;
        }
    }

    @Keep
    public static final class KeyCondition {

        @NotNull
        private final String key;

        @NotNull
        private final List<String> values;

        public KeyCondition() {
            this.key = "";
            this.values = r.m();
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }

        @NotNull
        public final List<String> getValues() {
            return this.values;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b {

        @NotNull
        public static final a l = null;
        private int a;

        @Nullable
        private String b;

        @Nullable
        private String c;

        @Nullable
        private Pair<Integer, Integer> d;

        @Nullable
        private Integer e;

        @Nullable
        private String f;

        @Nullable
        private Integer g;

        @Nullable
        private Integer[] h;

        @Nullable
        private Integer[] i;
        private boolean j;

        @Nullable
        private EventTransform k;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            l = new a(null);
        }

        public b() {
        }

        private final List<ThirdTrackEvent> d(ThirdTrackEvent r13, boolean r14) {
            String r1 = r13.b();
            if (this.j == false) goto L5;
            Map<String, Object> r15 = r13.c();
        L6:
            ThirdTrackEvent r0 = new ThirdTrackEvent(r1, r15);
            int r16 = 0;
            if (r14 == false) goto L17;
            String r17 = this.b;
            if (r17 != null) goto L11;
        L14:
            boolean r18 = true;
        L15:
            if (r18 == true) goto L28;
            String r19 = this.b;
        L26:
            r0.a(r19);
        L28:
            if (r0 == null) goto L61;
            Integer[] r110 = this.h;
            if (r110 != null) goto L32;
        L38:
            boolean r111 = true;
        L39:
            if (r111 == true) goto L61;
            ArrayList r112 = new ArrayList();
            long r2 = com.yy.appbase.account.a.a().getLong("apps_frequency_event_" + r0.b(), 0);
            long r7 = 1;
            if (r2 > 0) goto L43;
        L46:
            com.yy.appbase.account.a.a().putLong("apps_frequency_event_" + r0.b(), r7);
            Integer[] r3 = this.h;
            if (r3 != null) goto L49;
            r3 = new Integer[0];
        L49:
            int r4 = r3.length;
        L50:
            if (r16 >= r4) goto L60;
            int r5 = r3[r16].intValue();
            if (r5 <= 0) goto L59;
            if (r5 != 1) goto L55;
            String r9 = r0.b();
        L57:
            if ((r7 % ((long) r5)) != 0) goto L59;
            r112.add(new ThirdTrackEvent(r9, r0.c()));
            goto L59
        L55:
            r9 = r0.b() + '_' + r5;
        L59:
            r16 = r16 + 1;
            goto L50
        L60:
            return r112;
        L43:
            if (r2 >= Long.MAX_VALUE) goto L46;
            r7 = 1 + r2;
            goto L46
        L32:
            if (r110.length != 0) goto L34;
            boolean r113 = true;
        L35:
            if (r113 == true) goto L38;
            r111 = false;
            goto L39
        L34:
            r113 = false;
        L61:
            if (r0 != null) goto L64;
            return r.m();
        L64:
            return r.e(r0);
        L11:
            if (r17.length() == 0) goto L14;
            r18 = false;
            goto L15
        L17:
            String r114 = this.c;
            if (r114 != null) goto L20;
        L23:
            boolean r115 = true;
        L24:
            if (r115 == true) goto L27;
            r19 = this.c;
            goto L26
        L27:
            r0 = null;
            goto L28
        L20:
            if (r114.length() == 0) goto L23;
            r115 = false;
            goto L24
        L5:
            r15 = null;
            goto L6
        }

        private final List<ThirdTrackEvent> e(ThirdTrackEvent r9, UserInfoKS r10) {
            String r0 = this.f;
            if (r0 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            Integer r4 = null;
            if (r1 == true) goto L22;
            StringBuilder r2 = new StringBuilder();
            r2.append("getReportEvent country: ");
            r2.append(this.f);
            r2.append(", userInfo country: ");
            if (r10 == null) goto L14;
            String r5 = r10.country;
        L15:
            r2.append(r5);
            m.b("AfAndFirebaseStatConfig", r2.toString(), new Object[0]);
            if (r10 == null) goto L20;
            if (p1.n(this.f, r10.country) == true) goto L22;
        L20:
            return d(r9, false);
        L14:
            r5 = null;
        L22:
            if (this.e == null) goto L37;
            StringBuilder r3 = new StringBuilder();
            r3.append("getReportEvent sex: ");
            r3.append(this.e);
            r3.append(", userInfo sex: ");
            if (r10 == null) goto L26;
            Integer r6 = Integer.valueOf(r10.sex);
        L27:
            r3.append(r6);
            m.b("AfAndFirebaseStatConfig", r3.toString(), new Object[0]);
            if (r10 == null) goto L35;
            int r7 = r10.sex;
            Integer r8 = this.e;
            if (r8 == null) goto L35;
            if (r7 == r8.intValue()) goto L37;
        L35:
            return d(r9, false);
        L26:
            r6 = null;
        L37:
            if (this.d == null) goto L84;
            if (r10 != null) goto L40;
            int r11 = 0;
        L41:
            StringBuilder r12 = new StringBuilder();
            r12.append("getReportEvent age range: ");
            Pair<Integer, Integer> r13 = this.d;
            if (r13 == null) goto L44;
            Integer r14 = r13.getFirst();
        L45:
            r12.append(r14);
            r12.append(" - ");
            Pair<Integer, Integer> r15 = this.d;
            if (r15 == null) goto L48;
            Integer r16 = r15.getSecond();
        L49:
            r12.append(r16);
            r12.append(", userInfo birthday: ");
            if (r10 == null) goto L52;
            String r17 = r10.birthday;
        L53:
            r12.append(r17);
            r12.append(", age: ");
            r12.append(r11);
            m.b("AfAndFirebaseStatConfig", r12.toString(), new Object[0]);
            Pair<Integer, Integer> r18 = this.d;
            if (r18 == null) goto L56;
            Integer r19 = r18.getFirst();
        L57:
            Pair<Integer, Integer> r20 = this.d;
            if (r20 == null) goto L61;
            r4 = r20.getSecond();
        L61:
            if (Intrinsics.c(r19, r4) == false) goto L71;
            Pair<Integer, Integer> r110 = this.d;
            if (r110 != null) goto L65;
        L67:
            boolean r111 = false;
        L68:
            if (r111 == true) goto L84;
            return d(r9, false);
        L65:
            if (r11 != r110.getFirst().intValue()) goto L67;
            r111 = true;
            goto L68
        L71:
            Pair<Integer, Integer> r112 = this.d;
            if (r112 == null) goto L74;
            int r113 = r112.getFirst().intValue();
        L75:
            if (r11 < r113) goto L82;
            Pair<Integer, Integer> r114 = this.d;
            if (r114 == null) goto L79;
            int r115 = r114.getSecond().intValue();
        L80:
            if (r11 <= r115) goto L84;
        L79:
            r115 = 0;
        L82:
            return d(r9, false);
        L74:
            r113 = 0;
            goto L75
        L56:
            r19 = null;
            goto L57
        L52:
            r17 = null;
            goto L53
        L48:
            r16 = null;
            goto L49
        L44:
            r14 = null;
            goto L45
        L40:
            r11 = com.yy.base.utils.m.e(r10.birthday);
        L84:
            if (this.g == null) goto L98;
            long r21 = com.yy.appbase.account.a.a().getLong("apps_track_date_" + r9.b(), 0);
            if (r21 > 0) goto L89;
            w r116 = com.yy.appbase.account.a.a();
            StringBuilder r22 = new StringBuilder();
        L88:
            r22.append("apps_track_date_");
            r22.append(r9.b());
            r116.putLong(r22.toString(), System.currentTimeMillis());
            goto L98
        L89:
            int r117 = com.yy.base.utils.m.h(r21, System.currentTimeMillis());
            Integer r23 = this.g;
            if (r23 == null) goto L92;
            int r24 = r23.intValue();
        L93:
            if (r117 < r24) goto L95;
            r116 = com.yy.appbase.account.a.a();
            r22 = new StringBuilder();
            goto L88
        L95:
            return d(r9, false);
        L92:
            r24 = 0;
        L98:
            return d(r9, true);
        L5:
            if (r0.length() == 0) goto L8;
            r1 = false;
            goto L9
        }

        private final List<ThirdTrackEvent> s(ThirdTrackEvent r11) {
            if (this.k == null) goto L5;
            ArrayList r0 = new ArrayList();
            EventTransform r1 = this.k;
            if (r1 != null) goto L9;
        L11:
            boolean r2 = false;
        L12:
            if (r2 == false) goto L14;
            r0.add(r11);
        L14:
            EventTransform r3 = this.k;
            if (r3 == null) goto L33;
            List<Event> r4 = r3.getEvents();
            if (r4 == null) goto L33;
            Iterator<T> r5 = r4.iterator();
        L20:
            if (r5.hasNext() == false) goto L33;
            Event r6 = (Event) r5.next();
            Iterator<T> r7 = r6.getKeyConditions().iterator();
            boolean r8 = true;
        L23:
            if (r7.hasNext() == false) goto L27;
            KeyCondition r9 = (KeyCondition) r7.next();
            Object r10 = r11.c().get(r9.getKey());
            if (r9.getValues().contains(String.valueOf(r10)) == true) goto L23;
            r8 = false;
            goto L23
        L27:
            if (r8 == false) goto L20;
            String r12 = r6.getNewEventId();
            if (this.j == false) goto L31;
            Map<String, Object> r13 = r11.c();
        L32:
            r0.add(new ThirdTrackEvent(r12, r13));
            goto L20
        L31:
            r13 = null;
        L33:
            return r0;
        L9:
            if (r1.getCover() == true) goto L11;
            r2 = true;
            goto L12
        L5:
            return r.e(r11);
        }

        @Nullable
        public final Integer a() {
            return this.g;
        }

        @Nullable
        public final Integer[] b() {
            return this.i;
        }

        @NotNull
        public final List<ThirdTrackEvent> c(@NotNull ThirdTrackEvent r3, @Nullable UserInfoKS r4) {
            Intrinsics.checkNotNullParameter(r3, "event");
            ArrayList r0 = new ArrayList();
            Iterator<T> r5 = s(r3).iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            r0.addAll(e((ThirdTrackEvent) r5.next(), r4));
            goto L4
        L6:
            return r0;
        }

        @Nullable
        public final Integer f() {
            return this.e;
        }

        public final int g() {
            return this.a;
        }

        public final void h(@Nullable Pair<Integer, Integer> r1) {
            this.d = r1;
        }

        public final void i(@Nullable String r1) {
            this.f = r1;
        }

        public final void j(@Nullable Integer r1) {
            this.g = r1;
        }

        public final void k(@Nullable String r1) {
            this.c = r1;
        }

        public final void l(@Nullable Integer[] r1) {
            this.h = r1;
        }

        public final void m(@Nullable Integer[] r1) {
            this.i = r1;
        }

        public final void n(boolean r1) {
            this.j = r1;
        }

        public final void o(@Nullable Integer r1) {
            this.e = r1;
        }

        public final void p(@Nullable String r1) {
            this.b = r1;
        }

        public final void q(int r1) {
            this.a = r1;
        }

        public final void r(@Nullable EventTransform r1) {
            this.k = r1;
        }

        @NotNull
        public String toString() {
            StringBuilder r0 = new StringBuilder();
            r0.append("StatCondition(target=");
            r0.append(this.a);
            r0.append(", successEvent=");
            r0.append(this.b);
            r0.append(", failEvent=");
            r0.append(this.c);
            r0.append(", ageRange=");
            r0.append(this.d);
            r0.append(", sex=");
            r0.append(this.e);
            r0.append(", country=");
            r0.append(this.f);
            r0.append(", dayLimit=");
            r0.append(this.g);
            r0.append(", frequency=");
            Integer[] r1 = this.h;
            String r3 = null;
            if (r1 == null) goto L5;
            String r2 = Arrays.toString(r1);
            Intrinsics.checkNotNullExpressionValue(r2, "toString(this)");
        L6:
            r0.append(r2);
            r0.append(", interval=");
            Integer[] r4 = this.i;
            if (r4 == null) goto L9;
            r3 = Arrays.toString(r4);
            Intrinsics.checkNotNullExpressionValue(r3, "toString(this)");
        L9:
            r0.append(r3);
            r0.append(')');
            return r0.toString();
        L5:
            r2 = null;
            goto L6
        }
    }

    static {
        c = new a(null);
    }

    public AfAndFirebaseStatConfig() {
    }

    private final void d(b r2, JSONObject r3) {
        if (r3 == null) goto L5;
        r2.r((EventTransform) com.yy.base.utils.json.a.j(r3.toString(), EventTransform.class));
        return;
    }

    @Nullable
    public final List<b> a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Object r3 = this.mKeyAndValues.get(r2);
        if ((r3 instanceof List) == true) goto L7;
        return null;
    L7:
        return (List) r3;
    }

    public final boolean b() {
        return this.a;
    }

    public final boolean c() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.AF_FIREBASE_STAT_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r24) {
        String r0 = "age";
        if (r24 == null) goto L124;
    L103:
        e = move-exception;
        m.c("AfAndFirebaseStatConfig", "parseConfig error", e, new Object[0]);
        return;
    L5:
        if (r24.length() != 0) goto L7;
        boolean r6 = true;
    L8:
        if (r6 == false) goto L10;
        return;
    L10:
        JSONObject r7 = com.yy.base.utils.json.a.f(r24);     // Catch: Exception -> L103
        Iterator<String> r8 = r7.keys();     // Catch: Exception -> L103
    L11:
        if (r8.hasNext() == false) goto L125;
        String r9 = r8.next();     // Catch: Exception -> L103
        if (Intrinsics.c(r9, "af_default_pass") == true) goto L15;
        if (Intrinsics.c(r9, "firebase_default_pass") == true) goto L18;
        JSONArray r10 = r7.optJSONArray(r9);     // Catch: Exception -> L103
        if (r10 == null) goto L11;
        ArrayList r11 = new ArrayList(r10.length());     // Catch: Exception -> L103
        if (r10.length() != 0) goto L24;
        b r12 = new b();     // Catch: Exception -> L103
        r12.p(r9);     // Catch: Exception -> L103
        r11.add(r12);     // Catch: Exception -> L103
    L101:
        String r16 = r0;
        JSONObject r25 = r7;
        HashMap<String, Object> r1 = this.mKeyAndValues;     // Catch: Exception -> L103
        Intrinsics.checkNotNullExpressionValue(r1, "mKeyAndValues");     // Catch: Exception -> L103
        r1.put(r9, r11);     // Catch: Exception -> L103
        r7 = r25;
        r0 = r16;
        goto L11
    L24:
        int r13 = r10.length();     // Catch: Exception -> L103
        int r14 = 0;
    L25:
        if (r14 >= r13) goto L101;
        JSONObject r15 = r10.optJSONObject(r14);     // Catch: Exception -> L103
        if (r15 == null) goto L99;
        b r17 = new b();     // Catch: Exception -> L103
        String r5 = r15.optString("target", "both");     // Catch: Exception -> L103
        int r18 = -1;
        if (p1.n(r5, "af") == false) goto L32;
        r17.q(1);     // Catch: Exception -> L103
    L38:
        String r19 = r15.optString("app", "");     // Catch: Exception -> L103
        if (p1.n(r19, "hago") == false) goto L44;
        if (com.yy.base.env.a.c() == true) goto L48;
    L42:
        r17.q(-1);     // Catch: Exception -> L103
    L48:
        r17.p(r15.optString("success_event", r9));     // Catch: Exception -> L103
        r17.k(r15.optString("fail_event"));     // Catch: Exception -> L103
        if (r15.has("sex") == false) goto L51;
        r17.o(Integer.valueOf(r15.optInt("sex", -1)));     // Catch: Exception -> L103
    L51:
        Integer r20 = r17.f();     // Catch: Exception -> L103
        if (r20 == null) goto L54;
        int r21 = r20.intValue();     // Catch: Exception -> L103
    L56:
        if (r21 >= 0) goto L58;
        r17.o(null);     // Catch: Exception -> L103
    L58:
        r17.i(r15.optString("country"));     // Catch: Exception -> L103
        if (r15.has("day_limit") == false) goto L61;
        r17.j(Integer.valueOf(r15.optInt("day_limit", -1)));     // Catch: Exception -> L103
    L61:
        Integer r22 = r17.a();     // Catch: Exception -> L103
        if (r22 == null) goto L64;
        r18 = r22.intValue();     // Catch: Exception -> L103
    L64:
        if (r18 >= 0) goto L67;
        r17.j(null);     // Catch: Exception -> L103
    L67:
        if (r15.has(r0) == false) goto L81;
        String r23 = r15.optString(r0);     // Catch: Exception -> L103
        Intrinsics.checkNotNullExpressionValue(r23, "ageString");     // Catch: Exception -> L103
        if (r23.length() <= 0) goto L71;
        boolean r26 = true;
    L72:
        if (r26 == false) goto L81;
        List r27 = h.J0(r23, new String[]{"-"}, false, 0, 6, null);     // Catch: Exception -> L103
        if (r27.size() != 2) goto L77;
        int r28 = p1.W((String) r27.get(0), Integer.MIN_VALUE);     // Catch: Exception -> L103
        int r110 = p1.W((String) r27.get(1), Integer.MAX_VALUE);     // Catch: Exception -> L103
    L80:
        r17.h(new Pair(Integer.valueOf(r28), Integer.valueOf(r110)));     // Catch: Exception -> L103
        goto L81
    L77:
        if (r27.size() != 1) goto L79;
        r28 = p1.V((String) r27.get(0));     // Catch: Exception -> L103
        r110 = r28;
        goto L80
    L79:
        r28 = Integer.MIN_VALUE;
        r110 = Integer.MAX_VALUE;
        goto L80
    L71:
        r26 = false;
    L81:
        JSONArray r29 = r15.optJSONArray("call_frequency");     // Catch: Exception -> L103
        if (r29 == null) goto L90;
        if (r29.length() <= 0) goto L90;
        int r30 = r29.length();     // Catch: Exception -> L103
        Integer[] r31 = new Integer[r30];     // Catch: Exception -> L103
        int r2 = 0;
    L86:
        if (r2 >= r30) goto L88;
        r31[r2] = Integer.valueOf(r29.optInt(r2));     // Catch: Exception -> L103
        r2 = r2 + 1;     // Catch: Exception -> L103
        goto L86
    L88:
        r17.l(r31);     // Catch: Exception -> L103
    L90:
        JSONArray r3 = r15.optJSONArray("call_interval");     // Catch: Exception -> L103
        if (r3 != null) goto L93;
    L98:
        r17.n(r15.optBoolean("need_hiido_param", false));     // Catch: Exception -> L103
        d(r17, r15.optJSONObject("transforms"));     // Catch: Exception -> L103
        r11.add(r17);     // Catch: Exception -> L103
    L100:
        r14 = r14 + 1;     // Catch: Exception -> L103
        r7 = r7;
        r0 = r0;
        goto L25
    L93:
        if (r3.length() <= 0) goto L98;
        int r32 = r3.length();     // Catch: Exception -> L103
        Integer[] r33 = new Integer[r32];     // Catch: Exception -> L103
        int r34 = 0;
    L95:
        if (r34 >= r32) goto L97;
        r33[r34] = Integer.valueOf(r3.optInt(r34));     // Catch: Exception -> L103
        r34 = r34 + 1;     // Catch: Exception -> L103
        goto L95
    L97:
        r17.m(r33);     // Catch: Exception -> L103
        goto L98
    L54:
        r21 = -1;
        goto L56
    L44:
        if (p1.n(r19, "ola") == false) goto L48;
        if (com.yy.base.env.a.e() == true) goto L48;
    L32:
        if (p1.n(r5, "firebase") == false) goto L35;
        r17.q(2);     // Catch: Exception -> L103
        goto L38
    L35:
        if (p1.n(r5, "both") == false) goto L37;
        r17.q(0);     // Catch: Exception -> L103
        goto L38
    L37:
        r17.q(-1);     // Catch: Exception -> L103
        goto L38
    L99:
        r0 = r0;
        goto L100
    L18:
        this.b = r7.optBoolean(r9, this.b);     // Catch: Exception -> L103
        goto L11
    L15:
        this.a = r7.optBoolean(r9, this.a);     // Catch: Exception -> L103
        goto L11
    L125:
        return;
    L7:
        r6 = false;
        goto L8
    }
}
