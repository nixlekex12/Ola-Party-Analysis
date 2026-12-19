package com.yy.hiyo.ktvtool.yinxiao;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.annotation.Keep;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w0;
import com.yy.hiyo.voice.base.bean.KtvAudioEffect;
import com.yy.mediaservice.x;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.IndexedValue;
import kotlin.collections.j;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class KtvEffectDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    public static final a g = null;

    @NotNull
    private final String a;

    @NotNull
    private ArrayList<KtvAudioEffect> b;
    private int c;
    private KtvAudioEffect d;

    @Nullable
    private View f;

    @Keep
    public static final class KtvEffectConfig {

        @NotNull
        private final ArrayList<KtvAudioEffect> soundEffectList;

        public KtvEffectConfig(@NotNull ArrayList<KtvAudioEffect> r2) {
            Intrinsics.checkNotNullParameter(r2, "soundEffectList");
            this.soundEffectList = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ KtvEffectConfig copy$default(KtvEffectConfig r0, ArrayList r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.soundEffectList;
        L6:
            return r0.copy(r1);
        }

        @NotNull
        public final ArrayList<KtvAudioEffect> component1() {
            return this.soundEffectList;
        }

        @NotNull
        public final KtvEffectConfig copy(@NotNull ArrayList<KtvAudioEffect> r2) {
            Intrinsics.checkNotNullParameter(r2, "soundEffectList");
            return new KtvEffectConfig(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof KtvEffectConfig) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.soundEffectList, ((KtvEffectConfig) r4).soundEffectList) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @NotNull
        public final ArrayList<KtvAudioEffect> getSoundEffectList() {
            return this.soundEffectList;
        }

        public int hashCode() {
            return this.soundEffectList.hashCode();
        }

        @NotNull
        public String toString() {
            return "KtvEffectConfig(soundEffectList=" + this.soundEffectList + ')';
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.google.gson.reflect.a<KtvAudioEffect> {
        b() {
        }
    }

    public static final class c implements AdapterView.OnItemSelectedListener {
        final /* synthetic */ KtvEffectDialog a;

        c(KtvEffectDialog r1) {
            this.a = r1;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(@Nullable AdapterView<?> r1, @Nullable View r2, int r3, long r4) {
            KtvEffectDialog.E(this.a, r3);
            KtvEffectDialog r5 = this.a;
            Object r6 = KtvEffectDialog.B(r5).get(KtvEffectDialog.v(this.a));
            Intrinsics.checkNotNullExpressionValue(r6, "ktvEffectList[index]");
            KtvEffectDialog.F(r5, (KtvAudioEffect) r6);
            KtvEffectDialog r7 = this.a;
            KtvAudioEffect r8 = KtvEffectDialog.z(r7);
            if (r8 != null) goto L5;
            Intrinsics.x("ktvAudioEffect");
            r8 = null;
        L5:
            KtvEffectDialog.D(r7, r8);
            KtvEffectDialog.C(this.a);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(@Nullable AdapterView<?> r1) {
        }
    }

    public static final class d implements EffectEditView.h {
        final /* synthetic */ KtvEffectDialog a;

        d(KtvEffectDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.yinxiao.EffectEditView.h
        public void a(boolean r5, @NotNull Number[] r6) {
            Intrinsics.checkNotNullParameter(r6, "values");
            KtvAudioEffect r0 = KtvEffectDialog.z(this.a);
            KtvAudioEffect r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("ktvAudioEffect");
            r0 = null;
        L5:
            r0.setMEnableEqualizer(r5);
            StringBuilder r7 = new StringBuilder();
            r7.append("Preset ");
            KtvAudioEffect r2 = KtvEffectDialog.z(this.a);
            if (r2 != null) goto L8;
            Intrinsics.x("ktvAudioEffect");
            r2 = null;
        L8:
            r7.append(Arrays.toString(r2.getMEqGains()));
            r7.append(" -> ");
            r7.append(Arrays.toString(r6));
            m.l("KtvEffectDialog", r7.toString(), new Object[0]);
            Iterator r8 = j.o0(r6).iterator();
        L10:
            if (r8.hasNext() == false) goto L15;
            IndexedValue r9 = (IndexedValue) r8.next();
            KtvAudioEffect r3 = KtvEffectDialog.z(this.a);
            if (r3 != null) goto L14;
            Intrinsics.x("ktvAudioEffect");
            r3 = null;
        L14:
            int[] r4 = r3.getMEqGains();
            Intrinsics.e(r4);
            r4[r9.a()] = ((Number) r9.b()).intValue();
            goto L10
        L15:
            KtvEffectDialog r10 = this.a;
            KtvAudioEffect r11 = KtvEffectDialog.z(r10);
            if (r11 != null) goto L18;
            Intrinsics.x("ktvAudioEffect");
        L19:
            KtvEffectDialog.D(r10, r1);
            return;
        L18:
            r1 = r11;
            goto L19
        }
    }

    public static final class e implements EffectEditView.h {
        final /* synthetic */ KtvEffectDialog a;

        e(KtvEffectDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.yinxiao.EffectEditView.h
        public void a(boolean r5, @NotNull Number[] r6) {
            Intrinsics.checkNotNullParameter(r6, "values");
            KtvAudioEffect r0 = KtvEffectDialog.z(this.a);
            KtvAudioEffect r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("ktvAudioEffect");
            r0 = null;
        L5:
            r0.setMEnableReverbEx(r5);
            StringBuilder r7 = new StringBuilder();
            r7.append("Reverb ");
            KtvAudioEffect r2 = KtvEffectDialog.z(this.a);
            if (r2 != null) goto L8;
            Intrinsics.x("ktvAudioEffect");
            r2 = null;
        L8:
            r7.append(Arrays.toString(r2.getMReverbExGains()));
            r7.append(" -> ");
            r7.append(Arrays.toString(r6));
            m.l("KtvEffectDialog", r7.toString(), new Object[0]);
            Iterator r8 = j.o0(r6).iterator();
        L10:
            if (r8.hasNext() == false) goto L15;
            IndexedValue r9 = (IndexedValue) r8.next();
            KtvAudioEffect r3 = KtvEffectDialog.z(this.a);
            if (r3 != null) goto L14;
            Intrinsics.x("ktvAudioEffect");
            r3 = null;
        L14:
            float[] r4 = r3.getMReverbExGains();
            Intrinsics.e(r4);
            r4[r9.a()] = ((Number) r9.b()).floatValue();
            goto L10
        L15:
            KtvEffectDialog r10 = this.a;
            KtvAudioEffect r11 = KtvEffectDialog.z(r10);
            if (r11 != null) goto L18;
            Intrinsics.x("ktvAudioEffect");
        L19:
            KtvEffectDialog.D(r10, r1);
            return;
        L18:
            r1 = r11;
            goto L19
        }
    }

    public static final class f implements EffectEditView.g {
        private final List<String> a;

        f() {
            this.a = Arrays.asList(new String[]{"2:1", "4:1", "6:1", "10:1"});
        }

        @Override // com.yy.hiyo.ktvtool.yinxiao.EffectEditView.g
        @NotNull
        public String a(@NotNull Number r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            String r3 = this.a.get(r2.intValue());
            Intrinsics.checkNotNullExpressionValue(r3, "dicts[value.toInt()]");
            return r3;
        }
    }

    public static final class g implements EffectEditView.h {
        final /* synthetic */ KtvEffectDialog a;

        g(KtvEffectDialog r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.ktvtool.yinxiao.EffectEditView.h
        public void a(boolean r5, @NotNull Number[] r6) {
            Intrinsics.checkNotNullParameter(r6, "values");
            KtvAudioEffect r0 = KtvEffectDialog.z(this.a);
            KtvAudioEffect r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("ktvAudioEffect");
            r0 = null;
        L5:
            r0.setMEnableCompressor(r5);
            StringBuilder r7 = new StringBuilder();
            r7.append("Compress ");
            KtvAudioEffect r2 = KtvEffectDialog.z(this.a);
            if (r2 != null) goto L8;
            Intrinsics.x("ktvAudioEffect");
            r2 = null;
        L8:
            r7.append(Arrays.toString(r2.getMCompressorGains()));
            r7.append(" -> ");
            r7.append(Arrays.toString(r6));
            m.l("KtvEffectDialog", r7.toString(), new Object[0]);
            Iterator r8 = j.o0(r6).iterator();
        L10:
            if (r8.hasNext() == false) goto L15;
            IndexedValue r9 = (IndexedValue) r8.next();
            KtvAudioEffect r3 = KtvEffectDialog.z(this.a);
            if (r3 != null) goto L14;
            Intrinsics.x("ktvAudioEffect");
            r3 = null;
        L14:
            int[] r4 = r3.getMCompressorGains();
            Intrinsics.e(r4);
            r4[r9.a()] = ((Number) r9.b()).intValue();
            goto L10
        L15:
            KtvEffectDialog r10 = this.a;
            KtvAudioEffect r11 = KtvEffectDialog.z(r10);
            if (r11 != null) goto L18;
            Intrinsics.x("ktvAudioEffect");
        L19:
            KtvEffectDialog.D(r10, r1);
            return;
        L18:
            r1 = r11;
            goto L19
        }
    }

    static {
        g = new a(null);
    }

    public KtvEffectDialog(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, R.style.normal_yydialog);
        this.a = "KtvEffect";
        this.b = new ArrayList();
        this.f = View.inflate(r3, R.layout.fragment_ktv_audio_effect_channel, null);
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams((w0.j(r3) * 5) / 6, (w0.g(r3) * 6) / 7);
        View r4 = this.f;
        Intrinsics.e(r4);
        setContentView(r4, r0);
        I();
    }

    public static final /* synthetic */ ArrayList B(KtvEffectDialog r0) {
        return r0.b;
    }

    public static final /* synthetic */ void C(KtvEffectDialog r0) {
        r0.S();
    }

    public static final /* synthetic */ void D(KtvEffectDialog r0, KtvAudioEffect r1) {
        r0.V(r1);
    }

    public static final /* synthetic */ void E(KtvEffectDialog r0, int r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void F(KtvEffectDialog r0, KtvAudioEffect r1) {
        r0.d = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void I() {
        View r0 = this.f;
        T r1 = 0;
        if (r0 == null) goto L5;
        Button r2 = (Button) r0.findViewById(R.id.save);
    L6:
        Intrinsics.e(r2);
        final Ref$ObjectRef r3 = new Ref$ObjectRef();
        View r4 = this.f;
        if (r4 == null) goto L9;
        r1 = (EditText) r4.findViewById(R.id.save_name);
    L9:
        Intrinsics.e(r1);
        r3.element = r1;
        L();
        P();
        S();
        if (r2 == null) goto L13;
        r2.setOnClickListener(new com.yy.hiyo.ktvtool.yinxiao.c(r3, this));
        return;
    L13:
        return;
    L5:
        r2 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void K(Ref$ObjectRef r1, KtvEffectDialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$save_name");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Editable r4 = ((EditText) r1.element).getText();
        Intrinsics.checkNotNullExpressionValue(r4, "save_name.text");
        if ((!h.C(r4)) == false) goto L8;
        KtvAudioEffect r5 = r2.d;
        if (r5 != null) goto L7;
        Intrinsics.x("ktvAudioEffect");
        r5 = null;
    L7:
        r2.U(r5, ((EditText) r1.element).getText().toString());
        r2.c = r2.b.size();
        r2.L();
        r2.P();
        r2.S();
        return;
    L8:
        ToastUtils.q(r2.getContext(), "保存名字不能空", 0);
    }

    private static final boolean N(File r1, String r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "name");
        return h.x(r2, ".json", false);
    }

    private final void P() {
        View r0 = this.f;
        if (r0 == null) goto L5;
        Spinner r1 = (Spinner) r0.findViewById(R.id.spinner);
    L6:
        Intrinsics.e(r1);
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = this.b.iterator();
    L8:
        if (r3.hasNext() == false) goto L11;
        r2.add(((KtvAudioEffect) r3.next()).getMReverbName());
        goto L8
    L11:
        if (r1.getAdapter() != null) goto L13;
        r1.setAdapter(new ArrayAdapter(getContext(), android.R.layout.simple_spinner_dropdown_item, r2));
    L14:
        int r4 = this.c;
        if (r4 >= 0) goto L17;
        r4 = 0;
    L17:
        r1.setSelection(r4);
        KtvAudioEffect r5 = this.b.get(this.c);
        Intrinsics.checkNotNullExpressionValue(r5, "ktvEffectList[index]");
        this.d = r5;
        r1.setOnItemSelectedListener(new c(this));
        return;
    L13:
        SpinnerAdapter r6 = r1.getAdapter();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.widget.ArrayAdapter<kotlin.String>");
        ArrayAdapter r7 = (ArrayAdapter) r6;
        r7.clear();
        r7.addAll(r2);
        goto L14
    L5:
        r1 = null;
        goto L6
    }

    private final String R(InputStream r5) {
        BufferedSource r6 = Okio.buffer(Okio.source(r5));
        String r0 = r6.readUtf8();     // Catch: Throwable -> L6 IOException -> L8
        r6.close();
        return r0;
    L6:
        th = move-exception;
        if (r6 == null) goto L16;
        r6.close();
    L16:
        throw th;
    L8:
        e = move-exception;
        m.c("KtvEffectDialog", "Read Stream Failed!", e, new Object[0]);     // Catch: Throwable -> L6
        if (r6 == null) goto L13;
        r6.close();
    L13:
        return null;
    }

    private final void S() {
        View r1 = this.f;
        if (r1 == null) goto L5;
        RadioGroup r2 = (RadioGroup) r1.findViewById(R.id.rg_codingrate);
    L6:
        Intrinsics.e(r2);
        View r3 = this.f;
        if (r3 == null) goto L9;
        EffectEditView r4 = (EffectEditView) r3.findViewById(R.id.preset_layout);
    L10:
        Intrinsics.e(r4);
        View r5 = this.f;
        if (r5 == null) goto L13;
        EffectEditView r6 = (EffectEditView) r5.findViewById(R.id.reverb_layout);
    L14:
        Intrinsics.e(r6);
        View r7 = this.f;
        if (r7 == null) goto L17;
        EffectEditView r8 = (EffectEditView) r7.findViewById(R.id.compressor_layout);
    L18:
        Intrinsics.e(r8);
        KtvAudioEffect r9 = this.d;
        if (r9 != null) goto L22;
        Intrinsics.x("ktvAudioEffect");
        r9 = null;
    L22:
        if (r9.getMCodingRate() != 2) goto L25;
        int r10 = R.id.rb_24kbps;
    L24:
        r2.check(r10);
        r2.setOnCheckedChangeListener(new com.yy.hiyo.ktvtool.yinxiao.d(this));
        r4.removeAllViews();
        KtvAudioEffect r11 = this.d;
        if (r11 != null) goto L32;
        Intrinsics.x("ktvAudioEffect");
        r11 = null;
    L32:
        r4.C("均衡器", r11.getMEnableEqualizer());
        KtvAudioEffect r12 = this.d;
        if (r12 != null) goto L35;
        Intrinsics.x("ktvAudioEffect");
        r12 = null;
    L35:
        int[] r13 = r12.getMEqGains();
        if (r13 != null) goto L38;
    L40:
        boolean r14 = false;
    L41:
        if (r14 == true) goto L46;
        KtvAudioEffect r15 = this.d;
        if (r15 != null) goto L45;
        Intrinsics.x("ktvAudioEffect");
        r15 = null;
    L45:
        r15.setMEqGains(new int[11]);
    L46:
        KtvAudioEffect r16 = this.d;
        if (r16 != null) goto L49;
        Intrinsics.x("ktvAudioEffect");
        r16 = null;
    L49:
        int[] r17 = r16.getMEqGains();
        Intrinsics.f(r17, "null cannot be cast to non-null type kotlin.IntArray");
        int r29 = 1;
        boolean r31 = true;
        EffectEditView.g r33 = null;
        int r34 = 64;
        DefaultConstructorMarker r35 = null;
        int r18 = 1;
        boolean r19 = true;
        EffectEditView.g r21 = null;
        int r22 = 64;
        DefaultConstructorMarker r23 = null;
        int r30 = 1;
        boolean r32 = true;
        EffectEditView.g r36 = null;
        int r37 = 64;
        DefaultConstructorMarker r38 = null;
        int r40 = 1;
        boolean r42 = true;
        EffectEditView.g r44 = null;
        int r45 = 64;
        DefaultConstructorMarker r46 = null;
        r4.B(r.p(new EffectEditView.f[]{new EffectEditView.f(12, -12, 1, "Preamp", true, Integer.valueOf(r17[0]), null, 64, null), new EffectEditView.f(12, -12, r29, "31Hz", r31, Integer.valueOf(r17[1]), r33, r34, r35), new EffectEditView.f(12, -12, r18, "62Hz", r19, Integer.valueOf(r17[2]), r21, r22, r23), new EffectEditView.f(12, -12, r29, "125Hz", r31, Integer.valueOf(r17[3]), r33, r34, r35), new EffectEditView.f(12, -12, r18, "250Hz", r19, Integer.valueOf(r17[4]), r21, r22, r23), new EffectEditView.f(12, -12, r30, "500Hz", r32, Integer.valueOf(r17[5]), r36, r37, r38), new EffectEditView.f(12, -12, r40, "1kHz", r42, Integer.valueOf(r17[6]), r44, r45, r46), new EffectEditView.f(12, -12, r30, "2kHz", r32, Integer.valueOf(r17[7]), r36, r37, r38), new EffectEditView.f(12, -12, r40, "4kHz", r42, Integer.valueOf(r17[8]), r44, r45, r46), new EffectEditView.f(12, -12, r30, "8kHz", r32, Integer.valueOf(r17[9]), r36, r37, r38), new EffectEditView.f(12, -12, r40, "16kHz", r42, Integer.valueOf(r17[10]), r44, r45, r46)}));
        r4.setMListener(new d(this));
        r6.removeAllViews();
        KtvAudioEffect r20 = this.d;
        if (r20 != null) goto L52;
        Intrinsics.x("ktvAudioEffect");
        r20 = null;
    L52:
        r6.C("混响器", r20.getMEnableReverbEx());
        KtvAudioEffect r24 = this.d;
        if (r24 != null) goto L55;
        Intrinsics.x("ktvAudioEffect");
        r24 = null;
    L55:
        float[] r25 = r24.getMReverbExGains();
        if (r25 != null) goto L58;
    L60:
        boolean r26 = false;
    L61:
        if (r26 == true) goto L66;
        KtvAudioEffect r27 = this.d;
        if (r27 != null) goto L65;
        Intrinsics.x("ktvAudioEffect");
        r27 = null;
    L65:
        r27.setMReverbExGains(new float[9]);
    L66:
        KtvAudioEffect r28 = this.d;
        if (r28 != null) goto L69;
        Intrinsics.x("ktvAudioEffect");
        r28 = null;
    L69:
        float[] r39 = r28.getMReverbExGains();
        Intrinsics.f(r39, "null cannot be cast to non-null type kotlin.FloatArray");
        int r310 = 1;
        boolean r311 = true;
        EffectEditView.g r312 = null;
        int r313 = 64;
        DefaultConstructorMarker r314 = null;
        int r41 = 1;
        boolean r43 = true;
        EffectEditView.g r47 = null;
        int r48 = 64;
        DefaultConstructorMarker r49 = null;
        r6.B(r.p(new EffectEditView.f[]{new EffectEditView.f(100, 0, r310, "room-size", r311, Float.valueOf(r39[0]), r312, r313, r314), new EffectEditView.f(Integer.valueOf(CrashConfig.DEFAULT_MAX_NO_OF_LINES), 0, r41, "predelay", r43, Float.valueOf(r39[1]), r47, r48, r49), new EffectEditView.f(100, 0, r310, "reverber-ance", r311, Float.valueOf(r39[2]), r312, r313, r314), new EffectEditView.f(100, 0, r41, "hfdamp-ing", r43, Float.valueOf(r39[3]), r47, r48, r49), new EffectEditView.f(100, 0, r310, "tonelow", r311, Float.valueOf(r39[4]), r312, r313, r314), new EffectEditView.f(100, 0, r41, "tonehigh", r43, Float.valueOf(r39[5]), r47, r48, r49), new EffectEditView.f(10, 0, 10, "wetgain", r311, Float.valueOf(r39[6]), r312, r313, r314), new EffectEditView.f(10, 0, 10, "drygain", r43, Float.valueOf(r39[7]), r47, r48, r49), new EffectEditView.f(100, 0, 1, "stere-owidth", r311, Float.valueOf(r39[8]), r312, r313, r314)}));
        r6.setMListener(new e(this));
        r8.removeAllViews();
        KtvAudioEffect r50 = this.d;
        if (r50 != null) goto L72;
        Intrinsics.x("ktvAudioEffect");
        r50 = null;
    L72:
        r8.C("压限器", r50.getMEnableCompressor());
        KtvAudioEffect r51 = this.d;
        if (r51 != null) goto L75;
        Intrinsics.x("ktvAudioEffect");
        r51 = null;
    L75:
        int[] r52 = r51.getMCompressorGains();
        if (r52 != null) goto L78;
    L80:
        boolean r53 = false;
    L81:
        if (r53 == true) goto L86;
        KtvAudioEffect r54 = this.d;
        if (r54 != null) goto L85;
        Intrinsics.x("ktvAudioEffect");
        r54 = null;
    L85:
        r54.setMCompressorGains(new int[6]);
    L86:
        KtvAudioEffect r55 = this.d;
        if (r55 != null) goto L89;
        Intrinsics.x("ktvAudioEffect");
        KtvAudioEffect r56 = null;
    L90:
        int[] r57 = r56.getMCompressorGains();
        Intrinsics.f(r57, "null cannot be cast to non-null type kotlin.IntArray");
        int r110 = 1;
        boolean r210 = true;
        int r211 = 64;
        DefaultConstructorMarker r212 = null;
        int r315 = 1;
        boolean r316 = true;
        EffectEditView.g r317 = null;
        int r318 = 64;
        DefaultConstructorMarker r319 = null;
        r8.B(r.p(new EffectEditView.f[]{new EffectEditView.f(0, -20, r110, "阈值", r210, Integer.valueOf(r57[0]), null, r211, r212), new EffectEditView.f(1, 0, r315, "增益", r316, Integer.valueOf(r57[1]), r317, r318, r319), new EffectEditView.f(3, 0, 1, "比率", true, Integer.valueOf(r57[2]), new f()), new EffectEditView.f(1, 0, r315, "平滑", r316, Integer.valueOf(r57[3]), r317, r318, r319), new EffectEditView.f(300, 0, r110, "释放时间", r210, Integer.valueOf(r57[4]), null, r211, r212), new EffectEditView.f(300, 0, r315, "上升时间", r316, Integer.valueOf(r57[5]), r317, r318, r319)}));
        r8.setMListener(new g(this));
        return;
    L89:
        r56 = r55;
        goto L90
    L78:
        if (r52.length != 6) goto L80;
        r53 = true;
        goto L81
    L58:
        if (r25.length != 9) goto L60;
        r26 = true;
        goto L61
    L38:
        if (r13.length != 11) goto L40;
        r14 = true;
        goto L41
    L25:
        KtvAudioEffect r58 = this.d;
        if (r58 != null) goto L28;
        Intrinsics.x("ktvAudioEffect");
        r58 = null;
    L28:
        r58.setMCodingRate(3);
        r10 = R.id.rb_40kbps;
        goto L24
    L17:
        r8 = null;
        goto L18
    L13:
        r6 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    private static final void T(KtvEffectDialog r2, RadioGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        KtvAudioEffect r5 = null;
        if (r4 != R.id.rb_24kbps) goto L10;
        KtvAudioEffect r6 = r2.d;
        if (r6 != null) goto L7;
        Intrinsics.x("ktvAudioEffect");
        r6 = null;
    L7:
        int r1 = 2;
    L8:
        r6.setMCodingRate(r1);
    L15:
        KtvAudioEffect r7 = r2.d;
        if (r7 != null) goto L18;
        Intrinsics.x("ktvAudioEffect");
    L19:
        r2.V(r5);
        return;
    L18:
        r5 = r7;
        goto L19
    L10:
        if (r4 != R.id.rb_40kbps) goto L15;
        r6 = r2.d;
        if (r6 != null) goto L14;
        Intrinsics.x("ktvAudioEffect");
        r6 = null;
    L14:
        r1 = 3;
        goto L8
    }

    private final void U(KtvAudioEffect r13, String r14) {
        String r15 = new com.google.gson.e().u(KtvAudioEffect.copy$default(r13, 0, r14, false, null, false, null, false, null, 0, 509, null));
        File r0 = H();
        r0.mkdirs();
        String r16 = r14 + '_' + new SimpleDateFormat("MMdd_HHmmss", Locale.CHINA).format(new Date()) + ".json";
        BufferedSink r1 = Okio.buffer(Okio.sink$default(new File(r0, r16), false, 1, null));
        m.l("KtvEffectDialog", "saveEffect json = " + r15 + ", fullName = " + r16, new Object[0]);
        Intrinsics.checkNotNullExpressionValue(r15, "jsonString");
        Charset r17 = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(r17, "forName(\"UTF-8\")");
        r1.writeString(r15, r17);
        r1.close();
    }

    private final void V(KtvAudioEffect r3) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        x r1 = (x) r0.U(x.class);
        if (r1 == null) goto L11;
        com.yy.mediaservice.room.a r2 = r1.Ji();
        if (r2 == null) goto L12;
        r2.h0(r3);
        return;
    L12:
        return;
    L11:
        return;
    }

    public static /* synthetic */ void p(KtvEffectDialog r0, RadioGroup r1, int r2) {
        T(r0, r1, r2);
    }

    public static /* synthetic */ void r(Ref$ObjectRef r0, KtvEffectDialog r1, View r2) {
        K(r0, r1, r2);
    }

    public static /* synthetic */ boolean s(File r0, String r1) {
        return N(r0, r1);
    }

    public static final /* synthetic */ int v(KtvEffectDialog r0) {
        return r0.c;
    }

    public static final /* synthetic */ KtvAudioEffect z(KtvEffectDialog r0) {
        return r0.d;
    }

    @NotNull
    public final File H() {
        if (com.yy.base.g.f == false) goto L5;
        File r0 = com.yy.base.utils.filestorage.b.l().c(false, this.a);
        String r1 = "{\n            FileStorag…alse, DIR_NAME)\n        }";
    L6:
        Intrinsics.checkNotNullExpressionValue(r0, r1);
        return r0;
    L5:
        r0 = com.yy.base.utils.filestorage.b.l().c(true, this.a);
        r1 = "{\n            FileStorag…true, DIR_NAME)\n        }";
        goto L6
    }

    public final void L() {
        this.b.clear();
        int r11 = 0;
        this.b.add(new KtvAudioEffect(0, "原声", false, new int[]{0}, false, new float[]{0.0f}, false, new int[]{0}, 3));
        File r0 = H();
        r0.mkdirs();
        File[] r1 = r0.listFiles(new com.yy.hiyo.ktvtool.yinxiao.e());
        Intrinsics.checkNotNullExpressionValue(r1, "dir.listFiles { _, name …ndsWith(\".json\", false) }");
        int r2 = r1.length;
    L3:
        if (r11 >= r2) goto L8;
        File r3 = r1[r11];
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        String r4 = R(new FileInputStream(r3));
        if (r4 == null) goto L7;
        this.b.add((KtvAudioEffect) new com.google.gson.e().m(r4, new b().getType()));
    L7:
        r11 = r11 + 1;
        goto L3
    L8:
        KtvAudioEffect r5 = this.b.get(this.c);
        Intrinsics.checkNotNullExpressionValue(r5, "ktvEffectList[index]");
        this.d = r5;
    }
}
