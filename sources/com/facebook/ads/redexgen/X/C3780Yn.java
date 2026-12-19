package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.facebook.ads.internal.context.Repairable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3780Yn extends C31087f {
    public static String[] A06;
    public WeakReference<Activity> A00;
    public WeakHashMap<Repairable, Boolean> A01;
    public final C31057c A02;
    public final AtomicReference<Object> A03;
    public final AtomicReference<Object> A04;
    public final AtomicReference<C0S> A05;

    static {
        A06 = new String[]{"X2XwTp9cKPrsKt8nnsNrr4kzY8H6fo9U", "SYDx4pa2oLtOnCxt4l9slcAsJVX17", "Ktbncp6BUHUyG8VpVa87zDZ4pVgXb", "697llskWaiD0", "zjkPaZGeICZRQbBHOdPJm8zqRs5ofq42", "OjtN7hHvLZrci2lMJuqCcc7IsxYWRGMj", "Pfr7ktMWLkOUKtldLLax33ooDo", "AIe8uS1x9EYXvM4HhYe86uhhSayJeZWe"};
    }

    public C3780Yn(Activity r3, InterfaceC31097h r4, C0S r5) {
        super(r3.getApplicationContext(), r4);
        this.A01 = new WeakHashMap();
        AtomicReference<C0S> r1 = new AtomicReference();
        this.A05 = r1;
        this.A03 = new AtomicReference();
        this.A02 = new C31057c();
        this.A04 = new AtomicReference();
        r1.set(r5);
        this.A00 = new WeakReference(r3);
    }

    public C3780Yn(Context r3, InterfaceC31097h r4, C0S r5) {
        super(r3.getApplicationContext(), r4);
        this.A01 = new WeakHashMap();
        AtomicReference<C0S> r1 = new AtomicReference();
        this.A05 = r1;
        this.A03 = new AtomicReference();
        this.A02 = new C31057c();
        this.A04 = new AtomicReference();
        r1.set(r5);
        Activity r2 = A00(r3);
        if (r2 == null) goto L6;
        this.A00 = new WeakReference(r2);
        return;
    L6:
        this.A00 = new WeakReference(null);
    }

    public static Activity A00(Context r4) {
    L2:
        boolean r3 = r4 instanceof ContextWrapper;
        if (A06[3].length() != 12) goto L5;
        A06[6] = "yJQbBA22nGzLcakEAa6nG1va8g";
        if (r3 == false) goto L19;
        if ((r4 instanceof Activity) == true) goto L11;
        if ((r4 instanceof C3780Yn) == false) goto L18;
        if (((C3780Yn) r4).A0D() == null) goto L18;
        return ((C3780Yn) r4).A0D();
    L18:
        r4 = ((ContextWrapper) r4).getBaseContext();
        goto L2
    L11:
        return (Activity) r4;
    L19:
        return null;
    L5:
        throw new RuntimeException();
    }

    public final Activity A0D() {
        return this.A00.get();
    }

    public C0S A0E() {
        C0S funnel = this.A05.get();
        if (funnel == null) goto L5;
        return funnel;
    L5:
        return new C3915bb();
    }

    public final C31057c A0F() {
        return this.A02;
    }

    public final Object A0G() {
        return this.A03.get();
    }

    public final Object A0H() {
        return this.A04.get();
    }

    public final void A0I(Activity r2) {
        this.A00 = new WeakReference(r2);
    }

    public final void A0J(C0S r2) {
        this.A05.set(r2);
    }

    public final void A0K(C3780Yn r3) {
        r3.A01.putAll(this.A01);
        this.A01 = r3.A01;
    }

    public final void A0L(Repairable r3) {
        this.A01.put(r3, true);
    }

    public final void A0M(Object r2) {
        this.A03.set(r2);
    }

    public final void A0N(Object r2) {
        this.A04.set(r2);
    }

    public final void A0O(Throwable r6) {
        Iterator<Map.Entry<Repairable, Boolean>> r4 = this.A01.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        Map.Entry<Repairable, Boolean> r3 = r4.next();
        if (A06[3].length() != 12) goto L8;
        A06[7] = "uNK1zxgBt2FFcnYPdsvApaChXeSIkfOy";
        r3.getKey().repair(r6);
        goto L4
    L8:
        throw new RuntimeException();
    }
}
