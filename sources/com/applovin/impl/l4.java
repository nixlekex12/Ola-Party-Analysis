package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.live.party.R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class l4 {
    private final com.applovin.impl.sdk.k a;
    private final int b;
    private List c;
    private String d;
    private h4 e;
    private f4.c f;
    private f4.b g;
    private h4 h;
    private Dialog i;
    private final p j;

    class a extends p {
        final /* synthetic */ l4 a;

        a(l4 r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity r4) {
            super.onActivityResumed(r4);
            if ((r4 instanceof AppLovinWebViewActivity) == false) goto L6;
            return;
        L6:
            if (l4.a(this.a) != null) goto L9;
            return;
        L9:
            if (l4.b(this.a) == null) goto L14;
            l4 r0 = this.a;
            if (r.a(l4.b(r0, l4.b(r0))) == true) goto L13;
            l4.b(this.a).dismiss();
        L13:
            l4.a(this.a, null);
        L14:
            h4 r1 = l4.a(this.a);
            l4.a(this.a, null);
            l4 r2 = this.a;
            l4.a(r2, l4.c(r2), r1, r4);
        }
    }

    class b implements DialogInterface.OnClickListener {
        final /* synthetic */ j4 a;
        final /* synthetic */ h4 b;
        final /* synthetic */ Activity c;
        final /* synthetic */ l4 d;

        b(l4 r1, j4 r2, h4 r3, Activity r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r4, int r5) {
            l4.a(this.d, null);
            l4.a(this.d, null);
            h4 r6 = l4.a(this.d, this.a.a());
            if (r6 != null) goto L6;
            l4.b(this.d, "Destination state for TOS/PP alert is null");
            return;
        L6:
            l4.a(this.d, this.b, r6, this.c);
            if (r6.c() == h4.b.a) goto L10;
            r4.dismiss();
            return;
        }
    }

    class c extends ClickableSpan {
        final /* synthetic */ Uri a;
        final /* synthetic */ Activity b;
        final /* synthetic */ l4 c;

        c(l4 r1, Uri r2, Activity r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View r3) {
            zp.a(this.a, this.b, l4.d(this.c));
        }
    }

    class d extends ClickableSpan {
        final /* synthetic */ Uri a;
        final /* synthetic */ Activity b;
        final /* synthetic */ l4 c;

        d(l4 r1, Uri r2, Activity r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View r3) {
            zp.a(this.a, this.b, l4.d(this.c));
        }
    }

    class e implements CmpServiceImpl.d {
        final /* synthetic */ h4 a;
        final /* synthetic */ Activity b;
        final /* synthetic */ l4 c;

        e(l4 r1, h4 r2, Activity r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.d
        public void a(AppLovinCmpError r4) {
            l4 r0 = this.c;
            h4 r1 = this.a;
            Activity r2 = this.b;
            if (r4 != null) goto L5;
            boolean r5 = true;
        L6:
            l4.a(r0, r1, r2, Boolean.valueOf(r5));
            return;
        L5:
            r5 = false;
            goto L6
        }
    }

    class f implements CmpServiceImpl.e {
        final /* synthetic */ h4 a;
        final /* synthetic */ Activity b;
        final /* synthetic */ l4 c;

        f(l4 r1, h4 r2, Activity r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.e
        public void a(AppLovinCmpError r3) {
            if (r3 == null) goto L4;
        L6:
            l4.a(this.c, this.a, this.b);
            return;
        L4:
            if (l4.e(this.c) == null) goto L6;
            l4.e(this.c).a(true);
            goto L6
        }
    }

    class g implements Runnable {
        final /* synthetic */ h4 a;
        final /* synthetic */ l4 b;

        g(l4 r1, h4 r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            l4 r0 = this.b;
            l4.a(r0, l4.c(r0), this.a, l4.d(this.b).p0());
        }
    }

    public l4(com.applovin.impl.sdk.k r2) {
        this.j = new a(this);
        this.a = r2;
        this.b = ((Integer) r2.a(oj.w6)).intValue();
    }

    private Activity a(Dialog r2) {
        Context r3 = r2.getContext();
        if ((r3 instanceof Activity) == false) goto L7;
        return (Activity) r3;
    L7:
        if ((r3 instanceof ContextWrapper) == false) goto L12;
        Context r4 = ((ContextWrapper) r3).getBaseContext();
        if ((r4 instanceof Activity) == true) goto L11;
        return null;
    L11:
        return (Activity) r4;
    L12:
        return null;
    }

    static /* synthetic */ Dialog a(l4 r0, Dialog r1) {
        r0.i = r1;
        return r1;
    }

    private h4 a() {
        List r0 = this.c;
        if (r0 != null) goto L5;
        return null;
    L5:
        Iterator r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        h4 r2 = (h4) r1.next();
        if (r2.d() == false) goto L7;
        return r2;
    L11:
        return null;
    }

    static /* synthetic */ h4 a(l4 r0) {
        return r0.h;
    }

    static /* synthetic */ h4 a(l4 r0, h4 r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ h4 a(l4 r0, String r1) {
        return r0.a(r1);
    }

    private h4 a(String r5) {
        List r0 = this.c;
        if (r0 != null) goto L5;
        return null;
    L5:
        Iterator r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        h4 r2 = (h4) r1.next();
        if (r5.equalsIgnoreCase(r2.b()) == false) goto L7;
        return r2;
    L11:
        return null;
    }

    private /* synthetic */ void a(AlertDialog r3, DialogInterface r4) {
        TextView r5 = (TextView) r3.findViewById(r3.getContext().getResources().getIdentifier("android:id/alertTitle", null, null));
        r5.setLinkTextColor(r5.getCurrentTextColor());
        r5.setMovementMethod(LinkMovementMethod.getInstance());
        r5.setMaxLines(this.b);
    }

    private void a(h4 r4) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new g(this, r4), TimeUnit.SECONDS.toMillis(1));
    }

    private /* synthetic */ void a(h4 r10, Activity r11) {
        if (r10 != null) goto L5;
        b("Consent flow state is null");
        return;
    L5:
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.a.L().a("AppLovinSdk", "Transitioning to state: " + r10);
    L8:
        boolean r2 = false;
        if (r10.c() != h4.b.a) goto L34;
        if (r.a(r11) == false) goto L14;
        a(r10);
        return;
    L14:
        i4 r0 = (i4) r10;
        this.h = r0;
        AlertDialog.Builder r1 = new AlertDialog.Builder(r11);
        r1.setCancelable(false);
        Iterator r4 = r0.e().iterator();
    L16:
        if (r4.hasNext() == false) goto L24;
        j4 r5 = (j4) r4.next();
        b r6 = new b(this, r5, r10, r11);
        if (r5.c() == j4.a.b) goto L19;
        j4.a r7 = r5.c();
        j4.a r8 = j4.a.c;
        String r9 = r5.d();
        if (r7 == r8) goto L22;
        r1.setNeutralButton(r9, r6);
        goto L16
    L22:
        r1.setNegativeButton(r9, r6);
        goto L16
    L19:
        r1.setPositiveButton(r5.d(), r6);
        goto L16
    L24:
        String r12 = r0.g();
        SpannableString r13 = null;
        if (StringUtils.isValidString(r12) == false) goto L32;
        r13 = new SpannableString(r12);
        String r14 = com.applovin.impl.sdk.k.a(R.string.applovin_terms_of_service_text);
        String r15 = com.applovin.impl.sdk.k.a(R.string.applovin_privacy_policy_text);
        if (StringUtils.containsAtLeastOneSubstring(r12, Arrays.asList(new String[]{r14, r15})) == false) goto L32;
        Uri r16 = this.a.t().i();
        if (r16 == null) goto L31;
        StringUtils.addLinks(r13, Pattern.compile(r14), new c(this, r16, r11), true);
    L31:
        StringUtils.addLinks(r13, Pattern.compile(r15), new d(this, this.a.t().h(), r11), true);
    L32:
        final AlertDialog r17 = r1.setTitle(r13).setMessage(r0.f()).create();
        r17.setOnShowListener(new qz(this, r17));
        this.i = r17;
        r17.show();
        return;
    L34:
        if (r10.c() != h4.b.b) goto L40;
        k4 r18 = (k4) r10;
        String r3 = r18.f();
        Map<String, String> r19 = r18.e();
        if (r19 != null) goto L38;
        r19 = new HashMap(1);
    L38:
        r19.put("flow_type", this.a.t().e().b());
        this.a.C().trackEvent(r3, r19);
        h4 r110 = r18;
    L42:
        b(r110, r11);
        return;
    L40:
        if (r10.c() != h4.b.c) goto L44;
        a(true);
        r110 = r10;
        goto L42
    L44:
        if (r10.c() != h4.b.f) goto L51;
        if (r.a(r11) == false) goto L49;
        a(r10);
        return;
    L49:
        this.a.n().loadCmp(r11, new e(this, r10, r11));
        return;
    L51:
        if (r10.c() != h4.b.g) goto L58;
        if (r.a(r11) == false) goto L56;
        a(r10);
        return;
    L56:
        this.a.C().trackEvent("cf_start");
        this.a.n().showCmp(r11, new f(this, r10, r11));
        return;
    L58:
        if (r10.c() != h4.b.h) goto L75;
        h4.a r20 = r10.a();
        if (r20 != h4.a.b) goto L72;
        AppLovinSdkConfiguration.ConsentFlowUserGeography r21 = this.a.t().f();
        AppLovinSdkConfiguration.ConsentFlowUserGeography r22 = AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
        if (r21 == r22) goto L64;
    L66:
        boolean r23 = false;
    L68:
        if (this.a.q().getConsentFlowUserGeography() == r22) goto L70;
        if (r23 == true) goto L70;
    L71:
        a(r10, r11, Boolean.valueOf(r2));
        return;
    L70:
        r2 = true;
        goto L71
    L64:
        if (zp.c(this.a) == false) goto L66;
        r23 = true;
        goto L68
    L72:
        String r111 = "Invalid consent flow decision type: " + r20;
    L73:
        b(r111);
        return;
    L75:
        if (r10.c() != h4.b.i) goto L82;
        List r24 = e4.a(this.a);
        if (r24 != null) goto L79;
    L83:
        c();
        return;
    L79:
        if (r24.size() <= 0) goto L83;
        this.a.C().trackEvent("cf_start");
        this.c = r24;
        a(r10, a(), r11);
        return;
    L82:
        if (r10.c() == h4.b.d) goto L83;
        r111 = "Invalid consent flow destination state: " + r10;
        goto L73
    }

    private void a(h4 r1, Activity r2, Boolean r3) {
        a(r1, a(r1.a(r3)), r2);
    }

    private void a(h4 r1, h4 r2, Activity r3) {
        this.e = r1;
        c(r2, r3);
    }

    static /* synthetic */ void a(l4 r0, h4 r1, Activity r2) {
        r0.b(r1, r2);
    }

    static /* synthetic */ void a(l4 r0, h4 r1, Activity r2, Boolean r3) {
        r0.a(r1, r2, r3);
    }

    static /* synthetic */ void a(l4 r0, h4 r1, h4 r2, Activity r3) {
        r0.a(r1, r2, r3);
    }

    static /* synthetic */ Activity b(l4 r0, Dialog r1) {
        return r0.a(r1);
    }

    static /* synthetic */ Dialog b(l4 r0) {
        return r0.i;
    }

    private void b(h4 r2, Activity r3) {
        a(r2, r3, null);
    }

    public static /* synthetic */ void b(l4 r0, h4 r1, Activity r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ void b(l4 r0, String r1) {
        r0.b(r1);
    }

    private void b(String r4) {
        o6.a(r4, new Object[0]);
        this.a.B().a(com.applovin.impl.sdk.o.b.g, r4, CollectionUtils.hashMap("details", "Last started states: " + this.d + "\nLast successful state: " + this.e));
        f4.b r0 = this.g;
        if (r0 == null) goto L5;
        r0.a(new d4(d4.f, r4));
    L5:
        c();
    }

    static /* synthetic */ h4 c(l4 r0) {
        return r0.e;
    }

    private void c(final h4 r2, final Activity r3) {
        AppLovinSdkUtils.runOnUiThread(new rz(this, r2, r3));
    }

    public static /* synthetic */ void c(l4 r0, AlertDialog r1, DialogInterface r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ com.applovin.impl.sdk.k d(l4 r0) {
        return r0.a;
    }

    static /* synthetic */ f4.b e(l4 r0) {
        return r0.g;
    }

    public void a(List r4, Activity r5, f4.c r6) {
        if (this.c == null) goto L12;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.a.L().a("AppLovinSdk", "Unable to start states: " + r4);
    L7:
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.a.L().a("AppLovinSdk", "Consent flow already in progress for states: " + this.c);
    L10:
        r6.a(new f4.b(new d4(d4.e, "Consent flow is already in progress.")));
        return;
    L12:
        this.c = r4;
        this.d = String.valueOf(r4);
        this.f = r6;
        this.g = new f4.b();
        com.applovin.impl.sdk.k.a(r5).a(this.j);
        a(null, a(), r5);
    }

    public void a(boolean r3) {
        if (this.a.t().e() != g4.a.b) goto L5;
        return;
    L5:
        y3.b(r3, com.applovin.impl.sdk.k.k());
    }

    public boolean b() {
        if (this.c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void c() {
        this.c = null;
        this.e = null;
        this.a.e().b(this.j);
        f4.c r1 = this.f;
        if (r1 == null) goto L7;
        f4.b r2 = this.g;
        if (r2 == null) goto L7;
        r1.a(r2);
    L7:
        this.f = null;
        this.g = null;
    }
}
