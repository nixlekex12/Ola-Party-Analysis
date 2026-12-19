package com.yy.yylite.commonbase.hiido;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final enum CalActionDefine extends Enum<CalActionDefine> {
    private static final /* synthetic */ CalActionDefine[] $VALUES = null;
    public static final CalActionDefine AVERAGE = null;
    public static final CalActionDefine COVER = null;
    public static final CalActionDefine MAX = null;
    public static final CalActionDefine MIN = null;
    public static final CalActionDefine SUM = null;
    public static final CalActionDefine SUM_DEVIATION = null;
    public static final CalActionDefine TEMP_STORE = null;

    @NotNull
    private final com.yy.hiidostatis.message.module.sessionreport.a calAction;

    @NotNull
    private final String calActionName;

    private static final /* synthetic */ CalActionDefine[] $values() {
        return new CalActionDefine[]{SUM, MAX, MIN, AVERAGE, TEMP_STORE, SUM_DEVIATION, COVER};
    }

    static {
        com.yy.hiidostatis.message.module.sessionreport.a r1 = com.yy.hiidostatis.message.module.sessionreport.d.a;
        Intrinsics.checkNotNullExpressionValue(r1, "SUM");
        SUM = new CalActionDefine("SUM", 0, "SUM", r1);
        com.yy.hiidostatis.message.module.sessionreport.a r2 = com.yy.hiidostatis.message.module.sessionreport.d.c;
        Intrinsics.checkNotNullExpressionValue(r2, "MAX");
        MAX = new CalActionDefine("MAX", 1, "MAX", r2);
        com.yy.hiidostatis.message.module.sessionreport.a r3 = com.yy.hiidostatis.message.module.sessionreport.d.d;
        Intrinsics.checkNotNullExpressionValue(r3, "MIN");
        MIN = new CalActionDefine("MIN", 2, "SUM", r3);
        com.yy.hiidostatis.message.module.sessionreport.a r4 = com.yy.hiidostatis.message.module.sessionreport.d.b;
        Intrinsics.checkNotNullExpressionValue(r4, "AVERAGE");
        AVERAGE = new CalActionDefine("AVERAGE", 3, "AVERAGE", r4);
        com.yy.hiidostatis.message.module.sessionreport.a r5 = com.yy.hiidostatis.message.module.sessionreport.d.e;
        Intrinsics.checkNotNullExpressionValue(r5, "TEMP_STORE");
        TEMP_STORE = new CalActionDefine("TEMP_STORE", 4, "TEMP_STORE", r5);
        com.yy.hiidostatis.message.module.sessionreport.a r6 = com.yy.hiidostatis.message.module.sessionreport.d.f;
        Intrinsics.checkNotNullExpressionValue(r6, "SUM_DEVIATION");
        SUM_DEVIATION = new CalActionDefine("SUM_DEVIATION", 5, "SUM_DEVIATION", r6);
        COVER = new CalActionDefine("COVER", 6, "COVER", com.yy.yylite.commonbase.calaction.a.a);
        $VALUES = $values();
    }

    private CalActionDefine(String r1, int r2, String r3, com.yy.hiidostatis.message.module.sessionreport.a r4) {
        super(r1, r2);
        this.calActionName = r3;
        this.calAction = r4;
    }

    public static CalActionDefine valueOf(String r1) {
        return (CalActionDefine) Enum.valueOf(CalActionDefine.class, r1);
    }

    public static CalActionDefine[] values() {
        return (CalActionDefine[]) $VALUES.clone();
    }

    @NotNull
    public final com.yy.hiidostatis.message.module.sessionreport.a getCalAction() {
        return this.calAction;
    }

    @NotNull
    public final String getCalActionName() {
        return this.calActionName;
    }
}
