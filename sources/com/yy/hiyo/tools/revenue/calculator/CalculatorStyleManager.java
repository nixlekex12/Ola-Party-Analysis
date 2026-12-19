package com.yy.hiyo.tools.revenue.calculator;

import androidx.annotation.NonNull;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.tools.revenue.calculator.bean.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.ihago.room.api.calculator.CalculatorConfig;
import net.ihago.room.api.calculator.Egg;
import net.ihago.room.api.calculator.GetRoomCalculatorConfigReq;
import net.ihago.room.api.calculator.GetRoomCalculatorConfigRes;
import net.ihago.room.api.calculator.HatSpecialEffect;
import net.ihago.room.api.calculator.SpecialEffect;

/* JADX INFO: loaded from: classes9.dex */
public final enum CalculatorStyleManager extends Enum<CalculatorStyleManager> {
    private static final /* synthetic */ CalculatorStyleManager[] $VALUES = null;
    public static final CalculatorStyleManager INSTANCE = null;
    private Map<Integer, String> mEggMap;
    private Map<Integer, b> mHatMap;
    private Map<Integer, com.yy.hiyo.tools.revenue.calculator.bean.a> mStyleDataMap;
    private String mVersion;

    class a extends d<GetRoomCalculatorConfigRes> {
        final /* synthetic */ CalculatorStyleManager d;

        a(CalculatorStyleManager r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetRoomCalculatorConfigRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetRoomCalculatorConfigRes r4, long r5, String r7) {
            super.l(r4, r5, r7);
            if (r.u(r5) == true) goto L6;
            return;
        L6:
            if (CalculatorStyleManager.access$000(this.d).equals(r4.config.version) == false) goto L8;
            return;
        L8:
            CalculatorStyleManager.access$002(this.d, r4.config.version);
            com.yy.base.featurelog.d.b("FTCalculator", "getConfig version:%s", new Object[]{CalculatorStyleManager.access$000(this.d)});
            CalculatorConfig r6 = r4.config;
            Map<Integer, SpecialEffect> r8 = r6.effects;
            Map<Integer, Egg> r9 = r6.eggs;
            Map<Integer, HatSpecialEffect> r10 = r6.hatEffects;
            Iterator<Map.Entry<Integer, SpecialEffect>> r11 = r8.entrySet().iterator();
        L10:
            if (r11.hasNext() == false) goto L15;
            SpecialEffect r12 = r11.next().getValue();
            com.yy.hiyo.tools.revenue.calculator.bean.a r0 = com.yy.hiyo.tools.revenue.calculator.bean.a.a(r12);
            if (r0 == null) goto L10;
            CalculatorStyleManager.access$100(this.d).put(r12.effect_id, r0);
            goto L10
        L15:
            Iterator<Map.Entry<Integer, Egg>> r13 = r9.entrySet().iterator();
        L17:
            if (r13.hasNext() == false) goto L19;
            Egg r14 = r13.next().getValue();
            CalculatorStyleManager.access$200(this.d).put(r14.egg_id, r14.egg_url);
            goto L17
        L19:
            Iterator<Map.Entry<Integer, HatSpecialEffect>> r15 = r10.entrySet().iterator();
        L21:
            if (r15.hasNext() == false) goto L23;
            HatSpecialEffect r16 = r15.next().getValue();
            Map r17 = CalculatorStyleManager.access$300(this.d);
            Integer r18 = r16.effect_id;
            r17.put(r18, new b(r18.intValue(), r16.effect_style.intValue(), r16.effect_url));
            goto L21
        }
    }

    static {
        CalculatorStyleManager r0 = new CalculatorStyleManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new CalculatorStyleManager[]{r0};
    }

    private CalculatorStyleManager(String r1, int r2) {
        super(r1, r2);
        this.mVersion = "";
        this.mStyleDataMap = new HashMap();
        this.mEggMap = new HashMap();
        this.mHatMap = new HashMap();
    }

    static /* synthetic */ String access$000(CalculatorStyleManager r0) {
        return r0.mVersion;
    }

    static /* synthetic */ String access$002(CalculatorStyleManager r0, String r1) {
        r0.mVersion = r1;
        return r1;
    }

    static /* synthetic */ Map access$100(CalculatorStyleManager r0) {
        return r0.mStyleDataMap;
    }

    static /* synthetic */ Map access$200(CalculatorStyleManager r0) {
        return r0.mEggMap;
    }

    static /* synthetic */ Map access$300(CalculatorStyleManager r0) {
        return r0.mHatMap;
    }

    public static CalculatorStyleManager valueOf(String r1) {
        return (CalculatorStyleManager) Enum.valueOf(CalculatorStyleManager.class, r1);
    }

    public static CalculatorStyleManager[] values() {
        return (CalculatorStyleManager[]) $VALUES.clone();
    }

    public void addData(com.yy.hiyo.tools.revenue.calculator.bean.a r3) {
        if (r3 == null) goto L5;
        this.mStyleDataMap.put(Integer.valueOf(r3.c()), r3);
        return;
    }

    public void getConfig() {
        GetRoomCalculatorConfigReq r0 = new GetRoomCalculatorConfigReq.Builder().version(this.mVersion).build();
        r.o().M(r0, new a(this));
    }

    public com.yy.hiyo.tools.revenue.calculator.bean.a getData(int r3) {
        if (this.mStyleDataMap.containsKey(Integer.valueOf(r3)) == false) goto L7;
        return this.mStyleDataMap.get(Integer.valueOf(r3));
    L7:
        return new com.yy.hiyo.tools.revenue.calculator.bean.a();
    }

    public String getEggUrl(int r3) {
        if (this.mEggMap.containsKey(Integer.valueOf(r3)) == true) goto L5;
        return "";
    L5:
        return this.mEggMap.get(Integer.valueOf(r3));
    }

    public b getHatSpecialEffectData(int r3) {
        if (this.mHatMap.containsKey(Integer.valueOf(r3)) == true) goto L5;
        return null;
    L5:
        return this.mHatMap.get(Integer.valueOf(r3));
    }

    public String getHatUrl(int r3) {
        if (this.mHatMap.containsKey(Integer.valueOf(r3)) == true) goto L5;
        return "";
    L5:
        if (this.mHatMap.get(Integer.valueOf(r3)) != null) goto L7;
        return "";
    L7:
        return this.mHatMap.get(Integer.valueOf(r3)).a();
    }
}
