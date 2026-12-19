package com.yy.hiyo.ktvtool.audioeffect;

import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q6;
import com.yy.appbase.unifyconfig.config.r6;
import com.yy.appbase.unifyconfig.config.s6;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ktvaudioeffect.KtvAudioEffectData;
import com.yy.hiyo.channel.base.service.r0;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class KtvAudioEffectService implements r0 {

    @NotNull
    public static final a b = null;
    private static final int c = 0;
    private static final int d = 0;
    private static final int f = 0;
    private static final int g = 0;
    private static final int h = 0;
    private static final int i = 0;
    private static final int j = 0;
    private static final int k = 0;
    private static final int l = 0;
    private static final int m = 0;

    @NotNull
    private final j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
        d = 1;
        f = 2;
        g = 3;
        h = 4;
        i = 5;
        j = 6;
        k = 7;
        l = 8;
        m = 9;
    }

    public KtvAudioEffectService() {
        this.a = k.b(KtvAudioEffectService$mData$2.INSTANCE);
    }

    private final KtvAudioEffectData b() {
        return (KtvAudioEffectData) this.a.getValue();
    }

    @Override // com.yy.hiyo.channel.base.service.r0
    public void Ci() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.KTV_AUDIO_EFFECT_CONFIG);
        if ((r0 instanceof q6) == false) goto L33;
        q6 r1 = (q6) r0;
        r6 r2 = r1.a();
        if (r2 == null) goto L9;
        b().setValue("curaudioeffectenable", Boolean.valueOf(r2.a()));
        if (r2.a() == true) goto L9;
        d1.w("key_ktv_effect_select_id" + com.yy.appbase.account.b.n(), 0);
    L9:
        r6 r3 = r1.a();
        if (r3 == null) goto L12;
        List<s6> r4 = r3.b();
    L13:
        if (r4 == null) goto L37;
        r6 r5 = r1.a();
        if (r5 == null) goto L19;
        List<s6> r6 = r5.b();
        if (r6 == null) goto L19;
        int r7 = r6.size();
    L20:
        if (r7 <= 0) goto L38;
        int r8 = d1.l("key_ktv_effect_select_id" + com.yy.appbase.account.b.n(), 0);
        b().ktvAudioEffectList.clear();
        r6 r9 = r1.a();
        if (r9 == null) goto L39;
        List<s6> r10 = r9.b();
        if (r10 == null) goto L40;
        Iterator<T> r11 = r10.iterator();
    L27:
        if (r11.hasNext() == false) goto L41;
        s6 r12 = (s6) r11.next();
        com.yy.base.event.kvo.list.a<Object> r13 = b().ktvAudioEffectList;
        if (r8 != r12.b()) goto L31;
        boolean r14 = true;
    L32:
        r13.add(c(r12, r14));
        goto L27
    L31:
        r14 = false;
        goto L32
    L41:
        return;
    L40:
        return;
    L39:
        return;
    L38:
        return;
    L19:
        r7 = 0;
        goto L20
    L37:
        return;
    L12:
        r4 = null;
        goto L13
    }

    @Override // com.yy.hiyo.channel.base.service.r0
    public void Sw(int r4) {
        d1.w("key_ktv_effect_select_id" + com.yy.appbase.account.b.n(), r4);
        com.yy.base.event.kvo.list.a<Object> r0 = b().ktvAudioEffectList;
        Intrinsics.checkNotNullExpressionValue(r0, "mData.ktvAudioEffectList");
        Iterator<Object> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L12;
        Object r2 = r1.next();
        if ((r2 instanceof com.yy.hiyo.ktvtool.audioeffect.a) == false) goto L4;
        com.yy.hiyo.ktvtool.audioeffect.a r3 = (com.yy.hiyo.ktvtool.audioeffect.a) r2;
        if (r3.c() != r4) goto L10;
        boolean r5 = true;
    L11:
        r3.h(r5);
        goto L4
    L10:
        r5 = false;
        goto L11
    L12:
        b().setValue("curaudioeffectselect", Integer.valueOf(r4));
    }

    @Override // com.yy.hiyo.channel.base.service.r0
    @NotNull
    public KtvAudioEffectData a() {
        return b();
    }

    @NotNull
    public final com.yy.hiyo.ktvtool.audioeffect.a c(@NotNull s6 r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "audioEffectData");
        com.yy.hiyo.ktvtool.audioeffect.a r0 = new com.yy.hiyo.ktvtool.audioeffect.a();
        r0.g(r3.b());
        r0.h(r4);
        r0.f(r3.a());
        int r5 = r3.b();
        if (r5 != c) goto L8;
        String r6 = x0.k(R.string.title_ktv_audio_effect_none);
        String r7 = "getString(R.string.title_ktv_audio_effect_none)";
    L5:
        Intrinsics.checkNotNullExpressionValue(r6, r7);
    L6:
        r0.e(r6);
        return r0;
    L8:
        if (r5 != d) goto L11;
        r6 = x0.k(R.string.title_ktv_audio_effect_valley);
        r7 = "getString(R.string.title_ktv_audio_effect_valley)";
        goto L5
    L11:
        if (r5 != f) goto L14;
        r6 = x0.k(R.string.title_ktv_audio_effect_randb);
        r7 = "getString(R.string.title_ktv_audio_effect_randb)";
        goto L5
    L14:
        if (r5 != g) goto L17;
        r6 = x0.k(R.string.title_ktv_audio_effect_ktv);
        r7 = "getString(R.string.title_ktv_audio_effect_ktv)";
        goto L5
    L17:
        if (r5 != h) goto L20;
        r6 = x0.k(R.string.title_ktv_audio_effect_charming);
        r7 = "getString(R.string.title…tv_audio_effect_charming)";
        goto L5
    L20:
        if (r5 != i) goto L23;
        r6 = x0.k(R.string.title_ktv_audio_effect_pop);
        r7 = "getString(R.string.title_ktv_audio_effect_pop)";
        goto L5
    L23:
        if (r5 != j) goto L26;
        r6 = x0.k(R.string.title_ktv_audio_effect_hiphop);
        r7 = "getString(R.string.title_ktv_audio_effect_hiphop)";
        goto L5
    L26:
        if (r5 != k) goto L29;
        r6 = x0.k(R.string.title_ktv_audio_effect_rock);
        r7 = "getString(R.string.title_ktv_audio_effect_rock)";
        goto L5
    L29:
        if (r5 != l) goto L32;
        r6 = x0.k(R.string.title_ktv_audio_effect_concert);
        r7 = "getString(R.string.title_ktv_audio_effect_concert)";
        goto L5
    L32:
        if (r5 != m) goto L34;
        r6 = x0.k(R.string.title_ktv_audio_effect_studio);
        r7 = "getString(R.string.title_ktv_audio_effect_studio)";
        goto L5
    L34:
        r6 = r3.c();
        goto L6
    }
}
