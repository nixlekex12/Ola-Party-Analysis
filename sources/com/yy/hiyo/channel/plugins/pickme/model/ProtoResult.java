package com.yy.hiyo.channel.plugins.pickme.model;

import net.ihago.room.srv.makefriend.ECode;

/* JADX INFO: loaded from: classes7.dex */
public final enum ProtoResult extends Enum<ProtoResult> {
    private static final /* synthetic */ ProtoResult[] $VALUES = null;
    public static final ProtoResult E_GAME_NOT_START = null;
    public static final ProtoResult E_GAME_OVER = null;
    public static final ProtoResult E_ROOM_NOT_EXIST = null;
    public static final ProtoResult E_SELECT_WRONG = null;
    public static final ProtoResult SUCCESS = null;
    private int code;
    private String msg;

    static {
        ProtoResult r0 = new ProtoResult("SUCCESS", 0, ECode.kRetSuccess.getValue(), "success");
        SUCCESS = r0;
        ProtoResult r1 = new ProtoResult("E_ROOM_NOT_EXIST", 1, ECode.kRetErrNotExist.getValue(), "room not exist");
        E_ROOM_NOT_EXIST = r1;
        ProtoResult r2 = new ProtoResult("E_GAME_NOT_START", 2, ECode.kRetErrGameNotStart.getValue(), "game not start");
        E_GAME_NOT_START = r2;
        ProtoResult r4 = new ProtoResult("E_SELECT_WRONG", 3, ECode.kRetErrWrongStatus.getValue(), "wrong status");
        E_SELECT_WRONG = r4;
        ProtoResult r6 = new ProtoResult("E_GAME_OVER", 4, ECode.kRetErrGameOver.getValue(), "game is over");
        E_GAME_OVER = r6;
        $VALUES = new ProtoResult[]{r0, r1, r2, r4, r6};
    }

    private ProtoResult(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.code = r3;
        this.msg = r4;
    }

    public static ProtoResult valueOf(String r1) {
        return (ProtoResult) Enum.valueOf(ProtoResult.class, r1);
    }

    public static ProtoResult[] values() {
        return (ProtoResult[]) $VALUES.clone();
    }

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }
}
