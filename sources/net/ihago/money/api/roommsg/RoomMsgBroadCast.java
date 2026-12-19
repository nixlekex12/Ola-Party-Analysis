package net.ihago.money.api.roommsg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomMsgBroadCast extends AndroidMessage<RoomMsgBroadCast, Builder> {
    public static final ProtoAdapter<RoomMsgBroadCast> ADAPTER = null;
    public static final Parcelable.Creator<RoomMsgBroadCast> CREATOR = null;
    public static final String DEFAULT_SOURCE = "";
    public static final Integer DEFAULT_STYLE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.roommsg.RoomMsgStyleBody#ADAPTER", tag = 13)
    public final RoomMsgStyleBody body;

    @WireField(adapter = "net.ihago.money.api.roommsg.RoomMsgStyleBottom#ADAPTER", tag = 12)
    public final RoomMsgStyleBottom bottom;

    @WireField(adapter = "net.ihago.money.api.roommsg.RoomMsgStyleNormal#ADAPTER", tag = 11)
    public final RoomMsgStyleNormal normal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer style;

    public static final class Builder extends Message.Builder<RoomMsgBroadCast, Builder> {
        public RoomMsgStyleBody body;
        public RoomMsgStyleBottom bottom;
        public RoomMsgStyleNormal normal;
        public String source;
        public int style;

        public Builder() {
        }

        public Builder body(RoomMsgStyleBody r1) {
            this.body = r1;
            return this;
        }

        public Builder bottom(RoomMsgStyleBottom r1) {
            this.bottom = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomMsgBroadCast build() {
            return new RoomMsgBroadCast(this.source, Integer.valueOf(this.style), this.normal, this.bottom, this.body, super.buildUnknownFields());
        }

        public Builder normal(RoomMsgStyleNormal r1) {
            this.normal = r1;
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }

        public Builder style(Integer r1) {
            this.style = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RoomMsgBroadCast> r0 = ProtoAdapter.newMessageAdapter(RoomMsgBroadCast.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STYLE = 0;
    }

    public RoomMsgBroadCast(String r8, Integer r9, RoomMsgStyleNormal r10, RoomMsgStyleBottom r11, RoomMsgStyleBody r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public RoomMsgBroadCast(String r2, Integer r3, RoomMsgStyleNormal r4, RoomMsgStyleBottom r5, RoomMsgStyleBody r6, ByteString r7) {
        super(ADAPTER, r7);
        this.source = r2;
        this.style = r3;
        this.normal = r4;
        this.bottom = r5;
        this.body = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomMsgBroadCast) == true) goto L8;
        return false;
    L8:
        RoomMsgBroadCast r6 = (RoomMsgBroadCast) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.source, r6.source) == false) goto L21;
        if (Internal.equals(this.style, r6.style) == false) goto L21;
        if (Internal.equals(this.normal, r6.normal) == false) goto L21;
        if (Internal.equals(this.bottom, r6.bottom) == false) goto L21;
        if (Internal.equals(this.body, r6.body) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.source;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.style;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        RoomMsgStyleNormal r9 = this.normal;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        RoomMsgStyleBottom r12 = this.bottom;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        RoomMsgStyleBody r15 = this.body;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.source = this.source;
        r0.style = this.style.intValue();
        r0.normal = this.normal;
        r0.bottom = this.bottom;
        r0.body = this.body;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
