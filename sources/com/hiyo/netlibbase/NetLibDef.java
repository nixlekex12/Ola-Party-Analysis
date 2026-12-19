package com.hiyo.netlibbase;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum NetLibDef extends Enum<NetLibDef> {
    private static final /* synthetic */ NetLibDef[] $VALUES = null;
    public static final NetLibDef CRONET = null;
    public static final NetLibDef OKHTTP = null;
    public static final NetLibDef URLSESSION = null;

    @NotNull
    private final String netLibName;

    private static final /* synthetic */ NetLibDef[] $values() {
        return new NetLibDef[]{OKHTTP, CRONET, URLSESSION};
    }

    static {
        OKHTTP = new NetLibDef("OKHTTP", 0, "okhttp");
        CRONET = new NetLibDef("CRONET", 1, "cronet");
        URLSESSION = new NetLibDef("URLSESSION", 2, "urlsession");
        $VALUES = $values();
    }

    private NetLibDef(String r1, int r2, String r3) {
        super(r1, r2);
        this.netLibName = r3;
    }

    public static NetLibDef valueOf(String r1) {
        return (NetLibDef) Enum.valueOf(NetLibDef.class, r1);
    }

    public static NetLibDef[] values() {
        return (NetLibDef[]) $VALUES.clone();
    }

    @NotNull
    public final String getNetLibName() {
        return this.netLibName;
    }
}
