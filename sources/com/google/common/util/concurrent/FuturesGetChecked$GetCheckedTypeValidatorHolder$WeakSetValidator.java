package com.google.common.util.concurrent;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
final enum FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator extends Enum<FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator> {
    private static final /* synthetic */ FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator[] $VALUES = null;
    public static final FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator INSTANCE = null;
    private static final Set<WeakReference<Class<? extends Exception>>> validClasses = null;

    private static /* synthetic */ FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator[] $values() {
        return new FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator[]{INSTANCE};
    }

    static {
        INSTANCE = new FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator("INSTANCE", 0);
        $VALUES = $values();
        validClasses = new CopyOnWriteArraySet();
    }

    private FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator(String r1, int r2) {
        super(r1, r2);
    }

    public static FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator valueOf(String r1) {
        return (FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator) Enum.valueOf(FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator.class, r1);
    }

    public static FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator[] values() {
        return (FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator[]) $VALUES.clone();
    }

    public void validateClass(Class<? extends Exception> r4) {
        Iterator<WeakReference<Class<? extends Exception>>> r0 = validClasses.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r4.equals(r0.next().get()) == false) goto L4;
        return;
    L8:
        i.a(r4);
        Set<WeakReference<Class<? extends Exception>>> r1 = validClasses;
        if (r1.size() <= 1000) goto L11;
        r1.clear();
    L11:
        r1.add(new WeakReference(r4));
    }
}
