package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.applovin.mediation.MaxErrorCodes;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomDynamicBannerShake extends AndroidMessage<RoomDynamicBannerShake, Builder> {
    public static final ProtoAdapter<RoomDynamicBannerShake> ADAPTER = null;
    public static final Parcelable.Creator<RoomDynamicBannerShake> CREATOR = null;
    public static final Integer DEFAULT_ACT_TYPE = null;
    public static final Integer DEFAULT_SHAKE_CONTINUE_TYPE = null;
    public static final Integer DEFAULT_SHAKE_SECONDS = null;
    public static final Integer DEFAULT_SHAKE_SVGA_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer act_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 202)
    public final Integer shake_continue_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = MaxErrorCodes.NO_FILL)
    public final Integer shake_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 203)
    public final Integer shake_svga_type;

    public static final class Builder extends Message.Builder<RoomDynamicBannerShake, Builder> {
        public int act_type;
        public int shake_continue_type;
        public int shake_seconds;
        public int shake_svga_type;

        public Builder() {
        }

        public Builder act_type(Integer r1) {
            this.act_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomDynamicBannerShake build() {
            return new RoomDynamicBannerShake(Integer.valueOf(this.act_type), Integer.valueOf(this.shake_continue_type), Integer.valueOf(this.shake_svga_type), Integer.valueOf(this.shake_seconds), super.buildUnknownFields());
        }

        public Builder shake_continue_type(Integer r1) {
            this.shake_continue_type = r1.intValue();
            return this;
        }

        public Builder shake_seconds(Integer r1) {
            this.shake_seconds = r1.intValue();
            return this;
        }

        public Builder shake_svga_type(Integer r1) {
            this.shake_svga_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomDynamicBannerShake> r0 = ProtoAdapter.newMessageAdapter(RoomDynamicBannerShake.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACT_TYPE = 0;
        DEFAULT_SHAKE_CONTINUE_TYPE = 0;
        DEFAULT_SHAKE_SVGA_TYPE = 0;
        DEFAULT_SHAKE_SECONDS = 0;
    }

    public RoomDynamicBannerShake(Integer r7, Integer r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public RoomDynamicBannerShake(Integer r2, Integer r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.act_type = r2;
        this.shake_continue_type = r3;
        this.shake_svga_type = r4;
        this.shake_seconds = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomDynamicBannerShake) == true) goto L8;
        return false;
    L8:
        RoomDynamicBannerShake r6 = (RoomDynamicBannerShake) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.act_type, r6.act_type) == false) goto L19;
        if (Internal.equals(this.shake_continue_type, r6.shake_continue_type) == false) goto L19;
        if (Internal.equals(this.shake_svga_type, r6.shake_svga_type) == false) goto L19;
        if (Internal.equals(this.shake_seconds, r6.shake_seconds) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.act_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.shake_continue_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.shake_svga_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.shake_seconds;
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
        r0.act_type = this.act_type.intValue();
        r0.shake_continue_type = this.shake_continue_type.intValue();
        r0.shake_svga_type = this.shake_svga_type.intValue();
        r0.shake_seconds = this.shake_seconds.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
