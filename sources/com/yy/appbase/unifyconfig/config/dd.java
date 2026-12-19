package com.yy.appbase.unifyconfig.config;

import androidx.lifecycle.LiveData;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class dd extends a {

    @NotNull
    private final List<Integer> a;

    @NotNull
    private final List<Integer> b;

    @NotNull
    private final List<Integer> c;

    @NotNull
    private final com.yy.appbase.safelivedata.a<List<String>> d;
    private int e;
    private int f;
    private boolean g;

    public dd() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new com.yy.appbase.safelivedata.a();
    }

    @NotNull
    public final List<Integer> a() {
        return this.c;
    }

    @NotNull
    public final List<Integer> b() {
        return this.b;
    }

    public final int c() {
        return this.f;
    }

    public final boolean d() {
        return this.g;
    }

    @NotNull
    public final LiveData<List<String>> e() {
        return this.d;
    }

    @NotNull
    public final List<Integer> f() {
        return this.a;
    }

    public final int g() {
        return this.e;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.VIDEO_PK_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r13) {
        if (r13 != null) goto L5;
    L8:
        boolean r8 = true;
    L9:
        if (r8 == false) goto L60;
        return;
    L60:
        JSONObject r14 = com.yy.base.utils.json.a.f(r13);     // Catch: Exception -> L57
        if (r14.has("duration") == false) goto L17;
        JSONArray r5 = r14.getJSONArray("duration");     // Catch: Exception -> L57
        int r9 = r5.length();     // Catch: Exception -> L57
        int r10 = 0;
    L14:
        if (r10 >= r9) goto L17;
        this.a.add(Integer.valueOf(r5.getInt(r10)));     // Catch: Exception -> L57
        r10 = r10 + 1;     // Catch: Exception -> L57
    L17:
        if (r14.has("audio_pk_duration") == false) goto L22;
        JSONArray r4 = r14.getJSONArray("audio_pk_duration");     // Catch: Exception -> L57
        int r6 = r4.length();     // Catch: Exception -> L57
        int r11 = 0;
    L19:
        if (r11 >= r6) goto L22;
        this.b.add(Integer.valueOf(r4.getInt(r11)));     // Catch: Exception -> L57
        r11 = r11 + 1;     // Catch: Exception -> L57
    L22:
        if (r14.has("audio_inner_pk_duration") == false) goto L26;
        JSONArray r3 = r14.getJSONArray("audio_inner_pk_duration");     // Catch: Exception -> L57
        int r7 = r3.length();     // Catch: Exception -> L57
        int r12 = 0;
    L24:
        if (r12 >= r7) goto L26;
        this.c.add(Integer.valueOf(r3.getInt(r12)));     // Catch: Exception -> L57
        r12 = r12 + 1;     // Catch: Exception -> L57
    L26:
        JSONArray r15 = r14.optJSONArray("lyric_countries");     // Catch: Exception -> L57
        if (r15 == null) goto L48;
        IntRange r16 = kotlin.ranges.l.o(0, r15.length());     // Catch: Exception -> L57
        ArrayList r17 = new ArrayList(kotlin.collections.r.w(r16, 10));     // Catch: Exception -> L57
        Iterator<Integer> r18 = r16.iterator();     // Catch: Exception -> L57
    L30:
        if (r18.hasNext() == false) goto L32;
        r17.add(r15.optString(((kotlin.collections.g0) r18).nextInt()));     // Catch: Exception -> L57
        goto L30
    L32:
        ArrayList r19 = new ArrayList();     // Catch: Exception -> L57
        Iterator r20 = r17.iterator();     // Catch: Exception -> L57
    L35:
        if (r20.hasNext() == false) goto L42;
        Object r21 = r20.next();     // Catch: Exception -> L57
        String r110 = (String) r21;     // Catch: Exception -> L57
        Intrinsics.checkNotNullExpressionValue(r110, "it");     // Catch: Exception -> L57
        if (r110.length() <= 0) goto L39;
        boolean r22 = true;
    L40:
        if (r22 == false) goto L35;
        r19.add(r21);     // Catch: Exception -> L57
        goto L35
    L39:
        r22 = false;
        goto L40
    L42:
        ArrayList r23 = new ArrayList(kotlin.collections.r.w(r19, 10));     // Catch: Exception -> L57
        Iterator r24 = r19.iterator();     // Catch: Exception -> L57
    L44:
        if (r24.hasNext() == false) goto L46;
        String r25 = (String) r24.next();     // Catch: Exception -> L57
        Intrinsics.checkNotNullExpressionValue(r25, "it");     // Catch: Exception -> L57
        Locale r26 = Locale.ENGLISH;     // Catch: Exception -> L57
        Intrinsics.checkNotNullExpressionValue(r26, "ENGLISH");     // Catch: Exception -> L57
        String r27 = r25.toUpperCase(r26);     // Catch: Exception -> L57
        Intrinsics.checkNotNullExpressionValue(r27, "this as java.lang.String).toUpperCase(locale)");     // Catch: Exception -> L57
        r23.add(r27);     // Catch: Exception -> L57
        goto L44
    L46:
        this.d.n(r23);     // Catch: Exception -> L57
    L48:
        if (r14.has("video_reduction_gift_id") == false) goto L51;
        this.e = r14.optInt("video_reduction_gift_id");     // Catch: Exception -> L57
    L51:
        if (r14.has("audio_reduction_gift_id") == false) goto L54;
        this.f = r14.optInt("audio_reduction_gift_id");     // Catch: Exception -> L57
    L54:
        if (r14.has("audio_pk_show_income") == false) goto L72;
        this.g = r14.optBoolean("audio_pk_show_income");     // Catch: Exception -> L57
        return;
    L72:
        return;
    L57:
        e = move-exception;
        com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
        return;
    L5:
        if (kotlin.text.h.C(r13) == true) goto L8;
        r8 = false;
        goto L9
    }
}
