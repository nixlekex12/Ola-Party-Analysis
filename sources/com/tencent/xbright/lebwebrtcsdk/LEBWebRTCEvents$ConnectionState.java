package com.tencent.xbright.lebwebrtcsdk;

/* JADX INFO: loaded from: classes4.dex */
public final enum LEBWebRTCEvents$ConnectionState extends Enum<LEBWebRTCEvents$ConnectionState> {
    public static final /* synthetic */ LEBWebRTCEvents$ConnectionState[] $VALUES = null;
    public static final LEBWebRTCEvents$ConnectionState STATE_BEGIN = null;
    public static final LEBWebRTCEvents$ConnectionState STATE_FIRST_FRAME_RENDERED = null;
    public static final LEBWebRTCEvents$ConnectionState STATE_ICE_COMPLETED = null;
    public static final LEBWebRTCEvents$ConnectionState STATE_OFFER_CREATED = null;
    public static final LEBWebRTCEvents$ConnectionState STATE_WEBRTC_CONNECTED = null;
    public static final LEBWebRTCEvents$ConnectionState STATE_WEBRTC_TIMEOUT = null;

    static {
        LEBWebRTCEvents$ConnectionState r0 = new LEBWebRTCEvents$ConnectionState("STATE_BEGIN", 0);
        STATE_BEGIN = r0;
        LEBWebRTCEvents$ConnectionState r1 = new LEBWebRTCEvents$ConnectionState("STATE_OFFER_CREATED", 1);
        STATE_OFFER_CREATED = r1;
        LEBWebRTCEvents$ConnectionState r3 = new LEBWebRTCEvents$ConnectionState("STATE_ICE_COMPLETED", 2);
        STATE_ICE_COMPLETED = r3;
        LEBWebRTCEvents$ConnectionState r5 = new LEBWebRTCEvents$ConnectionState("STATE_WEBRTC_CONNECTED", 3);
        STATE_WEBRTC_CONNECTED = r5;
        LEBWebRTCEvents$ConnectionState r7 = new LEBWebRTCEvents$ConnectionState("STATE_FIRST_FRAME_RENDERED", 4);
        STATE_FIRST_FRAME_RENDERED = r7;
        LEBWebRTCEvents$ConnectionState r9 = new LEBWebRTCEvents$ConnectionState("STATE_WEBRTC_TIMEOUT", 5);
        STATE_WEBRTC_TIMEOUT = r9;
        $VALUES = new LEBWebRTCEvents$ConnectionState[]{r0, r1, r3, r5, r7, r9};
    }

    public LEBWebRTCEvents$ConnectionState(String r1, int r2) {
        super(r1, r2);
    }

    public static LEBWebRTCEvents$ConnectionState valueOf(String r1) {
        return (LEBWebRTCEvents$ConnectionState) Enum.valueOf(LEBWebRTCEvents$ConnectionState.class, r1);
    }

    public static LEBWebRTCEvents$ConnectionState[] values() {
        return (LEBWebRTCEvents$ConnectionState[]) $VALUES.clone();
    }
}
