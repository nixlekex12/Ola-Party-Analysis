package com.duowan.hiyo.dress.innner.business.page.guide;

import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.EnterParam;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class i implements EnterParam.d {

    @Nullable
    private final String a;

    @Nullable
    private final String b;

    @Nullable
    private final String c;

    public i(@Nullable String r1, @Nullable String r2, @Nullable String r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // com.yy.hiyo.channel.base.EnterParam.d
    public void onError(int r3, @Nullable String r4) {
        m.l("DressSaveGuideView", "create room error code: " + r3 + ", info: " + r4, new Object[0]);
    }

    @Override // com.yy.hiyo.channel.base.EnterParam.d
    public void onSuccess() {
        m.l("DressSaveGuideView", "create room onSuccess", new Object[0]);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_enter_success");
        String r1 = this.a;
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        com.yy.yylite.commonbase.hiido.a r3 = r0.p("room_id", r1);
        String r4 = this.b;
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        com.yy.yylite.commonbase.hiido.a r5 = r3.p("game_id", r4);
        String r6 = this.c;
        if (r6 == null) goto L12;
        r2 = r6;
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r5.p("save_source", r2).p("enter_source", "3"));
    }
}
