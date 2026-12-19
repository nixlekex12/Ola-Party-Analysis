package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.WorkerThread;
import androidx.collection.a;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzoc;
import com.google.android.gms.internal.measurement.zzof;
import com.google.android.gms.internal.measurement.zzol;
import com.google.android.gms.internal.measurement.zzpm;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzin extends zzf {

    @VisibleForTesting
    protected zzim zza;
    final zzr zzb;

    @VisibleForTesting
    protected boolean zzc;
    private zzhi zzd;
    private final Set zze;
    private boolean zzf;
    private final AtomicReference zzg;
    private final Object zzh;

    @GuardedBy
    private zzah zzi;

    @GuardedBy
    private int zzj;
    private final AtomicLong zzk;
    private long zzl;
    private int zzm;
    private final zzlo zzn;

    protected zzin(zzgi r4) {
        super(r4);
        this.zze = new CopyOnWriteArraySet();
        this.zzh = new Object();
        this.zzc = true;
        this.zzn = new zzib(this);
        this.zzg = new AtomicReference();
        this.zzi = new zzah(null, null);
        this.zzj = 100;
        this.zzl = -1;
        this.zzm = 100;
        this.zzk = new AtomicLong(0);
        this.zzb = new zzr(r4);
    }

    @WorkerThread
    private final void zzac(Bundle r2, long r3) {
        if (TextUtils.isEmpty(this.zzs.zzh().zzm()) == false) goto L6;
        zzS(r2, 0, r3);
        return;
    L6:
        this.zzs.zzaz().zzl().zza("Using developer consent only; google app id found");
    }

    @WorkerThread
    private final void zzad(Boolean r3, boolean r4) {
        zzg();
        zza();
        this.zzs.zzaz().zzc().zzb("Setting app measurement enabled (FE)", r3);
        this.zzs.zzm().zzh(r3);
        if (r4 == false) goto L10;
        zzfn r5 = this.zzs.zzm();
        zzgi r0 = r5.zzs;
        r5.zzg();
        SharedPreferences.Editor r6 = r5.zza().edit();
        if (r3 == null) goto L7;
        r6.putBoolean("measurement_enabled_from_api", r3.booleanValue());
    L8:
        r6.apply();
        goto L10
    L7:
        r6.remove("measurement_enabled_from_api");
    L10:
        if (this.zzs.zzK() == true) goto L16;
        if (r3 != null) goto L13;
        return;
    L13:
        if (r3.booleanValue() == false) goto L16;
        return;
    L16:
        zzae();
    }

    @WorkerThread
    private final void zzae() {
        zzg();
        String r0 = this.zzs.zzm().zzh.zza();
        if (r0 == null) goto L14;
        if ("unset".equals(r0) == false) goto L9;
        Long r5 = null;
    L7:
        zzaa("app", "_npa", r5, this.zzs.zzaw().currentTimeMillis());
        goto L14
    L9:
        if (true == "true".equals(r0)) goto L11;
        long r1 = 0;
    L12:
        r5 = Long.valueOf(r1);
        goto L7
    L11:
        r1 = 1;
    L14:
        if (this.zzs.zzJ() == true) goto L16;
    L22:
        this.zzs.zzaz().zzc().zza("Updating Scion state (FE)");
        this.zzs.zzt().zzI();
        return;
    L16:
        if (this.zzc == false) goto L22;
        this.zzs.zzaz().zzc().zza("Recording app launch after enabling measurement for the first time (FE)");
        zzz();
        zzol.zzc();
        if (this.zzs.zzf().zzs(null, zzel.zzae) == false) goto L20;
        this.zzs.zzu().zza.zza();
    L20:
        this.zzs.zzaA().zzp(new zzhq(this));
    }

    static /* bridge */ /* synthetic */ void zzv(zzin r7, zzah r8, zzah r9) {
        zzag[] r1 = {zzag.zzb, zzag.zza};
        int r2 = 0;
    L3:
        if (r2 >= 2) goto L10;
        zzag r5 = r1[r2];
        if (r9.zzi(r5) == true) goto L9;
        if (r8.zzi(r5) == false) goto L9;
        boolean r3 = true;
    L11:
        boolean r10 = r8.zzl(r9, new zzag[]{zzag.zzb, zzag.zza});
        if (r3 == true) goto L16;
        if (r10 == true) goto L16;
        return;
    L16:
        r7.zzs.zzh().zzo();
        return;
    L9:
        r2 = r2 + 1;
        goto L3
    L10:
        r3 = false;
        goto L11
    }

    static /* synthetic */ void zzw(zzin r3, zzah r4, int r5, long r6, boolean r8, boolean r9) {
        r3.zzg();
        r3.zza();
        if (r6 <= r3.zzl) goto L5;
    L9:
        zzfn r0 = r3.zzs.zzm();
        zzgi r1 = r0.zzs;
        r0.zzg();
        if (r0.zzl(r5) == false) goto L15;
        SharedPreferences.Editor r2 = r0.zza().edit();
        r2.putString("consent_settings", r4.zzh());
        r2.putInt("consent_source", r5);
        r2.apply();
        r3.zzl = r6;
        r3.zzm = r5;
        r3.zzs.zzt().zzF(r8);
        if (r9 == false) goto L17;
        r3.zzs.zzt().zzu(new AtomicReference());
        return;
    L17:
        return;
    L15:
        r3.zzs.zzaz().zzi().zzb("Lower precedence consent source ignored, proposed source", Integer.valueOf(r5));
        return;
    L5:
        if (zzah.zzj(r3.zzm, r5) == false) goto L9;
        r3.zzs.zzaz().zzi().zzb("Dropped out-of-date consent setting, proposed settings", r4);
    }

    static /* bridge */ /* synthetic */ void zzx(zzin r0, Boolean r1, boolean r2) {
        r0.zzad(r1, true);
    }

    static /* bridge */ /* synthetic */ void zzy(zzin r0) {
        r0.zzae();
    }

    public final void zzA(String r5, String r6, Bundle r7) {
        long r0 = this.zzs.zzaw().currentTimeMillis();
        Preconditions.checkNotEmpty(r5);
        Bundle r2 = new Bundle();
        r2.putString("name", r5);
        r2.putLong("creation_timestamp", r0);
        if (r6 == null) goto L5;
        r2.putString("expired_event_name", r6);
        r2.putBundle("expired_event_params", r7);
    L5:
        this.zzs.zzaA().zzp(new zzhx(this, r2));
    }

    public final void zzB() {
        if ((this.zzs.zzav().getApplicationContext() instanceof Application) == true) goto L5;
        return;
    L5:
        if (this.zza == null) goto L9;
        ((Application) this.zzs.zzav().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.zza);
        return;
    }

    final /* synthetic */ void zzC(Bundle r1, long r2) {
        zzac(r1, r2);
    }

    final /* synthetic */ void zzD(Bundle r13) {
        if (r13 != null) goto L5;
        this.zzs.zzm().zzr.zzb(new Bundle());
        return;
    L5:
        Bundle r0 = this.zzs.zzm().zzr.zza();
        Iterator<String> r1 = r13.keySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L28;
        String r2 = r1.next();
        Object r3 = r13.get(r2);
        if (r3 == null) goto L21;
        if ((r3 instanceof String) == true) goto L21;
        if ((r3 instanceof Long) == true) goto L21;
        if ((r3 instanceof Double) == true) goto L21;
        if (this.zzs.zzv().zzaf(r3) == false) goto L19;
        this.zzs.zzv().zzN(this.zzn, null, 27, null, null, 0);
    L19:
        this.zzs.zzaz().zzl().zzc("Invalid default event parameter type. Name, value", r2, r3);
    L21:
        if (zzlp.zzah(r2) == true) goto L22;
        if (r3 == null) goto L24;
        zzlp r4 = this.zzs.zzv();
        this.zzs.zzf();
        if (r4.zzaa(RemoteMessageConst.MessageBody.PARAM, r2, 100, r3) == false) goto L7;
        this.zzs.zzv().zzO(r0, r2, r3);
        goto L7
    L24:
        r0.remove(r2);
        goto L7
    L22:
        this.zzs.zzaz().zzl().zzb("Invalid default event parameter name. Name", r2);
        goto L7
    L28:
        this.zzs.zzv();
        int r14 = this.zzs.zzf().zzc();
        if (r0.size() <= r14) goto L38;
        Iterator r5 = new TreeSet(r0.keySet()).iterator();
        int r6 = 0;
    L33:
        if (r5.hasNext() == false) goto L37;
        String r7 = (String) r5.next();
        r6 = r6 + 1;
        if (r6 <= r14) goto L33;
        r0.remove(r7);
        goto L33
    L37:
        this.zzs.zzv().zzN(this.zzn, null, 26, null, null, 0);
        this.zzs.zzaz().zzl().zza("Too many default event parameters set. Discarding beyond event parameter limit");
    L38:
        this.zzs.zzm().zzr.zzb(r0);
        this.zzs.zzt().zzH(r0);
    }

    public final void zzE(String r10, String r11, Bundle r12) {
        zzF(r10, r11, r12, true, true, this.zzs.zzaw().currentTimeMillis());
    }

    public final void zzF(String r12, String r13, Bundle r14, boolean r15, boolean r16, long r17) {
        if (r12 != null) goto L5;
        String r1 = "app";
    L6:
        if (r14 != null) goto L8;
        Bundle r5 = new Bundle();
    L10:
        if (zzlp.zzal(r13, "screen_view") == false) goto L14;
        this.zzs.zzs().zzx(r5, r17);
        return;
    L14:
        if (r16 == true) goto L16;
    L21:
        boolean r7 = true;
    L22:
        zzN(r1, r13, r17, r5, r16, r7, r15, null);
        return;
    L16:
        if (this.zzd == null) goto L21;
        if (zzlp.zzah(r13) == true) goto L21;
        r7 = false;
        goto L22
    L8:
        r5 = r14;
        goto L10
    L5:
        r1 = r12;
        goto L6
    }

    public final void zzG(String r11, String r12, Bundle r13, String r14) {
        zzgi.zzO();
        zzN("auto", r12, this.zzs.zzaw().currentTimeMillis(), r13, false, true, true, r14);
    }

    @WorkerThread
    final void zzH(String r8, String r9, Bundle r10) {
        zzg();
        zzI(r8, r9, this.zzs.zzaw().currentTimeMillis(), r10);
    }

    @WorkerThread
    final void zzI(String r12, String r13, long r14, Bundle r16) {
        zzg();
        if (this.zzd != null) goto L5;
    L8:
        boolean r7 = true;
    L9:
        zzJ(r12, r13, r14, r16, true, r7, true, null);
        return;
    L5:
        if (zzlp.zzah(r13) == true) goto L8;
        r7 = false;
        goto L9
    }

    @WorkerThread
    protected final void zzJ(String r20, String r21, long r22, Bundle r24, boolean r25, boolean r26, boolean r27, String r28) {
        Preconditions.checkNotEmpty(r20);
        Preconditions.checkNotNull(r24);
        zzg();
        zza();
        if (this.zzs.zzJ() == false) goto L172;
        List r1 = this.zzs.zzh().zzn();
        if (r1 != null) goto L7;
    L11:
        int r14 = 0;
        if (this.zzf == true) goto L25;
        this.zzf = true;
    L23:
        this.zzs.zzaz().zzi().zza("Tag Manager is not found and thus will not be used");
        goto L25
    L15:
        if (this.zzs.zzN() == true) goto L17;
        Class<?> r0 = Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.zzs.zzav().getClassLoader());     // Catch: ClassNotFoundException -> L23
    L176:
        r0.getDeclaredMethod("initialize", new Class[]{Context.class}).invoke(null, new Object[]{this.zzs.zzav()});     // Catch: Exception -> L20
    L20:
        e = move-exception;
        this.zzs.zzaz().zzk().zzb("Failed to invoke Tag Manager's initialize() method", e);     // Catch: ClassNotFoundException -> L23
        goto L25
    L17:
        r0 = Class.forName("com.google.android.gms.tagmanager.TagManagerService");     // Catch: ClassNotFoundException -> L23
    L25:
        if ("_cmp".equals(r21) == true) goto L27;
    L29:
        this.zzs.zzax();
        if (r25 == false) goto L35;
        if (zzlp.zzam(r21) == false) goto L35;
        this.zzs.zzv().zzL(r24, this.zzs.zzm().zzr.zza());
    L35:
        if (r27 == true) goto L54;
        this.zzs.zzax();
        if ("_iap".equals(r21) == true) goto L54;
        zzlp r2 = this.zzs.zzv();
        int r4 = 2;
        if (r2.zzac("event", r21) == true) goto L42;
    L48:
        if (r4 == 0) goto L54;
        this.zzs.zzaz().zze().zzb("Invalid public event name. Event will not be logged (FE)", this.zzs.zzj().zzd(r21));
        zzlp r3 = this.zzs.zzv();
        this.zzs.zzf();
        String r5 = r3.zzD(r21, 40, true);
        if (r21 == null) goto L52;
        r14 = r21.length();
    L52:
        this.zzs.zzv().zzN(this.zzn, null, r4, "_ev", r5, r14);
        return;
    L42:
        if (r2.zzZ("event", zzhf.zza, zzhf.zzb, r21) == true) goto L44;
        r4 = 13;
        goto L48
    L44:
        r2.zzs.zzf();
        if (r2.zzY("event", 40, r21) == false) goto L48;
        r4 = 0;
    L54:
        zzpm.zzc();
        if (this.zzs.zzf().zzs(null, zzel.zzat) == false) goto L64;
        this.zzs.zzax();
        zziu r6 = this.zzs.zzs().zzj(false);
        if (r6 != null) goto L59;
    L61:
        if (r25 == false) goto L72;
        if (r27 == true) goto L72;
    L71:
        boolean r7 = true;
    L73:
        zzlp.zzK(r6, r24, r7);
        boolean r8 = "am".equals(r20);
        boolean r9 = zzlp.zzah(r21);
        if (r25 == true) goto L76;
    L82:
        boolean r16 = r8;
    L84:
        if (this.zzs.zzM() == false) goto L185;
        int r10 = this.zzs.zzv().zzh(r21);
        if (r10 == 0) goto L92;
        this.zzs.zzaz().zze().zzb("Invalid event name. Event will not be logged (FE)", this.zzs.zzj().zzd(r21));
        zzlp r11 = this.zzs.zzv();
        this.zzs.zzf();
        String r12 = r11.zzD(r21, 40, true);
        if (r21 == null) goto L90;
        r14 = r21.length();
    L90:
        this.zzs.zzv().zzN(this.zzn, r28, r10, "_ev", r12, r14);
        return;
    L92:
        Bundle r13 = this.zzs.zzv().zzy(r28, r21, r24, CollectionUtils.listOf(new String[]{"_o", "_sn", "_sc", "_si"}), r27);
        Preconditions.checkNotNull(r13);
        this.zzs.zzax();
        if (this.zzs.zzs().zzj(false) != null) goto L95;
    L99:
        zzoc.zzc();
        if (this.zzs.zzf().zzs(null, zzel.zzad) == true) goto L102;
    L120:
        ArrayList r15 = new ArrayList();
        r15.add(r13);
        if (this.zzs.zzm().zzj.zza() <= 0) goto L129;
        if (this.zzs.zzm().zzk(r22) == false) goto L129;
        if (this.zzs.zzm().zzl.zzb() == false) goto L129;
        this.zzs.zzaz().zzj().zza("Current session is expired, remove the session number, ID, and engagement time");
        zzaa("auto", "_sid", null, this.zzs.zzaw().currentTimeMillis());
        zzaa("auto", "_sno", null, this.zzs.zzaw().currentTimeMillis());
        zzaa("auto", "_se", null, this.zzs.zzaw().currentTimeMillis());
    L129:
        if (r13.getLong("extend_session", 0) != 1) goto L131;
        this.zzs.zzaz().zzj().zza("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
        this.zzs.zzu().zza.zzb(r22, true);
    L131:
        ArrayList r17 = new ArrayList(r13.keySet());
        Collections.sort(r17);
        int r18 = r17.size();
        int r19 = 0;
    L132:
        if (r19 >= r18) goto L149;
        String r23 = (String) r17.get(r19);
        if (r23 == null) goto L148;
        this.zzs.zzv();
        Object r29 = r13.get(r23);
        if ((r29 instanceof Bundle) == false) goto L139;
        Bundle[] r30 = {(Bundle) r29};
    L146:
        if (r30 == null) goto L148;
        r13.putParcelableArray(r23, r30);
        goto L148
    L139:
        if ((r29 instanceof Parcelable[]) == false) goto L143;
        Parcelable[] r31 = (Parcelable[]) r29;
        Object[] r32 = Arrays.copyOf(r31, r31.length, Bundle[].class);
    L141:
        r30 = (Bundle[]) r32;
        goto L146
    L143:
        if ((r29 instanceof ArrayList) == false) goto L145;
        ArrayList r33 = (ArrayList) r29;
        r32 = r33.toArray(new Bundle[r33.size()]);
        goto L141
    L145:
        r30 = null;
    L148:
        r19 = r19 + 1;
        goto L132
    L149:
        int r34 = 0;
    L151:
        if (r34 >= r15.size()) goto L166;
        Bundle r35 = (Bundle) r15.get(r34);
        if (r34 == 0) goto L155;
        String r36 = "_ep";
    L156:
        r35.putString("_o", r20);
        if (r26 == false) goto L159;
        r35 = this.zzs.zzv().zzt(r35);
    L159:
        Bundle r110 = r35;
        this.zzs.zzt().zzA(new zzav(r36, new zzat(r110), r20, r22), r28);
        if (r16 == true) goto L165;
        Iterator r111 = this.zze.iterator();
    L163:
        if (r111.hasNext() == false) goto L165;
        ((zzhj) r111.next()).onEvent(r20, r21, new Bundle(r110), r22);
    L165:
        r34 = r34 + 1;
        goto L151
    L155:
        r36 = r21;
        goto L156
    L166:
        this.zzs.zzax();
        if (this.zzs.zzs().zzj(false) != null) goto L169;
        return;
    L169:
        if ("_ae".equals(r21) == false) goto L187;
        this.zzs.zzu().zzb.zzd(true, true, this.zzs.zzaw().elapsedRealtime());
        return;
    L187:
        return;
    L102:
        if ("auto".equals(r20) == true) goto L116;
        if ("_ssr".equals(r21) == false) goto L116;
        zzlp r37 = this.zzs.zzv();
        String r38 = r13.getString("_ffr");
        if (Strings.isEmptyOrWhitespace(r38) == false) goto L108;
        r38 = null;
    L111:
        if (zzlp.zzal(r38, r37.zzs.zzm().zzo.zza()) == true) goto L113;
        r37.zzs.zzm().zzo.zzb(r38);
        goto L120
    L113:
        r37.zzs.zzaz().zzc().zza("Not logging duplicate session_start_with_rollout event");
        return;
    L108:
        if (r38 == null) goto L111;
        r38 = r38.trim();
    L116:
        if ("_ae".equals(r21) == false) goto L120;
        String r39 = this.zzs.zzv().zzs.zzm().zzo.zza();
        if (TextUtils.isEmpty(r39) == true) goto L120;
        r13.putString("_ffr", r39);
        goto L120
    L95:
        if ("_ae".equals(r21) == false) goto L99;
        zzkp r40 = this.zzs.zzu().zzb;
        long r41 = r40.zzc.zzs.zzaw().elapsedRealtime();
        long r112 = r41 - r40.zzb;
        r40.zzb = r41;
        if (r112 <= 0) goto L99;
        this.zzs.zzv().zzI(r13, r112);
        goto L99
    L185:
        return;
    L76:
        if (this.zzd == null) goto L82;
        if (r9 == true) goto L82;
        if (r8 == false) goto L80;
        r16 = true;
        goto L84
    L80:
        this.zzs.zzaz().zzc().zzc("Passing event to registered event handler (FE)", this.zzs.zzj().zzd(r21), this.zzs.zzj().zzb(r24));
        Preconditions.checkNotNull(this.zzd);
        this.zzd.interceptEvent(r20, r21, r24, r22);
        return;
    L72:
        r7 = false;
        goto L73
    L59:
        if (r24.containsKey("_sc") == true) goto L61;
        r6.zzd = true;
        goto L61
    L64:
        this.zzs.zzax();
        r6 = this.zzs.zzs().zzj(false);
        if (r6 != null) goto L67;
    L69:
        if (r25 == false) goto L72;
        if (r27 == true) goto L72;
    L67:
        if (r24.containsKey("_sc") == true) goto L69;
        r6.zzd = true;
        goto L69
    L27:
        if (r24.containsKey("gclid") == false) goto L29;
        this.zzs.zzax();
        zzaa("auto", "_lgclid", r24.getString("gclid"), this.zzs.zzaw().currentTimeMillis());
        goto L29
    L7:
        if (r1.contains(r21) == true) goto L11;
        this.zzs.zzaz().zzc().zzc("Dropping non-safelisted event. event name, origin", r21, r20);
        return;
    L172:
        this.zzs.zzaz().zzc().zza("Event not sent since app measurement is disabled");
    }

    public final void zzK(zzhj r2) {
        zza();
        Preconditions.checkNotNull(r2);
        if (this.zze.add(r2) == true) goto L6;
        this.zzs.zzaz().zzk().zza("OnEventListener already registered");
        return;
    }

    public final void zzL(long r3) {
        this.zzg.set(null);
        this.zzs.zzaA().zzp(new zzhv(this, r3));
    }

    final void zzM(long r6, boolean r8) {
        zzg();
        zza();
        this.zzs.zzaz().zzc().zza("Resetting analytics data (FE)");
        zzkr r0 = this.zzs.zzu();
        r0.zzg();
        r0.zzb.zza();
        boolean r1 = this.zzs.zzJ();
        zzfn r2 = this.zzs.zzm();
        r2.zzc.zzb(r6);
        if (TextUtils.isEmpty(r2.zzs.zzm().zzo.zza()) == true) goto L5;
        r2.zzo.zzb(null);
    L5:
        zzol.zzc();
        zzaf r7 = r2.zzs.zzf();
        zzek r3 = zzel.zzae;
        if (r7.zzs(null, r3) == false) goto L9;
        r2.zzj.zzb(0);
    L9:
        if (r2.zzs.zzf().zzv() == true) goto L11;
        r2.zzi(!r1);
    L11:
        r2.zzp.zzb(null);
        r2.zzq.zzb(0);
        r2.zzr.zzb(null);
        if (r8 == false) goto L14;
        this.zzs.zzt().zzC();
    L14:
        zzol.zzc();
        if (this.zzs.zzf().zzs(null, r3) == false) goto L17;
        this.zzs.zzu().zza.zza();
    L17:
        this.zzc = !r1;
    }

    protected final void zzN(String r15, String r16, long r17, Bundle r19, boolean r20, boolean r21, boolean r22, String r23) {
        Bundle r6 = new Bundle(r19);
        Iterator<String> r0 = r6.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L26;
        String r1 = r0.next();
        Object r2 = r6.get(r1);
        if ((r2 instanceof Bundle) == true) goto L7;
        int r3 = 0;
        if ((r2 instanceof Parcelable[]) == true) goto L10;
        if ((r2 instanceof List) == false) goto L4;
        List r4 = (List) r2;
    L21:
        if (r3 >= r4.size()) goto L4;
        Object r5 = r4.get(r3);
        if ((r5 instanceof Bundle) == false) goto L25;
        r4.set(r3, new Bundle((Bundle) r5));
    L25:
        r3 = r3 + 1;
        goto L21
    L10:
        Parcelable[] r7 = (Parcelable[]) r2;
    L12:
        if (r3 >= r7.length) goto L4;
        Parcelable r8 = r7[r3];
        if ((r8 instanceof Bundle) == false) goto L16;
        r7[r3] = new Bundle((Bundle) r8);
    L16:
        r3 = r3 + 1;
        goto L12
    L7:
        r6.putBundle(r1, new Bundle((Bundle) r2));
        goto L4
    L26:
        this.zzs.zzaA().zzp(new zzhs(this, r15, r16, r17, r6, r20, r21, r22, r23));
    }

    final void zzO(String r10, String r11, long r12, Object r14) {
        this.zzs.zzaA().zzp(new zzht(this, r10, r11, r14, r12));
    }

    final void zzP(String r2) {
        this.zzg.set(r2);
    }

    public final void zzQ(Bundle r3) {
        zzR(r3, this.zzs.zzaw().currentTimeMillis());
    }

    public final void zzR(Bundle r12, long r13) {
        Preconditions.checkNotNull(r12);
        Bundle r2 = new Bundle(r12);
        if (TextUtils.isEmpty(r2.getString(HiAnalyticsConstant.BI_KEY_APP_ID)) == true) goto L5;
        this.zzs.zzaz().zzk().zza("Package name should be null when calling setConditionalUserProperty");
    L5:
        r2.remove(HiAnalyticsConstant.BI_KEY_APP_ID);
        Preconditions.checkNotNull(r2);
        zzhe.zza(r2, HiAnalyticsConstant.BI_KEY_APP_ID, String.class, null);
        zzhe.zza(r2, "origin", String.class, null);
        zzhe.zza(r2, "name", String.class, null);
        zzhe.zza(r2, "value", Object.class, null);
        zzhe.zza(r2, "trigger_event_name", String.class, null);
        zzhe.zza(r2, "trigger_timeout", Long.class, 0L);
        zzhe.zza(r2, "timed_out_event_name", String.class, null);
        zzhe.zza(r2, "timed_out_event_params", Bundle.class, null);
        zzhe.zza(r2, "triggered_event_name", String.class, null);
        zzhe.zza(r2, "triggered_event_params", Bundle.class, null);
        zzhe.zza(r2, "time_to_live", Long.class, 0L);
        zzhe.zza(r2, "expired_event_name", String.class, null);
        zzhe.zza(r2, "expired_event_params", Bundle.class, null);
        Preconditions.checkNotEmpty(r2.getString("name"));
        Preconditions.checkNotEmpty(r2.getString("origin"));
        Preconditions.checkNotNull(r2.get("value"));
        r2.putLong("creation_timestamp", r13);
        String r14 = r2.getString("name");
        Object r15 = r2.get("value");
        if (this.zzs.zzv().zzl(r14) == 0) goto L8;
        this.zzs.zzaz().zzd().zzb("Invalid conditional user property name", this.zzs.zzj().zzf(r14));
        return;
    L8:
        if (this.zzs.zzv().zzd(r14, r15) != 0) goto L30;
        Object r16 = this.zzs.zzv().zzB(r14, r15);
        if (r16 != null) goto L13;
        this.zzs.zzaz().zzd().zzc("Unable to normalize conditional user property value", this.zzs.zzj().zzf(r14), r15);
        return;
    L13:
        zzhe.zzb(r2, r16);
        long r17 = r2.getLong("trigger_timeout");
        if (TextUtils.isEmpty(r2.getString("trigger_event_name")) == true) goto L21;
        this.zzs.zzf();
        if (r17 <= 15552000000L) goto L18;
    L19:
        this.zzs.zzaz().zzd().zzc("Invalid conditional user property timeout", this.zzs.zzj().zzf(r14), Long.valueOf(r17));
        return;
    L18:
        if (r17 < 1) goto L19;
    L21:
        long r18 = r2.getLong("time_to_live");
        this.zzs.zzf();
        if (r18 <= 15552000000L) goto L24;
    L28:
        this.zzs.zzaz().zzd().zzc("Invalid conditional user property time to live", this.zzs.zzj().zzf(r14), Long.valueOf(r18));
        return;
    L24:
        if (r18 < 1) goto L28;
        this.zzs.zzaA().zzp(new zzhw(this, r2));
        return;
    L30:
        this.zzs.zzaz().zzd().zzc("Invalid conditional user property value", this.zzs.zzj().zzf(r14), r15);
    }

    public final void zzS(Bundle r4, int r5, long r6) {
        zza();
        String r0 = zzah.zzg(r4);
        if (r0 == null) goto L5;
        this.zzs.zzaz().zzl().zzb("Ignoring invalid consent setting", r0);
        this.zzs.zzaz().zzl().zza("Valid consent values are 'granted', 'denied'");
    L5:
        zzT(zzah.zza(r4), r5, r6);
    }

    public final void zzT(zzah r17, int r18, long r19) {
        zzah r0 = r17;
        zza();
        if (r18 != (-10)) goto L5;
    L11:
        Object r1 = this.zzh;
        monitor-enter(r1);
        zzah r12 = this.zzi;     // Catch: Throwable -> L38
        boolean r3 = true;
        boolean r4 = false;
        if (zzah.zzj(r18, this.zzj) == false) goto L21;
        boolean r2 = r0.zzk(this.zzi);     // Catch: Throwable -> L38
        zzag r5 = zzag.zzb;     // Catch: Throwable -> L38
        if (r0.zzi(r5) == true) goto L18;
    L20:
        r0 = r0.zzd(this.zzi);     // Catch: Throwable -> L38
        this.zzi = r0;     // Catch: Throwable -> L38
        this.zzj = r18;     // Catch: Throwable -> L38
        boolean r13 = r4;
        r4 = r2;
    L22:
        monitor-exit(r1);     // Catch: Throwable -> L38
        if (r3 == true) goto L26;
        this.zzs.zzaz().zzi().zzb("Ignoring lower-priority consent settings, proposed settings", r0);
        return;
    L26:
        long r7 = this.zzk.getAndIncrement();
        if (r4 == false) goto L30;
        this.zzg.set(null);
        this.zzs.zzaA().zzq(new zzih(this, r0, r19, r18, r7, r13, r12));
        return;
    L30:
        zzii r14 = new zzii(this, r0, r18, r7, r13, r12);
        if (r18 == 30) goto L36;
        if (r18 == (-10)) goto L36;
        this.zzs.zzaA().zzp(r14);
        return;
    L36:
        this.zzs.zzaA().zzq(r14);
        return;
    L18:
        if (this.zzi.zzi(r5) == true) goto L20;
        r4 = true;
        goto L20
    L21:
        r3 = false;
        r13 = false;
    L38:
        th = move-exception;
        throw th;
    L5:
        if (r17.zze() != null) goto L11;
        if (r17.zzf() != null) goto L11;
        this.zzs.zzaz().zzl().zza("Discarding empty consent settings");
    }

    public final void zzU(final Bundle r4, final long r5) {
        zzof.zzc();
        if (this.zzs.zzf().zzs(null, zzel.zzal) == false) goto L6;
        this.zzs.zzaA().zzq(new zzho(this, r4, r5));
        return;
    L6:
        zzac(r4, r5);
    }

    @WorkerThread
    public final void zzV(zzhi r3) {
        zzg();
        zza();
        if (r3 == null) goto L10;
        zzhi r0 = this.zzd;
        if (r3 == r0) goto L10;
        if (r0 != null) goto L8;
        boolean r1 = true;
    L9:
        Preconditions.checkState(r1, "EventInterceptor already set.");
        goto L10
    L8:
        r1 = false;
    L10:
        this.zzd = r3;
    }

    public final void zzW(Boolean r3) {
        zza();
        this.zzs.zzaA().zzp(new zzig(this, r3));
    }

    @WorkerThread
    final void zzX(zzah r6) {
        zzg();
        if (r6.zzi(zzag.zzb) == false) goto L7;
        if (r6.zzi(zzag.zza) == false) goto L7;
    L8:
        boolean r7 = true;
    L11:
        if (r7 == this.zzs.zzK()) goto L22;
        this.zzs.zzG(r7);
        zzfn r0 = this.zzs.zzm();
        zzgi r3 = r0.zzs;
        r0.zzg();
        if (r0.zza().contains("measurement_enabled_from_api") == false) goto L15;
        Boolean r1 = Boolean.valueOf(r0.zza().getBoolean("measurement_enabled_from_api", true));
    L16:
        if (r7 == false) goto L20;
        if (r1 == null) goto L20;
        if (r1.booleanValue() == true) goto L20;
        return;
    L20:
        zzad(Boolean.valueOf(r7), false);
        return;
    L15:
        r1 = null;
        goto L16
    L22:
        return;
    L7:
        if (this.zzs.zzt().zzM() == true) goto L8;
        r7 = false;
        goto L11
    }

    public final void zzY(String r8, String r9, Object r10, boolean r11) {
        zzZ("auto", "_ldl", r10, true, this.zzs.zzaw().currentTimeMillis());
    }

    public final void zzZ(String r16, String r17, Object r18, boolean r19, long r20) {
        if (r16 != null) goto L5;
        String r1 = "app";
    L7:
        if (r19 == false) goto L9;
        int r11 = this.zzs.zzv().zzl(r17);
    L20:
        if (r11 == 0) goto L27;
        zzlp r0 = this.zzs.zzv();
        this.zzs.zzf();
        String r13 = r0.zzD(r17, 24, true);
        if (r17 == null) goto L24;
        int r14 = r17.length();
    L25:
        this.zzs.zzv().zzN(this.zzn, null, r11, "_ev", r13, r14);
        return;
    L24:
        r14 = 0;
        goto L25
    L27:
        if (r18 == null) goto L43;
        int r12 = this.zzs.zzv().zzd(r17, r18);
        if (r12 == 0) goto L39;
        zzlp r2 = this.zzs.zzv();
        this.zzs.zzf();
        String r15 = r2.zzD(r17, 24, true);
        if ((r18 instanceof String) == false) goto L33;
    L36:
        int r110 = r18.toString().length();
    L37:
        this.zzs.zzv().zzN(this.zzn, null, r12, "_ev", r15, r110);
        return;
    L33:
        if ((r18 instanceof CharSequence) == true) goto L36;
        r110 = 0;
        goto L37
    L39:
        Object r5 = this.zzs.zzv().zzB(r17, r18);
        if (r5 == null) goto L45;
        zzO(r1, r17, r20, r5);
        return;
    L45:
        return;
    L43:
        zzO(r1, r17, r20, null);
        return;
    L9:
        zzlp r7 = this.zzs.zzv();
        if (r7.zzac("user property", r17) == true) goto L13;
    L11:
        r11 = 6;
        goto L20
    L13:
        if (r7.zzZ("user property", zzhh.zza, null, r17) == true) goto L15;
        r11 = 15;
        goto L20
    L15:
        r7.zzs.zzf();
        if (r7.zzY("user property", 24, r17) == false) goto L11;
        r11 = 0;
        goto L20
    L5:
        r1 = r16;
        goto L7
    }

    @WorkerThread
    final void zzaa(String r9, String r10, Object r11, long r12) {
        Preconditions.checkNotEmpty(r9);
        Preconditions.checkNotEmpty(r10);
        zzg();
        zza();
        if ("allow_personalized_ads".equals(r10) == true) goto L5;
    L18:
        String r3 = r10;
        Object r6 = r11;
    L20:
        if (this.zzs.zzJ() == true) goto L24;
        this.zzs.zzaz().zzj().zza("User property not set since app measurement is disabled");
        return;
    L24:
        if (this.zzs.zzM() == true) goto L26;
        return;
    L26:
        this.zzs.zzt().zzK(new zzll(r3, r12, r6, r9));
        return;
    L5:
        if ((r11 instanceof String) == false) goto L15;
        String r0 = (String) r11;
        if (TextUtils.isEmpty(r0) == true) goto L15;
        String r13 = r0.toLowerCase(Locale.ENGLISH);
        String r1 = "false";
        if (true == "false".equals(r13)) goto L11;
        long r14 = 0;
    L12:
        Long r15 = Long.valueOf(r14);
        zzfm r16 = this.zzs.zzm().zzh;
        long r4 = r15.longValue();
        Object r17 = r15;
        if (r4 != 1) goto L17;
        r1 = "true";
        r17 = r15;
    L17:
        r16.zzb(r1);
        r6 = r17;
        r3 = "_npa";
        goto L20
    L11:
        r14 = 1;
    L15:
        if (r11 != null) goto L18;
        r16 = this.zzs.zzm().zzh;
        r1 = "unset";
        r17 = r11;
        goto L17
    }

    public final void zzab(zzhj r2) {
        zza();
        Preconditions.checkNotNull(r2);
        if (this.zze.remove(r2) == true) goto L6;
        this.zzs.zzaz().zzk().zza("OnEventListener had not been registered");
        return;
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zzf() {
        return false;
    }

    public final int zzh(String r1) {
        Preconditions.checkNotEmpty(r1);
        this.zzs.zzf();
        return 25;
    }

    public final Boolean zzi() {
        AtomicReference r1 = new AtomicReference();
        return (Boolean) this.zzs.zzaA().zzd(r1, 15000, "boolean test flag value", new zzhz(this, r1));
    }

    public final Double zzj() {
        AtomicReference r1 = new AtomicReference();
        return (Double) this.zzs.zzaA().zzd(r1, 15000, "double test flag value", new zzif(this, r1));
    }

    public final Integer zzl() {
        AtomicReference r1 = new AtomicReference();
        return (Integer) this.zzs.zzaA().zzd(r1, 15000, "int test flag value", new zzie(this, r1));
    }

    public final Long zzm() {
        AtomicReference r1 = new AtomicReference();
        return (Long) this.zzs.zzaA().zzd(r1, 15000, "long test flag value", new zzid(this, r1));
    }

    public final String zzo() {
        return (String) this.zzg.get();
    }

    public final String zzp() {
        zziu r0 = this.zzs.zzs().zzi();
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.zzb;
    }

    public final String zzq() {
        zziu r0 = this.zzs.zzs().zzi();
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.zza;
    }

    public final String zzr() {
        AtomicReference r1 = new AtomicReference();
        return (String) this.zzs.zzaA().zzd(r1, 15000, "String test flag value", new zzic(this, r1));
    }

    public final ArrayList zzs(String r10, String r11) {
        if (this.zzs.zzaA().zzs() == false) goto L5;
        this.zzs.zzaz().zzd().zza("Cannot get conditional user properties from analytics worker thread");
        return new ArrayList(0);
    L5:
        this.zzs.zzax();
        if (zzaa.zza() == false) goto L8;
        this.zzs.zzaz().zzd().zza("Cannot get conditional user properties from main thread");
        return new ArrayList(0);
    L8:
        AtomicReference r0 = new AtomicReference();
        this.zzs.zzaA().zzd(r0, 5000, "get conditional user properties", new zzhy(this, r0, null, r10, r11));
        List r12 = (List) r0.get();
        if (r12 != null) goto L12;
        this.zzs.zzaz().zzd().zzb("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    L12:
        return zzlp.zzH(r12);
    }

    public final List zzt(boolean r8) {
        zza();
        this.zzs.zzaz().zzj().zza("Getting user properties (FE)");
        if (this.zzs.zzaA().zzs() == true) goto L14;
        this.zzs.zzax();
        if (zzaa.zza() == false) goto L10;
        zzew r9 = this.zzs.zzaz().zzd();
        String r0 = "Cannot get all user properties from main thread";
    L7:
        r9.zza(r0);
    L9:
        return Collections.emptyList();
    L10:
        AtomicReference r6 = new AtomicReference();
        this.zzs.zzaA().zzd(r6, 5000, "get user properties", new zzhu(this, r6, r8));
        List r1 = (List) r6.get();
        if (r1 != null) goto L13;
        this.zzs.zzaz().zzd().zzb("Timed out waiting for get user properties, includeInternal", Boolean.valueOf(r8));
        goto L9
    L13:
        return r1;
    L14:
        r9 = this.zzs.zzaz().zzd();
        r0 = "Cannot get all user properties from analytics worker thread";
        goto L7
    }

    public final Map zzu(String r11, String r12, boolean r13) {
        if (this.zzs.zzaA().zzs() == false) goto L7;
        zzew r14 = this.zzs.zzaz().zzd();
        String r15 = "Cannot get user properties from analytics worker thread";
    L5:
        r14.zza(r15);
    L26:
        return Collections.emptyMap();
    L7:
        this.zzs.zzax();
        if (zzaa.zza() == false) goto L10;
        r14 = this.zzs.zzaz().zzd();
        r15 = "Cannot get user properties from main thread";
        goto L5
    L10:
        AtomicReference r7 = new AtomicReference();
        this.zzs.zzaA().zzd(r7, 5000, "get user properties", new zzia(this, r7, null, r11, r12, r13));
        List r16 = (List) r7.get();
        if (r16 != null) goto L13;
        this.zzs.zzaz().zzd().zzb("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(r13));
        goto L26
    L13:
        a r17 = new a(r16.size());
        Iterator r18 = r16.iterator();
    L15:
        if (r18.hasNext() == false) goto L20;
        zzll r19 = (zzll) r18.next();
        Object r0 = r19.zza();
        if (r0 == null) goto L15;
        r17.put(r19.zzb, r0);
        goto L15
    L20:
        return r17;
    }

    @WorkerThread
    public final void zzz() {
        zzg();
        zza();
        if (this.zzs.zzM() == true) goto L5;
        return;
    L5:
        if (this.zzs.zzf().zzs(null, zzel.zzY) == false) goto L11;
        zzaf r0 = this.zzs.zzf();
        r0.zzs.zzax();
        Boolean r1 = r0.zzk("google_analytics_deferred_deep_link_enabled");
        if (r1 == null) goto L11;
        if (r1.booleanValue() == false) goto L11;
        this.zzs.zzaz().zzc().zza("Deferred Deep Link feature enabled.");
        this.zzs.zzaA().zzp(new zzhm(this));
    L11:
        this.zzs.zzt().zzq();
        this.zzc = false;
        zzfn r2 = this.zzs.zzm();
        r2.zzg();
        String r3 = r2.zza().getString("previous_os_version", null);
        r2.zzs.zzg().zzu();
        String r4 = Build.VERSION.RELEASE;
        if (TextUtils.isEmpty(r4) == true) goto L17;
        if (r4.equals(r3) == true) goto L17;
        SharedPreferences.Editor r5 = r2.zza().edit();
        r5.putString("previous_os_version", r4);
        r5.apply();
    L17:
        if (TextUtils.isEmpty(r3) == true) goto L23;
        this.zzs.zzg().zzu();
        if (r3.equals(r4) == true) goto L24;
        Bundle r6 = new Bundle();
        r6.putString("_po", r3);
        zzH("auto", "_ou", r6);
        return;
    L24:
        return;
    }
}
