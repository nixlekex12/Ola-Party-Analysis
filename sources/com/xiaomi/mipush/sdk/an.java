package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.dt;

/* JADX INFO: loaded from: classes4.dex */
public class an {
    public static void a(Context r7, dt r8) {
        com.xiaomi.channel.commonutils.logger.b.m189a("need to update local info with: " + r8.m511a());
        String r0 = r8.m511a().get("accept_time");
        int r1 = 0;
        if (r0 == null) goto L12;
        MiPushClient.removeAcceptTime(r7);
        String[] r2 = r0.split("-");
        if (r2.length != 2) goto L12;
        MiPushClient.addAcceptTime(r7, r2[0], r2[1]);
        if ("00:00".equals(r2[0]) == true) goto L9;
    L11:
        a.m195a(r7).a(false);
        goto L12
    L9:
        if ("00:00".equals(r2[1]) == false) goto L11;
        a.m195a(r7).a(true);
    L12:
        String r3 = r8.m511a().get("aliases");
        if (r3 == null) goto L19;
        MiPushClient.removeAllAliases(r7);
        if ("".equals(r3) == true) goto L19;
        String[] r4 = r3.split(",");
        int r5 = r4.length;
        int r6 = 0;
    L17:
        if (r6 >= r5) goto L19;
        MiPushClient.addAlias(r7, r4[r6]);
        r6 = r6 + 1;
    L19:
        String r9 = r8.m511a().get("topics");
        if (r9 == null) goto L26;
        MiPushClient.removeAllTopics(r7);
        if ("".equals(r9) == true) goto L26;
        String[] r10 = r9.split(",");
        int r11 = r10.length;
        int r12 = 0;
    L24:
        if (r12 >= r11) goto L26;
        MiPushClient.addTopic(r7, r10[r12]);
        r12 = r12 + 1;
    L26:
        String r13 = r8.m511a().get("user_accounts");
        if (r13 == null) goto L33;
        MiPushClient.removeAllAccounts(r7);
        if ("".equals(r13) == true) goto L37;
        String[] r14 = r13.split(",");
        int r15 = r14.length;
    L31:
        if (r1 >= r15) goto L38;
        MiPushClient.addAccount(r7, r14[r1]);
        r1 = r1 + 1;
        goto L31
    L38:
        return;
    L37:
        return;
    }
}
