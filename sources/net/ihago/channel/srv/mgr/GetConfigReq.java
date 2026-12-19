package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.ClientHardware;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigReq extends AndroidMessage<GetConfigReq, Builder> {
    public static final ProtoAdapter<GetConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigReq> CREATOR = null;
    public static final Boolean DEFAULT_RET_DIY_PUSH = null;
    public static final Boolean DEFAULT_RET_VIDEO_PERMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.MobileDeviceSpec#ADAPTER", tag = 4)
    public final MobileDeviceSpec device_spec;

    @WireField(adapter = "biz.ClientHardware#ADAPTER", tag = 1)
    public final ClientHardware hardware;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean ret_diy_push;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean ret_video_permit;

    public static final class Builder extends Message.Builder<GetConfigReq, Builder> {
        public MobileDeviceSpec device_spec;
        public ClientHardware hardware;
        public boolean ret_diy_push;
        public boolean ret_video_permit;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigReq build() {
            return new GetConfigReq(this.hardware, Boolean.valueOf(this.ret_video_permit), Boolean.valueOf(this.ret_diy_push), this.device_spec, super.buildUnknownFields());
        }

        public Builder device_spec(MobileDeviceSpec r1) {
            this.device_spec = r1;
            return this;
        }

        public Builder hardware(ClientHardware r1) {
            this.hardware = r1;
            return this;
        }

        public Builder ret_diy_push(Boolean r1) {
            this.ret_diy_push = r1.booleanValue();
            return this;
        }

        public Builder ret_video_permit(Boolean r1) {
            this.ret_video_permit = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigReq> r0 = ProtoAdapter.newMessageAdapter(GetConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_RET_VIDEO_PERMIT = r1;
        DEFAULT_RET_DIY_PUSH = r1;
    }

    public GetConfigReq(ClientHardware r7, Boolean r8, Boolean r9, MobileDeviceSpec r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetConfigReq(ClientHardware r2, Boolean r3, Boolean r4, MobileDeviceSpec r5, ByteString r6) {
        super(ADAPTER, r6);
        this.hardware = r2;
        this.ret_video_permit = r3;
        this.ret_diy_push = r4;
        this.device_spec = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigReq) == true) goto L8;
        return false;
    L8:
        GetConfigReq r6 = (GetConfigReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.hardware, r6.hardware) == false) goto L19;
        if (Internal.equals(this.ret_video_permit, r6.ret_video_permit) == false) goto L19;
        if (Internal.equals(this.ret_diy_push, r6.ret_diy_push) == false) goto L19;
        if (Internal.equals(this.device_spec, r6.device_spec) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        ClientHardware r2 = this.hardware;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.ret_video_permit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.ret_diy_push;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        MobileDeviceSpec r12 = this.device_spec;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.hardware = this.hardware;
        r0.ret_video_permit = this.ret_video_permit.booleanValue();
        r0.ret_diy_push = this.ret_diy_push.booleanValue();
        r0.device_spec = this.device_spec;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
