package com.yy.hiyo.bigface.base;

import com.yy.appbase.data.FaceDbBean;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.bigemoji.EmojiInfo;
import net.ihago.room.api.bigemoji.RandomVal;
import net.ihago.room.api.bigemoji.TabInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final String b(List<RandomVal> r6, FaceDbBean r7) {
        JSONArray r0 = new JSONArray();
        Iterator<RandomVal> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L11;
        RandomVal r1 = r8.next();
        FaceDbBean.a r2 = new FaceDbBean.a();
        r2.a = r1.key;
        Integer r3 = r1.lowerbound;
        Intrinsics.checkNotNullExpressionValue(r3, "`val`.lowerbound");
        r2.b = r3.intValue();
        Integer r4 = r1.upperbound;
        Intrinsics.checkNotNullExpressionValue(r4, "`val`.upperbound");
        r2.c = r4.intValue();
        r7.getRandoms().add(r2);
        JSONObject r5 = com.yy.base.utils.json.a.e();
        r5.put("key", r2.a);     // Catch: JSONException -> L8
        r5.put("lowerbound", r2.b);     // Catch: JSONException -> L8
        r5.put("upperbound", r2.c);     // Catch: JSONException -> L8
        r0.put(r5);     // Catch: JSONException -> L8
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L4
    L11:
        return r0.toString();
    }

    @NotNull
    public final List<FaceDbBean> a(@NotNull TabInfo r8, @NotNull List<EmojiInfo> r9) {
        Intrinsics.checkNotNullParameter(r8, "tab");
        Intrinsics.checkNotNullParameter(r9, "emojiInfos");
        ArrayList r0 = new ArrayList();
        int r1 = r9.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        EmojiInfo r3 = r9.get(r2);
        FaceDbBean r4 = new FaceDbBean();
        r4.setFaceId(r3.id);
        r4.setName(r3.name);
        r4.setSvgaurl(r3.svga_url);
        r4.setThumbnail(r3.thumbnail);
        r4.setMd5(r3.md5);
        Boolean r5 = r3.available;
        Intrinsics.checkNotNullExpressionValue(r5, "emojiInfo.available");
        r4.setAvailable(r5.booleanValue());
        Boolean r6 = r3.settle;
        Intrinsics.checkNotNullExpressionValue(r6, "emojiInfo.settle");
        r4.setSettle(r6.booleanValue());
        Boolean r7 = r3.cold;
        Intrinsics.checkNotNullExpressionValue(r7, "emojiInfo.cold");
        r4.setCold(r7.booleanValue());
        r4.setType(r3.getTypeValue());
        Integer r10 = r3.case_;
        Intrinsics.checkNotNullExpressionValue(r10, "emojiInfo.case_");
        r4.setCases(r10.intValue());
        Integer r11 = r3.tab_type;
        Intrinsics.checkNotNullExpressionValue(r11, "emojiInfo.tab_type");
        r4.setTabType(r11.intValue());
        Integer r12 = r8.theme_id;
        Intrinsics.checkNotNullExpressionValue(r12, "tab.theme_id");
        r4.setThemeId(r12.intValue());
        Long r13 = r3.tab_id;
        Intrinsics.checkNotNullExpressionValue(r13, "emojiInfo.tab_id");
        r4.setTabId(r13.longValue());
        Long r14 = r3.end_time;
        Intrinsics.checkNotNullExpressionValue(r14, "emojiInfo.end_time");
        r4.setEndTime(r14.longValue());
        Boolean r15 = r3.is_offline;
        Intrinsics.checkNotNullExpressionValue(r15, "emojiInfo.is_offline");
        r4.setOffline(r15.booleanValue());
        Long r16 = r3.banned;
        Intrinsics.checkNotNullExpressionValue(r16, "emojiInfo.banned");
        r4.setBanned(r16.longValue());
        List<RandomVal> r17 = r3.random_vals;
        if (r.f(r17) == true) goto L7;
        Intrinsics.checkNotNullExpressionValue(r17, "randomValsList");
        r4.setRandomResult(b(r17, r4));
    L7:
        r0.add(r4);
        r2 = r2 + 1;
        goto L3
    L8:
        return r0;
    }

    @Nullable
    public final List<FaceDbBean.a> c(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "strJson");
        ArrayList r0 = new ArrayList();     // Catch: JSONException -> L8
        JSONArray r1 = new JSONArray(r8);     // Catch: JSONException -> L8
        int r9 = 0;
        int r2 = r1.length();     // Catch: JSONException -> L8
    L4:
        if (r9 >= r2) goto L7;
        JSONObject r3 = r1.getJSONObject(r9);     // Catch: JSONException -> L8
        String r4 = r3.optString("key");     // Catch: JSONException -> L8
        int r5 = r3.optInt("lowerbound");     // Catch: JSONException -> L8
        int r6 = r3.optInt("upperbound");     // Catch: JSONException -> L8
        FaceDbBean.a r7 = new FaceDbBean.a();     // Catch: JSONException -> L8
        r7.a = r4;     // Catch: JSONException -> L8
        r7.b = r5;     // Catch: JSONException -> L8
        r7.c = r6;     // Catch: JSONException -> L8
        r0.add(r7);     // Catch: JSONException -> L8
        r9 = r9 + 1;
        goto L4
    L7:
        return r0;
    L8:
        e = move-exception;
        e.printStackTrace();
        return new ArrayList();
    }
}
