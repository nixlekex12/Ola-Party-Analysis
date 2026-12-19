package com.applovin.impl;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.live.party.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class he extends zb {
    private final fe f;
    private List g;
    private final List h;
    private final List i;
    private final List j;
    private final List k;
    private SpannedString l;

    public static final enum a extends Enum {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a f = null;
        public static final a g = null;
        private static final /* synthetic */ a[] h = null;

        static {
            a = new a("INTEGRATIONS", 0);
            b = new a("PERMISSIONS", 1);
            c = new a("CONFIGURATION", 2);
            d = new a("DEPENDENCIES", 3);
            f = new a("TEST_ADS", 4);
            g = new a("COUNT", 5);
            h = a();
        }

        private a(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d, f, g};
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) h.clone();
        }
    }

    he(fe r5, Context r6) {
        super(r6);
        this.f = r5;
        if (r5.q() != fe.a.d) goto L5;
        SpannableString r7 = new SpannableString("Tap for more information");
        r7.setSpan(new AbsoluteSizeSpan(12, true), 0, r7.length(), 33);
        this.l = new SpannedString(r7);
    L6:
        this.g = g();
        this.h = b(r5.n());
        this.i = e();
        this.j = a(r5.f());
        this.k = j();
        notifyDataSetChanged();
        return;
    L5:
        this.l = new SpannedString("");
        goto L6
    }

    private int a(boolean r1) {
        if (r1 == false) goto L4;
        return R.drawable.applovin_ic_check_mark_bordered;
    L4:
        return R.drawable.applovin_ic_x_mark;
    }

    private yb a(fe.b r3) {
        yb.b r0 = yb.a();
        if (r3 != fe.b.i) goto L6;
        r0.a(this.a);
    L6:
        return r0.d("Test Mode").c(r3.c()).c(r3.d()).b("Restart Required").a(r3.b()).a(true).a();
    }

    private yb a(String r2, String r3, boolean r4, boolean r5) {
        if (r4 == false) goto L4;
        yb.c r0 = yb.c.g;
    L5:
        yb.b r6 = yb.a(r0).d(r2);
        if (r4 == false) goto L8;
        SpannedString r1 = null;
    L9:
        yb.b r7 = r6.a(r1).b("Instructions").a(r3);
        if (r4 == false) goto L12;
        int r8 = R.drawable.applovin_ic_check_mark_bordered;
    L13:
        yb.b r9 = r7.a(r8);
        if (r4 == false) goto L16;
        int r10 = r3.a(R.color.applovin_sdk_checkmarkColor, this.a);
    L18:
        return r9.b(r10).a(!r4).a();
    L16:
        r10 = d(r5);
        goto L18
    L12:
        r8 = c(r5);
        goto L13
    L8:
        r1 = this.l;
        goto L9
    L4:
        r0 = yb.c.f;
        goto L5
    }

    private List a(List r6) {
        ArrayList r0 = new ArrayList(r6.size());
        if (r6.size() <= 0) goto L8;
        Iterator r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L8;
        n6 r1 = (n6) r7.next();
        r0.add(a(r1.b(), r1.a(), r1.c(), true));
    L8:
        return r0;
    }

    private int b(boolean r2) {
        if (r2 == false) goto L4;
        int r3 = R.color.applovin_sdk_checkmarkColor;
    L6:
        return r3.a(r3, this.a);
    L4:
        r3 = R.color.applovin_sdk_xmarkColor;
        goto L6
    }

    private List b(List r6) {
        ArrayList r0 = new ArrayList(r6.size());
        if (r6.size() <= 0) goto L8;
        Iterator r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L8;
        eh r1 = (eh) r7.next();
        r0.add(a(r1.b(), r1.a(), r1.c(), true));
    L8:
        return r0;
    }

    private int c(boolean r1) {
        if (r1 == false) goto L4;
        return R.drawable.applovin_ic_x_mark;
    L4:
        return R.drawable.applovin_ic_warning;
    }

    private yb c(List r4) {
        return yb.a().d("Region/VPN Required").c(CollectionUtils.implode(r4, ", ", r4.size())).a();
    }

    private int d(boolean r2) {
        if (r2 == false) goto L4;
        int r3 = R.color.applovin_sdk_xmarkColor;
    L6:
        return r3.a(r3, this.a);
    L4:
        r3 = R.color.applovin_sdk_warningColor;
        goto L6
    }

    private yb d() {
        yb.b r0 = yb.a().d("Adapter").c(this.f.c());
        if (TextUtils.isEmpty(this.f.c()) == false) goto L6;
        r0.a(a(this.f.y())).b(b(this.f.y()));
    L6:
        return r0.a();
    }

    private List e() {
        ArrayList r0 = new ArrayList(1);
        if (this.f.B() == false) goto L5;
        r0.add(a("Java 8", "For optimal performance, please enable Java 8 support. See: https://developers.applovin.com/en/android/overview/integration", com.applovin.impl.sdk.k.B0(), true));
    L5:
        return r0;
    }

    private yb f() {
        if (this.f.F() == false) goto L7;
        return null;
    L7:
        return yb.a().d("Initialization Status").c(f(this.f.i())).a(false).a();
    }

    private String f(int r2) {
        if (MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS.getCode() != r2) goto L5;
        return "Initialized";
    L5:
        if (MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN.getCode() != r2) goto L7;
        return "Initialized";
    L7:
        if (MaxAdapter.InitializationStatus.DOES_NOT_APPLY.getCode() != r2) goto L10;
        return "Initialized";
    L10:
        if (MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.getCode() != r2) goto L14;
        return "Failure";
    L14:
        if (MaxAdapter.InitializationStatus.INITIALIZING.getCode() != r2) goto L17;
        return "Initializing...";
    L17:
        return "Not Initialized";
    }

    private List g() {
        ArrayList r0 = new ArrayList(3);
        CollectionUtils.addObjectIfExists(i(), r0);
        CollectionUtils.addObjectIfExists(d(), r0);
        CollectionUtils.addObjectIfExists(f(), r0);
        return r0;
    }

    private yb i() {
        yb.b r0 = yb.a().d("SDK").c(this.f.p());
        if (TextUtils.isEmpty(this.f.p()) == false) goto L6;
        r0.a(a(this.f.C())).b(b(this.f.C()));
    L6:
        return r0.a();
    }

    private List j() {
        ArrayList r0 = new ArrayList(3);
        if (StringUtils.isValidString(this.f.u()) == false) goto L6;
        r0.add(yb.a(yb.c.f).d(this.f.u()).a());
    L6:
        if (this.f.x() != fe.b.d) goto L9;
        return r0;
    L9:
        if (this.f.s() == null) goto L12;
        r0.add(c(this.f.s()));
    L12:
        if (this.f.D() == true) goto L14;
    L20:
        r0.add(a(this.f.x()));
        return r0;
    L14:
        if (AppLovinPrivacySettings.isAgeRestrictedUser(this.a) == false) goto L16;
    L18:
        boolean r1 = false;
    L19:
        r0.add(a("Not an Age Restricted User", "Test mode requires Age Restricted User (COPPA) to be set to false.", r1, false));
        goto L20
    L16:
        if (AppLovinPrivacySettings.isAgeRestrictedUserSet(this.a) == false) goto L18;
        r1 = true;
        goto L19
    }

    public boolean a(hb r4) {
        if (r4.b() == a.f.ordinal()) goto L5;
    L7:
        return false;
    L5:
        if (r4.a() != (this.k.size() - 1)) goto L7;
        return true;
    }

    @Override // com.applovin.impl.zb
    protected int b() {
        return a.g.ordinal();
    }

    @Override // com.applovin.impl.zb
    protected List c(int r2) {
        if (r2 != a.a.ordinal()) goto L7;
        return this.g;
    L7:
        if (r2 != a.b.ordinal()) goto L11;
        return this.h;
    L11:
        if (r2 != a.c.ordinal()) goto L15;
        return this.i;
    L15:
        if (r2 != a.d.ordinal()) goto L19;
        return this.j;
    L19:
        return this.k;
    }

    @Override // com.applovin.impl.zb
    protected int d(int r2) {
        if (r2 != a.a.ordinal()) goto L8;
        List r3 = this.g;
    L6:
        return r3.size();
    L8:
        if (r2 != a.b.ordinal()) goto L11;
        r3 = this.h;
        goto L6
    L11:
        if (r2 != a.c.ordinal()) goto L14;
        r3 = this.i;
        goto L6
    L14:
        if (r2 != a.d.ordinal()) goto L16;
        r3 = this.j;
        goto L6
    L16:
        r3 = this.k;
        goto L6
    }

    @Override // com.applovin.impl.zb
    protected yb e(int r2) {
        if (r2 != a.a.ordinal()) goto L7;
        return new bj("INTEGRATIONS");
    L7:
        if (r2 != a.b.ordinal()) goto L11;
        return new bj("PERMISSIONS");
    L11:
        if (r2 != a.c.ordinal()) goto L15;
        return new bj("CONFIGURATION");
    L15:
        if (r2 != a.d.ordinal()) goto L19;
        return new bj("DEPENDENCIES");
    L19:
        return new bj("TEST ADS");
    }

    public fe h() {
        return this.f;
    }

    public void k() {
        this.g = g();
    }

    public String toString() {
        return "MediatedNetworkListAdapter{}";
    }
}
