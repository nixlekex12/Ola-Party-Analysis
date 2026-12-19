package com.hiyo.grace.components.dispatcher;

import com.hiyo.grace.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final enum BizScenc extends Enum<BizScenc> implements Request.c {
    private static final /* synthetic */ BizScenc[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final BizScenc DOWNLOAD = null;
    public static final BizScenc GAME_SERVICE = null;
    public static final BizScenc GENERAL_DOWNLOAD = null;
    public static final BizScenc HTTP_RPC = null;
    public static final BizScenc HTTP_SERVICE = null;
    public static final BizScenc IMAGELOADER = null;
    public static final BizScenc NONE = null;
    public static final BizScenc NORMAL_LOGIN = null;
    public static final BizScenc RISK_CONTROLLER = null;
    public static final BizScenc UDB = null;
    public static final BizScenc UPLOAD = null;
    public static final BizScenc VIDEO = null;
    public static final BizScenc WEB = null;
    public static final BizScenc WEB_SOCKET = null;
    private final int group;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final /* synthetic */ BizScenc[] $values() {
        return new BizScenc[]{NONE, DOWNLOAD, IMAGELOADER, HTTP_SERVICE, VIDEO, UDB, GAME_SERVICE, GENERAL_DOWNLOAD, HTTP_RPC, NORMAL_LOGIN, WEB, WEB_SOCKET, UPLOAD, RISK_CONTROLLER};
    }

    static {
        NONE = new BizScenc("NONE", 0, -1);
        DOWNLOAD = new BizScenc("DOWNLOAD", 1, 0);
        IMAGELOADER = new BizScenc("IMAGELOADER", 2, 1);
        HTTP_SERVICE = new BizScenc("HTTP_SERVICE", 3, 2);
        VIDEO = new BizScenc("VIDEO", 4, 3);
        UDB = new BizScenc("UDB", 5, 4);
        GAME_SERVICE = new BizScenc("GAME_SERVICE", 6, 5);
        GENERAL_DOWNLOAD = new BizScenc("GENERAL_DOWNLOAD", 7, 6);
        HTTP_RPC = new BizScenc("HTTP_RPC", 8, 7);
        NORMAL_LOGIN = new BizScenc("NORMAL_LOGIN", 9, 8);
        WEB = new BizScenc("WEB", 10, 9);
        WEB_SOCKET = new BizScenc("WEB_SOCKET", 11, 10);
        UPLOAD = new BizScenc("UPLOAD", 12, 11);
        RISK_CONTROLLER = new BizScenc("RISK_CONTROLLER", 13, 12);
        $VALUES = $values();
        Companion = new a(null);
    }

    private BizScenc(String r1, int r2, int r3) {
        super(r1, r2);
        this.group = r3;
    }

    public static BizScenc valueOf(String r1) {
        return (BizScenc) Enum.valueOf(BizScenc.class, r1);
    }

    public static BizScenc[] values() {
        return (BizScenc[]) $VALUES.clone();
    }

    public final int getGroup() {
        return this.group;
    }

    @Override // com.hiyo.grace.Request.c
    public int group() {
        return this.group;
    }
}
