package com.yy.hiyo.im.session.report;

import com.yy.hiyo.im.session.model.ChannelEntranceSession;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.model.e0;
import com.yy.hiyo.im.session.model.f0;
import com.yy.hiyo.im.session.model.j;
import com.yy.hiyo.im.session.model.k;
import com.yy.hiyo.im.session.model.q;
import com.yy.hiyo.im.session.model.r;
import com.yy.hiyo.im.session.model.t;
import com.yy.hiyo.im.session.model.v;
import com.yy.hiyo.im.session.model.w;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final b a = null;

    @NotNull
    private static final ConcurrentHashMap<String, Pair<Integer, String>> b = null;

    @NotNull
    private static final ConcurrentHashMap<String, com.yy.hiyo.im.session.report.data.a> c = null;

    static {
        a = new b();
        b = new ConcurrentHashMap();
        c = new ConcurrentHashMap();
    }

    private b() {
    }

    private final com.yy.yylite.commonbase.hiido.a c() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023781");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(EVENT_ID)");
        return r0;
    }

    private final <T> i d(ChatSession<T> r7) {
        i r0 = new i(null, null, 3, null);
        String r2 = "12";
        String r3 = "1";
        if ((r7 instanceof e0) == false) goto L25;
        e0 r8 = (e0) r7;
        if (r8.q().getContentType() != 6) goto L9;
        String r9 = "11";
    L7:
        r0.c(r3, r9);
    L72:
        return r0;
    L9:
        if (r8.q().getMsgType() != 5) goto L12;
        r9 = "16";
        goto L7
    L12:
        if (r8.q().getMsgType() != 35) goto L15;
    L13:
        r0.c("1", "15");
        goto L72
    L15:
        if (r8.q().getMsgType() == 23) goto L13;
        if (r8.q().getMsgType() == 30) goto L13;
        if (r8.R() == true) goto L30;
        r9 = "13";
    L30:
        r0.c(r3, r2);
        goto L72
    L25:
        if ((r7 instanceof w) == false) goto L29;
        String r10 = "91";
    L27:
        r0.c("9", r10);
        goto L72
    L29:
        if ((r7 instanceof f0) == true) goto L30;
        r2 = "21";
        r3 = "2";
        if ((r7 instanceof q) == true) goto L30;
        if ((r7 instanceof r) == true) goto L30;
        if ((r7 instanceof v) == false) goto L41;
        r9 = "22";
        goto L7
    L41:
        if ((r7 instanceof com.yy.hiyo.im.session.model.c) == false) goto L58;
        com.yy.hiyo.im.session.bean.a r11 = ((com.yy.hiyo.im.session.model.c) r7).q();
        if (r11 == null) goto L72;
        int r12 = r11.e();
        if (r12 != 0) goto L47;
        String r13 = "41";
    L57:
        r0.c("4", r13);
        goto L72
    L47:
        if (r12 != 1) goto L49;
        r13 = "42";
        goto L57
    L49:
        if (r12 != 2) goto L51;
        r13 = "43";
        goto L57
    L51:
        if (r12 != 1000) goto L72;
        r13 = "44";
        goto L57
    L58:
        String r4 = "3";
        if ((r7 instanceof ChannelEntranceSession) == false) goto L63;
        String r14 = "31";
    L61:
        r0.c(r4, r14);
        goto L72
    L63:
        if ((r7 instanceof j) == false) goto L65;
        r14 = "32";
        goto L61
    L65:
        r4 = "5";
        if ((r7 instanceof k) == false) goto L69;
        r14 = "51";
        goto L61
    L69:
        if ((r7 instanceof t) == false) goto L71;
        r14 = "52";
        goto L61
    L71:
        r10 = "99";
        goto L27
    }

    public final <T> void a(@Nullable ChatSession<T> r13) {
        if (r13 == null) goto L20;
        i r0 = a.d(r13);
        if (r0 == null) goto L20;
        String r1 = r0.b();
        if (r13.E() <= 0) goto L8;
        r1 = r0.b() + "0";
        Intrinsics.checkNotNullExpressionValue(r1, "StringBuilder().append(t…e).append(\"0\").toString()");
    L8:
        ConcurrentHashMap<String, com.yy.hiyo.im.session.report.data.a> r2 = c;
        if (r2.containsKey(r1) == false) goto L13;
        com.yy.hiyo.im.session.report.data.a r14 = r2.get(r1);
        if (r14 == null) goto L18;
        r14.f(r14.b() + 1);
    L18:
        if (r14 == null) goto L20;
        r2.put(r1, r14);
        goto L20
    L13:
        com.yy.hiyo.im.session.report.data.a r11 = new com.yy.hiyo.im.session.report.data.a(r0.a(), r1, 0, false, 12, null);
        if (r13.E() <= 0) goto L16;
        r11.e(1, false);
    L17:
        r14 = r11;
        goto L18
    L16:
        r11.e(1, true);
    L20:
        ChatSessionReportHelper.a.j();
    }

    public final <T> void b(@Nullable ChatSession<T> r5) {
        if (r5 == null) goto L11;
        i r6 = a.d(r5);
        if (r6 == null) goto L9;
        ConcurrentHashMap<String, Pair<Integer, String>> r0 = b;
        int r2 = 1;
        if (r0.containsKey(r6.b()) == false) goto L8;
        Pair<Integer, String> r1 = r0.get(r6.b());
        Intrinsics.e(r1);
        r2 = 1 + r1.getFirst().intValue();
    L8:
        r0.put(r6.b(), new Pair(Integer.valueOf(r2), r6.a()));
    L9:
        ChatSessionReportHelper.a.i();
        return;
    }

    @NotNull
    public final ConcurrentHashMap<String, Pair<Integer, String>> e() {
        return b;
    }

    @NotNull
    public final ConcurrentHashMap<String, com.yy.hiyo.im.session.report.data.a> f() {
        return c;
    }

    public final void g(int r4, int r5, int r6) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "message_count_enterlist").p("message_uit_amount", String.valueOf(r4)).p("message_uit_amount_unread", String.valueOf(r5)).p("message_uit_amount_redpoint", String.valueOf(r6)));
    }

    public final void h(int r4, int r5, int r6) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "message_count_exitlist").p("message_uit_amount", String.valueOf(r4)).p("message_uit_amount_unread", String.valueOf(r5)).p("message_uit_amount_redpoint", String.valueOf(r6)));
    }

    public final <T> void i(@Nullable ChatSession<T> r4) {
        if (r4 == null) goto L7;
        b r0 = a;
        i r5 = r0.d(r4);
        if (r5 == null) goto L8;
        com.yy.yylite.commonbase.hiido.i.O(r0.c().p("function_id", "message_press").p("message_group_type", r5.a()).p("message_group_type_detail", r5.b()));
        return;
    L8:
        return;
    }

    public final <T> void j(@Nullable ChatSession<T> r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "pressType");
        if (r4 == null) goto L8;
        b r0 = a;
        i r6 = r0.d(r4);
        if (r6 == null) goto L9;
        com.yy.yylite.commonbase.hiido.i.O(r0.c().p("function_id", "message_press_click").p("message_press_type_detail", r5).p("message_group_type", r6.a()).p("message_group_type_detail", r6.b()));
        return;
    L9:
        return;
    }

    public final <T> void k(@Nullable ChatSession<T> r5) {
        if (r5 == null) goto L31;
        b r0 = a;
        i r1 = r0.d(r5);
        if (r1 == null) goto L32;
        com.yy.yylite.commonbase.hiido.a r2 = r0.c().p("function_id", "message_account_click").p("message_group_type", r1.a()).p("message_group_type_detail", r1.b());
        if ((r5 instanceof ChannelEntranceSession) == false) goto L29;
        String r6 = ((ChannelEntranceSession) r5).L0();
        String r3 = "party";
        if (r6 != null) goto L10;
    L27:
        r3 = "";
    L28:
        r2.p("im_expose_type", r3);
        goto L29
    L10:
        switch(r6.hashCode()) {
            case -2128349150: goto L24;
            case -595039942: goto L20;
            case 3052376: goto L16;
            case 106437350: goto L13;
            default: goto L27;
        };
    L13:
        if (r6.equals("party") == true) goto L28;
    L16:
        if (r6.equals("chat") == false) goto L27;
        r3 = "voice chat";
        goto L28
    L20:
        if (r6.equals("nihuawocai_yn") == false) goto L27;
        r3 = "draw&guess";
        goto L28
    L24:
        if (r6.equals("ludoyuyinfang") == false) goto L27;
        r3 = "ludo";
    L29:
        com.yy.yylite.commonbase.hiido.i.O(r2);
        return;
    L32:
        return;
    }

    public final void l(@NotNull HashMap<String, com.yy.hiyo.im.session.report.data.a> r5) {
        Intrinsics.checkNotNullParameter(r5, "dataMap");
        Iterator<Map.Entry<String, com.yy.hiyo.im.session.report.data.a>> r6 = r5.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        Map.Entry<String, com.yy.hiyo.im.session.report.data.a> r0 = r6.next();
        String r1 = r0.getKey();
        com.yy.hiyo.im.session.report.data.a r2 = r0.getValue();
        com.yy.yylite.commonbase.hiido.a r3 = c().p("function_id", "message_account_show").p("message_group_type", r2.a()).p("message_group_type_detail", r2.d()).p("message_show_num", String.valueOf(r2.b()));
        if (r2.c() == false) goto L8;
        String r4 = "1";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r3.p("if_read", r4));
        goto L4
    L8:
        r4 = "0";
        goto L9
    }

    public final <T> void m(@Nullable ChatSession<T> r4) {
        if (r4 == null) goto L7;
        b r0 = a;
        i r5 = r0.d(r4);
        if (r5 == null) goto L8;
        com.yy.yylite.commonbase.hiido.i.O(r0.c().p("function_id", "message_account_unread_click").p("message_group_type", r5.a()).p("message_group_type_detail", r5.b()));
        return;
    L8:
        return;
    }

    public final void n(@NotNull HashMap<String, Pair<Integer, String>> r6) {
        Intrinsics.checkNotNullParameter(r6, "dataMap");
        Iterator<Map.Entry<String, Pair<Integer, String>>> r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        Map.Entry<String, Pair<Integer, String>> r0 = r7.next();
        String r1 = r0.getKey();
        Pair<Integer, String> r2 = r0.getValue();
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "message_times_arrive").p("message_group_type", r2.getSecond()).p("message_group_type_detail", r1).p("message_arrive_num", String.valueOf(r2.getFirst().intValue())));
        goto L4
    }

    public final void o(long r4, int r6, int r7) {
        if (r6 <= 0) goto L5;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_list_person_unread_click").p("act_uid", String.valueOf(r4)).p("red_point_cnt", String.valueOf(r6)).p("strategy_type", String.valueOf(r7)));
        return;
    }

    public final void p(long r4, int r6, int r7) {
        if (r6 <= 0) goto L5;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "im_list_person_unread_show").p("act_uid", String.valueOf(r4)).p("red_point_cnt", String.valueOf(r6)).p("strategy_type", String.valueOf(r7)));
        return;
    }
}
