package com.google.firebase.components;

/* JADX INFO: loaded from: classes2.dex */
public final class Dependency {
    private final Qualified<?> anInterface;
    private final int injection;
    private final int type;

    private Dependency(Qualified<?> r2, int r3, int r4) {
        this.anInterface = (Qualified) Preconditions.checkNotNull(r2, "Null dependency anInterface.");
        this.type = r3;
        this.injection = r4;
    }

    private Dependency(Class<?> r1, int r2, int r3) {
        this(Qualified.unqualified(r1), r2, r3);
    }

    public static Dependency deferred(Qualified<?> r3) {
        return new Dependency(r3, 0, 2);
    }

    public static Dependency deferred(Class<?> r3) {
        return new Dependency(r3, 0, 2);
    }

    private static String describeInjection(int r3) {
        if (r3 != 0) goto L4;
        return "direct";
    L4:
        if (r3 != 1) goto L6;
        return "provider";
    L6:
        if (r3 != 2) goto L10;
        return "deferred";
    L10:
        throw new AssertionError("Unsupported injection: " + r3);
    }

    @Deprecated
    public static Dependency optional(Class<?> r2) {
        return new Dependency(r2, 0, 0);
    }

    public static Dependency optionalProvider(Qualified<?> r3) {
        return new Dependency(r3, 0, 1);
    }

    public static Dependency optionalProvider(Class<?> r3) {
        return new Dependency(r3, 0, 1);
    }

    public static Dependency required(Qualified<?> r3) {
        return new Dependency(r3, 1, 0);
    }

    public static Dependency required(Class<?> r3) {
        return new Dependency(r3, 1, 0);
    }

    public static Dependency requiredProvider(Qualified<?> r2) {
        return new Dependency(r2, 1, 1);
    }

    public static Dependency requiredProvider(Class<?> r2) {
        return new Dependency(r2, 1, 1);
    }

    public static Dependency setOf(Qualified<?> r3) {
        return new Dependency(r3, 2, 0);
    }

    public static Dependency setOf(Class<?> r3) {
        return new Dependency(r3, 2, 0);
    }

    public static Dependency setOfProvider(Qualified<?> r3) {
        return new Dependency(r3, 2, 1);
    }

    public static Dependency setOfProvider(Class<?> r3) {
        return new Dependency(r3, 2, 1);
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof Dependency) == false) goto L12;
        Dependency r5 = (Dependency) r4;
        if (this.anInterface.equals(r5.anInterface) == true) goto L7;
        return false;
    L7:
        if (this.type == r5.type) goto L9;
        return false;
    L9:
        if (this.injection != r5.injection) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    public Qualified<?> getInterface() {
        return this.anInterface;
    }

    public int hashCode() {
        return ((((this.anInterface.hashCode() ^ 1000003) * 1000003) ^ this.type) * 1000003) ^ this.injection;
    }

    public boolean isDeferred() {
        if (this.injection != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isDirectInjection() {
        if (this.injection != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isRequired() {
        if (this.type == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean isSet() {
        if (this.type != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("Dependency{anInterface=");
        r0.append(this.anInterface);
        r0.append(", type=");
        int r1 = this.type;
        if (r1 != 1) goto L5;
        String r2 = "required";
    L8:
        r0.append(r2);
        r0.append(", injection=");
        r0.append(describeInjection(this.injection));
        r0.append("}");
        return r0.toString();
    L5:
        if (r1 != 0) goto L7;
        r2 = "optional";
        goto L8
    L7:
        r2 = "set";
        goto L8
    }
}
