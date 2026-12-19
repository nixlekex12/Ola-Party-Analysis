package com.yy.hiyo.channel.plugins.bocai.data.proto;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public static String a(long r3) {
        if (r3 != 1) goto L7;
        return "状态不对，在不对应的状态干事情";
    L7:
        if (r3 != 2) goto L11;
        return "参与者满了";
    L11:
        if (r3 != 3) goto L15;
        return "已经做了";
    L15:
        if (r3 != 4) goto L19;
        return "还没结束，比如close的时候还有一轮没结束";
    L19:
        if (r3 != 5) goto L23;
        return "record_id不匹配";
    L23:
        if (r3 != 6) goto L27;
        return "没有加入该场";
    L27:
        if (r3 != 7) goto L31;
        return "不够钱";
    L31:
        if (r3 != 404) goto L35;
        return "conf_id不存在或者roomId没开，不存在";
    L35:
        if (r3 != 502) goto L39;
        return "服务器错误";
    L39:
        if (r3 != 8) goto L43;
        return "已经到达今天最大消耗";
    L43:
        if (r3 != 9) goto L47;
        return "结算状态不可以关";
    L47:
        if (r3 != 10) goto L50;
        return "已经结束了";
    L50:
        return "";
    }
}
