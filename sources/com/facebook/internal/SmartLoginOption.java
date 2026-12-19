package com.facebook.internal;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum SmartLoginOption extends Enum<SmartLoginOption> {
    private static final /* synthetic */ SmartLoginOption[] $VALUES = null;

    @NotNull
    private static final EnumSet<SmartLoginOption> ALL = null;

    @NotNull
    public static final a Companion = null;
    public static final SmartLoginOption Enabled = null;
    public static final SmartLoginOption None = null;
    public static final SmartLoginOption RequireConfirm = null;
    private final long value;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final EnumSet<SmartLoginOption> a(long r9) {
            EnumSet<SmartLoginOption> r0 = EnumSet.noneOf(SmartLoginOption.class);
            Iterator r1 = SmartLoginOption.access$getALL$cp().iterator();
        L4:
            if (r1.hasNext() == false) goto L8;
            SmartLoginOption r2 = (SmartLoginOption) r1.next();
            if ((r2.getValue() & r9) == 0) goto L4;
            r0.add(r2);
            goto L4
        L8:
            Intrinsics.checkNotNullExpressionValue(r0, "result");
            return r0;
        }
    }

    private static final /* synthetic */ SmartLoginOption[] $values() {
        return new SmartLoginOption[]{None, Enabled, RequireConfirm};
    }

    static {
        None = new SmartLoginOption("None", 0, 0);
        Enabled = new SmartLoginOption("Enabled", 1, 1);
        RequireConfirm = new SmartLoginOption("RequireConfirm", 2, 2);
        $VALUES = $values();
        Companion = new a(null);
        EnumSet<SmartLoginOption> r0 = EnumSet.allOf(SmartLoginOption.class);
        Intrinsics.checkNotNullExpressionValue(r0, "allOf(SmartLoginOption::class.java)");
        ALL = r0;
    }

    private SmartLoginOption(String r1, int r2, long r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static final /* synthetic */ EnumSet access$getALL$cp() {
        return ALL;
    }

    @JvmStatic
    @NotNull
    public static final EnumSet<SmartLoginOption> parseOptions(long r1) {
        return Companion.a(r1);
    }

    public static SmartLoginOption valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (SmartLoginOption) Enum.valueOf(SmartLoginOption.class, r1);
    }

    public static SmartLoginOption[] values() {
        SmartLoginOption[] r0 = $VALUES;
        return (SmartLoginOption[]) Arrays.copyOf(r0, r0.length);
    }

    public final long getValue() {
        return this.value;
    }
}
