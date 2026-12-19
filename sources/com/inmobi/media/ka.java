package com.inmobi.media;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ka {

    @NotNull
    public final Context a;

    @Nullable
    public final l5 b;

    @NotNull
    public String c;
    public boolean d;

    @NotNull
    public final SignalsConfig.NovatiqConfig e;

    public static final class a extends Lambda implements Function1<fa, Unit> {
        public final /* synthetic */ ka a;

        public a(ka r1) {
            this.a = r1;
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(fa r3) {
            Intrinsics.checkNotNullParameter(r3, "it");
            l5 r4 = this.a.b;
            if (r4 == null) goto L7;
            r4.c("NovatiqDataHandler", "Novatiq hyper id synced");
        L7:
            return Unit.a;
        }
    }

    public ka(@NotNull Context r3, @Nullable l5 r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this.a = r3;
        this.b = r4;
        this.c = "";
        this.e = ((SignalsConfig) u2.a.a("signals", vc.b(), null)).getNovatiqConfig();
        b();
    }

    @NotNull
    public final ja a() {
        if (this.d == true) goto L11;
        l5 r0 = this.b;
        if (r0 == null) goto L9;
        r0.c("NovatiqDataHandler", "Novatiq disabled. skip");
    L9:
        return new ja(kotlin.collections.j0.h());
    L11:
        return new ja(kotlin.collections.j0.j(new Pair[]{kotlin.o.a("n-h-id", this.c)}));
    }

    public final void b() {
        Context r0 = this.a;
        Intrinsics.checkNotNullParameter(r0, "context");
        int r3 = 0;
        if (this.e.isNovatiqEnabled() == false) goto L25;
        Object r1 = r0.getSystemService("phone");
        if ((r1 instanceof TelephonyManager) == false) goto L8;
        TelephonyManager r2 = (TelephonyManager) r1;
    L9:
        if (r2 == null) goto L13;
        String r4 = r2.getNetworkOperatorName();
        if (r4 == null) goto L13;
    L14:
        List<String> r5 = this.e.getCarrierNames();
        if ((r5 instanceof Collection) == true) goto L17;
    L19:
        Iterator<T> r6 = r5.iterator();
    L21:
        if (r6.hasNext() == false) goto L25;
        if (kotlin.text.h.S(r4, (String) r6.next(), true) == false) goto L21;
        boolean r7 = true;
    L26:
        if (r7 == true) goto L32;
        l5 r8 = this.b;
        if (r8 == null) goto L50;
        r8.c("NovatiqDataHandler", "Novatiq disabled.. skipping");
        return;
    L50:
        return;
    L32:
        this.d = true;
        StringBuilder r9 = new StringBuilder();
        Random r10 = new Random();
    L33:
        if (r3 >= 40) goto L38;
        char r11 = "xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxxxxxx".charAt(r3);
        r3 = r3 + 1;
        if (r11 != 'x') goto L37;
        r11 = Character.forDigit(r10.nextInt(16), 16);
    L37:
        r9.append(r11);
        goto L33
    L38:
        String r12 = r9.toString();
        Intrinsics.checkNotNullExpressionValue(r12, "uuidBuilder.toString()");
        this.c = r12;
        Context r13 = this.a;
        Intrinsics.checkNotNullParameter(r13, "context");
        int r14 = r13.getApplicationInfo().labelRes;
        if (r14 != 0) goto L41;
        String r15 = r13.getApplicationInfo().nonLocalizedLabel.toString();
    L42:
        String r16 = Intrinsics.o(kotlin.text.h.I(r15, ' ', '_', false, 4, null), "_app");
        new la(new la.a(this.c, "i6i", r16, "inmobi", this.e), this.b).a(new a(this));
        return;
    L41:
        r15 = r13.getString(r14);
        Intrinsics.checkNotNullExpressionValue(r15, "{\n            context.getString(id)\n        }");
        goto L42
    L17:
        if (r5.isEmpty() == false) goto L19;
    L13:
        r4 = "";
        goto L14
    L8:
        r2 = null;
    L25:
        r7 = false;
        goto L26
    }
}
