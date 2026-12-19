package com.yy.hiyo.aab;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final enum DFM extends Enum<DFM> {
    private static final /* synthetic */ DFM[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final DFM LIBIL2CPP = null;
    public static final DFM SEARCH = null;

    @NotNull
    private String moduleName;
    private boolean preInstall;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final /* synthetic */ DFM[] $values() {
        return new DFM[]{SEARCH, LIBIL2CPP};
    }

    static {
        SEARCH = new DFM("SEARCH", 0, "dfm_search", false);
        LIBIL2CPP = new DFM("LIBIL2CPP", 1, "dfm_libil2cpp", true);
        $VALUES = $values();
        Companion = new a(null);
    }

    private DFM(String r1, int r2, String r3, boolean r4) {
        super(r1, r2);
        this.moduleName = r3;
        this.preInstall = r4;
    }

    public static DFM valueOf(String r1) {
        return (DFM) Enum.valueOf(DFM.class, r1);
    }

    public static DFM[] values() {
        return (DFM[]) $VALUES.clone();
    }

    @NotNull
    public final String getModuleName() {
        return this.moduleName;
    }

    public final boolean getPreInstall() {
        return this.preInstall;
    }

    public final void setModuleName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.moduleName = r2;
    }

    public final void setPreInstall(boolean r1) {
        this.preInstall = r1;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return " name = " + this.moduleName + ",  preInstall = " + this.preInstall;
    }
}
